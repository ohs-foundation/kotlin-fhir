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

package dev.ohs.fhir.model.terminologies

import dev.ohs.fhir.model.FhirEnum
import kotlin.String

/** A supported modifier for a search parameter. */
public enum class SearchModifierAllCodes(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Missing("missing", "http://hl7.org/fhir/search-modifier-code", "Missing"),
  Exact("exact", "http://hl7.org/fhir/search-modifier-code", "Exact"),
  Contains("contains", "http://hl7.org/fhir/search-modifier-code", "Contains"),
  Not("not", "http://hl7.org/fhir/search-modifier-code", "Not"),
  Text("text", "http://hl7.org/fhir/search-modifier-code", "Text"),
  In("in", "http://hl7.org/fhir/search-modifier-code", "In"),
  Not_In("not-in", "http://hl7.org/fhir/search-modifier-code", "Not In"),
  Below("below", "http://hl7.org/fhir/search-modifier-code", "Below"),
  Above("above", "http://hl7.org/fhir/search-modifier-code", "Above"),
  Type("type", "http://hl7.org/fhir/search-modifier-code", "Type"),
  Identifier("identifier", "http://hl7.org/fhir/search-modifier-code", "Identifier"),
  Of_Type("of-type", "http://hl7.org/fhir/search-modifier-code", "Of Type"),
  Code_Text("code-text", "http://hl7.org/fhir/search-modifier-code", "Code Text"),
  Text_Advanced("text-advanced", "http://hl7.org/fhir/search-modifier-code", "Text Advanced"),
  Iterate("iterate", "http://hl7.org/fhir/search-modifier-code", "Iterate"),
  Account("Account", "http://hl7.org/fhir/fhir-types", "Account"),
  ActivityDefinition("ActivityDefinition", "http://hl7.org/fhir/fhir-types", "ActivityDefinition"),
  ActorDefinition("ActorDefinition", "http://hl7.org/fhir/fhir-types", "ActorDefinition"),
  AdministrableProductDefinition(
    "AdministrableProductDefinition",
    "http://hl7.org/fhir/fhir-types",
    "AdministrableProductDefinition",
  ),
  AdverseEvent("AdverseEvent", "http://hl7.org/fhir/fhir-types", "AdverseEvent"),
  AllergyIntolerance("AllergyIntolerance", "http://hl7.org/fhir/fhir-types", "AllergyIntolerance"),
  Appointment("Appointment", "http://hl7.org/fhir/fhir-types", "Appointment"),
  AppointmentResponse(
    "AppointmentResponse",
    "http://hl7.org/fhir/fhir-types",
    "AppointmentResponse",
  ),
  ArtifactAssessment("ArtifactAssessment", "http://hl7.org/fhir/fhir-types", "ArtifactAssessment"),
  AuditEvent("AuditEvent", "http://hl7.org/fhir/fhir-types", "AuditEvent"),
  Basic("Basic", "http://hl7.org/fhir/fhir-types", "Basic"),
  Binary("Binary", "http://hl7.org/fhir/fhir-types", "Binary"),
  BiologicallyDerivedProduct(
    "BiologicallyDerivedProduct",
    "http://hl7.org/fhir/fhir-types",
    "BiologicallyDerivedProduct",
  ),
  BodyStructure("BodyStructure", "http://hl7.org/fhir/fhir-types", "BodyStructure"),
  Bundle("Bundle", "http://hl7.org/fhir/fhir-types", "Bundle"),
  CapabilityStatement(
    "CapabilityStatement",
    "http://hl7.org/fhir/fhir-types",
    "CapabilityStatement",
  ),
  CarePlan("CarePlan", "http://hl7.org/fhir/fhir-types", "CarePlan"),
  CareTeam("CareTeam", "http://hl7.org/fhir/fhir-types", "CareTeam"),
  Claim("Claim", "http://hl7.org/fhir/fhir-types", "Claim"),
  ClaimResponse("ClaimResponse", "http://hl7.org/fhir/fhir-types", "ClaimResponse"),
  ClinicalUseDefinition(
    "ClinicalUseDefinition",
    "http://hl7.org/fhir/fhir-types",
    "ClinicalUseDefinition",
  ),
  CodeSystem("CodeSystem", "http://hl7.org/fhir/fhir-types", "CodeSystem"),
  Communication("Communication", "http://hl7.org/fhir/fhir-types", "Communication"),
  CommunicationRequest(
    "CommunicationRequest",
    "http://hl7.org/fhir/fhir-types",
    "CommunicationRequest",
  ),
  CompartmentDefinition(
    "CompartmentDefinition",
    "http://hl7.org/fhir/fhir-types",
    "CompartmentDefinition",
  ),
  Composition("Composition", "http://hl7.org/fhir/fhir-types", "Composition"),
  ConceptMap("ConceptMap", "http://hl7.org/fhir/fhir-types", "ConceptMap"),
  Condition("Condition", "http://hl7.org/fhir/fhir-types", "Condition"),
  Consent("Consent", "http://hl7.org/fhir/fhir-types", "Consent"),
  Coverage("Coverage", "http://hl7.org/fhir/fhir-types", "Coverage"),
  CoverageEligibilityRequest(
    "CoverageEligibilityRequest",
    "http://hl7.org/fhir/fhir-types",
    "CoverageEligibilityRequest",
  ),
  CoverageEligibilityResponse(
    "CoverageEligibilityResponse",
    "http://hl7.org/fhir/fhir-types",
    "CoverageEligibilityResponse",
  ),
  DetectedIssue("DetectedIssue", "http://hl7.org/fhir/fhir-types", "DetectedIssue"),
  Device("Device", "http://hl7.org/fhir/fhir-types", "Device"),
  DeviceAlert("DeviceAlert", "http://hl7.org/fhir/fhir-types", "DeviceAlert"),
  DeviceAssociation("DeviceAssociation", "http://hl7.org/fhir/fhir-types", "DeviceAssociation"),
  DeviceDefinition("DeviceDefinition", "http://hl7.org/fhir/fhir-types", "DeviceDefinition"),
  DeviceMetric("DeviceMetric", "http://hl7.org/fhir/fhir-types", "DeviceMetric"),
  DeviceRequest("DeviceRequest", "http://hl7.org/fhir/fhir-types", "DeviceRequest"),
  DiagnosticReport("DiagnosticReport", "http://hl7.org/fhir/fhir-types", "DiagnosticReport"),
  DocumentReference("DocumentReference", "http://hl7.org/fhir/fhir-types", "DocumentReference"),
  Encounter("Encounter", "http://hl7.org/fhir/fhir-types", "Encounter"),
  Endpoint("Endpoint", "http://hl7.org/fhir/fhir-types", "Endpoint"),
  EpisodeOfCare("EpisodeOfCare", "http://hl7.org/fhir/fhir-types", "EpisodeOfCare"),
  EventDefinition("EventDefinition", "http://hl7.org/fhir/fhir-types", "EventDefinition"),
  Evidence("Evidence", "http://hl7.org/fhir/fhir-types", "Evidence"),
  EvidenceVariable("EvidenceVariable", "http://hl7.org/fhir/fhir-types", "EvidenceVariable"),
  ExampleScenario("ExampleScenario", "http://hl7.org/fhir/fhir-types", "ExampleScenario"),
  ExplanationOfBenefit(
    "ExplanationOfBenefit",
    "http://hl7.org/fhir/fhir-types",
    "ExplanationOfBenefit",
  ),
  FamilyMemberHistory(
    "FamilyMemberHistory",
    "http://hl7.org/fhir/fhir-types",
    "FamilyMemberHistory",
  ),
  Flag("Flag", "http://hl7.org/fhir/fhir-types", "Flag"),
  Goal("Goal", "http://hl7.org/fhir/fhir-types", "Goal"),
  Group("Group", "http://hl7.org/fhir/fhir-types", "Group"),
  GuidanceResponse("GuidanceResponse", "http://hl7.org/fhir/fhir-types", "GuidanceResponse"),
  HealthcareService("HealthcareService", "http://hl7.org/fhir/fhir-types", "HealthcareService"),
  ImagingSelection("ImagingSelection", "http://hl7.org/fhir/fhir-types", "ImagingSelection"),
  ImagingStudy("ImagingStudy", "http://hl7.org/fhir/fhir-types", "ImagingStudy"),
  Immunization("Immunization", "http://hl7.org/fhir/fhir-types", "Immunization"),
  ImplementationGuide(
    "ImplementationGuide",
    "http://hl7.org/fhir/fhir-types",
    "ImplementationGuide",
  ),
  Ingredient("Ingredient", "http://hl7.org/fhir/fhir-types", "Ingredient"),
  Library("Library", "http://hl7.org/fhir/fhir-types", "Library"),
  List("List", "http://hl7.org/fhir/fhir-types", "List"),
  Location("Location", "http://hl7.org/fhir/fhir-types", "Location"),
  ManufacturedItemDefinition(
    "ManufacturedItemDefinition",
    "http://hl7.org/fhir/fhir-types",
    "ManufacturedItemDefinition",
  ),
  Measure("Measure", "http://hl7.org/fhir/fhir-types", "Measure"),
  MeasureReport("MeasureReport", "http://hl7.org/fhir/fhir-types", "MeasureReport"),
  Medication("Medication", "http://hl7.org/fhir/fhir-types", "Medication"),
  MedicationAdministration(
    "MedicationAdministration",
    "http://hl7.org/fhir/fhir-types",
    "MedicationAdministration",
  ),
  MedicationDispense("MedicationDispense", "http://hl7.org/fhir/fhir-types", "MedicationDispense"),
  MedicationRequest("MedicationRequest", "http://hl7.org/fhir/fhir-types", "MedicationRequest"),
  MedicationStatement(
    "MedicationStatement",
    "http://hl7.org/fhir/fhir-types",
    "MedicationStatement",
  ),
  MedicinalProductDefinition(
    "MedicinalProductDefinition",
    "http://hl7.org/fhir/fhir-types",
    "MedicinalProductDefinition",
  ),
  MessageDefinition("MessageDefinition", "http://hl7.org/fhir/fhir-types", "MessageDefinition"),
  MessageHeader("MessageHeader", "http://hl7.org/fhir/fhir-types", "MessageHeader"),
  NamingSystem("NamingSystem", "http://hl7.org/fhir/fhir-types", "NamingSystem"),
  NutritionIntake("NutritionIntake", "http://hl7.org/fhir/fhir-types", "NutritionIntake"),
  NutritionOrder("NutritionOrder", "http://hl7.org/fhir/fhir-types", "NutritionOrder"),
  NutritionProduct("NutritionProduct", "http://hl7.org/fhir/fhir-types", "NutritionProduct"),
  Observation("Observation", "http://hl7.org/fhir/fhir-types", "Observation"),
  ObservationDefinition(
    "ObservationDefinition",
    "http://hl7.org/fhir/fhir-types",
    "ObservationDefinition",
  ),
  OperationDefinition(
    "OperationDefinition",
    "http://hl7.org/fhir/fhir-types",
    "OperationDefinition",
  ),
  OperationOutcome("OperationOutcome", "http://hl7.org/fhir/fhir-types", "OperationOutcome"),
  Organization("Organization", "http://hl7.org/fhir/fhir-types", "Organization"),
  OrganizationAffiliation(
    "OrganizationAffiliation",
    "http://hl7.org/fhir/fhir-types",
    "OrganizationAffiliation",
  ),
  PackagedProductDefinition(
    "PackagedProductDefinition",
    "http://hl7.org/fhir/fhir-types",
    "PackagedProductDefinition",
  ),
  Parameters("Parameters", "http://hl7.org/fhir/fhir-types", "Parameters"),
  Patient("Patient", "http://hl7.org/fhir/fhir-types", "Patient"),
  PaymentNotice("PaymentNotice", "http://hl7.org/fhir/fhir-types", "PaymentNotice"),
  PaymentReconciliation(
    "PaymentReconciliation",
    "http://hl7.org/fhir/fhir-types",
    "PaymentReconciliation",
  ),
  Person("Person", "http://hl7.org/fhir/fhir-types", "Person"),
  PlanDefinition("PlanDefinition", "http://hl7.org/fhir/fhir-types", "PlanDefinition"),
  Practitioner("Practitioner", "http://hl7.org/fhir/fhir-types", "Practitioner"),
  PractitionerRole("PractitionerRole", "http://hl7.org/fhir/fhir-types", "PractitionerRole"),
  Procedure("Procedure", "http://hl7.org/fhir/fhir-types", "Procedure"),
  Provenance("Provenance", "http://hl7.org/fhir/fhir-types", "Provenance"),
  Questionnaire("Questionnaire", "http://hl7.org/fhir/fhir-types", "Questionnaire"),
  QuestionnaireResponse(
    "QuestionnaireResponse",
    "http://hl7.org/fhir/fhir-types",
    "QuestionnaireResponse",
  ),
  RegulatedAuthorization(
    "RegulatedAuthorization",
    "http://hl7.org/fhir/fhir-types",
    "RegulatedAuthorization",
  ),
  RelatedPerson("RelatedPerson", "http://hl7.org/fhir/fhir-types", "RelatedPerson"),
  RequestOrchestration(
    "RequestOrchestration",
    "http://hl7.org/fhir/fhir-types",
    "RequestOrchestration",
  ),
  Requirements("Requirements", "http://hl7.org/fhir/fhir-types", "Requirements"),
  ResearchStudy("ResearchStudy", "http://hl7.org/fhir/fhir-types", "ResearchStudy"),
  ResearchSubject("ResearchSubject", "http://hl7.org/fhir/fhir-types", "ResearchSubject"),
  RiskAssessment("RiskAssessment", "http://hl7.org/fhir/fhir-types", "RiskAssessment"),
  Schedule("Schedule", "http://hl7.org/fhir/fhir-types", "Schedule"),
  SearchParameter("SearchParameter", "http://hl7.org/fhir/fhir-types", "SearchParameter"),
  ServiceRequest("ServiceRequest", "http://hl7.org/fhir/fhir-types", "ServiceRequest"),
  Slot("Slot", "http://hl7.org/fhir/fhir-types", "Slot"),
  Specimen("Specimen", "http://hl7.org/fhir/fhir-types", "Specimen"),
  SpecimenDefinition("SpecimenDefinition", "http://hl7.org/fhir/fhir-types", "SpecimenDefinition"),
  StructureDefinition(
    "StructureDefinition",
    "http://hl7.org/fhir/fhir-types",
    "StructureDefinition",
  ),
  Subscription("Subscription", "http://hl7.org/fhir/fhir-types", "Subscription"),
  SubscriptionStatus("SubscriptionStatus", "http://hl7.org/fhir/fhir-types", "SubscriptionStatus"),
  SubscriptionTopic("SubscriptionTopic", "http://hl7.org/fhir/fhir-types", "SubscriptionTopic"),
  Substance("Substance", "http://hl7.org/fhir/fhir-types", "Substance"),
  SubstanceDefinition(
    "SubstanceDefinition",
    "http://hl7.org/fhir/fhir-types",
    "SubstanceDefinition",
  ),
  Task("Task", "http://hl7.org/fhir/fhir-types", "Task"),
  TerminologyCapabilities(
    "TerminologyCapabilities",
    "http://hl7.org/fhir/fhir-types",
    "TerminologyCapabilities",
  ),
  ValueSet("ValueSet", "http://hl7.org/fhir/fhir-types", "ValueSet"),
  VisionPrescription("VisionPrescription", "http://hl7.org/fhir/fhir-types", "VisionPrescription"),
  BodySite("BodySite", "http://hl7.org/fhir/fhir-old-types", "BodySite"),
  CatalogEntry("CatalogEntry", "http://hl7.org/fhir/fhir-old-types", "CatalogEntry"),
  Conformance("Conformance", "http://hl7.org/fhir/fhir-old-types", "Conformance"),
  DataElement("DataElement", "http://hl7.org/fhir/fhir-old-types", "DataElement"),
  DeviceComponent("DeviceComponent", "http://hl7.org/fhir/fhir-old-types", "DeviceComponent"),
  DeviceUseRequest("DeviceUseRequest", "http://hl7.org/fhir/fhir-old-types", "DeviceUseRequest"),
  DeviceUseStatement(
    "DeviceUseStatement",
    "http://hl7.org/fhir/fhir-old-types",
    "DeviceUseStatement",
  ),
  DiagnosticOrder("DiagnosticOrder", "http://hl7.org/fhir/fhir-old-types", "DiagnosticOrder"),
  DocumentManifest("DocumentManifest", "http://hl7.org/fhir/fhir-old-types", "DocumentManifest"),
  EffectEvidenceSynthesis(
    "EffectEvidenceSynthesis",
    "http://hl7.org/fhir/fhir-old-types",
    "EffectEvidenceSynthesis",
  ),
  EligibilityRequest(
    "EligibilityRequest",
    "http://hl7.org/fhir/fhir-old-types",
    "EligibilityRequest",
  ),
  EligibilityResponse(
    "EligibilityResponse",
    "http://hl7.org/fhir/fhir-old-types",
    "EligibilityResponse",
  ),
  ExpansionProfile("ExpansionProfile", "http://hl7.org/fhir/fhir-old-types", "ExpansionProfile"),
  ImagingManifest("ImagingManifest", "http://hl7.org/fhir/fhir-old-types", "ImagingManifest"),
  ImagingObjectSelection(
    "ImagingObjectSelection",
    "http://hl7.org/fhir/fhir-old-types",
    "ImagingObjectSelection",
  ),
  Media("Media", "http://hl7.org/fhir/fhir-old-types", "Media"),
  MedicationOrder("MedicationOrder", "http://hl7.org/fhir/fhir-old-types", "MedicationOrder"),
  MedicationUsage("MedicationUsage", "http://hl7.org/fhir/fhir-old-types", "MedicationUsage"),
  MedicinalProduct("MedicinalProduct", "http://hl7.org/fhir/fhir-old-types", "MedicinalProduct"),
  MedicinalProductAuthorization(
    "MedicinalProductAuthorization",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductAuthorization",
  ),
  MedicinalProductContraindication(
    "MedicinalProductContraindication",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductContraindication",
  ),
  MedicinalProductIndication(
    "MedicinalProductIndication",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductIndication",
  ),
  MedicinalProductIngredient(
    "MedicinalProductIngredient",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductIngredient",
  ),
  MedicinalProductInteraction(
    "MedicinalProductInteraction",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductInteraction",
  ),
  MedicinalProductManufactured(
    "MedicinalProductManufactured",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductManufactured",
  ),
  MedicinalProductPackaged(
    "MedicinalProductPackaged",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductPackaged",
  ),
  MedicinalProductPharmaceutical(
    "MedicinalProductPharmaceutical",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductPharmaceutical",
  ),
  MedicinalProductUndesirableEffect(
    "MedicinalProductUndesirableEffect",
    "http://hl7.org/fhir/fhir-old-types",
    "MedicinalProductUndesirableEffect",
  ),
  Order("Order", "http://hl7.org/fhir/fhir-old-types", "Order"),
  OrderResponse("OrderResponse", "http://hl7.org/fhir/fhir-old-types", "OrderResponse"),
  ProcedureRequest("ProcedureRequest", "http://hl7.org/fhir/fhir-old-types", "ProcedureRequest"),
  ProcessRequest("ProcessRequest", "http://hl7.org/fhir/fhir-old-types", "ProcessRequest"),
  ProcessResponse("ProcessResponse", "http://hl7.org/fhir/fhir-old-types", "ProcessResponse"),
  ReferralRequest("ReferralRequest", "http://hl7.org/fhir/fhir-old-types", "ReferralRequest"),
  RequestGroup("RequestGroup", "http://hl7.org/fhir/fhir-old-types", "RequestGroup"),
  ResearchDefinition(
    "ResearchDefinition",
    "http://hl7.org/fhir/fhir-old-types",
    "ResearchDefinition",
  ),
  ResearchElementDefinition(
    "ResearchElementDefinition",
    "http://hl7.org/fhir/fhir-old-types",
    "ResearchElementDefinition",
  ),
  RiskEvidenceSynthesis(
    "RiskEvidenceSynthesis",
    "http://hl7.org/fhir/fhir-old-types",
    "RiskEvidenceSynthesis",
  ),
  Sequence("Sequence", "http://hl7.org/fhir/fhir-old-types", "Sequence"),
  ServiceDefinition("ServiceDefinition", "http://hl7.org/fhir/fhir-old-types", "ServiceDefinition"),
  SubstanceSpecification(
    "SubstanceSpecification",
    "http://hl7.org/fhir/fhir-old-types",
    "SubstanceSpecification",
  ),
  ViewDefinition(
    "ViewDefinition",
    "http://hl7.org/fhir/tools/CodeSystem/additional-resources",
    "ViewDefinition",
  ),
  TestPlan("TestPlan", "http://hl7.org/fhir/tools/CodeSystem/additional-resources", "TestPlan"),
  TestScript(
    "TestScript",
    "http://hl7.org/fhir/tools/CodeSystem/additional-resources",
    "TestScript",
  ),
  TestReport(
    "TestReport",
    "http://hl7.org/fhir/tools/CodeSystem/additional-resources",
    "TestReport",
  ),
  PublicationRecord(
    "PublicationRecord",
    "http://hl7.org/fhir/tools/CodeSystem/additional-resources",
    "PublicationRecord",
  ),
  StructureMap(
    "StructureMap",
    "http://hl7.org/fhir/tools/CodeSystem/additional-resources",
    "PublicationRecord",
  );

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): SearchModifierAllCodes =
      when (code) {
        "missing" -> Missing
        "exact" -> Exact
        "contains" -> Contains
        "not" -> Not
        "text" -> Text
        "in" -> In
        "not-in" -> Not_In
        "below" -> Below
        "above" -> Above
        "type" -> Type
        "identifier" -> Identifier
        "of-type" -> Of_Type
        "code-text" -> Code_Text
        "text-advanced" -> Text_Advanced
        "iterate" -> Iterate
        "Account" -> Account
        "ActivityDefinition" -> ActivityDefinition
        "ActorDefinition" -> ActorDefinition
        "AdministrableProductDefinition" -> AdministrableProductDefinition
        "AdverseEvent" -> AdverseEvent
        "AllergyIntolerance" -> AllergyIntolerance
        "Appointment" -> Appointment
        "AppointmentResponse" -> AppointmentResponse
        "ArtifactAssessment" -> ArtifactAssessment
        "AuditEvent" -> AuditEvent
        "Basic" -> Basic
        "Binary" -> Binary
        "BiologicallyDerivedProduct" -> BiologicallyDerivedProduct
        "BodyStructure" -> BodyStructure
        "Bundle" -> Bundle
        "CapabilityStatement" -> CapabilityStatement
        "CarePlan" -> CarePlan
        "CareTeam" -> CareTeam
        "Claim" -> Claim
        "ClaimResponse" -> ClaimResponse
        "ClinicalUseDefinition" -> ClinicalUseDefinition
        "CodeSystem" -> CodeSystem
        "Communication" -> Communication
        "CommunicationRequest" -> CommunicationRequest
        "CompartmentDefinition" -> CompartmentDefinition
        "Composition" -> Composition
        "ConceptMap" -> ConceptMap
        "Condition" -> Condition
        "Consent" -> Consent
        "Coverage" -> Coverage
        "CoverageEligibilityRequest" -> CoverageEligibilityRequest
        "CoverageEligibilityResponse" -> CoverageEligibilityResponse
        "DetectedIssue" -> DetectedIssue
        "Device" -> Device
        "DeviceAlert" -> DeviceAlert
        "DeviceAssociation" -> DeviceAssociation
        "DeviceDefinition" -> DeviceDefinition
        "DeviceMetric" -> DeviceMetric
        "DeviceRequest" -> DeviceRequest
        "DiagnosticReport" -> DiagnosticReport
        "DocumentReference" -> DocumentReference
        "Encounter" -> Encounter
        "Endpoint" -> Endpoint
        "EpisodeOfCare" -> EpisodeOfCare
        "EventDefinition" -> EventDefinition
        "Evidence" -> Evidence
        "EvidenceVariable" -> EvidenceVariable
        "ExampleScenario" -> ExampleScenario
        "ExplanationOfBenefit" -> ExplanationOfBenefit
        "FamilyMemberHistory" -> FamilyMemberHistory
        "Flag" -> Flag
        "Goal" -> Goal
        "Group" -> Group
        "GuidanceResponse" -> GuidanceResponse
        "HealthcareService" -> HealthcareService
        "ImagingSelection" -> ImagingSelection
        "ImagingStudy" -> ImagingStudy
        "Immunization" -> Immunization
        "ImplementationGuide" -> ImplementationGuide
        "Ingredient" -> Ingredient
        "Library" -> Library
        "List" -> List
        "Location" -> Location
        "ManufacturedItemDefinition" -> ManufacturedItemDefinition
        "Measure" -> Measure
        "MeasureReport" -> MeasureReport
        "Medication" -> Medication
        "MedicationAdministration" -> MedicationAdministration
        "MedicationDispense" -> MedicationDispense
        "MedicationRequest" -> MedicationRequest
        "MedicationStatement" -> MedicationStatement
        "MedicinalProductDefinition" -> MedicinalProductDefinition
        "MessageDefinition" -> MessageDefinition
        "MessageHeader" -> MessageHeader
        "NamingSystem" -> NamingSystem
        "NutritionIntake" -> NutritionIntake
        "NutritionOrder" -> NutritionOrder
        "NutritionProduct" -> NutritionProduct
        "Observation" -> Observation
        "ObservationDefinition" -> ObservationDefinition
        "OperationDefinition" -> OperationDefinition
        "OperationOutcome" -> OperationOutcome
        "Organization" -> Organization
        "OrganizationAffiliation" -> OrganizationAffiliation
        "PackagedProductDefinition" -> PackagedProductDefinition
        "Parameters" -> Parameters
        "Patient" -> Patient
        "PaymentNotice" -> PaymentNotice
        "PaymentReconciliation" -> PaymentReconciliation
        "Person" -> Person
        "PlanDefinition" -> PlanDefinition
        "Practitioner" -> Practitioner
        "PractitionerRole" -> PractitionerRole
        "Procedure" -> Procedure
        "Provenance" -> Provenance
        "Questionnaire" -> Questionnaire
        "QuestionnaireResponse" -> QuestionnaireResponse
        "RegulatedAuthorization" -> RegulatedAuthorization
        "RelatedPerson" -> RelatedPerson
        "RequestOrchestration" -> RequestOrchestration
        "Requirements" -> Requirements
        "ResearchStudy" -> ResearchStudy
        "ResearchSubject" -> ResearchSubject
        "RiskAssessment" -> RiskAssessment
        "Schedule" -> Schedule
        "SearchParameter" -> SearchParameter
        "ServiceRequest" -> ServiceRequest
        "Slot" -> Slot
        "Specimen" -> Specimen
        "SpecimenDefinition" -> SpecimenDefinition
        "StructureDefinition" -> StructureDefinition
        "Subscription" -> Subscription
        "SubscriptionStatus" -> SubscriptionStatus
        "SubscriptionTopic" -> SubscriptionTopic
        "Substance" -> Substance
        "SubstanceDefinition" -> SubstanceDefinition
        "Task" -> Task
        "TerminologyCapabilities" -> TerminologyCapabilities
        "ValueSet" -> ValueSet
        "VisionPrescription" -> VisionPrescription
        "BodySite" -> BodySite
        "CatalogEntry" -> CatalogEntry
        "Conformance" -> Conformance
        "DataElement" -> DataElement
        "DeviceComponent" -> DeviceComponent
        "DeviceUseRequest" -> DeviceUseRequest
        "DeviceUseStatement" -> DeviceUseStatement
        "DiagnosticOrder" -> DiagnosticOrder
        "DocumentManifest" -> DocumentManifest
        "EffectEvidenceSynthesis" -> EffectEvidenceSynthesis
        "EligibilityRequest" -> EligibilityRequest
        "EligibilityResponse" -> EligibilityResponse
        "ExpansionProfile" -> ExpansionProfile
        "ImagingManifest" -> ImagingManifest
        "ImagingObjectSelection" -> ImagingObjectSelection
        "Media" -> Media
        "MedicationOrder" -> MedicationOrder
        "MedicationUsage" -> MedicationUsage
        "MedicinalProduct" -> MedicinalProduct
        "MedicinalProductAuthorization" -> MedicinalProductAuthorization
        "MedicinalProductContraindication" -> MedicinalProductContraindication
        "MedicinalProductIndication" -> MedicinalProductIndication
        "MedicinalProductIngredient" -> MedicinalProductIngredient
        "MedicinalProductInteraction" -> MedicinalProductInteraction
        "MedicinalProductManufactured" -> MedicinalProductManufactured
        "MedicinalProductPackaged" -> MedicinalProductPackaged
        "MedicinalProductPharmaceutical" -> MedicinalProductPharmaceutical
        "MedicinalProductUndesirableEffect" -> MedicinalProductUndesirableEffect
        "Order" -> Order
        "OrderResponse" -> OrderResponse
        "ProcedureRequest" -> ProcedureRequest
        "ProcessRequest" -> ProcessRequest
        "ProcessResponse" -> ProcessResponse
        "ReferralRequest" -> ReferralRequest
        "RequestGroup" -> RequestGroup
        "ResearchDefinition" -> ResearchDefinition
        "ResearchElementDefinition" -> ResearchElementDefinition
        "RiskEvidenceSynthesis" -> RiskEvidenceSynthesis
        "Sequence" -> Sequence
        "ServiceDefinition" -> ServiceDefinition
        "SubstanceSpecification" -> SubstanceSpecification
        "ViewDefinition" -> ViewDefinition
        "TestPlan" -> TestPlan
        "TestScript" -> TestScript
        "TestReport" -> TestReport
        "PublicationRecord" -> PublicationRecord
        "StructureMap" -> StructureMap
        else -> throw IllegalArgumentException("Unknown code $code for enum SearchModifierAllCodes")
      }
  }
}
