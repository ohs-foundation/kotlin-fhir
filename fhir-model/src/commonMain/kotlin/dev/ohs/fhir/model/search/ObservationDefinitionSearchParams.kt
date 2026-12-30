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

import dev.ohs.fhir.model.BodyStructure
import dev.ohs.fhir.model.Boolean
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CodeableReference
import dev.ohs.fhir.model.DeviceDefinition
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.ObservationDefinition
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [ObservationDefinition] resource type. */
public object ObservationDefinitionSearchParams {
  public val bodyStructureCode: SearchParam<ObservationDefinition, CodeableConcept> =
    SearchParam(
      name = "body-structure-code",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.bodyStructure.concept",
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.concept } },
    )

  public val category: SearchParam<ObservationDefinition, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.category",
      extractor = { resource -> resource.category },
    )

  public val code: SearchParam<ObservationDefinition, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.code",
      extractor = { resource -> listOf(resource.code) },
    )

  public val experimental: SearchParam<ObservationDefinition, Boolean> =
    SearchParam(
      name = "experimental",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.experimental",
      extractor = { resource -> listOfNotNull(resource.experimental) },
    )

  public val identifier: SearchParam<ObservationDefinition, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val method: SearchParam<ObservationDefinition, CodeableConcept> =
    SearchParam(
      name = "method",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.method",
      extractor = { resource -> listOfNotNull(resource.method) },
    )

  public val reference: SearchParam<ObservationDefinition, Reference> =
    SearchParam(
      name = "reference",
      type = SearchParamType.Reference,
      expression = "ObservationDefinition.bodyStructure.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.reference } },
    )

  public val status: SearchParam<ObservationDefinition, Enumeration<PublicationStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val supportingDevice: SearchParam<ObservationDefinition, CodeableReference> =
    SearchParam(
      name = "supporting-device",
      type = SearchParamType.Composite,
      expression = "ObservationDefinition.supportingDevice",
      extractor = { resource -> resource.supportingDevice },
    )

  public val supportingDeviceCode: SearchParam<ObservationDefinition, CodeableConcept> =
    SearchParam(
      name = "supporting-device-code",
      type = SearchParamType.Token,
      expression = "ObservationDefinition.supportingDevice.concept",
      extractor = { resource -> resource.supportingDevice.mapNotNull { it.concept } },
    )

  public val supportingDeviceReference: SearchParam<ObservationDefinition, Reference> =
    SearchParam(
      name = "supporting-device-reference",
      type = SearchParamType.Reference,
      expression = "ObservationDefinition.supportingDevice.reference",
      target = listOf(DeviceDefinition::class),
      extractor = { resource -> resource.supportingDevice.mapNotNull { it.reference } },
    )

  public val title: SearchParam<ObservationDefinition, String> =
    SearchParam(
      name = "title",
      type = SearchParamType.String,
      expression = "ObservationDefinition.title",
      extractor = { resource -> listOfNotNull(resource.title) },
    )

  public val url: SearchParam<ObservationDefinition, Uri> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "ObservationDefinition.url",
      extractor = { resource -> listOfNotNull(resource.url) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<ObservationDefinition, *>> = listOf()

  /**
   * Supported search parameters for the ObservationDefinition resource type. Iterating `all` and
   * calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from
   * this list.
   */
  public val all: List<SearchParam<ObservationDefinition, *>> =
    listOf(
      bodyStructureCode,
      category,
      code,
      experimental,
      identifier,
      method,
      reference,
      status,
      supportingDevice,
      supportingDeviceCode,
      supportingDeviceReference,
      title,
      url,
    )
}
