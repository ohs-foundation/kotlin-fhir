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
  "INVISIBLE_MEMBER",
  "INVISIBLE_REFERENCE",
)

package dev.ohs.fhir.model

import dev.ohs.fhir.model.serializers.AccountSerializer
import dev.ohs.fhir.model.serializers.ActivityDefinitionSerializer
import dev.ohs.fhir.model.serializers.ActorDefinitionSerializer
import dev.ohs.fhir.model.serializers.AdministrableProductDefinitionSerializer
import dev.ohs.fhir.model.serializers.AdverseEventSerializer
import dev.ohs.fhir.model.serializers.AllergyIntoleranceSerializer
import dev.ohs.fhir.model.serializers.AppointmentResponseSerializer
import dev.ohs.fhir.model.serializers.AppointmentSerializer
import dev.ohs.fhir.model.serializers.ArtifactAssessmentSerializer
import dev.ohs.fhir.model.serializers.AuditEventSerializer
import dev.ohs.fhir.model.serializers.BasicSerializer
import dev.ohs.fhir.model.serializers.BinarySerializer
import dev.ohs.fhir.model.serializers.BiologicallyDerivedProductSerializer
import dev.ohs.fhir.model.serializers.BodyStructureSerializer
import dev.ohs.fhir.model.serializers.BundleSerializer
import dev.ohs.fhir.model.serializers.CapabilityStatementSerializer
import dev.ohs.fhir.model.serializers.CarePlanSerializer
import dev.ohs.fhir.model.serializers.CareTeamSerializer
import dev.ohs.fhir.model.serializers.ClaimResponseSerializer
import dev.ohs.fhir.model.serializers.ClaimSerializer
import dev.ohs.fhir.model.serializers.ClinicalUseDefinitionSerializer
import dev.ohs.fhir.model.serializers.CodeSystemSerializer
import dev.ohs.fhir.model.serializers.CommunicationRequestSerializer
import dev.ohs.fhir.model.serializers.CommunicationSerializer
import dev.ohs.fhir.model.serializers.CompartmentDefinitionSerializer
import dev.ohs.fhir.model.serializers.CompositionSerializer
import dev.ohs.fhir.model.serializers.ConceptMapSerializer
import dev.ohs.fhir.model.serializers.ConditionSerializer
import dev.ohs.fhir.model.serializers.ConsentSerializer
import dev.ohs.fhir.model.serializers.CoverageEligibilityRequestSerializer
import dev.ohs.fhir.model.serializers.CoverageEligibilityResponseSerializer
import dev.ohs.fhir.model.serializers.CoverageSerializer
import dev.ohs.fhir.model.serializers.DetectedIssueSerializer
import dev.ohs.fhir.model.serializers.DeviceAlertSerializer
import dev.ohs.fhir.model.serializers.DeviceAssociationSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionSerializer
import dev.ohs.fhir.model.serializers.DeviceMetricSerializer
import dev.ohs.fhir.model.serializers.DeviceRequestSerializer
import dev.ohs.fhir.model.serializers.DeviceSerializer
import dev.ohs.fhir.model.serializers.DiagnosticReportSerializer
import dev.ohs.fhir.model.serializers.DocumentReferenceSerializer
import dev.ohs.fhir.model.serializers.EncounterSerializer
import dev.ohs.fhir.model.serializers.EndpointSerializer
import dev.ohs.fhir.model.serializers.EpisodeOfCareSerializer
import dev.ohs.fhir.model.serializers.EventDefinitionSerializer
import dev.ohs.fhir.model.serializers.EvidenceSerializer
import dev.ohs.fhir.model.serializers.EvidenceVariableSerializer
import dev.ohs.fhir.model.serializers.ExampleScenarioSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitSerializer
import dev.ohs.fhir.model.serializers.FamilyMemberHistorySerializer
import dev.ohs.fhir.model.serializers.FhirSerializer
import dev.ohs.fhir.model.serializers.FlagSerializer
import dev.ohs.fhir.model.serializers.GoalSerializer
import dev.ohs.fhir.model.serializers.GroupSerializer
import dev.ohs.fhir.model.serializers.GuidanceResponseSerializer
import dev.ohs.fhir.model.serializers.HealthcareServiceSerializer
import dev.ohs.fhir.model.serializers.ImagingSelectionSerializer
import dev.ohs.fhir.model.serializers.ImagingStudySerializer
import dev.ohs.fhir.model.serializers.ImmunizationSerializer
import dev.ohs.fhir.model.serializers.ImplementationGuideSerializer
import dev.ohs.fhir.model.serializers.IngredientSerializer
import dev.ohs.fhir.model.serializers.LibrarySerializer
import dev.ohs.fhir.model.serializers.ListSerializer
import dev.ohs.fhir.model.serializers.LocationSerializer
import dev.ohs.fhir.model.serializers.ManufacturedItemDefinitionSerializer
import dev.ohs.fhir.model.serializers.MeasureReportSerializer
import dev.ohs.fhir.model.serializers.MeasureSerializer
import dev.ohs.fhir.model.serializers.MedicationAdministrationSerializer
import dev.ohs.fhir.model.serializers.MedicationDispenseSerializer
import dev.ohs.fhir.model.serializers.MedicationRequestSerializer
import dev.ohs.fhir.model.serializers.MedicationSerializer
import dev.ohs.fhir.model.serializers.MedicationStatementSerializer
import dev.ohs.fhir.model.serializers.MedicinalProductDefinitionSerializer
import dev.ohs.fhir.model.serializers.MessageDefinitionSerializer
import dev.ohs.fhir.model.serializers.MessageHeaderSerializer
import dev.ohs.fhir.model.serializers.NamingSystemSerializer
import dev.ohs.fhir.model.serializers.NutritionIntakeSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderSerializer
import dev.ohs.fhir.model.serializers.NutritionProductSerializer
import dev.ohs.fhir.model.serializers.ObservationDefinitionSerializer
import dev.ohs.fhir.model.serializers.ObservationSerializer
import dev.ohs.fhir.model.serializers.OperationDefinitionSerializer
import dev.ohs.fhir.model.serializers.OperationOutcomeSerializer
import dev.ohs.fhir.model.serializers.OrganizationAffiliationSerializer
import dev.ohs.fhir.model.serializers.OrganizationSerializer
import dev.ohs.fhir.model.serializers.PackagedProductDefinitionSerializer
import dev.ohs.fhir.model.serializers.ParametersSerializer
import dev.ohs.fhir.model.serializers.PatientSerializer
import dev.ohs.fhir.model.serializers.PaymentNoticeSerializer
import dev.ohs.fhir.model.serializers.PaymentReconciliationSerializer
import dev.ohs.fhir.model.serializers.PersonSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionSerializer
import dev.ohs.fhir.model.serializers.PractitionerRoleSerializer
import dev.ohs.fhir.model.serializers.PractitionerSerializer
import dev.ohs.fhir.model.serializers.ProcedureSerializer
import dev.ohs.fhir.model.serializers.ProvenanceSerializer
import dev.ohs.fhir.model.serializers.QuestionnaireResponseSerializer
import dev.ohs.fhir.model.serializers.QuestionnaireSerializer
import dev.ohs.fhir.model.serializers.RegulatedAuthorizationSerializer
import dev.ohs.fhir.model.serializers.RelatedPersonSerializer
import dev.ohs.fhir.model.serializers.RequestOrchestrationSerializer
import dev.ohs.fhir.model.serializers.RequirementsSerializer
import dev.ohs.fhir.model.serializers.ResearchStudySerializer
import dev.ohs.fhir.model.serializers.ResearchSubjectSerializer
import dev.ohs.fhir.model.serializers.RiskAssessmentSerializer
import dev.ohs.fhir.model.serializers.ScheduleSerializer
import dev.ohs.fhir.model.serializers.SearchParameterSerializer
import dev.ohs.fhir.model.serializers.ServiceRequestSerializer
import dev.ohs.fhir.model.serializers.SlotSerializer
import dev.ohs.fhir.model.serializers.SpecimenDefinitionSerializer
import dev.ohs.fhir.model.serializers.SpecimenSerializer
import dev.ohs.fhir.model.serializers.StructureDefinitionSerializer
import dev.ohs.fhir.model.serializers.SubscriptionSerializer
import dev.ohs.fhir.model.serializers.SubscriptionStatusSerializer
import dev.ohs.fhir.model.serializers.SubscriptionTopicSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionSerializer
import dev.ohs.fhir.model.serializers.SubstanceSerializer
import dev.ohs.fhir.model.serializers.TaskSerializer
import dev.ohs.fhir.model.serializers.TerminologyCapabilitiesSerializer
import dev.ohs.fhir.model.serializers.ValueSetSerializer
import dev.ohs.fhir.model.serializers.VisionPrescriptionSerializer
import dev.ohs.fhir.model.serializers.stringDescriptor
import kotlin.Int
import kotlin.OptIn
import kotlin.String
import kotlin.Suppress
import kotlin.collections.Map
import kotlin.collections.associateBy
import kotlin.collections.mapOf
import kotlin.jvm.JvmField
import kotlin.reflect.KClass
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.PolymorphicKind
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.SerialKind
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.descriptors.buildSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.CompositeEncoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.encoding.decodeStructure
import kotlinx.serialization.encoding.encodeStructure
import kotlinx.serialization.`internal`.AbstractPolymorphicSerializer
import kotlinx.serialization.json.JsonClassDiscriminator

