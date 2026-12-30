/*
 * Copyright 2026 Open Health Stack Foundation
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
import com.squareup.kotlinpoet.FileSpec
import com.squareup.kotlinpoet.KModifier
import com.squareup.kotlinpoet.PropertySpec
import com.squareup.kotlinpoet.STRING
import com.squareup.kotlinpoet.TypeSpec
import dev.ohs.fhir.codegen.schema.sanitizeKDoc

/**
 * Generates a [FileSpec] for `FhirSpec.kt` containing metadata about the FHIR specification used to
 * generate the model package.
 */
object FhirSpecFileSpecGenerator {
  fun generate(packageName: String, version: String): FileSpec {
    val fhirSpecClassName = ClassName(packageName, "FhirSpec")
    return FileSpec.builder(fhirSpecClassName)
      .addType(
        TypeSpec.objectBuilder(fhirSpecClassName)
          .addModifiers(KModifier.PUBLIC)
          .addProperty(
            PropertySpec.builder("VERSION", STRING)
              .addModifiers(KModifier.PUBLIC, KModifier.CONST)
              .initializer("%S", version)
              .addKdoc("The FHIR specification version this model was generated from.")
              .build()
          )
          .addKdoc(
            """
            Metadata about the FHIR specification used to generate this model.
            """
              .trimIndent()
              .sanitizeKDoc()
          )
          .build()
      )
      .build()
  }
}
