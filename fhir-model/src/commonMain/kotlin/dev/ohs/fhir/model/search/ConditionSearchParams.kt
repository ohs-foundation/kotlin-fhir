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
import dev.ohs.fhir.model.String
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
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List as CollectionsList

/** Search parameters for the [Condition] resource type. */
public object ConditionSearchParams {
  public val abatementAge: SearchParam<Condition, Any> =
    SearchParam(
      name = "abatement-age",
      type = SearchParamType.Quantity,
      expression = "Condition.abatement.ofType(Age) | Condition.abatement.ofType(Range)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.abatement as? Condition.Abatement.Age)?.value))
            addAll(listOfNotNull((resource.abatement as? Condition.Abatement.Range)?.value))
          }
          .distinct()
      },
    )

  public val abatementDate: SearchParam<Condition, Any> =
    SearchParam(
      name = "abatement-date",
      type = SearchParamType.Date,
      expression = "Condition.abatement.ofType(dateTime) | Condition.abatement.ofType(Period)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.abatement as? Condition.Abatement.DateTime)?.value))
            addAll(listOfNotNull((resource.abatement as? Condition.Abatement.Period)?.value))
          }
          .distinct()
      },
    )

  public val abatementString: SearchParam<Condition, String> =
    SearchParam(
      name = "abatement-string",
      type = SearchParamType.String,
      expression = "Condition.abatement.ofType(string)",
      extractor = { resource ->
        listOfNotNull((resource.abatement as? Condition.Abatement.String)?.value)
      },
    )

  public val asserter: SearchParam<Condition, Reference> =
    SearchParam(
      name = "asserter",
      type = SearchParamType.Reference,
      expression = "Condition.asserter",
      target =
        listOf(
          Device::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.asserter) },
    )

  public val bodyStructureCode: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "body-structure-code",
      type = SearchParamType.Token,
      expression = "Condition.bodyStructure.concept",
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.concept } },
    )

  public val bodyStructureReference: SearchParam<Condition, Reference> =
    SearchParam(
      name = "body-structure-reference",
      type = SearchParamType.Reference,
      expression = "Condition.bodyStructure.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.reference } },
    )

  public val category: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "Condition.category",
      extractor = { resource -> resource.category },
    )

  public val clinicalStatus: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "clinical-status",
      type = SearchParamType.Token,
      expression = "Condition.clinicalStatus",
      extractor = { resource -> listOf(resource.clinicalStatus) },
    )

  public val code: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "Condition.code",
      extractor = { resource -> listOfNotNull(resource.code) },
    )

  public val encounter: SearchParam<Condition, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "Condition.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val evidence: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "evidence",
      type = SearchParamType.Token,
      expression = "Condition.evidence.concept",
      extractor = { resource -> resource.evidence.mapNotNull { it.concept } },
    )

  public val evidenceDetail: SearchParam<Condition, Reference> =
    SearchParam(
      name = "evidence-detail",
      type = SearchParamType.Reference,
      expression = "Condition.evidence.reference",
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
      extractor = { resource -> resource.evidence.mapNotNull { it.reference } },
    )

  public val identifier: SearchParam<Condition, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Condition.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val onsetAge: SearchParam<Condition, Any> =
    SearchParam(
      name = "onset-age",
      type = SearchParamType.Quantity,
      expression = "Condition.onset.ofType(Age) | Condition.onset.ofType(Range)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.onset as? Condition.Onset.Age)?.value))
            addAll(listOfNotNull((resource.onset as? Condition.Onset.Range)?.value))
          }
          .distinct()
      },
    )

  public val onsetDate: SearchParam<Condition, Any> =
    SearchParam(
      name = "onset-date",
      type = SearchParamType.Date,
      expression = "Condition.onset.ofType(dateTime) | Condition.onset.ofType(Period)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.onset as? Condition.Onset.DateTime)?.value))
            addAll(listOfNotNull((resource.onset as? Condition.Onset.Period)?.value))
          }
          .distinct()
      },
    )

  public val onsetInfo: SearchParam<Condition, String> =
    SearchParam(
      name = "onset-info",
      type = SearchParamType.String,
      expression = "Condition.onset.ofType(string)",
      extractor = { resource -> listOfNotNull((resource.onset as? Condition.Onset.String)?.value) },
    )

  public val patient: SearchParam<Condition, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "Condition.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val recordedDate: SearchParam<Condition, DateTime> =
    SearchParam(
      name = "recorded-date",
      type = SearchParamType.Date,
      expression = "Condition.recordedDate",
      extractor = { resource -> listOfNotNull(resource.recordedDate) },
    )

  public val severity: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "severity",
      type = SearchParamType.Token,
      expression = "Condition.severity",
      extractor = { resource -> listOfNotNull(resource.severity) },
    )

  public val stage: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "stage",
      type = SearchParamType.Token,
      expression = "Condition.stage.summary",
      extractor = { resource -> resource.stage.mapNotNull { it.summary } },
    )

  public val subject: SearchParam<Condition, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "Condition.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource -> listOf(resource.subject) },
    )

  public val verificationStatus: SearchParam<Condition, CodeableConcept> =
    SearchParam(
      name = "verification-status",
      type = SearchParamType.Token,
      expression = "Condition.verificationStatus",
      extractor = { resource -> listOfNotNull(resource.verificationStatus) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: CollectionsList<SearchParam<Condition, *>> = listOf()

  /**
   * Supported search parameters for the Condition resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: CollectionsList<SearchParam<Condition, *>> =
    listOf(
      abatementAge,
      abatementDate,
      abatementString,
      asserter,
      bodyStructureCode,
      bodyStructureReference,
      category,
      clinicalStatus,
      code,
      encounter,
      evidence,
      evidenceDetail,
      identifier,
      onsetAge,
      onsetDate,
      onsetInfo,
      patient,
      recordedDate,
      severity,
      stage,
      subject,
      verificationStatus,
    )
}
