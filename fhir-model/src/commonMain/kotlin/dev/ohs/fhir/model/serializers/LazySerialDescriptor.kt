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

@file:Suppress("RedundantVisibilityModifier")

package dev.ohs.fhir.model.serializers

import dev.ohs.fhir.model.ResourcePolymorphicSerializer
import kotlin.Boolean
import kotlin.Int
import kotlin.String
import kotlin.collections.List
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SealedSerializationApi
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.SerialKind

@OptIn(ExperimentalSerializationApi::class, SealedSerializationApi::class)
internal class LazySerialDescriptor(id: Int) : SerialDescriptor {
  // Uses PUBLICATION for lock-free thread safety, avoiding race conditions (unlike NONE)
  // and mutex locks/deadlocks during cyclic resolution (unlike SYNCHRONIZED).
  private val delegate by lazy(LazyThreadSafetyMode.PUBLICATION) { resolveLazyDescriptor(id) }
  override val serialName: String
    get() = delegate.serialName

  override val kind: SerialKind
    get() = delegate.kind

  override val elementsCount: Int
    get() = delegate.elementsCount

  override val isInline: Boolean
    get() = delegate.isInline

  override val isNullable: Boolean
    get() = delegate.isNullable

  override val annotations: List<Annotation>
    get() = delegate.annotations

  override fun getElementName(index: Int): String = delegate.getElementName(index)

  override fun getElementIndex(name: String): Int = delegate.getElementIndex(name)

  override fun getElementAnnotations(index: Int): List<Annotation> =
    delegate.getElementAnnotations(index)

  override fun getElementDescriptor(index: Int): SerialDescriptor =
    delegate.getElementDescriptor(index)

  override fun isElementOptional(index: Int): Boolean = delegate.isElementOptional(index)

  override fun equals(other: Any?): Boolean = delegate == other

  override fun hashCode(): Int = delegate.hashCode()

  override fun toString(): String = delegate.toString()
}

/**
 * Descriptor for the serializer identified by [id] (a `LazyDescriptorId`), resolved on first use.
 */
internal fun lazyDescriptor(id: Int): SerialDescriptor = LazySerialDescriptor(id)

