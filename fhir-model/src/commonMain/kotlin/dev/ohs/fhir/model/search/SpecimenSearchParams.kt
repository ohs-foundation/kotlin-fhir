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

import dev.ohs.fhir.model.BiologicallyDerivedProduct
import dev.ohs.fhir.model.BodyStructure
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.NutritionProduct
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.Specimen
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.terminologies.SearchParamType
import dev.ohs.fhir.model.terminologies.SpecimenStatus
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Specimen] resource type. */
public object SpecimenSearchParams {
  public val bodystructure: SearchParam<Specimen, Reference> =
    SearchParam(
      name = "bodystructure",
      type = SearchParamType.Reference,
      expression = "Specimen.collection.bodyStructure.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource ->
        (resource.collection?.bodyStructure ?: emptyList()).mapNotNull { it.reference }
      },
    )

  public val collected: SearchParam<Specimen, Any> =
    SearchParam(
      name = "collected",
      type = SearchParamType.Date,
      expression =
        "Specimen.collection.collected.ofType(dateTime) | Specimen.collection.collected.ofType(Period)",
      extractor = { resource ->
        buildList {
            addAll(
              listOfNotNull(
                (resource.collection?.collected as? Specimen.Collection.Collected.DateTime)?.value
              )
            )
            addAll(
              listOfNotNull(
                (resource.collection?.collected as? Specimen.Collection.Collected.Period)?.value
              )
            )
          }
          .distinct()
      },
    )

  public val collectionDeviceCode: SearchParam<Specimen, CodeableConcept> =
    SearchParam(
      name = "collection-device-code",
      type = SearchParamType.Token,
      expression = "Specimen.collection.device.concept",
      extractor = { resource -> listOfNotNull(resource.collection?.device?.concept) },
    )

  public val collector: SearchParam<Specimen, Reference> =
    SearchParam(
      name = "collector",
      type = SearchParamType.Reference,
      expression = "Specimen.collection.collector",
      target =
        listOf(
          Organization::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.collection?.collector) },
    )

  public val containerDeviceCode: SearchParam<Specimen, CodeableConcept> =
    SearchParam(
      name = "container-device-code",
      type = SearchParamType.Token,
      expression = "Specimen.container.device.concept",
      extractor = { resource -> resource.container.map { it.device }.mapNotNull { it.concept } },
    )

  public val identifier: SearchParam<Specimen, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Specimen.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val parent: SearchParam<Specimen, Reference> =
    SearchParam(
      name = "parent",
      type = SearchParamType.Reference,
      expression = "Specimen.parent",
      target = listOf(Specimen::class),
      extractor = { resource -> resource.parent },
    )

  public val patient: SearchParam<Specimen, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "Specimen.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val procedure: SearchParam<Specimen, Reference> =
    SearchParam(
      name = "procedure",
      type = SearchParamType.Reference,
      expression = "Specimen.collection.procedure",
      target = listOf(Procedure::class),
      extractor = { resource -> listOfNotNull(resource.collection?.procedure) },
    )

  public val processingDeviceCode: SearchParam<Specimen, CodeableConcept> =
    SearchParam(
      name = "processing-device-code",
      type = SearchParamType.Token,
      expression = "Specimen.processing.device.concept",
      extractor = { resource ->
        resource.processing.mapNotNull { it.device }.mapNotNull { it.concept }
      },
    )

  public val request: SearchParam<Specimen, Reference> =
    SearchParam(
      name = "request",
      type = SearchParamType.Reference,
      expression = "Specimen.request",
      target = listOf(ServiceRequest::class),
      extractor = { resource -> resource.request },
    )

  public val status: SearchParam<Specimen, Enumeration<SpecimenStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Specimen.status",
      extractor = { resource -> listOfNotNull(resource.status) },
    )

  public val subject: SearchParam<Specimen, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "Specimen.subject",
      target =
        listOf(
          Device::class,
          NutritionProduct::class,
          Group::class,
          BiologicallyDerivedProduct::class,
          Substance::class,
          Location::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  public val type: SearchParam<Specimen, CodeableConcept> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "Specimen.type",
      extractor = { resource -> listOfNotNull(resource.type) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Specimen, *>> = listOf()

  /**
   * Supported search parameters for the Specimen resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Specimen, *>> =
    listOf(
      bodystructure,
      collected,
      collectionDeviceCode,
      collector,
      containerDeviceCode,
      identifier,
      parent,
      patient,
      procedure,
      processingDeviceCode,
      request,
      status,
      subject,
      type,
    )
}