internal interface FhirResourceSerializer<T : Resource> : FhirSerializer<T> {
  public fun buildResourceDescriptor(serialName: String): SerialDescriptor =
    buildClassSerialDescriptor(serialName) {
      element("resourceType", stringDescriptor, isOptional = false)
      buildDescriptor(this)
    }

  public fun deserializeInternal(
    compositeDecoder: CompositeDecoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
  ): T

  public fun serializeInternal(
    compositeEncoder: CompositeEncoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
    `value`: T,
  )

  override fun deserialize(decoder: Decoder): T =
    decoder.decodeStructure(descriptor) {
      deserializeInternal(this, descriptor, 1)
    }

  override fun serialize(encoder: Encoder, `value`: T) {
    encoder.encodeStructure(descriptor) {
      encodeStringElement(descriptor, 0, descriptor.serialName)
      serializeInternal(this, descriptor, 1, value)
    }
  }
}

internal class FhirResourcePolymorphicSerializer<T : Resource>(
  private val `delegate`: FhirResourceSerializer<T>
) : KSerializer<T> {
  override val descriptor: SerialDescriptor =
    buildClassSerialDescriptor(delegate.descriptor.serialName) { delegate.buildDescriptor(this) }

  override fun serialize(encoder: Encoder, `value`: T) {
    encoder.encodeStructure(descriptor) {
      delegate.serializeInternal(this, descriptor, 0, value)
    }
  }

  override fun deserialize(decoder: Decoder): T =
    decoder.decodeStructure(descriptor) {
      delegate.deserializeInternal(this, descriptor, 0)
    }
}

