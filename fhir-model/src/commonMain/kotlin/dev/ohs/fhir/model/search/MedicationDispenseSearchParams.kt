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

import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.MedicationDispense
import dev.ohs.fhir.model.MedicationRequest
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.terminologies.MedicationDispenseStatusCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [MedicationDispense] resource type. */
public object MedicationDispenseSearchParams {
  public val code: SearchParam<MedicationDispense, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "MedicationDispense.medication.concept",
      extractor = { resource -> listOfNotNull(resource.medication.concept) },
    )

  public val destination: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "destination",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.destination",
      target = listOf(Location::class),
      extractor = { resource -> listOfNotNull(resource.destination) },
    )

  public val encounter: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val identifier: SearchParam<MedicationDispense, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "MedicationDispense.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val location: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "location",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.location",
      target = listOf(Location::class),
      extractor = { resource -> listOfNotNull(resource.location) },
    )

  public val medication: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "medication",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.medication.reference",
      target = listOf(Medication::class),
      extractor = { resource -> listOfNotNull(resource.medication.reference) },
    )

  public val patient: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val performer: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "performer",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.performer.actor",
      target =
        listOf(
          Organization::class,
          Device::class,
          CareTeam::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Patient::class,
        ),
      extractor = { resource -> resource.performer.map { it.actor } },
    )

  public val prescription: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "prescription",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.authorizingPrescription",
      target = listOf(MedicationRequest::class),
      extractor = { resource -> resource.authorizingPrescription },
    )

  public val `receiver`: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "receiver",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.receiver",
      target =
        listOf(
          Organization::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Location::class,
          Patient::class,
        ),
      extractor = { resource -> resource.`receiver` },
    )

  public val recorded: SearchParam<MedicationDispense, DateTime> =
    SearchParam(
      name = "recorded",
      type = SearchParamType.Date,
      expression = "MedicationDispense.recorded",
      extractor = { resource -> listOfNotNull(resource.recorded) },
    )

  public val responsibleparty: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "responsibleparty",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.substitution.responsibleParty",
      target = listOf(Organization::class, PractitionerRole::class, Practitioner::class),
      extractor = { resource -> listOfNotNull(resource.substitution?.responsibleParty) },
    )

  public val status: SearchParam<MedicationDispense, Enumeration<MedicationDispenseStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "MedicationDispense.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<MedicationDispense, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "MedicationDispense.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource -> listOf(resource.subject) },
    )

  public val type: SearchParam<MedicationDispense, CodeableConcept> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "MedicationDispense.type",
      extractor = { resource -> listOfNotNull(resource.type) },
    )

  public val whenhandedover: SearchParam<MedicationDispense, DateTime> =
    SearchParam(
      name = "whenhandedover",
      type = SearchParamType.Date,
      expression = "MedicationDispense.whenHandedOver",
      extractor = { resource -> listOfNotNull(resource.whenHandedOver) },
    )

  public val whenprepared: SearchParam<MedicationDispense, DateTime> =
    SearchParam(
      name = "whenprepared",
      type = SearchParamType.Date,
      expression = "MedicationDispense.whenPrepared",
      extractor = { resource -> listOfNotNull(resource.whenPrepared) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<MedicationDispense, *>> = listOf()

  /**
   * Supported search parameters for the MedicationDispense resource type. Iterating `all` and
   * calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from
   * this list.
   */
  public val all: List<SearchParam<MedicationDispense, *>> =
    listOf(
      code,
      destination,
      encounter,
      identifier,
      location,
      medication,
      patient,
      performer,
      prescription,
      `receiver`,
      recorded,
      responsibleparty,
      status,
      subject,
      type,
      whenhandedover,
      whenprepared,
    )
}
