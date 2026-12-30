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

import dev.ohs.fhir.model.ActivityDefinition
import dev.ohs.fhir.model.BodyStructure
import dev.ohs.fhir.model.CarePlan
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CommunicationRequest
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DeviceRequest
import dev.ohs.fhir.model.DocumentReference
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.MedicationRequest
import dev.ohs.fhir.model.NutritionOrder
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.PlanDefinition
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.RequestOrchestration
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.RequestIntent
import dev.ohs.fhir.model.terminologies.RequestPriority
import dev.ohs.fhir.model.terminologies.RequestStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [ServiceRequest] resource type. */
public object ServiceRequestSearchParams {
  public val authored: SearchParam<ServiceRequest, DateTime> =
    SearchParam(
      name = "authored",
      type = SearchParamType.Date,
      expression = "ServiceRequest.authoredOn",
      extractor = { resource -> listOfNotNull(resource.authoredOn) },
    )

  public val basedOn: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.basedOn",
      target =
        listOf(
          RequestOrchestration::class,
          DocumentReference::class,
          ServiceRequest::class,
          DeviceRequest::class,
          CarePlan::class,
          CommunicationRequest::class,
          MedicationRequest::class,
          NutritionOrder::class,
          VisionPrescription::class,
        ),
      extractor = { resource -> resource.basedOn },
    )

  public val bodyStructureCode: SearchParam<ServiceRequest, CodeableConcept> =
    SearchParam(
      name = "body-structure-code",
      type = SearchParamType.Token,
      expression = "ServiceRequest.bodyStructure.concept",
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.concept } },
    )

  public val category: SearchParam<ServiceRequest, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "ServiceRequest.category",
      extractor = { resource -> resource.category },
    )

  public val codeConcept: SearchParam<ServiceRequest, CodeableConcept> =
    SearchParam(
      name = "code-concept",
      type = SearchParamType.Token,
      expression = "ServiceRequest.code.concept",
      extractor = { resource -> listOfNotNull(resource.code?.concept) },
    )

  public val codeReference: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "code-reference",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.code.reference",
      target = listOf(ActivityDefinition::class, PlanDefinition::class),
      extractor = { resource -> listOfNotNull(resource.code?.reference) },
    )

  public val encounter: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val groupOrIdentifier: SearchParam<ServiceRequest, Identifier> =
    SearchParam(
      name = "group-or-identifier",
      type = SearchParamType.Token,
      expression = "ServiceRequest.requisition | ServiceRequest.identifier",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull(resource.requisition))
            addAll(resource.identifier)
          }
          .distinct()
      },
    )

  public val identifier: SearchParam<ServiceRequest, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "ServiceRequest.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val intent: SearchParam<ServiceRequest, Enumeration<RequestIntent>> =
    SearchParam(
      name = "intent",
      type = SearchParamType.Token,
      expression = "ServiceRequest.intent",
      extractor = { resource -> listOf(resource.intent) },
    )

  public val locationCode: SearchParam<ServiceRequest, CodeableConcept> =
    SearchParam(
      name = "location-code",
      type = SearchParamType.Token,
      expression = "ServiceRequest.location.concept",
      extractor = { resource -> resource.location.mapNotNull { it.concept } },
    )

  public val locationReference: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "location-reference",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.location.reference",
      target = listOf(Location::class),
      extractor = { resource -> resource.location.mapNotNull { it.reference } },
    )

  public val occurrence: SearchParam<ServiceRequest, Any> =
    SearchParam(
      name = "occurrence",
      type = SearchParamType.Date,
      expression =
        "ServiceRequest.occurrence.ofType(dateTime) | ServiceRequest.occurrence.ofType(Period) | ServiceRequest.occurrence.ofType(Timing)",
      extractor = { resource ->
        buildList {
            addAll(
              listOfNotNull((resource.occurrence as? ServiceRequest.Occurrence.DateTime)?.value)
            )
            addAll(listOfNotNull((resource.occurrence as? ServiceRequest.Occurrence.Period)?.value))
            addAll(listOfNotNull((resource.occurrence as? ServiceRequest.Occurrence.Timing)?.value))
          }
          .distinct()
      },
    )

  public val patient: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val performer: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "performer",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.performer",
      target =
        listOf(
          HealthcareService::class,
          Organization::class,
          CareTeam::class,
          Device::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Patient::class,
        ),
      extractor = { resource -> resource.performer },
    )

  public val performerType: SearchParam<ServiceRequest, CodeableConcept> =
    SearchParam(
      name = "performer-type",
      type = SearchParamType.Token,
      expression = "ServiceRequest.performerType",
      extractor = { resource -> listOfNotNull(resource.performerType) },
    )

  public val priority: SearchParam<ServiceRequest, Enumeration<RequestPriority>> =
    SearchParam(
      name = "priority",
      type = SearchParamType.Token,
      expression = "ServiceRequest.priority",
      extractor = { resource -> listOfNotNull(resource.priority) },
    )

  public val reference: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "reference",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.bodyStructure.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.reference } },
    )

  public val replaces: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "replaces",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.replaces",
      target =
        listOf(
          RequestOrchestration::class,
          DocumentReference::class,
          ServiceRequest::class,
          DeviceRequest::class,
          CarePlan::class,
          CommunicationRequest::class,
          MedicationRequest::class,
          NutritionOrder::class,
          VisionPrescription::class,
        ),
      extractor = { resource -> resource.replaces },
    )

  public val requester: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "requester",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.requester",
      target =
        listOf(
          Organization::class,
          Device::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.requester) },
    )

  public val requisition: SearchParam<ServiceRequest, Identifier> =
    SearchParam(
      name = "requisition",
      type = SearchParamType.Token,
      expression = "ServiceRequest.requisition",
      extractor = { resource -> listOfNotNull(resource.requisition) },
    )

  public val status: SearchParam<ServiceRequest, Enumeration<RequestStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "ServiceRequest.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<ServiceRequest, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "ServiceRequest.subject",
      target = listOf(Device::class, Group::class, Location::class, Patient::class),
      extractor = { resource -> listOf(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<ServiceRequest, *>> = listOf()

  /**
   * Supported search parameters for the ServiceRequest resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<ServiceRequest, *>> =
    listOf(
      authored,
      basedOn,
      bodyStructureCode,
      category,
      codeConcept,
      codeReference,
      encounter,
      groupOrIdentifier,
      identifier,
      intent,
      locationCode,
      locationReference,
      occurrence,
      patient,
      performer,
      performerType,
      priority,
      reference,
      replaces,
      requester,
      requisition,
      status,
      subject,
    )
}
