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

@file:Suppress(
  "RedundantVisibilityModifier",
  "PropertyName",
)

package dev.ohs.fhir.model.search

import dev.ohs.fhir.model.Boolean
import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.DeviceDefinition
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [DeviceDefinition] resource type. */
public object DeviceDefinitionSearchParams {
  public val conformsToCategory: SearchParam<DeviceDefinition, CodeableConcept> =
    SearchParam(
      name = "conforms-to-category",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.conformsTo.category",
      extractor = { resource -> resource.conformsTo.mapNotNull { it.category } },
    )

  public val deviceName: SearchParam<DeviceDefinition, String> =
    SearchParam(
      name = "device-name",
      type = SearchParamType.String,
      expression =
        "DeviceDefinition.deviceName.name | DeviceDefinition.classification.type.coding.display | DeviceDefinition.classification.type.text",
      extractor = { resource ->
        buildList {
            addAll(resource.deviceName.map { it.name })
            addAll(
              resource.classification
                .map { it.type }
                .flatMap { it.coding }
                .mapNotNull { it.display }
            )
            addAll(resource.classification.map { it.type }.mapNotNull { it.text })
          }
          .distinct()
      },
    )

  public val experimental: SearchParam<DeviceDefinition, Boolean> =
    SearchParam(
      name = "experimental",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.experimental",
      extractor = { resource -> listOfNotNull(resource.experimental) },
    )

  public val hasPartCanonical: SearchParam<DeviceDefinition, Canonical> =
    SearchParam(
      name = "has-part-canonical",
      type = SearchParamType.Reference,
      expression = "DeviceDefinition.hasPart.definition.ofType(canonical)",
      target = listOf(DeviceDefinition::class),
      extractor = { resource ->
        resource.hasPart.mapNotNull {
          (it.definition as? DeviceDefinition.HasPart.Definition.Canonical)?.value
        }
      },
    )

  public val hasPartCode: SearchParam<DeviceDefinition, CodeableConcept> =
    SearchParam(
      name = "has-part-code",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.hasPart.definition.ofType(CodeableConcept)",
      target = listOf(DeviceDefinition::class),
      extractor = { resource ->
        resource.hasPart.mapNotNull {
          (it.definition as? DeviceDefinition.HasPart.Definition.CodeableConcept)?.value
        }
      },
    )

  public val identifier: SearchParam<DeviceDefinition, Any> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.identifier | DeviceDefinition.udiDeviceIdentifier",
      extractor = { resource ->
        buildList {
            addAll(resource.identifier)
            addAll(resource.udiDeviceIdentifier)
          }
          .distinct()
      },
    )

  public val manufacturer: SearchParam<DeviceDefinition, Reference> =
    SearchParam(
      name = "manufacturer",
      type = SearchParamType.Reference,
      expression = "DeviceDefinition.manufacturer",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.manufacturer) },
    )

  public val modelNumber: SearchParam<DeviceDefinition, String> =
    SearchParam(
      name = "model-number",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.modelNumber",
      extractor = { resource -> listOfNotNull(resource.modelNumber) },
    )

  public val partNumber: SearchParam<DeviceDefinition, String> =
    SearchParam(
      name = "part-number",
      type = SearchParamType.String,
      expression = "DeviceDefinition.partNumber",
      extractor = { resource -> listOfNotNull(resource.partNumber) },
    )

  public val publisher: SearchParam<DeviceDefinition, String> =
    SearchParam(
      name = "publisher",
      type = SearchParamType.String,
      expression = "DeviceDefinition.contact.name | DeviceDefinition.publisher",
      extractor = { resource ->
        buildList {
            addAll(resource.contact.mapNotNull { it.name })
            addAll(listOfNotNull(resource.publisher))
          }
          .distinct()
      },
    )

  public val specification: SearchParam<DeviceDefinition, CodeableConcept> =
    SearchParam(
      name = "specification",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.conformsTo.specification",
      extractor = { resource -> resource.conformsTo.map { it.specification } },
    )

  public val specificationVersion: SearchParam<DeviceDefinition, DeviceDefinition.ConformsTo> =
    SearchParam(
      name = "specification-version",
      type = SearchParamType.Composite,
      expression = "DeviceDefinition.conformsTo",
      extractor = { resource -> resource.conformsTo },
    )

  public val type: SearchParam<DeviceDefinition, CodeableConcept> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.classification.type",
      extractor = { resource -> resource.classification.map { it.type } },
    )

  public val url: SearchParam<DeviceDefinition, Uri> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "DeviceDefinition.url",
      extractor = { resource -> listOfNotNull(resource.url) },
    )

  public val version: SearchParam<DeviceDefinition, String> =
    SearchParam(
      name = "version",
      type = SearchParamType.Token,
      expression = "DeviceDefinition.deviceVersion.value",
      extractor = { resource -> resource.deviceVersion.map { it.`value` } },
    )

  public val versionType: SearchParam<DeviceDefinition, DeviceDefinition.DeviceVersion> =
    SearchParam(
      name = "version-type",
      type = SearchParamType.Composite,
      expression = "DeviceDefinition.deviceVersion",
      extractor = { resource -> resource.deviceVersion },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<DeviceDefinition, *>> = listOf()

  /**
   * Supported search parameters for the DeviceDefinition resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<DeviceDefinition, *>> =
    listOf(
      conformsToCategory,
      deviceName,
      experimental,
      hasPartCanonical,
      hasPartCode,
      identifier,
      manufacturer,
      modelNumber,
      partNumber,
      publisher,
      specification,
      specificationVersion,
      type,
      url,
      version,
      versionType,
    )
}