@OptIn(
  InternalSerializationApi::class,
  ExperimentalSerializationApi::class,
)
internal object ResourcePolymorphicSerializer : AbstractPolymorphicSerializer<Resource>() {
  override val baseClass: KClass<Resource> = Resource::class

  private val byClass: Map<KClass<*>, KSerializer<out Resource>> =
    mapOf(
      Account::class to FhirResourcePolymorphicSerializer(AccountSerializer),
      ActivityDefinition::class to FhirResourcePolymorphicSerializer(ActivityDefinitionSerializer),
      ActorDefinition::class to FhirResourcePolymorphicSerializer(ActorDefinitionSerializer),
      AdministrableProductDefinition::class to
        FhirResourcePolymorphicSerializer(AdministrableProductDefinitionSerializer),
      AdverseEvent::class to FhirResourcePolymorphicSerializer(AdverseEventSerializer),
      AllergyIntolerance::class to FhirResourcePolymorphicSerializer(AllergyIntoleranceSerializer),
      Appointment::class to FhirResourcePolymorphicSerializer(AppointmentSerializer),
      AppointmentResponse::class to
        FhirResourcePolymorphicSerializer(AppointmentResponseSerializer),
      ArtifactAssessment::class to FhirResourcePolymorphicSerializer(ArtifactAssessmentSerializer),
      AuditEvent::class to FhirResourcePolymorphicSerializer(AuditEventSerializer),
      Basic::class to FhirResourcePolymorphicSerializer(BasicSerializer),
      Binary::class to FhirResourcePolymorphicSerializer(BinarySerializer),
      BiologicallyDerivedProduct::class to
        FhirResourcePolymorphicSerializer(BiologicallyDerivedProductSerializer),
      BodyStructure::class to FhirResourcePolymorphicSerializer(BodyStructureSerializer),
      Bundle::class to FhirResourcePolymorphicSerializer(BundleSerializer),
      CapabilityStatement::class to
        FhirResourcePolymorphicSerializer(CapabilityStatementSerializer),
      CarePlan::class to FhirResourcePolymorphicSerializer(CarePlanSerializer),
      CareTeam::class to FhirResourcePolymorphicSerializer(CareTeamSerializer),
      Claim::class to FhirResourcePolymorphicSerializer(ClaimSerializer),
      ClaimResponse::class to FhirResourcePolymorphicSerializer(ClaimResponseSerializer),
      ClinicalUseDefinition::class to
        FhirResourcePolymorphicSerializer(ClinicalUseDefinitionSerializer),
      CodeSystem::class to FhirResourcePolymorphicSerializer(CodeSystemSerializer),
      Communication::class to FhirResourcePolymorphicSerializer(CommunicationSerializer),
      CommunicationRequest::class to
        FhirResourcePolymorphicSerializer(CommunicationRequestSerializer),
      CompartmentDefinition::class to
        FhirResourcePolymorphicSerializer(CompartmentDefinitionSerializer),
      Composition::class to FhirResourcePolymorphicSerializer(CompositionSerializer),
      ConceptMap::class to FhirResourcePolymorphicSerializer(ConceptMapSerializer),
      Condition::class to FhirResourcePolymorphicSerializer(ConditionSerializer),
      Consent::class to FhirResourcePolymorphicSerializer(ConsentSerializer),
      Coverage::class to FhirResourcePolymorphicSerializer(CoverageSerializer),
      CoverageEligibilityRequest::class to
        FhirResourcePolymorphicSerializer(CoverageEligibilityRequestSerializer),
      CoverageEligibilityResponse::class to
        FhirResourcePolymorphicSerializer(CoverageEligibilityResponseSerializer),
      DetectedIssue::class to FhirResourcePolymorphicSerializer(DetectedIssueSerializer),
      Device::class to FhirResourcePolymorphicSerializer(DeviceSerializer),
      DeviceAlert::class to FhirResourcePolymorphicSerializer(DeviceAlertSerializer),
      DeviceAssociation::class to FhirResourcePolymorphicSerializer(DeviceAssociationSerializer),
      DeviceDefinition::class to FhirResourcePolymorphicSerializer(DeviceDefinitionSerializer),
      DeviceMetric::class to FhirResourcePolymorphicSerializer(DeviceMetricSerializer),
      DeviceRequest::class to FhirResourcePolymorphicSerializer(DeviceRequestSerializer),
      DiagnosticReport::class to FhirResourcePolymorphicSerializer(DiagnosticReportSerializer),
      DocumentReference::class to FhirResourcePolymorphicSerializer(DocumentReferenceSerializer),
      Encounter::class to FhirResourcePolymorphicSerializer(EncounterSerializer),
      Endpoint::class to FhirResourcePolymorphicSerializer(EndpointSerializer),
      EpisodeOfCare::class to FhirResourcePolymorphicSerializer(EpisodeOfCareSerializer),
      EventDefinition::class to FhirResourcePolymorphicSerializer(EventDefinitionSerializer),
      Evidence::class to FhirResourcePolymorphicSerializer(EvidenceSerializer),
      EvidenceVariable::class to FhirResourcePolymorphicSerializer(EvidenceVariableSerializer),
      ExampleScenario::class to FhirResourcePolymorphicSerializer(ExampleScenarioSerializer),
      ExplanationOfBenefit::class to
        FhirResourcePolymorphicSerializer(ExplanationOfBenefitSerializer),
      FamilyMemberHistory::class to
        FhirResourcePolymorphicSerializer(FamilyMemberHistorySerializer),
      Flag::class to FhirResourcePolymorphicSerializer(FlagSerializer),
      Goal::class to FhirResourcePolymorphicSerializer(GoalSerializer),
      Group::class to FhirResourcePolymorphicSerializer(GroupSerializer),
      GuidanceResponse::class to FhirResourcePolymorphicSerializer(GuidanceResponseSerializer),
      HealthcareService::class to FhirResourcePolymorphicSerializer(HealthcareServiceSerializer),
      ImagingSelection::class to FhirResourcePolymorphicSerializer(ImagingSelectionSerializer),
      ImagingStudy::class to FhirResourcePolymorphicSerializer(ImagingStudySerializer),
      Immunization::class to FhirResourcePolymorphicSerializer(ImmunizationSerializer),
      ImplementationGuide::class to
        FhirResourcePolymorphicSerializer(ImplementationGuideSerializer),
      Ingredient::class to FhirResourcePolymorphicSerializer(IngredientSerializer),
      Library::class to FhirResourcePolymorphicSerializer(LibrarySerializer),
      List::class to FhirResourcePolymorphicSerializer(ListSerializer),
      Location::class to FhirResourcePolymorphicSerializer(LocationSerializer),
      ManufacturedItemDefinition::class to
        FhirResourcePolymorphicSerializer(ManufacturedItemDefinitionSerializer),
      Measure::class to FhirResourcePolymorphicSerializer(MeasureSerializer),
      MeasureReport::class to FhirResourcePolymorphicSerializer(MeasureReportSerializer),
      Medication::class to FhirResourcePolymorphicSerializer(MedicationSerializer),
      MedicationAdministration::class to
        FhirResourcePolymorphicSerializer(MedicationAdministrationSerializer),
      MedicationDispense::class to FhirResourcePolymorphicSerializer(MedicationDispenseSerializer),
      MedicationRequest::class to FhirResourcePolymorphicSerializer(MedicationRequestSerializer),
      MedicationStatement::class to
        FhirResourcePolymorphicSerializer(MedicationStatementSerializer),
      MedicinalProductDefinition::class to
        FhirResourcePolymorphicSerializer(MedicinalProductDefinitionSerializer),
      MessageDefinition::class to FhirResourcePolymorphicSerializer(MessageDefinitionSerializer),
      MessageHeader::class to FhirResourcePolymorphicSerializer(MessageHeaderSerializer),
      NamingSystem::class to FhirResourcePolymorphicSerializer(NamingSystemSerializer),
      NutritionIntake::class to FhirResourcePolymorphicSerializer(NutritionIntakeSerializer),
      NutritionOrder::class to FhirResourcePolymorphicSerializer(NutritionOrderSerializer),
      NutritionProduct::class to FhirResourcePolymorphicSerializer(NutritionProductSerializer),
      Observation::class to FhirResourcePolymorphicSerializer(ObservationSerializer),
      ObservationDefinition::class to
        FhirResourcePolymorphicSerializer(ObservationDefinitionSerializer),
      OperationDefinition::class to
        FhirResourcePolymorphicSerializer(OperationDefinitionSerializer),
      OperationOutcome::class to FhirResourcePolymorphicSerializer(OperationOutcomeSerializer),
      Organization::class to FhirResourcePolymorphicSerializer(OrganizationSerializer),
      OrganizationAffiliation::class to
        FhirResourcePolymorphicSerializer(OrganizationAffiliationSerializer),
      PackagedProductDefinition::class to
        FhirResourcePolymorphicSerializer(PackagedProductDefinitionSerializer),
      Parameters::class to FhirResourcePolymorphicSerializer(ParametersSerializer),
      Patient::class to FhirResourcePolymorphicSerializer(PatientSerializer),
      PaymentNotice::class to FhirResourcePolymorphicSerializer(PaymentNoticeSerializer),
      PaymentReconciliation::class to
        FhirResourcePolymorphicSerializer(PaymentReconciliationSerializer),
      Person::class to FhirResourcePolymorphicSerializer(PersonSerializer),
      PlanDefinition::class to FhirResourcePolymorphicSerializer(PlanDefinitionSerializer),
      Practitioner::class to FhirResourcePolymorphicSerializer(PractitionerSerializer),
      PractitionerRole::class to FhirResourcePolymorphicSerializer(PractitionerRoleSerializer),
      Procedure::class to FhirResourcePolymorphicSerializer(ProcedureSerializer),
      Provenance::class to FhirResourcePolymorphicSerializer(ProvenanceSerializer),
      Questionnaire::class to FhirResourcePolymorphicSerializer(QuestionnaireSerializer),
      QuestionnaireResponse::class to
        FhirResourcePolymorphicSerializer(QuestionnaireResponseSerializer),
      RegulatedAuthorization::class to
        FhirResourcePolymorphicSerializer(RegulatedAuthorizationSerializer),
      RelatedPerson::class to FhirResourcePolymorphicSerializer(RelatedPersonSerializer),
      RequestOrchestration::class to
        FhirResourcePolymorphicSerializer(RequestOrchestrationSerializer),
      Requirements::class to FhirResourcePolymorphicSerializer(RequirementsSerializer),
      ResearchStudy::class to FhirResourcePolymorphicSerializer(ResearchStudySerializer),
      ResearchSubject::class to FhirResourcePolymorphicSerializer(ResearchSubjectSerializer),
      RiskAssessment::class to FhirResourcePolymorphicSerializer(RiskAssessmentSerializer),
      Schedule::class to FhirResourcePolymorphicSerializer(ScheduleSerializer),
      SearchParameter::class to FhirResourcePolymorphicSerializer(SearchParameterSerializer),
      ServiceRequest::class to FhirResourcePolymorphicSerializer(ServiceRequestSerializer),
      Slot::class to FhirResourcePolymorphicSerializer(SlotSerializer),
      Specimen::class to FhirResourcePolymorphicSerializer(SpecimenSerializer),
      SpecimenDefinition::class to FhirResourcePolymorphicSerializer(SpecimenDefinitionSerializer),
      StructureDefinition::class to
        FhirResourcePolymorphicSerializer(StructureDefinitionSerializer),
      Subscription::class to FhirResourcePolymorphicSerializer(SubscriptionSerializer),
      SubscriptionStatus::class to FhirResourcePolymorphicSerializer(SubscriptionStatusSerializer),
      SubscriptionTopic::class to FhirResourcePolymorphicSerializer(SubscriptionTopicSerializer),
      Substance::class to FhirResourcePolymorphicSerializer(SubstanceSerializer),
      SubstanceDefinition::class to
        FhirResourcePolymorphicSerializer(SubstanceDefinitionSerializer),
      Task::class to FhirResourcePolymorphicSerializer(TaskSerializer),
      TerminologyCapabilities::class to
        FhirResourcePolymorphicSerializer(TerminologyCapabilitiesSerializer),
      ValueSet::class to FhirResourcePolymorphicSerializer(ValueSetSerializer),
      VisionPrescription::class to FhirResourcePolymorphicSerializer(VisionPrescriptionSerializer),
    )

