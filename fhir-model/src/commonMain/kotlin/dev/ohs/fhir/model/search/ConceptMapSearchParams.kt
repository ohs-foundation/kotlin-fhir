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
import dev.ohs.fhir.model.UsageContext
import dev.ohs.fhir.model.ValueSet
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List as CollectionsList

/** Search parameters for the [ConceptMap] resource type. */
public object ConceptMapSearchParams {
  public val context: SearchParam<ConceptMap, CodeableConcept> =
    SearchParam(
      name = "context",
      type = SearchParamType.Token,
      expression = "(ConceptMap.useContext.value.ofType(CodeableConcept))",
      extractor = { resource ->
        resource.useContext.mapNotNull {
          (it.`value` as? UsageContext.Value.CodeableConcept)?.value
        }
      },
    )

  public val contextQuantity: SearchParam<ConceptMap, Any> =
    SearchParam(
      name = "context-quantity",
      type = SearchParamType.Quantity,
      expression =
        "(ConceptMap.useContext.value.ofType(Quantity)) | (ConceptMap.useContext.value.ofType(Range))",
      extractor = { resource ->
        buildList {
            addAll(
              resource.useContext.mapNotNull { (it.`value` as? UsageContext.Value.Quantity)?.value }
            )
            addAll(
              resource.useContext.mapNotNull { (it.`value` as? UsageContext.Value.Range)?.value }
            )
          }
          .distinct()
      },
    )

  public val contextType: SearchParam<ConceptMap, Coding> =
    SearchParam(
      name = "context-type",
      type = SearchParamType.Token,
      expression = "ConceptMap.useContext.code",
      extractor = { resource -> resource.useContext.map { it.code } },
    )

  public val contextTypeQuantity: SearchParam<ConceptMap, UsageContext> =
    SearchParam(
      name = "context-type-quantity",
      type = SearchParamType.Composite,
      expression = "ConceptMap.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val contextTypeValue: SearchParam<ConceptMap, UsageContext> =
    SearchParam(
      name = "context-type-value",
      type = SearchParamType.Composite,
      expression = "ConceptMap.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val date: SearchParam<ConceptMap, DateTime> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "ConceptMap.date",
      extractor = { resource -> listOfNotNull(resource.date) },
    )

  public val derivedFrom: SearchParam<ConceptMap, Canonical> =
    SearchParam(
      name = "derived-from",
      type = SearchParamType.Reference,
      expression = "ConceptMap.relatedArtifact.where(type='derived-from').resource",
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
      extractor = { resource ->
        resource.relatedArtifact
          .filter { it.type.value?.toString() == "derived-from" }
          .mapNotNull { it.resource }
      },
    )

  public val description: SearchParam<ConceptMap, Markdown> =
    SearchParam(
      name = "description",
      type = SearchParamType.String,
      expression = "ConceptMap.description",
      extractor = { resource -> listOfNotNull(resource.description) },
    )

  public val effective: SearchParam<ConceptMap, Period> =
    SearchParam(
      name = "effective",
      type = SearchParamType.Date,
      expression = "ConceptMap.effectivePeriod",
      extractor = { resource -> listOfNotNull(resource.effectivePeriod) },
    )

  public val experimental: SearchParam<ConceptMap, Boolean> =
    SearchParam(
      name = "experimental",
      type = SearchParamType.Token,
      expression = "ConceptMap.experimental",
      extractor = { resource -> listOfNotNull(resource.experimental) },
    )

  public val identifier: SearchParam<ConceptMap, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "ConceptMap.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val jurisdiction: SearchParam<ConceptMap, CodeableConcept> =
    SearchParam(
      name = "jurisdiction",
      type = SearchParamType.Token,
      expression = "ConceptMap.jurisdiction",
      extractor = { resource -> resource.jurisdiction },
    )

  public val mappingProperty: SearchParam<ConceptMap, Uri> =
    SearchParam(
      name = "mapping-property",
      type = SearchParamType.Uri,
      expression = "ConceptMap.property.uri",
      extractor = { resource -> resource.`property`.mapNotNull { it.uri } },
    )

  public val name: SearchParam<ConceptMap, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "ConceptMap.name",
      extractor = { resource -> listOfNotNull(resource.name) },
    )

  public val otherMap: SearchParam<ConceptMap, Canonical> =
    SearchParam(
      name = "other-map",
      type = SearchParamType.Reference,
      expression = "ConceptMap.group.unmapped.otherMap",
      target = listOf(ConceptMap::class),
      extractor = { resource ->
        resource.group.mapNotNull { it.unmapped }.mapNotNull { it.otherMap }
      },
    )

  public val predecessor: SearchParam<ConceptMap, Canonical> =
    SearchParam(
      name = "predecessor",
      type = SearchParamType.Reference,
      expression = "ConceptMap.relatedArtifact.where(type='predecessor').resource",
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
      extractor = { resource ->
        resource.relatedArtifact
          .filter { it.type.value?.toString() == "predecessor" }
          .mapNotNull { it.resource }
      },
    )

