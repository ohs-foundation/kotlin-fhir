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

import dev.ohs.fhir.model.Account
import dev.ohs.fhir.model.ActivityDefinition
import dev.ohs.fhir.model.ActorDefinition
import dev.ohs.fhir.model.AdministrableProductDefinition
import dev.ohs.fhir.model.AdverseEvent
import dev.ohs.fhir.model.AllergyIntolerance
import dev.ohs.fhir.model.Appointment
import dev.ohs.fhir.model.AppointmentResponse
import dev.ohs.fhir.model.ArtifactAssessment
import dev.ohs.fhir.model.AuditEvent
import dev.ohs.fhir.model.Basic
import dev.ohs.fhir.model.Binary
import dev.ohs.fhir.model.BiologicallyDerivedProduct
import dev.ohs.fhir.model.BodyStructure
import dev.ohs.fhir.model.Boolean
import dev.ohs.fhir.model.Bundle
import dev.ohs.fhir.model.CapabilityStatement
import dev.ohs.fhir.model.CarePlan
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.Claim
import dev.ohs.fhir.model.ClaimResponse
import dev.ohs.fhir.model.ClinicalUseDefinition
import dev.ohs.fhir.model.CodeSystem
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Communication
import dev.ohs.fhir.model.CommunicationRequest
import dev.ohs.fhir.model.CompartmentDefinition
import dev.ohs.fhir.model.Composition
import dev.ohs.fhir.model.ConceptMap
import dev.ohs.fhir.model.Condition
import dev.ohs.fhir.model.Consent
import dev.ohs.fhir.model.Coverage
import dev.ohs.fhir.model.CoverageEligibilityRequest
import dev.ohs.fhir.model.CoverageEligibilityResponse
import dev.ohs.fhir.model.DetectedIssue
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DeviceAlert
import dev.ohs.fhir.model.DeviceAssociation
import dev.ohs.fhir.model.DeviceDefinition
import dev.ohs.fhir.model.DeviceMetric
import dev.ohs.fhir.model.DeviceRequest
import dev.ohs.fhir.model.DiagnosticReport
import dev.ohs.fhir.model.DocumentReference
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Endpoint
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.EpisodeOfCare
import dev.ohs.fhir.model.EventDefinition
import dev.ohs.fhir.model.Evidence
import dev.ohs.fhir.model.EvidenceVariable
import dev.ohs.fhir.model.ExampleScenario
import dev.ohs.fhir.model.ExplanationOfBenefit
import dev.ohs.fhir.model.FamilyMemberHistory
import dev.ohs.fhir.model.Flag
import dev.ohs.fhir.model.Goal
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.GuidanceResponse
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.ImagingSelection
import dev.ohs.fhir.model.ImagingStudy
import dev.ohs.fhir.model.Immunization
import dev.ohs.fhir.model.ImplementationGuide
import dev.ohs.fhir.model.Ingredient
import dev.ohs.fhir.model.Library
import dev.ohs.fhir.model.List as ModelList
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.ManufacturedItemDefinition
import dev.ohs.fhir.model.Measure
import dev.ohs.fhir.model.MeasureReport
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.MedicationAdministration
import dev.ohs.fhir.model.MedicationDispense
import dev.ohs.fhir.model.MedicationRequest
import dev.ohs.fhir.model.MedicationStatement
import dev.ohs.fhir.model.MedicinalProductDefinition
import dev.ohs.fhir.model.MessageDefinition
import dev.ohs.fhir.model.MessageHeader
import dev.ohs.fhir.model.NamingSystem
import dev.ohs.fhir.model.NutritionIntake
import dev.ohs.fhir.model.NutritionOrder
import dev.ohs.fhir.model.NutritionProduct
import dev.ohs.fhir.model.Observation
import dev.ohs.fhir.model.ObservationDefinition
import dev.ohs.fhir.model.OperationDefinition
import dev.ohs.fhir.model.OperationOutcome
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.OrganizationAffiliation
import dev.ohs.fhir.model.PackagedProductDefinition
import dev.ohs.fhir.model.Parameters
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.PaymentNotice
import dev.ohs.fhir.model.PaymentReconciliation
import dev.ohs.fhir.model.Person
import dev.ohs.fhir.model.PlanDefinition
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Provenance
import dev.ohs.fhir.model.Questionnaire
import dev.ohs.fhir.model.QuestionnaireResponse
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RegulatedAuthorization
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.RequestOrchestration
import dev.ohs.fhir.model.Requirements
import dev.ohs.fhir.model.ResearchStudy
import dev.ohs.fhir.model.ResearchSubject
import dev.ohs.fhir.model.RiskAssessment
import dev.ohs.fhir.model.Schedule
import dev.ohs.fhir.model.SearchParameter
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.Slot
import dev.ohs.fhir.model.Specimen
import dev.ohs.fhir.model.SpecimenDefinition
import dev.ohs.fhir.model.StructureDefinition
import dev.ohs.fhir.model.Subscription
import dev.ohs.fhir.model.SubscriptionStatus
import dev.ohs.fhir.model.SubscriptionTopic
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.SubstanceDefinition
import dev.ohs.fhir.model.Task
import dev.ohs.fhir.model.TerminologyCapabilities
import dev.ohs.fhir.model.ValueSet
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.AppointmentStatus
import dev.ohs.fhir.model.terminologies.ParticipationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.NotImplementedError
import kotlin.Suppress
import kotlin.collections.List as CollectionsList