  private val byName: Map<String, KSerializer<out Resource>> =
    byClass.values.associateBy { it.descriptor.serialName }

  override val descriptor: SerialDescriptor =
    buildSerialDescriptor("Resource", PolymorphicKind.SEALED) {
      // `SealedClassSerializer` convention: slot 0 is named "type" even when
      // `@JsonClassDiscriminator` overrides the wire key — kotlinx-json reads the
      // actual key from `descriptor.annotations`, not from this slot's name.
      element("type", String.serializer().descriptor)
      val valueDesc =
        buildSerialDescriptor("kotlinx.serialization.Sealed<Resource>", SerialKind.CONTEXTUAL) {
          for ((name, ser) in byName) element(name, ser.descriptor)
        }
      element("value", valueDesc)
      annotations = listOf(JsonClassDiscriminator("resourceType"))
    }

  @JvmField
  internal val listSerializer: KSerializer<kotlin.collections.List<Resource>> =
    kotlinx.serialization.builtins.ListSerializer(this)

  @Suppress("UNCHECKED_CAST")
  override fun findPolymorphicSerializerOrNull(
    encoder: Encoder,
    `value`: Resource,
  ): SerializationStrategy<Resource>? =
    (byClass[value::class] ?: super.findPolymorphicSerializerOrNull(encoder, value))
      as SerializationStrategy<Resource>?

  override fun findPolymorphicSerializerOrNull(
    decoder: CompositeDecoder,
    klassName: String?,
  ): DeserializationStrategy<Resource>? =
    byName[klassName] ?: super.findPolymorphicSerializerOrNull(decoder, klassName)
}
