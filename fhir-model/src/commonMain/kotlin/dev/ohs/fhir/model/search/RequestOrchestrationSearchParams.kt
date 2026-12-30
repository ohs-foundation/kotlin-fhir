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
import dev.ohs.fhir.model.Bundle
import dev.ohs.fhir.model.Canonical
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
import dev.ohs.fhir.model.DateTime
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
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.ValueSet
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.RequestIntent
import dev.ohs.fhir.model.terminologies.RequestPriority
import dev.ohs.fhir.model.terminologies.RequestStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.NotImplementedError
import kotlin.Suppress
import kotlin.collections.List as CollectionsList

/** Search parameters for the [RequestOrchestration] resource type. */
public object RequestOrchestrationSearchParams {
  public val actionResource: SearchParam<RequestOrchestration, Any> =
    SearchParam(
      name = "action-resource",
      type = SearchParamType.Reference,
      expression = "RequestOrchestration.repeat(action).resource",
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
      extractor = {
        throw NotImplementedError(
          "Search parameter 'action-resource' has expression 'RequestOrchestration.repeat(action).resource' which is not yet supported."
        )
      },
    )

  public val author: SearchParam<RequestOrchestration, Reference> =
    SearchParam(
      name = "author",
      type = SearchParamType.Reference,
      expression = "RequestOrchestration.author",
      target = listOf(Device::class, PractitionerRole::class, Practitioner::class),
      extractor = { resource -> listOfNotNull(resource.author) },
    )

  public val authored: SearchParam<RequestOrchestration, DateTime> =
    SearchParam(
      name = "authored",
      type = SearchParamType.Date,
      expression = "RequestOrchestration.authoredOn",
      extractor = { resource -> listOfNotNull(resource.authoredOn) },
    )

  public val basedOn: SearchParam<RequestOrchestration, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "RequestOrchestration.basedOn",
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
      extractor = { resource -> resource.basedOn },
    )

  public val code: SearchParam<RequestOrchestration, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "RequestOrchestration.code",
      extractor = { resource -> listOfNotNull(resource.code) },
    )

  public val encounter: SearchParam<RequestOrchestration, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "RequestOrchestration.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val groupIdentifier: SearchParam<RequestOrchestration, Identifier> =
    SearchParam(
      name = "group-identifier",
      type = SearchParamType.Token,
      expression = "RequestOrchestration.groupIdentifier",
      extractor = { resource -> listOfNotNull(resource.groupIdentifier) },
    )

  public val identifier: SearchParam<RequestOrchestration, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "RequestOrchestration.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val instantiatesCanonical: SearchParam<RequestOrchestration, Canonical> =
    SearchParam(
      name = "instantiates-canonical",
      type = SearchParamType.Reference,
      expression = "RequestOrchestration.instantiatesCanonical",
      target =
        listOf(
          ActivityDefinition::class,
          ActorDefinition::class,
          CapabilityStatement::class,
          CodeSystem::class,
          CompartmentDefinition::class,
          Composition::class,
          ConceptMap::class,
          DeviceDefinition::class,
          EventDefinition::class,
          Evidence::class,
          EvidenceVariable::class,
          ExampleScenario::class,
          Group::class,
          ImplementationGuide::class,
          Library::class,
          Measure::class,
          MessageDefinition::class,
          NamingSystem::class,
          ObservationDefinition::class,
          OperationDefinition::class,
          PlanDefinition::class,
          Questionnaire::class,
          Requirements::class,
          ResearchStudy::class,
          SearchParameter::class,
          SpecimenDefinition::class,
          StructureDefinition::class,
          SubscriptionTopic::class,
          TerminologyCapabilities::class,
          ValueSet::class,
        ),
      extractor = { resource -> resource.instantiatesCanonical },
    )

  public val instantiatesUri: SearchParam<RequestOrchestration, Uri> =
    SearchParam(
      name = "instantiates-uri",
      type = SearchParamType.Uri,
      expression = "RequestOrchestration.instantiatesUri",
      extractor = { resource -> resource.instantiatesUri },
    )

  public val intent: SearchParam<RequestOrchestration, Enumeration<RequestIntent>> =
    SearchParam(
      name = "intent",
      type = SearchParamType.Token,
      expression = "RequestOrchestration.intent",
      extractor = { resource -> listOf(resource.intent) },
    )

  public val participant: SearchParam<RequestOrchestration, Any> =
    SearchParam(
      name = "participant",
      type = SearchParamType.Reference,
      expression =
        "RequestOrchestration.repeat(action).participant.actor.ofType(Reference) | RequestOrchestration.repeat(action).participant.actor.ofType(canonical)",
      target =
        listOf(
          StructureDefinition::class,
          CareTeam::class,
          Device::class,
          Organization::class,
          RelatedPerson::class,
          Group::class,
          BiologicallyDerivedProduct::class,
          Practitioner::class,
          Specimen::class,
          CapabilityStatement::class,
          Substance::class,
          SubstanceDefinition::class,
          Location::class,
          ActorDefinition::class,
          MedicinalProductDefinition::class,
          HealthcareService::class,
          Endpoint::class,
          DeviceDefinition::class,
          PractitionerRole::class,
          SpecimenDefinition::class,
          Medication::class,
          Patient::class,
        ),
      extractor = {
        throw NotImplementedError(
          "Search parameter 'participant' has expression 'RequestOrchestration.repeat(action).participant.actor.ofType(Reference) | RequestOrchestration.repeat(action).participant.actor.ofType(canonical)' which is not yet supported."
        )
      },
    )

  public val patient: SearchParam<RequestOrchestration, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "RequestOrchestration.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val priority: SearchParam<RequestOrchestration, Enumeration<RequestPriority>> =
    SearchParam(
      name = "priority",
      type = SearchParamType.Token,
      expression = "RequestOrchestration.priority",
      extractor = { resource -> listOfNotNull(resource.priority) },
    )

  public val status: SearchParam<RequestOrchestration, Enumeration<RequestStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "RequestOrchestration.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<RequestOrchestration, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "RequestOrchestration.subject",
      target =
        listOf(
          HealthcareService::class,
          CareTeam::class,
          Device::class,
          Organization::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Group::class,
          Practitioner::class,
          Location::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: CollectionsList<SearchParam<RequestOrchestration, *>> =
    listOf(actionResource, participant)

  /**
   * Supported search parameters for the RequestOrchestration resource type. Iterating `all` and
   * calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from
   * this list.
   */
  public val all: CollectionsList<SearchParam<RequestOrchestration, *>> =
    listOf(
      author,
      authored,
      basedOn,
      code,
      encounter,
      groupIdentifier,
      identifier,
      instantiatesCanonical,
      instantiatesUri,
      intent,
      patient,
      priority,
      status,
      subject,
    )
}