/** Ids of serializers whose descriptors are referenced lazily to break descriptor cycles. */
internal object LazyDescriptorId {
  const val ResourcePolymorphicSerializer: Int = 0
  const val AddressSerializer: Int = 1
  const val AgeSerializer: Int = 2
  const val AnnotationSerializer: Int = 3
  const val ArtifactAssessmentContentSerializer: Int = 4
  const val ArtifactAssessmentRelatesToSerializer: Int = 5
  const val AttachmentSerializer: Int = 6
  const val AuditEventAgentSerializer: Int = 7
  const val AvailabilitySerializer: Int = 8
  const val BundleLinkSerializer: Int = 9
  const val ClaimResponseItemAdjudicationSerializer: Int = 10
  const val ClaimResponseItemReviewOutcomeSerializer: Int = 11
  const val ClinicalUseDefinitionIndicationSerializer: Int = 12
  const val ClinicalUseDefinitionUndesirableEffectSerializer: Int = 13
  const val CodeSystemConceptSerializer: Int = 14
  const val CodeableConceptSerializer: Int = 15
  const val CodeableReferenceSerializer: Int = 16
  const val CodingSerializer: Int = 17
  const val CompositionSectionSerializer: Int = 18
  const val ConsentProvisionSerializer: Int = 19
  const val ContactDetailSerializer: Int = 20
  const val ContactPointSerializer: Int = 21
  const val CountSerializer: Int = 22
  const val DataRequirementSerializer: Int = 23
  const val DeviceDefinitionPackagingSerializer: Int = 24
  const val DeviceDefinitionUdiDeviceIdentifierSerializer: Int = 25
  const val DistanceSerializer: Int = 26
  const val DosageConditionSerializer: Int = 27
  const val DosageSafetySerializer: Int = 28
  const val DosageSerializer: Int = 29
  const val DurationSerializer: Int = 30
  const val ElementSerializer: Int = 31
  const val EvidenceCertaintySerializer: Int = 32
  const val EvidenceStatisticAttributeEstimateSerializer: Int = 33
  const val EvidenceVariableDataStorageSerializer: Int = 34
  const val ExampleScenarioInstanceContainedInstanceSerializer: Int = 35
  const val ExampleScenarioProcessSerializer: Int = 36
  const val ExampleScenarioProcessStepSerializer: Int = 37
  const val ExplanationOfBenefitItemAdjudicationSerializer: Int = 38
  const val ExplanationOfBenefitItemReviewOutcomeSerializer: Int = 39
  const val ExpressionSerializer: Int = 40
  const val ExtendedContactDetailSerializer: Int = 41
  const val ExtensionSerializer: Int = 42
  const val HumanNameSerializer: Int = 43
  const val IdentifierSerializer: Int = 44
  const val ImplementationGuideDefinitionPageSerializer: Int = 45
  const val ManufacturedItemDefinitionComponentSerializer: Int = 46
  const val ManufacturedItemDefinitionPropertySerializer: Int = 47
  const val MetaSerializer: Int = 48
  const val MoneySerializer: Int = 49
  const val ObservationDefinitionQualifiedValueSerializer: Int = 50
  const val ObservationReferenceRangeSerializer: Int = 51
  const val OperationDefinitionParameterSerializer: Int = 52
  const val PackagedProductDefinitionPackagingSerializer: Int = 53
  const val ParameterDefinitionSerializer: Int = 54
  const val ParametersParameterSerializer: Int = 55
  const val PeriodSerializer: Int = 56
  const val PlanDefinitionActionSerializer: Int = 57
  const val ProvenanceAgentSerializer: Int = 58
  const val QuantitySerializer: Int = 59
  const val QuestionnaireItemSerializer: Int = 60
  const val QuestionnaireResponseItemSerializer: Int = 61
  const val RangeSerializer: Int = 62
  const val RatioRangeSerializer: Int = 63
  const val RatioSerializer: Int = 64
  const val ReferenceSerializer: Int = 65
  const val RegulatedAuthorizationCaseSerializer: Int = 66
  const val RelatedArtifactSerializer: Int = 67
  const val RequestOrchestrationActionSerializer: Int = 68
  const val SampledDataSerializer: Int = 69
  const val SignatureSerializer: Int = 70
  const val SubstanceDefinitionMolecularWeightSerializer: Int = 71
  const val SubstanceDefinitionNameSerializer: Int = 72
  const val SubstanceDefinitionStructureRepresentationSerializer: Int = 73
  const val TimingSerializer: Int = 74
  const val TriggerDefinitionSerializer: Int = 75
  const val UsageContextSerializer: Int = 76
  const val ValueSetComposeIncludeFilterSerializer: Int = 77
  const val ValueSetExpansionContainsSerializer: Int = 78
  const val VirtualServiceDetailSerializer: Int = 79
}