  public val publisher: SearchParam<ConceptMap, String> =
    SearchParam(
      name = "publisher",
      type = SearchParamType.String,
      expression = "ConceptMap.publisher",
      extractor = { resource -> listOfNotNull(resource.publisher) },
    )

  public val sourceCode: SearchParam<ConceptMap, Code> =
    SearchParam(
      name = "source-code",
      type = SearchParamType.Token,
      expression = "ConceptMap.group.element.code",
      extractor = { resource -> resource.group.flatMap { it.element }.mapNotNull { it.code } },
    )

  public val sourceGroupSystem: SearchParam<ConceptMap, Canonical> =
    SearchParam(
      name = "source-group-system",
      type = SearchParamType.Reference,
      expression = "ConceptMap.group.source",
      target = listOf(CodeSystem::class),
      extractor = { resource -> resource.group.mapNotNull { it.source } },
    )

  public val sourceScope: SearchParam<ConceptMap, Canonical> =
    SearchParam(
      name = "source-scope",
      type = SearchParamType.Reference,
      expression = "(ConceptMap.sourceScope as canonical)",
      target = listOf(ValueSet::class),
      extractor = { resource ->
        listOfNotNull((resource.sourceScope as? ConceptMap.SourceScope.Canonical)?.value)
      },
    )

  public val sourceScopeUri: SearchParam<ConceptMap, Uri> =
    SearchParam(
      name = "source-scope-uri",
      type = SearchParamType.Uri,
      expression = "(ConceptMap.sourceScope as uri)",
      extractor = { resource ->
        listOfNotNull((resource.sourceScope as? ConceptMap.SourceScope.Uri)?.value)
      },
    )

  public val status: SearchParam<ConceptMap, Enumeration<PublicationStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "ConceptMap.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val targetCode: SearchParam<ConceptMap, Code> =
    SearchParam(
      name = "target-code",
      type = SearchParamType.Token,
      expression = "ConceptMap.group.element.target.code",
      extractor = { resource ->
        resource.group.flatMap { it.element }.flatMap { it.target }.mapNotNull { it.code }
      },
    )

  public val targetGroupSystem: SearchParam<ConceptMap, Canonical> =
    SearchParam(
      name = "target-group-system",
      type = SearchParamType.Reference,
      expression = "ConceptMap.group.target",
      target = listOf(CodeSystem::class),
      extractor = { resource -> resource.group.mapNotNull { it.target } },
    )

  public val targetScope: SearchParam<ConceptMap, Canonical> =
    SearchParam(
      name = "target-scope",
      type = SearchParamType.Reference,
      expression = "(ConceptMap.targetScope as canonical)",
      target = listOf(ValueSet::class),
      extractor = { resource ->
        listOfNotNull((resource.targetScope as? ConceptMap.TargetScope.Canonical)?.value)
      },
    )

  public val targetScopeUri: SearchParam<ConceptMap, Uri> =
    SearchParam(
      name = "target-scope-uri",
      type = SearchParamType.Uri,
      expression = "(ConceptMap.targetScope as uri)",
      extractor = { resource ->
        listOfNotNull((resource.targetScope as? ConceptMap.TargetScope.Uri)?.value)
      },
    )

  public val title: SearchParam<ConceptMap, String> =
    SearchParam(
      name = "title",
      type = SearchParamType.String,
      expression = "ConceptMap.title",
      extractor = { resource -> listOfNotNull(resource.title) },
    )

  public val topic: SearchParam<ConceptMap, CodeableConcept> =
    SearchParam(
      name = "topic",
      type = SearchParamType.Token,
      expression = "ConceptMap.topic",
      extractor = { resource -> resource.topic },
    )

  public val url: SearchParam<ConceptMap, Uri> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "ConceptMap.url",
      extractor = { resource -> listOfNotNull(resource.url) },
    )

  public val version: SearchParam<ConceptMap, String> =
    SearchParam(
      name = "version",
      type = SearchParamType.Token,
      expression = "ConceptMap.version",
      extractor = { resource -> listOfNotNull(resource.version) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: CollectionsList<SearchParam<ConceptMap, *>> = listOf()

  /**
   * Supported search parameters for the ConceptMap resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: CollectionsList<SearchParam<ConceptMap, *>> =
    listOf(
      context,
      contextQuantity,
      contextType,
      contextTypeQuantity,
      contextTypeValue,
      date,
      derivedFrom,
      description,
      effective,
      experimental,
      identifier,
      jurisdiction,
      mappingProperty,
      name,
      otherMap,
      predecessor,
      publisher,
      sourceCode,
      sourceGroupSystem,
      sourceScope,
      sourceScopeUri,
      status,
      targetCode,
      targetGroupSystem,
      targetScope,
      targetScopeUri,
      title,
      topic,
      url,
      version,
    )
}
