/*
 * Copyright 2025-2026 Open Health Stack Foundation
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.ohs.fhir.codegen

import com.squareup.kotlinpoet.ClassName
import dev.ohs.fhir.codegen.primitives.EnumerationFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.ExtensibleEnumerationFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirChoiceFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirDateFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirDateSerializerFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirDateTimeFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirDateTimeSerializerFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirDecimalFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirDecimalSerializerFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.FhirEnumFileSpecGenerator
import dev.ohs.fhir.codegen.primitives.LocalTimeSerializerFileSpecGenerator
import dev.ohs.fhir.codegen.schema.SearchParameterDefinition
import dev.ohs.fhir.codegen.schema.StructureDefinition
import dev.ohs.fhir.codegen.schema.capitalized
import dev.ohs.fhir.codegen.schema.urlPart
import dev.ohs.fhir.codegen.schema.valueset.ValueSet
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction

@CacheableTask
abstract class FhirCodegenTask : DefaultTask() {
  @get:InputFiles
  @get:PathSensitive(PathSensitivity.NONE)
  // These are files retrieved from third_party/hl7.fhir.<R4|R4B|R5>.core directory
  abstract val corePackageFiles: ConfigurableFileCollection

  @get:InputFiles
  @get:PathSensitive(PathSensitivity.NONE)
  // These are files retrieved from third_party/hl7.fhir.<R4|R4B|R5>.expansion directory
  abstract val expansionPackageFiles: ConfigurableFileCollection

  @get:Input abstract val packageName: Property<String>

  @get:OutputDirectory abstract val outputDirectory: DirectoryProperty

  private val json = Json {
    ignoreUnknownKeys = true
    prettyPrint = true
  }

  @TaskAction
  fun generateCode() {
    // Prepare the output folder
    val outputDir = outputDirectory.get().asFile
    outputDir.deleteRecursively()
    outputDir.mkdirs()

    // Prepare value set maps for each value set inside the expansion package
    val valueSetMap =
      expansionPackageFiles.files
        .asSequence()
        .flatMap { file ->
          file.walkTopDown().filter {
            it.isFile && it.name.matches("^ValueSet.*\\.json$".toRegex())
          }
        }
        .map { json.decodeFromString<ValueSet>(it.readText(Charsets.UTF_8)) }
        .filter {
          // Excluded from enum generation (see docs/enum-generation.md for details):
          // - mimetypes and all-languages are infinite value sets
          // - use-context has >3800 codes when expanded and exceeds compiler limits
          it.urlPart != "http://hl7.org/fhir/ValueSet/mimetypes" &&
            it.urlPart != "http://hl7.org/fhir/ValueSet/all-languages" &&
            it.urlPart != "http://hl7.org/fhir/ValueSet/use-context"
        }
        .groupBy { it.urlPart }
        .mapValues { it.value.first() }

    // Only use structure definition files for resource types.
    val structureDefinitions =
      corePackageFiles.files
        .asSequence()
        .flatMap { file ->
          // Use structure definitions files
          // NB filtering by file name is only an approximation.
          file.walkTopDown().filter {
            it.isFile && it.name.matches("StructureDefinition-[A-Za-z0-9]*\\.json".toRegex())
          }
        }
        .filter { it.name.startsWith("StructureDefinition") }
        .map { json.decodeFromString<StructureDefinition>(it.readText(Charsets.UTF_8)) }
        .filterNot {
          // Do not generate classes for logical types e.g. `Definition`, `Request`, `Event`, etc.
          it.kind == StructureDefinition.Kind.LOGICAL
        }
        .filterNot {
          // Do not generate metadata resource or canonical resource types as interface inheritance
          // has not been implemented.
          it.name == "MetadataResource" || it.name == "CanonicalResource"
        }
        .filterNot {
          // Filter out profiles and specializations where name doesn't match id (e.g. specialized
          // resource profiles)
          it.kind == StructureDefinition.Kind.RESOURCE && it.name != it.id
        }
        .filterNot {
          // Filter out files like StructureDefinition-hdlcholesterol.json
          it.baseDefinition?.endsWith(it.type) == true
        }
        .toList()

    val baseClasses =
      structureDefinitions.mapNotNullTo(hashSetOf()) {
        it.baseDefinition?.substringAfterLast('/')?.capitalized()
      }

    val packageName = this.packageName.get()

    val typeGraph = TypeGraphAnalyzer(structureDefinitions)
    // Map FHIR primitive type codes (e.g. "boolean", "xhtml") to whether the wrapper class's
    // `.value` field is non-null in the generated model. Derived from the primitive's own
    // StructureDefinition: an element `<Type>.value` with `min > 0` means the wrapper always
    // carries a scalar value (atm only `xhtml`).
    val primitiveValueIsNonNull: Map<String, Boolean> =
      structureDefinitions
        .filter { it.kind == StructureDefinition.Kind.PRIMITIVE_TYPE }
        .mapNotNull { sd ->
          val valueElement = sd.snapshot?.element?.firstOrNull { it.path == "${sd.name}.value" }
          valueElement?.let { sd.name to (it.min > 0) }
        }
        .toMap()
    val fhirCodegen =
      FhirCodegen(
        packageName = packageName,
        valueSetMap = valueSetMap,
        baseClassesSet = baseClasses,
        typeGraph = typeGraph,
        primitiveValueIsNonNull = primitiveValueIsNonNull,
      )

    structureDefinitions
      .flatMap { fhirCodegen.generateFileSpecs(it) }
      .forEach { it.writeTo(outputDir) }

    val subclasses =
      structureDefinitions
        .mapNotNull {
          if (it.kind != StructureDefinition.Kind.RESOURCE) return@mapNotNull null
          if (it.abstract) return@mapNotNull null
          return@mapNotNull ClassName(packageName, it.name.capitalized())
        }
        .toList()

    FhirResourcePolymorphicSerializerFileSpecGenerator.generate(packageName, subclasses)
      .writeTo(outputDir)

    FhirDateTimeFileSpecGenerator.generate(packageName).writeTo(outputDir)
    FhirDateFileSpecGenerator.generate(packageName).writeTo(outputDir)
    FhirDecimalFileSpecGenerator.generate(packageName).writeTo(outputDir)

    // Generates a common interface and wrapper for enum types
    val hasPrimitiveType = structureDefinitions.any { it.name == "PrimitiveType" }
    FhirEnumFileSpecGenerator.generate(packageName).writeTo(outputDir)
    EnumerationFileSpecGenerator.generate(packageName, hasPrimitiveType).writeTo(outputDir)
    ExtensibleEnumerationFileSpecGenerator.generate(packageName).writeTo(outputDir)

    // Generates a common interface for choice types
    FhirChoiceFileSpecGenerator.generate(packageName).writeTo(outputDir)
    BuilderHelpersFileSpecGenerator.writeTo(outputDir, packageName)

    // Generates metadata about the FHIR specification version used for code generation
    val packageManifestFile =
      corePackageFiles.files
        .asSequence()
        .flatMap { it.walkTopDown() }
        .firstOrNull { it.isFile && it.name == "package.json" }
        ?: error("Missing package.json in corePackageFiles")
    val fhirSpecVersion =
      json
        .decodeFromString<FhirPackageManifest>(packageManifestFile.readText(Charsets.UTF_8))
        .version
    FhirSpecFileSpecGenerator.generate(packageName, fhirSpecVersion).writeTo(outputDir)

    // Generate custom serializers
    val serializersPackageName = "$packageName.serializers"
    LocalTimeSerializerFileSpecGenerator.generate(serializersPackageName).writeTo(outputDir)
    FhirDecimalSerializerFileSpecGenerator.generate(serializersPackageName).writeTo(outputDir)
    FhirDateSerializerFileSpecGenerator.generate(serializersPackageName).writeTo(outputDir)
    FhirDateTimeSerializerFileSpecGenerator.generate(serializersPackageName).writeTo(outputDir)

    LazySerialDescriptorFileSpecGenerator.writeTo(
      outputDir,
      serializersPackageName,
      fhirCodegen.lazyDescriptorTargets,
    )
    SerializerHelpersFileSpecGenerator.writeTo(outputDir, serializersPackageName)

    // Search parameters: a shared `SearchParam` interface plus a per-resource container of typed
    // search parameters, generated from the `SearchParameter-*.json` definitions.
    val searchParamsByResource =
      corePackageFiles.files
        .asSequence()
        .flatMap { file ->
          file.walkTopDown().filter {
            it.isFile &&
              it.name.matches("SearchParameter-.*\\.json".toRegex()) &&
              // Exclude example search parameters (not standard parameters).
              !it.name.startsWith("SearchParameter-example") &&
              // Exclude redundant Resource-filter definition, which has a type mismatch bug in R4B.
              // We use SearchParameter-filter.json instead.
              it.name != "SearchParameter-Resource-filter.json"
          }
        }
        .map { json.decodeFromString<SearchParameterDefinition>(it.readText(Charsets.UTF_8)) }
        .flatMap { searchParam -> searchParam.base.map { resource -> resource to searchParam } }
        .groupBy({ it.first }, { it.second })

    SearchParamFileSpecGenerator.generate(packageName).writeTo(outputDir)

    // Element lookup used to resolve FHIRPath expressions to Kotlin property access.
    val elementsByType = structureDefinitions.associate { sd ->
      sd.name to (sd.snapshot?.element ?: emptyList())
    }

    searchParamsByResource.forEach { (resourceName, params) ->
      ResourceSearchParamFileSpecGenerator.generate(
          packageName,
          resourceName,
          params,
          elementsByType,
          valueSetMap,
        )
        .writeTo(outputDir)
    }
  }

  @Serializable private data class FhirPackageManifest(val version: String)
}
