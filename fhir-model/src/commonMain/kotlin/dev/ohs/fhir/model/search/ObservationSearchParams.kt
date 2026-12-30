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
import dev.ohs.fhir.model.Quantity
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
import dev.ohs.fhir.model.terminologies.ObservationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.NotImplementedError
import kotlin.Suppress
import kotlin.collections.List as CollectionsList

/** Search parameters for the [Observation] resource type. */
public object ObservationSearchParams {
  public val basedOn: SearchParam<Observation, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "Observation.basedOn",
      target =
        listOf(
          DeviceRequest::class,
          ServiceRequest::class,
          CarePlan::class,
          MedicationRequest::class,
          NutritionOrder::class,
        ),
      extractor = { resource -> resource.basedOn },
    )

  public val bodySite: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "body-site",
      type = SearchParamType.Token,
      expression = "Observation.bodySite",
      extractor = { resource -> listOfNotNull(resource.bodySite) },
    )

  public val bodyStructureCode: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "body-structure-code",
      type = SearchParamType.Token,
      expression = "Observation.bodyStructure.concept",
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.concept } },
    )

  public val category: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "Observation.category",
      extractor = { resource -> resource.category },
    )

  public val code: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "Observation.code",
      extractor = { resource -> listOf(resource.code) },
    )

  public val codeValueConcept: SearchParam<Observation, Any> =
    SearchParam(
      name = "code-value-concept",
      type = SearchParamType.Composite,
      expression = "Observation",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'code-value-concept' has expression 'Observation' which is not yet supported."
        )
      },
    )

  public val codeValueDate: SearchParam<Observation, Any> =
    SearchParam(
      name = "code-value-date",
      type = SearchParamType.Composite,
      expression = "Observation",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'code-value-date' has expression 'Observation' which is not yet supported."
        )
      },
    )

  public val codeValueQuantity: SearchParam<Observation, Any> =
    SearchParam(
      name = "code-value-quantity",
      type = SearchParamType.Composite,
      expression = "Observation",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'code-value-quantity' has expression 'Observation' which is not yet supported."
        )
      },
    )

  public val codeValueString: SearchParam<Observation, Any> =
    SearchParam(
      name = "code-value-string",
      type = SearchParamType.Composite,
      expression = "Observation",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'code-value-string' has expression 'Observation' which is not yet supported."
        )
      },
    )

  public val comboCode: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "combo-code",
      type = SearchParamType.Token,
      expression = "Observation.code | Observation.component.code",
      extractor = { resource ->
        buildList {
            addAll(listOf(resource.code))
            addAll(resource.component.map { it.code })
          }
          .distinct()
      },
    )

  public val comboCodeValueConcept: SearchParam<Observation, Observation.Component> =
    SearchParam(
      name = "combo-code-value-concept",
      type = SearchParamType.Composite,
      expression = "Observation.component",
      extractor = { resource -> resource.component },
    )

  public val comboCodeValueQuantity: SearchParam<Observation, Observation.Component> =
    SearchParam(
      name = "combo-code-value-quantity",
      type = SearchParamType.Composite,
      expression = "Observation.component",
      extractor = { resource -> resource.component },
    )

  public val comboDataAbsentReason: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "combo-data-absent-reason",
      type = SearchParamType.Token,
      expression = "Observation.dataAbsentReason | Observation.component.dataAbsentReason",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull(resource.dataAbsentReason))
            addAll(resource.component.mapNotNull { it.dataAbsentReason })
          }
          .distinct()
      },
    )

  public val comboInterpretation: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "combo-interpretation",
      type = SearchParamType.Token,
      expression = "Observation.interpretation | Observation.component.interpretation",
      extractor = { resource ->
        buildList {
            addAll(resource.interpretation)
            addAll(resource.component.flatMap { it.interpretation })
          }
          .distinct()
      },
    )

  public val comboValueConcept: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "combo-value-concept",
      type = SearchParamType.Token,
      expression =
        "Observation.value.ofType(CodeableConcept) | Observation.component.value.ofType(CodeableConcept)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.`value` as? Observation.Value.CodeableConcept)?.value))
            addAll(
              resource.component.mapNotNull {
                (it.`value` as? Observation.Component.Value.CodeableConcept)?.value
              }
            )
          }
          .distinct()
      },
    )

  public val comboValueQuantity: SearchParam<Observation, Quantity> =
    SearchParam(
      name = "combo-value-quantity",
      type = SearchParamType.Quantity,
      expression =
        "Observation.value.ofType(Quantity) | Observation.component.value.ofType(Quantity)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.`value` as? Observation.Value.Quantity)?.value))
            addAll(
              resource.component.mapNotNull {
                (it.`value` as? Observation.Component.Value.Quantity)?.value
              }
            )
          }
          .distinct()
      },
    )

  public val componentCode: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "component-code",
      type = SearchParamType.Token,
      expression = "Observation.component.code",
      extractor = { resource -> resource.component.map { it.code } },
    )

  public val componentCodeValueConcept: SearchParam<Observation, Observation.Component> =
    SearchParam(
      name = "component-code-value-concept",
      type = SearchParamType.Composite,
      expression = "Observation.component",
      extractor = { resource -> resource.component },
    )

  public val componentCodeValueQuantity: SearchParam<Observation, Observation.Component> =
    SearchParam(
      name = "component-code-value-quantity",
      type = SearchParamType.Composite,
      expression = "Observation.component",
      extractor = { resource -> resource.component },
    )

  public val componentDataAbsentReason: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "component-data-absent-reason",
      type = SearchParamType.Token,
      expression = "Observation.component.dataAbsentReason",
      extractor = { resource -> resource.component.mapNotNull { it.dataAbsentReason } },
    )

  public val componentInterpretation: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "component-interpretation",
      type = SearchParamType.Token,
      expression = "Observation.component.interpretation",
      extractor = { resource -> resource.component.flatMap { it.interpretation } },
    )

  public val componentValueConcept: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "component-value-concept",
      type = SearchParamType.Token,
      expression = "Observation.component.value.ofType(CodeableConcept)",
      extractor = { resource ->
        resource.component.mapNotNull {
          (it.`value` as? Observation.Component.Value.CodeableConcept)?.value
        }
      },
    )

  public val componentValueQuantity: SearchParam<Observation, Quantity> =
    SearchParam(
      name = "component-value-quantity",
      type = SearchParamType.Quantity,
      expression = "Observation.component.value.ofType(Quantity)",
      extractor = { resource ->
        resource.component.mapNotNull {
          (it.`value` as? Observation.Component.Value.Quantity)?.value
        }
      },
    )

  public val dataAbsentReason: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "data-absent-reason",
      type = SearchParamType.Token,
      expression = "Observation.dataAbsentReason",
      extractor = { resource -> listOfNotNull(resource.dataAbsentReason) },
    )

  public val date: SearchParam<Observation, Any> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression =
        "Observation.effective.ofType(dateTime) | Observation.effective.ofType(Period) | Observation.effective.ofType(Timing) | Observation.effective.ofType(instant)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.effective as? Observation.Effective.DateTime)?.value))
            addAll(listOfNotNull((resource.effective as? Observation.Effective.Period)?.value))
            addAll(listOfNotNull((resource.effective as? Observation.Effective.Timing)?.value))
            addAll(listOfNotNull((resource.effective as? Observation.Effective.Instant)?.value))
          }
          .distinct()
      },
    )

  public val derivedFrom: SearchParam<Observation, Reference> =
    SearchParam(
      name = "derived-from",
      type = SearchParamType.Reference,
      expression = "Observation.derivedFrom",
      target =
        listOf(
          ImagingStudy::class,
          DocumentReference::class,
          Observation::class,
          ImagingSelection::class,
          QuestionnaireResponse::class,
        ),
      extractor = { resource -> resource.derivedFrom },
    )

  public val device: SearchParam<Observation, Reference> =
    SearchParam(
      name = "device",
      type = SearchParamType.Reference,
      expression = "Observation.device",
      target = listOf(Device::class, DeviceMetric::class),
      extractor = { resource -> listOfNotNull(resource.device) },
    )

  public val encounter: SearchParam<Observation, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "Observation.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val focus: SearchParam<Observation, Reference> =
    SearchParam(
      name = "focus",
      type = SearchParamType.Reference,
      expression = "Observation.focus",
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
      extractor = { resource -> resource.focus },
    )

  public val hasMember: SearchParam<Observation, Reference> =
    SearchParam(
      name = "has-member",
      type = SearchParamType.Reference,
      expression = "Observation.hasMember",
      target = listOf(Observation::class, QuestionnaireResponse::class),
      extractor = { resource -> resource.hasMember },
    )

  public val identifier: SearchParam<Observation, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Observation.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val interpretation: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "interpretation",
      type = SearchParamType.Token,
      expression = "Observation.interpretation",
      extractor = { resource -> resource.interpretation },
    )

  public val method: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "method",
      type = SearchParamType.Token,
      expression = "Observation.method",
      extractor = { resource -> listOfNotNull(resource.method) },
    )

  public val partOf: SearchParam<Observation, Reference> =
    SearchParam(
      name = "part-of",
      type = SearchParamType.Reference,
      expression = "Observation.partOf",
      target =
        listOf(
          ImagingStudy::class,
          Procedure::class,
          MedicationStatement::class,
          MedicationAdministration::class,
          Immunization::class,
          MedicationDispense::class,
        ),
      extractor = { resource -> resource.partOf },
    )

  public val patient: SearchParam<Observation, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "Observation.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val performer: SearchParam<Observation, Reference> =
    SearchParam(
      name = "performer",
      type = SearchParamType.Reference,
      expression = "Observation.performer",
      target =
        listOf(
          HealthcareService::class,
          Organization::class,
          CareTeam::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Patient::class,
        ),
      extractor = { resource -> resource.performer },
    )

  public val reference: SearchParam<Observation, Reference> =
    SearchParam(
      name = "reference",
      type = SearchParamType.Reference,
      expression = "Observation.bodyStructure.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource -> resource.bodyStructure.mapNotNull { it.reference } },
    )

  public val specimen: SearchParam<Observation, Reference> =
    SearchParam(
      name = "specimen",
      type = SearchParamType.Reference,
      expression = "Observation.specimen",
      target = listOf(Group::class, Specimen::class),
      extractor = { resource -> listOfNotNull(resource.specimen) },
    )

  public val status: SearchParam<Observation, Enumeration<ObservationStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Observation.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<Observation, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "Observation.subject",
      target =
        listOf(
          Device::class,
          Organization::class,
          Procedure::class,
          NutritionProduct::class,
          Group::class,
          Practitioner::class,
          BiologicallyDerivedProduct::class,
          Substance::class,
          Location::class,
          Patient::class,
          Medication::class,
        ),
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  public val supportingDevice: SearchParam<Observation, Reference> =
    SearchParam(
      name = "supporting-device",
      type = SearchParamType.Reference,
      expression = "Observation.supportingDevice.reference",
      target = listOf(Device::class),
      extractor = { resource -> resource.supportingDevice.mapNotNull { it.reference } },
    )

  public val valueConcept: SearchParam<Observation, CodeableConcept> =
    SearchParam(
      name = "value-concept",
      type = SearchParamType.Token,
      expression = "Observation.value.ofType(CodeableConcept)",
      extractor = { resource ->
        listOfNotNull((resource.`value` as? Observation.Value.CodeableConcept)?.value)
      },
    )

  public val valueDate: SearchParam<Observation, Any> =
    SearchParam(
      name = "value-date",
      type = SearchParamType.Date,
      expression = "Observation.value.ofType(dateTime) | Observation.value.ofType(Period)",
      extractor = { resource ->
        buildList {
            addAll(listOfNotNull((resource.`value` as? Observation.Value.DateTime)?.value))
            addAll(listOfNotNull((resource.`value` as? Observation.Value.Period)?.value))
          }
          .distinct()
      },
    )

  public val valueQuantity: SearchParam<Observation, Quantity> =
    SearchParam(
      name = "value-quantity",
      type = SearchParamType.Quantity,
      expression = "Observation.value.ofType(Quantity)",
      extractor = { resource ->
        listOfNotNull((resource.`value` as? Observation.Value.Quantity)?.value)
      },
    )

  public val valueString: SearchParam<Observation, String> =
    SearchParam(
      name = "value-string",
      type = SearchParamType.String,
      expression = "Observation.value.ofType(string)",
      extractor = { resource ->
        listOfNotNull((resource.`value` as? Observation.Value.String)?.value)
      },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: CollectionsList<SearchParam<Observation, *>> =
    listOf(codeValueConcept, codeValueDate, codeValueQuantity, codeValueString)

  /**
   * Supported search parameters for the Observation resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: CollectionsList<SearchParam<Observation, *>> =
    listOf(
      basedOn,
      bodySite,
      bodyStructureCode,
      category,
      code,
      comboCode,
      comboCodeValueConcept,
      comboCodeValueQuantity,
      comboDataAbsentReason,
      comboInterpretation,
      comboValueConcept,
      comboValueQuantity,
      componentCode,
      componentCodeValueConcept,
      componentCodeValueQuantity,
      componentDataAbsentReason,
      componentInterpretation,
      componentValueConcept,
      componentValueQuantity,
      dataAbsentReason,
      date,
      derivedFrom,
      device,
      encounter,
      focus,
      hasMember,
      identifier,
      interpretation,
      method,
      partOf,
      patient,
      performer,
      reference,
      specimen,
      status,
      subject,
      supportingDevice,
      valueConcept,
      valueDate,
      valueQuantity,
      valueString,
    )
}