/** Search parameters for the [Appointment] resource type. */
public object AppointmentSearchParams {
  public val actor: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "actor",
      type = SearchParamType.Reference,
      expression = "Appointment.participant.actor",
      target =
        listOf(
          HealthcareService::class,
          CareTeam::class,
          Device::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Group::class,
          Practitioner::class,
          Location::class,
          Patient::class,
        ),
      extractor = { resource -> resource.participant.mapNotNull { it.actor } },
    )

  public val appointmentType: SearchParam<Appointment, CodeableConcept> =
    SearchParam(
      name = "appointment-type",
      type = SearchParamType.Token,
      expression = "Appointment.appointmentType",
      extractor = { resource -> listOfNotNull(resource.appointmentType) },
    )

  public val basedOn: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "Appointment.basedOn",
      target =
        listOf(
          RequestOrchestration::class,
          DeviceRequest::class,
          ServiceRequest::class,
          CarePlan::class,
          MedicationRequest::class,
          NutritionOrder::class,
          VisionPrescription::class,
        ),
      extractor = { resource -> resource.basedOn },
    )

  public val date: SearchParam<Appointment, Any> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression =
        "AllergyIntolerance.recordedDate | (start | requestedPeriod.start).first() | AuditEvent.recorded | CarePlan.period | CareTeam.period | Composition.date | Consent.date | DiagnosticReport.effective.ofType(dateTime) | DiagnosticReport.effective.ofType(Period) | DocumentReference.date | Encounter.actualPeriod | EpisodeOfCare.period | FamilyMemberHistory.date | Flag.period | (Immunization.occurrence.ofType(dateTime)) | List.date | MeasureReport.date | NutritionIntake.occurrence.ofType(dateTime) | NutritionIntake.occurrence.ofType(Period) | Observation.effective.ofType(dateTime) | Observation.effective.ofType(Period) | Observation.effective.ofType(Timing) | Observation.effective.ofType(instant) | Procedure.occurrence.ofType(dateTime) | Procedure.occurrence.ofType(Period) | Procedure.occurrence.ofType(Timing) | ResearchSubject.period | (RiskAssessment.occurrence.ofType(dateTime))",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'date' has expression 'AllergyIntolerance.recordedDate | (start | requestedPeriod.start).first() | AuditEvent.recorded | CarePlan.period | CareTeam.period | Composition.date | Consent.date | DiagnosticReport.effective.ofType(dateTime) | DiagnosticReport.effective.ofType(Period) | DocumentReference.date | Encounter.actualPeriod | EpisodeOfCare.period | FamilyMemberHistory.date | Flag.period | (Immunization.occurrence.ofType(dateTime)) | List.date | MeasureReport.date | NutritionIntake.occurrence.ofType(dateTime) | NutritionIntake.occurrence.ofType(Period) | Observation.effective.ofType(dateTime) | Observation.effective.ofType(Period) | Observation.effective.ofType(Timing) | Observation.effective.ofType(instant) | Procedure.occurrence.ofType(dateTime) | Procedure.occurrence.ofType(Period) | Procedure.occurrence.ofType(Timing) | ResearchSubject.period | (RiskAssessment.occurrence.ofType(dateTime))' which is not yet supported."
        )
      },
    )

  public val group: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "group",
      type = SearchParamType.Reference,
      expression =
        "Appointment.participant.actor.where(resolve() is Group) | Appointment.subject.where(resolve() is Group)",
      target = listOf(Group::class),
      extractor = { resource ->
        buildList {
            addAll(
              resource.participant
                .mapNotNull { it.actor }
                .filter { it.reference?.value?.contains("Group/") == true }
            )
            addAll(
              listOfNotNull(resource.subject).filter {
                it.reference?.value?.contains("Group/") == true
              }
            )
          }
          .distinct()
      },
    )

  public val hasRecurrenceTemplate: SearchParam<Appointment, Any> =
    SearchParam(
      name = "has-recurrence-template",
      type = SearchParamType.Token,
      expression = "Appointment.recurrenceTemplate.exists()",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'has-recurrence-template' has expression 'Appointment.recurrenceTemplate.exists()' which is not yet supported."
        )
      },
    )

  public val identifier: SearchParam<Appointment, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Appointment.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val isRecurring: SearchParam<Appointment, Any> =
    SearchParam(
      name = "is-recurring",
      type = SearchParamType.Token,
      expression =
        "Appointment.recurrenceTemplate.exists() | Appointment.originatingAppointment.exists()",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'is-recurring' has expression 'Appointment.recurrenceTemplate.exists() | Appointment.originatingAppointment.exists()' which is not yet supported."
        )
      },
    )

  public val location: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "location",
      type = SearchParamType.Reference,
      expression = "Appointment.participant.actor.where(resolve() is Location)",
      target = listOf(Location::class),
      extractor = { resource ->
        resource.participant
          .mapNotNull { it.actor }
          .filter { it.reference?.value?.contains("Location/") == true }
      },
    )

  public val occurrenceChanged: SearchParam<Appointment, Boolean> =
    SearchParam(
      name = "occurrence-changed",
      type = SearchParamType.Token,
      expression = "Appointment.occurrenceChanged",
      extractor = { resource -> listOfNotNull(resource.occurrenceChanged) },
    )

  public val originatingAppointment: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "originating-appointment",
      type = SearchParamType.Reference,
      expression = "Appointment.originatingAppointment",
      target = listOf(Appointment::class),
      extractor = { resource -> listOfNotNull(resource.originatingAppointment) },
    )

  public val partStatus: SearchParam<Appointment, Enumeration<ParticipationStatus>> =
    SearchParam(
      name = "part-status",
      type = SearchParamType.Token,
      expression = "Appointment.participant.status",
      extractor = { resource -> resource.participant.mapNotNull { it.status } },
    )

  public val patient: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression =
        "Appointment.participant.actor.where(resolve() is Patient) | Appointment.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        buildList {
            addAll(
              resource.participant
                .mapNotNull { it.actor }
                .filter { it.reference?.value?.contains("Patient/") == true }
            )
            addAll(
              listOfNotNull(resource.subject).filter {
                it.reference?.value?.contains("Patient/") == true
              }
            )
          }
          .distinct()
      },
    )

  public val practitioner: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "practitioner",
      type = SearchParamType.Reference,
      expression = "Appointment.participant.actor.where(resolve() is Practitioner)",
      target = listOf(Practitioner::class),
      extractor = { resource ->
        resource.participant
          .mapNotNull { it.actor }
          .filter { it.reference?.value?.contains("Practitioner/") == true }
      },
    )

  public val previousAppointment: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "previous-appointment",
      type = SearchParamType.Reference,
      expression = "Appointment.previousAppointment",
      target = listOf(Appointment::class),
      extractor = { resource -> listOfNotNull(resource.previousAppointment) },
    )

  public val reasonCode: SearchParam<Appointment, CodeableConcept> =
    SearchParam(
      name = "reason-code",
      type = SearchParamType.Token,
      expression = "Appointment.reason.concept",
      extractor = { resource -> resource.reason.mapNotNull { it.concept } },
    )

  public val reasonReference: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "reason-reference",
      type = SearchParamType.Reference,
      expression = "Appointment.reason.reference",
      target =
        listOf(Procedure::class, Observation::class, DiagnosticReport::class, Condition::class),
      extractor = { resource -> resource.reason.mapNotNull { it.reference } },
    )

  public val requestedPeriod: SearchParam<Appointment, Any> =
    SearchParam(
      name = "requested-period",
      type = SearchParamType.Date,
      expression = "requestedPeriod",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'requested-period' has expression 'requestedPeriod' which is not yet supported."
        )
      },
    )

  public val serviceCategory: SearchParam<Appointment, CodeableConcept> =
    SearchParam(
      name = "service-category",
      type = SearchParamType.Token,
      expression = "Appointment.serviceCategory",
      extractor = { resource -> resource.serviceCategory },
    )

  public val serviceType: SearchParam<Appointment, CodeableConcept> =
    SearchParam(
      name = "service-type",
      type = SearchParamType.Token,
      expression = "Appointment.serviceType.concept",
      extractor = { resource -> resource.serviceType.mapNotNull { it.concept } },
    )

  public val serviceTypeReference: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "service-type-reference",
      type = SearchParamType.Reference,
      expression = "Appointment.serviceType.reference",
      target = listOf(HealthcareService::class),
      extractor = { resource -> resource.serviceType.mapNotNull { it.reference } },
    )

  public val slot: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "slot",
      type = SearchParamType.Reference,
      expression = "Appointment.slot",
      target = listOf(Slot::class),
      extractor = { resource -> resource.slot },
    )

  public val specialty: SearchParam<Appointment, CodeableConcept> =
    SearchParam(
      name = "specialty",
      type = SearchParamType.Token,
      expression = "Appointment.specialty",
      extractor = { resource -> resource.specialty },
    )

  public val status: SearchParam<Appointment, Enumeration<AppointmentStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Appointment.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "Appointment.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  public val supportingInfo: SearchParam<Appointment, Reference> =
    SearchParam(
      name = "supporting-info",
      type = SearchParamType.Reference,
      expression = "Appointment.supportingInformation",
      target =
        listOf(
          Account::class,
          ActivityDefinition::class,
          ActorDefinition::class,
          AdministrableProductDefinition::class,
          AdverseEvent::class,
          AllergyIntolerance::class,
          Appointment::class,
          AppointmentResponse::class,
          ArtifactAssessment::class,
          AuditEvent::class,
          Basic::class,
          Binary::class,
          BiologicallyDerivedProduct::class,
          BodyStructure::class,
          Bundle::class,
          CapabilityStatement::class,
          CarePlan::class,
          CareTeam::class,
          Claim::class,
          ClaimResponse::class,
          ClinicalUseDefinition::class,
          CodeSystem::class,
          Communication::class,
          CommunicationRequest::class,
          CompartmentDefinition::class,
          Composition::class,
          ConceptMap::class,
          Condition::class,
          Consent::class,
          Coverage::class,
          CoverageEligibilityRequest::class,
          CoverageEligibilityResponse::class,
          DetectedIssue::class,
          Device::class,
          DeviceAlert::class,
          DeviceAssociation::class,
          DeviceDefinition::class,
          DeviceMetric::class,
          DeviceRequest::class,
          DiagnosticReport::class,
          DocumentReference::class,
          Encounter::class,
          Endpoint::class,
          EpisodeOfCare::class,
          EventDefinition::class,
          Evidence::class,
          EvidenceVariable::class,
          ExampleScenario::class,
          ExplanationOfBenefit::class,
          FamilyMemberHistory::class,
          Flag::class,
          Goal::class,
          Group::class,
          GuidanceResponse::class,
          HealthcareService::class,
          ImagingSelection::class,
          ImagingStudy::class,
          Immunization::class,
          ImplementationGuide::class,
          Ingredient::class,
          Library::class,
          ModelList::class,
          Location::class,
          ManufacturedItemDefinition::class,
          Measure::class,
          MeasureReport::class,
          Medication::class,
          MedicationAdministration::class,
          MedicationDispense::class,
          MedicationRequest::class,
          MedicationStatement::class,
          MedicinalProductDefinition::class,
          MessageDefinition::class,
          MessageHeader::class,
          NamingSystem::class,
          NutritionIntake::class,
          NutritionOrder::class,
          NutritionProduct::class,
          Observation::class,
          ObservationDefinition::class,
          OperationDefinition::class,
          OperationOutcome::class,
          Organization::class,
          OrganizationAffiliation::class,
          PackagedProductDefinition::class,
          Parameters::class,
          Patient::class,
          PaymentNotice::class,
          PaymentReconciliation::class,
          Person::class,
          PlanDefinition::class,
          Practitioner::class,
          PractitionerRole::class,
          Procedure::class,
          Provenance::class,
          Questionnaire::class,
          QuestionnaireResponse::class,
          RegulatedAuthorization::class,
          RelatedPerson::class,
          RequestOrchestration::class,
          Requirements::class,
          ResearchStudy::class,
          ResearchSubject::class,
          RiskAssessment::class,
          Schedule::class,
          SearchParameter::class,
          ServiceRequest::class,
          Slot::class,
          Specimen::class,
          SpecimenDefinition::class,
          StructureDefinition::class,
          Subscription::class,
          SubscriptionStatus::class,
          SubscriptionTopic::class,
          Substance::class,
          SubstanceDefinition::class,
          Task::class,
          TerminologyCapabilities::class,
          ValueSet::class,
          VisionPrescription::class,
        ),
      extractor = { resource -> resource.supportingInformation },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: CollectionsList<SearchParam<Appointment, *>> =
    listOf(date, hasRecurrenceTemplate, isRecurring, requestedPeriod)

  /**
   * Supported search parameters for the Appointment resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: CollectionsList<SearchParam<Appointment, *>> =
    listOf(
      actor,
      appointmentType,
      basedOn,
      group,
      identifier,
      location,
      occurrenceChanged,
      originatingAppointment,
      partStatus,
      patient,
      practitioner,
      previousAppointment,
      reasonCode,
      reasonReference,
      serviceCategory,
      serviceType,
      serviceTypeReference,
      slot,
      specialty,
      status,
      subject,
      supportingInfo,
    )
}
