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

import dev.ohs.fhir.model.AdverseEvent
import dev.ohs.fhir.model.BiologicallyDerivedProduct
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Condition
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Immunization
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.MedicationAdministration
import dev.ohs.fhir.model.MedicationStatement
import dev.ohs.fhir.model.Observation
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.ResearchStudy
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.SubstanceDefinition
import dev.ohs.fhir.model.terminologies.AdverseEventActuality
import dev.ohs.fhir.model.terminologies.AdverseEventStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [AdverseEvent] resource type. */
public object AdverseEventSearchParams {
  public val actuality: SearchParam<AdverseEvent, Enumeration<AdverseEventActuality>> =
    SearchParam(
      name = "actuality",
      type = SearchParamType.Token,
      expression = "AdverseEvent.actuality",
      extractor = { resource -> listOf(resource.actuality) },
    )

  public val category: SearchParam<AdverseEvent, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "AdverseEvent.category",
      extractor = { resource -> resource.category },
    )

  public val code: SearchParam<AdverseEvent, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "AdverseEvent.code",
      extractor = { resource -> listOfNotNull(resource.code) },
    )

  public val effect: SearchParam<AdverseEvent, Any> =
    SearchParam(
      name = "effect",
      type = SearchParamType.Date,
      expression = "AdverseEvent.effect.ofType(dateTime) | AdverseEvent.effect.ofType(Period)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.effect as? AdverseEvent.Effect.DateTime)?.value))
            addAll(listOfNotNull((resource.effect as? AdverseEvent.Effect.Period)?.value))
          }
          .distinct()
      },
    )

  public val identifier: SearchParam<AdverseEvent, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "AdverseEvent.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val location: SearchParam<AdverseEvent, Reference> =
    SearchParam(
      name = "location",
      type = SearchParamType.Reference,
      expression = "AdverseEvent.location",
      target = listOf(Location::class),
      extractor = { resource -> listOfNotNull(resource.location) },
    )

  public val occurrence: SearchParam<AdverseEvent, Any> =
    SearchParam(
      name = "occurrence",
      type = SearchParamType.Date,
      expression =
        "AdverseEvent.suspectEntity.occurrence.ofType(dateTime) | AdverseEvent.suspectEntity.occurrence.ofType(Period)",
      extractor = { resource ->
        buildList {
            addAll(
              resource.suspectEntity.mapNotNull {
                (it.occurrence as? AdverseEvent.SuspectEntity.Occurrence.DateTime)?.value
              }
            )
            addAll(
              resource.suspectEntity.mapNotNull {
                (it.occurrence as? AdverseEvent.SuspectEntity.Occurrence.Period)?.value
              }
            )
          }
          .distinct()
      },
    )

  public val patient: SearchParam<AdverseEvent, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "AdverseEvent.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val recorder: SearchParam<AdverseEvent, Reference> =
    SearchParam(
      name = "recorder",
      type = SearchParamType.Reference,
      expression = "AdverseEvent.recorder",
      target =
        listOf(RelatedPerson::class, PractitionerRole::class, Practitioner::class, Patient::class),
      extractor = { resource -> listOfNotNull(resource.recorder) },
    )

  public val resultingeffectCode: SearchParam<AdverseEvent, CodeableConcept> =
    SearchParam(
      name = "resultingeffect-code",
      type = SearchParamType.Token,
      expression = "AdverseEvent.resultingEffect.concept",
      extractor = { resource -> resource.resultingEffect.mapNotNull { it.concept } },
    )

  public val resultingeffectReference: SearchParam<AdverseEvent, Reference> =
    SearchParam(
      name = "resultingeffect-reference",
      type = SearchParamType.Reference,
      expression = "AdverseEvent.resultingEffect.reference",
      target = listOf(Observation::class, Condition::class),
      extractor = { resource -> resource.resultingEffect.mapNotNull { it.reference } },
    )

  public val seriousness: SearchParam<AdverseEvent, CodeableConcept> =
    SearchParam(
      name = "seriousness",
      type = SearchParamType.Token,
      expression = "AdverseEvent.seriousness",
      extractor = { resource -> listOfNotNull(resource.seriousness) },
    )

  public val status: SearchParam<AdverseEvent, Enumeration<AdverseEventStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "AdverseEvent.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val study: SearchParam<AdverseEvent, Reference> =
    SearchParam(
      name = "study",
      type = SearchParamType.Reference,
      expression = "AdverseEvent.study",
      target = listOf(ResearchStudy::class),
      extractor = { resource -> resource.study },
    )

  public val subject: SearchParam<AdverseEvent, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "AdverseEvent.subject",
      target = listOf(RelatedPerson::class, Group::class, Practitioner::class, Patient::class),
      extractor = { resource -> listOf(resource.subject) },
    )

  public val substance: SearchParam<AdverseEvent, Reference> =
    SearchParam(
      name = "substance",
      type = SearchParamType.Reference,
      expression = "AdverseEvent.suspectEntity.instance.reference",
      target =
        listOf(
          Device::class,
          Procedure::class,
          MedicationStatement::class,
          ResearchStudy::class,
          MedicationAdministration::class,
          BiologicallyDerivedProduct::class,
          Immunization::class,
          Substance::class,
          SubstanceDefinition::class,
          Medication::class,
        ),
      extractor = { resource ->
        resource.suspectEntity.map { it.instance }.mapNotNull { it.reference }
      },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<AdverseEvent, *>> = listOf()

  /**
   * Supported search parameters for the AdverseEvent resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<AdverseEvent, *>> =
    listOf(
      actuality,
      category,
      code,
      effect,
      identifier,
      location,
      occurrence,
      patient,
      recorder,
      resultingeffectCode,
      resultingeffectReference,
      seriousness,
      status,
      study,
      subject,
      substance,
    )
}
