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

import dev.ohs.fhir.model.Appointment
import dev.ohs.fhir.model.CarePlan
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CommunicationRequest
import dev.ohs.fhir.model.Condition
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DeviceRequest
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Goal
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.MedicationAdministration
import dev.ohs.fhir.model.MedicationRequest
import dev.ohs.fhir.model.NutritionOrder
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Period
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.RequestOrchestration
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.Task
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.CarePlanIntent
import dev.ohs.fhir.model.terminologies.RequestStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [CarePlan] resource type. */
public object CarePlanSearchParams {
  public val activityReference: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "activity-reference",
      type = SearchParamType.Reference,
      expression = "CarePlan.activity.plannedActivityReference",
      target =
        listOf(
          Appointment::class,
          RequestOrchestration::class,
          DeviceRequest::class,
          ServiceRequest::class,
          CommunicationRequest::class,
          Task::class,
          MedicationRequest::class,
          NutritionOrder::class,
          VisionPrescription::class,
        ),
      extractor = { resource -> resource.activity.mapNotNull { it.plannedActivityReference } },
    )

  public val basedOn: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "CarePlan.basedOn",
      target =
        listOf(
          RequestOrchestration::class,
          ServiceRequest::class,
          CarePlan::class,
          NutritionOrder::class,
        ),
      extractor = { resource -> resource.basedOn },
    )

  public val careTeam: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "care-team",
      type = SearchParamType.Reference,
      expression = "CarePlan.careTeam",
      target = listOf(CareTeam::class),
      extractor = { resource -> resource.careTeam },
    )

  public val category: SearchParam<CarePlan, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "CarePlan.category",
      extractor = { resource -> resource.category },
    )

  public val condition: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "condition",
      type = SearchParamType.Reference,
      expression = "CarePlan.addresses.reference",
      target = listOf(Procedure::class, MedicationAdministration::class, Condition::class),
      extractor = { resource -> resource.addresses.mapNotNull { it.reference } },
    )

  public val custodian: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "custodian",
      type = SearchParamType.Reference,
      expression = "CarePlan.custodian",
      target =
        listOf(
          Device::class,
          Organization::class,
          CareTeam::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.custodian) },
    )

  public val date: SearchParam<CarePlan, Period> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "CarePlan.period",
      extractor = { resource -> listOfNotNull(resource.period) },
    )

  public val encounter: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "CarePlan.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val goal: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "goal",
      type = SearchParamType.Reference,
      expression = "CarePlan.goal",
      target = listOf(Goal::class),
      extractor = { resource -> resource.goal },
    )

  public val identifier: SearchParam<CarePlan, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "CarePlan.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val intent: SearchParam<CarePlan, Enumeration<CarePlanIntent>> =
    SearchParam(
      name = "intent",
      type = SearchParamType.Token,
      expression = "CarePlan.intent",
      extractor = { resource -> listOf(resource.intent) },
    )

  public val partOf: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "part-of",
      type = SearchParamType.Reference,
      expression = "CarePlan.partOf",
      target = listOf(CarePlan::class),
      extractor = { resource -> resource.partOf },
    )

  public val patient: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "CarePlan.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val replaces: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "replaces",
      type = SearchParamType.Reference,
      expression = "CarePlan.replaces",
      target = listOf(CarePlan::class),
      extractor = { resource -> resource.replaces },
    )

  public val status: SearchParam<CarePlan, Enumeration<RequestStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "CarePlan.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<CarePlan, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "CarePlan.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource -> listOf(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<CarePlan, *>> = listOf()

  /**
   * Supported search parameters for the CarePlan resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<CarePlan, *>> =
    listOf(
      activityReference,
      basedOn,
      careTeam,
      category,
      condition,
      custodian,
      date,
      encounter,
      goal,
      identifier,
      intent,
      partOf,
      patient,
      replaces,
      status,
      subject,
    )
}