internal fun resolveLazyDescriptor(id: Int): SerialDescriptor =
  when (id) {
    0 -> ResourcePolymorphicSerializer.descriptor
    1 -> AddressSerializer.descriptor
    2 -> AgeSerializer.descriptor
    3 -> AnnotationSerializer.descriptor
    4 -> ArtifactAssessmentContentSerializer.descriptor
    5 -> ArtifactAssessmentRelatesToSerializer.descriptor
    6 -> AttachmentSerializer.descriptor
    7 -> AuditEventAgentSerializer.descriptor
    8 -> AvailabilitySerializer.descriptor
    9 -> BundleLinkSerializer.descriptor
    10 -> ClaimResponseItemAdjudicationSerializer.descriptor
    11 -> ClaimResponseItemReviewOutcomeSerializer.descriptor
    12 -> ClinicalUseDefinitionIndicationSerializer.descriptor
    13 -> ClinicalUseDefinitionUndesirableEffectSerializer.descriptor
    14 -> CodeSystemConceptSerializer.descriptor
    15 -> CodeableConceptSerializer.descriptor
    16 -> CodeableReferenceSerializer.descriptor
    17 -> CodingSerializer.descriptor
    18 -> CompositionSectionSerializer.descriptor
    19 -> ConsentProvisionSerializer.descriptor
    20 -> ContactDetailSerializer.descriptor
    21 -> ContactPointSerializer.descriptor
    22 -> CountSerializer.descriptor
    23 -> DataRequirementSerializer.descriptor
    24 -> DeviceDefinitionPackagingSerializer.descriptor
    25 -> DeviceDefinitionUdiDeviceIdentifierSerializer.descriptor
    26 -> DistanceSerializer.descriptor
    27 -> DosageConditionSerializer.descriptor
    28 -> DosageSafetySerializer.descriptor
    29 -> DosageSerializer.descriptor
    30 -> DurationSerializer.descriptor
    31 -> ElementSerializer.descriptor
    32 -> EvidenceCertaintySerializer.descriptor
    33 -> EvidenceStatisticAttributeEstimateSerializer.descriptor
    34 -> EvidenceVariableDataStorageSerializer.descriptor
    35 -> ExampleScenarioInstanceContainedInstanceSerializer.descriptor
    36 -> ExampleScenarioProcessSerializer.descriptor
    37 -> ExampleScenarioProcessStepSerializer.descriptor
    38 -> ExplanationOfBenefitItemAdjudicationSerializer.descriptor
    39 -> ExplanationOfBenefitItemReviewOutcomeSerializer.descriptor
    40 -> ExpressionSerializer.descriptor
    41 -> ExtendedContactDetailSerializer.descriptor
    42 -> ExtensionSerializer.descriptor
    43 -> HumanNameSerializer.descriptor
    44 -> IdentifierSerializer.descriptor
    45 -> ImplementationGuideDefinitionPageSerializer.descriptor
    46 -> ManufacturedItemDefinitionComponentSerializer.descriptor
    47 -> ManufacturedItemDefinitionPropertySerializer.descriptor
    48 -> MetaSerializer.descriptor
    49 -> MoneySerializer.descriptor
    50 -> ObservationDefinitionQualifiedValueSerializer.descriptor
    51 -> ObservationReferenceRangeSerializer.descriptor
    52 -> OperationDefinitionParameterSerializer.descriptor
    53 -> PackagedProductDefinitionPackagingSerializer.descriptor
    54 -> ParameterDefinitionSerializer.descriptor
    55 -> ParametersParameterSerializer.descriptor
    56 -> PeriodSerializer.descriptor
    57 -> PlanDefinitionActionSerializer.descriptor
    58 -> ProvenanceAgentSerializer.descriptor
    59 -> QuantitySerializer.descriptor
    60 -> QuestionnaireItemSerializer.descriptor
    61 -> QuestionnaireResponseItemSerializer.descriptor
    62 -> RangeSerializer.descriptor
    63 -> RatioRangeSerializer.descriptor
    64 -> RatioSerializer.descriptor
    65 -> ReferenceSerializer.descriptor
    66 -> RegulatedAuthorizationCaseSerializer.descriptor
    67 -> RelatedArtifactSerializer.descriptor
    68 -> RequestOrchestrationActionSerializer.descriptor
    69 -> SampledDataSerializer.descriptor
    70 -> SignatureSerializer.descriptor
    71 -> SubstanceDefinitionMolecularWeightSerializer.descriptor
    72 -> SubstanceDefinitionNameSerializer.descriptor
    73 -> SubstanceDefinitionStructureRepresentationSerializer.descriptor
    74 -> TimingSerializer.descriptor
    75 -> TriggerDefinitionSerializer.descriptor
    76 -> UsageContextSerializer.descriptor
    77 -> ValueSetComposeIncludeFilterSerializer.descriptor
    78 -> ValueSetExpansionContainsSerializer.descriptor
    79 -> VirtualServiceDetailSerializer.descriptor
    else -> throw IllegalArgumentException("Unknown lazy descriptor id " + id)
  }
