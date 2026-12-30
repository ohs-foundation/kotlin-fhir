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
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeSystem
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Coding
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
import dev.ohs.fhir.model.Markdown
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
import dev.ohs.fhir.model.Period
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
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.StructureDefinition
import dev.ohs.fhir.model.Subscription
import dev.ohs.fhir.model.SubscriptionStatus
import dev.ohs.fhir.model.SubscriptionTopic
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.SubstanceDefinition
import dev.ohs.fhir.model.Task
import dev.ohs.fhir.model.TerminologyCapabilities
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.Url
import dev.ohs.fhir.model.ValueSet
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.CompositionStatus
import dev.ohs.fhir.model.terminologies.DocumentReferenceStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List as CollectionsList

/** Search parameters for the [DocumentReference] resource type. */
public object DocumentReferenceSearchParams {
  public val attester: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "attester",
      type = SearchParamType.Reference,
      expression = "DocumentReference.attester.party",
      target =
        listOf(
          Organization::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Patient::class,
        ),
      extractor = { resource -> resource.attester.mapNotNull { it.party } },
    )

  public val author: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "author",
      type = SearchParamType.Reference,
      expression = "DocumentReference.author",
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
      extractor = { resource -> resource.author },
    )

  public val basedOn: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "DocumentReference.basedOn",
      target =
        listOf(
          Appointment::class,
          Claim::class,
          RequestOrchestration::class,
          DeviceRequest::class,
          ServiceRequest::class,
          CarePlan::class,
          CommunicationRequest::class,
          AppointmentResponse::class,
          MedicationRequest::class,
          CoverageEligibilityRequest::class,
          NutritionOrder::class,
          VisionPrescription::class,
        ),
      extractor = { resource -> resource.basedOn },
    )

  public val bodyStructure: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "body-structure",
      type = SearchParamType.Token,
      expression = "DocumentReference.bodyStructure.concept",
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.concept } },
    )

  public val bodyStructureReference: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "body-structure-reference",
      type = SearchParamType.Reference,
      expression = "DocumentReference.bodyStructure.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.reference } },
    )

  public val category: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "DocumentReference.category",
      extractor = { resource -> resource.category },
    )

  public val contenttype: SearchParam<DocumentReference, Code> =
    SearchParam(
      name = "contenttype",
      type = SearchParamType.Token,
      expression = "DocumentReference.content.attachment.contentType",
      extractor = { resource ->
        resource.content.map { it.attachment }.mapNotNull { it.contentType }
      },
    )

  public val context: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "context",
      type = SearchParamType.Reference,
      expression = "DocumentReference.context",
      target = listOf(Appointment::class, Encounter::class, EpisodeOfCare::class),
      extractor = { resource -> resource.context },
    )

  public val creation: SearchParam<DocumentReference, DateTime> =
    SearchParam(
      name = "creation",
      type = SearchParamType.Date,
      expression = "DocumentReference.content.attachment.creation",
      extractor = { resource -> resource.content.map { it.attachment }.mapNotNull { it.creation } },
    )

  public val custodian: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "custodian",
      type = SearchParamType.Reference,
      expression = "DocumentReference.custodian",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.custodian) },
    )

  public val date: SearchParam<DocumentReference, DateTime> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "DocumentReference.date",
      extractor = { resource -> listOfNotNull(resource.date) },
    )

  public val description: SearchParam<DocumentReference, Markdown> =
    SearchParam(
      name = "description",
      type = SearchParamType.String,
      expression = "DocumentReference.description",
      extractor = { resource -> listOfNotNull(resource.description) },
    )

  public val docStatus: SearchParam<DocumentReference, Enumeration<CompositionStatus>> =
    SearchParam(
      name = "doc-status",
      type = SearchParamType.Token,
      expression = "DocumentReference.docStatus",
      extractor = { resource -> listOfNotNull(resource.docStatus) },
    )

  public val eventCode: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "event-code",
      type = SearchParamType.Token,
      expression = "DocumentReference.event.concept",
      extractor = { resource -> resource.event.mapNotNull { it.concept } },
    )

  public val eventReference: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "event-reference",
      type = SearchParamType.Reference,
      expression = "DocumentReference.event.reference",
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
      extractor = { resource -> resource.event.mapNotNull { it.reference } },
    )

  public val facility: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "facility",
      type = SearchParamType.Token,
      expression = "DocumentReference.facilityType",
      extractor = { resource -> listOfNotNull(resource.facilityType) },
    )

  public val formatCanonical: SearchParam<DocumentReference, Canonical> =
    SearchParam(
      name = "format-canonical",
      type = SearchParamType.Uri,
      expression = "(DocumentReference.content.profile.value.ofType(canonical))",
      extractor = { resource ->
        resource.content
          .flatMap { it.profile }
          .mapNotNull { (it.`value` as? DocumentReference.Content.Profile.Value.Canonical)?.value }
      },
    )

  public val formatCode: SearchParam<DocumentReference, Coding> =
    SearchParam(
      name = "format-code",
      type = SearchParamType.Token,
      expression = "(DocumentReference.content.profile.value.ofType(Coding))",
      extractor = { resource ->
        resource.content
          .flatMap { it.profile }
          .mapNotNull { (it.`value` as? DocumentReference.Content.Profile.Value.Coding)?.value }
      },
    )

  public val formatUri: SearchParam<DocumentReference, Uri> =
    SearchParam(
      name = "format-uri",
      type = SearchParamType.Uri,
      expression = "(DocumentReference.content.profile.value.ofType(uri))",
      extractor = { resource ->
        resource.content
          .flatMap { it.profile }
          .mapNotNull { (it.`value` as? DocumentReference.Content.Profile.Value.Uri)?.value }
      },
    )

  public val identifier: SearchParam<DocumentReference, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "DocumentReference.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val language: SearchParam<DocumentReference, Code> =
    SearchParam(
      name = "language",
      type = SearchParamType.Token,
      expression = "DocumentReference.content.attachment.language",
      extractor = { resource -> resource.content.map { it.attachment }.mapNotNull { it.language } },
    )

  public val location: SearchParam<DocumentReference, Url> =
    SearchParam(
      name = "location",
      type = SearchParamType.Uri,
      expression = "DocumentReference.content.attachment.url",
      extractor = { resource -> resource.content.map { it.attachment }.mapNotNull { it.url } },
    )

  public val modality: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "modality",
      type = SearchParamType.Token,
      expression = "DocumentReference.modality",
      extractor = { resource -> resource.modality },
    )

  public val patient: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "DocumentReference.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val period: SearchParam<DocumentReference, Period> =
    SearchParam(
      name = "period",
      type = SearchParamType.Date,
      expression = "DocumentReference.period",
      extractor = { resource -> listOfNotNull(resource.period) },
    )

  public val related: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "related",
      type = SearchParamType.Reference,
      expression = "DocumentReference.related.target",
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
      extractor = { resource -> resource.related.map { it.target } },
    )

  public val relatesto: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "relatesto",
      type = SearchParamType.Reference,
      expression = "DocumentReference.relatesTo.target",
      target = listOf(DocumentReference::class),
      extractor = { resource -> resource.relatesTo.map { it.target } },
    )

  public val relation: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "relation",
      type = SearchParamType.Token,
      expression = "DocumentReference.relatesTo.code",
      extractor = { resource -> resource.relatesTo.map { it.code } },
    )

  public val relationship: SearchParam<DocumentReference, DocumentReference.RelatesTo> =
    SearchParam(
      name = "relationship",
      type = SearchParamType.Composite,
      expression = "DocumentReference.relatesTo",
      extractor = { resource -> resource.relatesTo },
    )

  public val securityLabel: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "security-label",
      type = SearchParamType.Token,
      expression = "DocumentReference.securityLabel",
      extractor = { resource -> resource.securityLabel },
    )

  public val setting: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "setting",
      type = SearchParamType.Token,
      expression = "DocumentReference.practiceSetting",
      extractor = { resource -> listOfNotNull(resource.practiceSetting) },
    )

  public val status: SearchParam<DocumentReference, Enumeration<DocumentReferenceStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "DocumentReference.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<DocumentReference, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "DocumentReference.subject",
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
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  public val type: SearchParam<DocumentReference, CodeableConcept> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "DocumentReference.type",
      extractor = { resource -> listOfNotNull(resource.type) },
    )

  public val version: SearchParam<DocumentReference, String> =
    SearchParam(
      name = "version",
      type = SearchParamType.String,
      expression = "DocumentReference.version",
      extractor = { resource -> listOfNotNull(resource.version) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: CollectionsList<SearchParam<DocumentReference, *>> = listOf()

  /**
   * Supported search parameters for the DocumentReference resource type. Iterating `all` and
   * calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from
   * this list.
   */
  public val all: CollectionsList<SearchParam<DocumentReference, *>> =
    listOf(
      attester,
      author,
      basedOn,
      bodyStructure,
      bodyStructureReference,
      category,
      contenttype,
      context,
      creation,
      custodian,
      date,
      description,
      docStatus,
      eventCode,
      eventReference,
      facility,
      formatCanonical,
      formatCode,
      formatUri,
      identifier,
      language,
      location,
      modality,
      patient,
      period,
      related,
      relatesto,
      relation,
      relationship,
      securityLabel,
      setting,
      status,
      subject,
      type,
      version,
    )
}
