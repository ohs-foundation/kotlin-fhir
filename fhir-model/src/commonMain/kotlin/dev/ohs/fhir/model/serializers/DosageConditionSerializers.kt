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
@file:OptIn(ExperimentalSerializationApi::class)

package dev.ohs.fhir.model.serializers

import dev.ohs.fhir.model.Address
import dev.ohs.fhir.model.Age
import dev.ohs.fhir.model.Annotation
import dev.ohs.fhir.model.Attachment
import dev.ohs.fhir.model.Availability
import dev.ohs.fhir.model.Base64Binary
import dev.ohs.fhir.model.Boolean as ModelBoolean
import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CodeableReference
import dev.ohs.fhir.model.Coding
import dev.ohs.fhir.model.ContactDetail
import dev.ohs.fhir.model.ContactPoint
import dev.ohs.fhir.model.Count
import dev.ohs.fhir.model.DataRequirement
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Decimal
import dev.ohs.fhir.model.Distance
import dev.ohs.fhir.model.Dosage
import dev.ohs.fhir.model.DosageCondition
import dev.ohs.fhir.model.Duration
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Expression
import dev.ohs.fhir.model.ExtendedContactDetail
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.FhirDate
import dev.ohs.fhir.model.FhirDateTime
import dev.ohs.fhir.model.FhirDecimal
import dev.ohs.fhir.model.HumanName
import dev.ohs.fhir.model.Id
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Instant
import dev.ohs.fhir.model.Integer
import dev.ohs.fhir.model.Integer64
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.Meta
import dev.ohs.fhir.model.Money
import dev.ohs.fhir.model.Oid
import dev.ohs.fhir.model.ParameterDefinition
import dev.ohs.fhir.model.Period
import dev.ohs.fhir.model.PositiveInt
import dev.ohs.fhir.model.Quantity
import dev.ohs.fhir.model.Range
import dev.ohs.fhir.model.Ratio
import dev.ohs.fhir.model.RatioRange
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedArtifact
import dev.ohs.fhir.model.SampledData
import dev.ohs.fhir.model.Signature
import dev.ohs.fhir.model.String as ModelString
import dev.ohs.fhir.model.Time
import dev.ohs.fhir.model.Timing
import dev.ohs.fhir.model.TriggerDefinition
import dev.ohs.fhir.model.UnsignedInt
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.Url
import dev.ohs.fhir.model.UsageContext
import dev.ohs.fhir.model.Uuid
import dev.ohs.fhir.model.VirtualServiceDetail
import dev.ohs.fhir.model.terminologies.ComparisonOperationVS
import kotlin.Boolean as KotlinBoolean
import kotlin.Int
import kotlin.Long
import kotlin.OptIn
import kotlin.String as KotlinString
import kotlin.Suppress
import kotlin.collections.List
import kotlin.jvm.JvmField
import kotlinx.datetime.LocalTime
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.listSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object DosageConditionSerializer : FhirSerializer<DosageCondition> {
  override val descriptor: SerialDescriptor = buildDescriptor("DosageCondition", this)

  @JvmField internal val listSerializer: KSerializer<List<DosageCondition>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement(
      "extension",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ExtensionSerializer)),
    )
    b.optionalElement(
      "modifierExtension",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ExtensionSerializer)),
    )
    b.optionalElement("code", lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer))
    b.optionalElement("details", lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer))
    b.strPrim("operation")
    b.strPrim("valueBase64Binary")
    b.boolPrim("valueBoolean")
    b.strPrim("valueCanonical")
    b.strPrim("valueCode")
    b.strPrim("valueDate")
    b.strPrim("valueDateTime")
    b.prim("valueDecimal", FhirDecimalSerializer.descriptor)
    b.strPrim("valueId")
    b.strPrim("valueInstant")
    b.intPrim("valueInteger")
    b.strPrim("valueInteger64")
    b.strPrim("valueMarkdown")
    b.strPrim("valueOid")
    b.intPrim("valuePositiveInt")
    b.strPrim("valueString")
    b.prim("valueTime", LocalTimeSerializer.descriptor)
    b.intPrim("valueUnsignedInt")
    b.strPrim("valueUri")
    b.strPrim("valueUrl")
    b.strPrim("valueUuid")
    b.optionalElement("valueAddress", lazyDescriptor(LazyDescriptorId.AddressSerializer))
    b.optionalElement("valueAge", lazyDescriptor(LazyDescriptorId.AgeSerializer))
    b.optionalElement("valueAnnotation", lazyDescriptor(LazyDescriptorId.AnnotationSerializer))
    b.optionalElement("valueAttachment", lazyDescriptor(LazyDescriptorId.AttachmentSerializer))
    b.optionalElement(
      "valueCodeableConcept",
      lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer),
    )
    b.optionalElement(
      "valueCodeableReference",
      lazyDescriptor(LazyDescriptorId.CodeableReferenceSerializer),
    )
    b.optionalElement("valueCoding", lazyDescriptor(LazyDescriptorId.CodingSerializer))
    b.optionalElement("valueContactPoint", lazyDescriptor(LazyDescriptorId.ContactPointSerializer))
    b.optionalElement("valueCount", lazyDescriptor(LazyDescriptorId.CountSerializer))
    b.optionalElement("valueDistance", lazyDescriptor(LazyDescriptorId.DistanceSerializer))
    b.optionalElement("valueDuration", lazyDescriptor(LazyDescriptorId.DurationSerializer))
    b.optionalElement("valueHumanName", lazyDescriptor(LazyDescriptorId.HumanNameSerializer))
    b.optionalElement("valueIdentifier", lazyDescriptor(LazyDescriptorId.IdentifierSerializer))
    b.optionalElement("valueMoney", lazyDescriptor(LazyDescriptorId.MoneySerializer))
    b.optionalElement("valuePeriod", lazyDescriptor(LazyDescriptorId.PeriodSerializer))
    b.optionalElement("valueQuantity", lazyDescriptor(LazyDescriptorId.QuantitySerializer))
    b.optionalElement("valueRange", lazyDescriptor(LazyDescriptorId.RangeSerializer))
    b.optionalElement("valueRatio", lazyDescriptor(LazyDescriptorId.RatioSerializer))
    b.optionalElement("valueRatioRange", lazyDescriptor(LazyDescriptorId.RatioRangeSerializer))
    b.optionalElement("valueReference", lazyDescriptor(LazyDescriptorId.ReferenceSerializer))
    b.optionalElement("valueSampledData", lazyDescriptor(LazyDescriptorId.SampledDataSerializer))
    b.optionalElement("valueSignature", lazyDescriptor(LazyDescriptorId.SignatureSerializer))
    b.optionalElement("valueTiming", lazyDescriptor(LazyDescriptorId.TimingSerializer))
    b.optionalElement(
      "valueContactDetail",
      lazyDescriptor(LazyDescriptorId.ContactDetailSerializer),
    )
    b.optionalElement(
      "valueDataRequirement",
      lazyDescriptor(LazyDescriptorId.DataRequirementSerializer),
    )
    b.optionalElement("valueExpression", lazyDescriptor(LazyDescriptorId.ExpressionSerializer))
    b.optionalElement(
      "valueParameterDefinition",
      lazyDescriptor(LazyDescriptorId.ParameterDefinitionSerializer),
    )
    b.optionalElement(
      "valueRelatedArtifact",
      lazyDescriptor(LazyDescriptorId.RelatedArtifactSerializer),
    )
    b.optionalElement(
      "valueTriggerDefinition",
      lazyDescriptor(LazyDescriptorId.TriggerDefinitionSerializer),
    )
    b.optionalElement("valueUsageContext", lazyDescriptor(LazyDescriptorId.UsageContextSerializer))
    b.optionalElement("valueAvailability", lazyDescriptor(LazyDescriptorId.AvailabilitySerializer))
    b.optionalElement(
      "valueExtendedContactDetail",
      lazyDescriptor(LazyDescriptorId.ExtendedContactDetailSerializer),
    )
    b.optionalElement(
      "valueVirtualServiceDetail",
      lazyDescriptor(LazyDescriptorId.VirtualServiceDetailSerializer),
    )
    b.optionalElement("valueDosage", lazyDescriptor(LazyDescriptorId.DosageSerializer))
    b.optionalElement("valueMeta", lazyDescriptor(LazyDescriptorId.MetaSerializer))
    b.strPrim("text")
  }

  override fun deserialize(decoder: Decoder): DosageCondition {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var code: CodeableConcept? = null
    var details: CodeableConcept? = null
    var operation: ComparisonOperationVS? = null
    var _operation: Element? = null
    var valueBase64Binary: KotlinString? = null
    var _valueBase64Binary: Element? = null
    var valueBoolean: KotlinBoolean? = null
    var _valueBoolean: Element? = null
    var valueCanonical: KotlinString? = null
    var _valueCanonical: Element? = null
    var valueCode: KotlinString? = null
    var _valueCode: Element? = null
    var valueDate: FhirDate? = null
    var _valueDate: Element? = null
    var valueDateTime: FhirDateTime? = null
    var _valueDateTime: Element? = null
    var valueDecimal: FhirDecimal? = null
    var _valueDecimal: Element? = null
    var valueId: KotlinString? = null
    var _valueId: Element? = null
    var valueInstant: FhirDateTime? = null
    var _valueInstant: Element? = null
    var valueInteger: Int? = null
    var _valueInteger: Element? = null
    var valueInteger64: Long? = null
    var _valueInteger64: Element? = null
    var valueMarkdown: KotlinString? = null
    var _valueMarkdown: Element? = null
    var valueOid: KotlinString? = null
    var _valueOid: Element? = null
    var valuePositiveInt: Int? = null
    var _valuePositiveInt: Element? = null
    var valueString: KotlinString? = null
    var _valueString: Element? = null
    var valueTime: LocalTime? = null
    var _valueTime: Element? = null
    var valueUnsignedInt: Int? = null
    var _valueUnsignedInt: Element? = null
    var valueUri: KotlinString? = null
    var _valueUri: Element? = null
    var valueUrl: KotlinString? = null
    var _valueUrl: Element? = null
    var valueUuid: KotlinString? = null
    var _valueUuid: Element? = null
    var valueAddress: Address? = null
    var valueAge: Age? = null
    var valueAnnotation: Annotation? = null
    var valueAttachment: Attachment? = null
    var valueCodeableConcept: CodeableConcept? = null
    var valueCodeableReference: CodeableReference? = null
    var valueCoding: Coding? = null
    var valueContactPoint: ContactPoint? = null
    var valueCount: Count? = null
    var valueDistance: Distance? = null
    var valueDuration: Duration? = null
    var valueHumanName: HumanName? = null
    var valueIdentifier: Identifier? = null
    var valueMoney: Money? = null
    var valuePeriod: Period? = null
    var valueQuantity: Quantity? = null
    var valueRange: Range? = null
    var valueRatio: Ratio? = null
    var valueRatioRange: RatioRange? = null
    var valueReference: Reference? = null
    var valueSampledData: SampledData? = null
    var valueSignature: Signature? = null
    var valueTiming: Timing? = null
    var valueContactDetail: ContactDetail? = null
    var valueDataRequirement: DataRequirement? = null
    var valueExpression: Expression? = null
    var valueParameterDefinition: ParameterDefinition? = null
    var valueRelatedArtifact: RelatedArtifact? = null
    var valueTriggerDefinition: TriggerDefinition? = null
    var valueUsageContext: UsageContext? = null
    var valueAvailability: Availability? = null
    var valueExtendedContactDetail: ExtendedContactDetail? = null
    var valueVirtualServiceDetail: VirtualServiceDetail? = null
    var valueDosage: Dosage? = null
    var valueMeta: Meta? = null
    var text: KotlinString? = null
    var _text: Element? = null
    while (true) {
      when (val i = compositeDecoder.decodeElementIndex(descriptor)) {
        0 -> id = compositeDecoder.decodeStringElement(descriptor, i)
        1 ->
          extension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        2 ->
          modifierExtension =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtensionSerializer.listSerializer,
              null,
            )
        3 ->
          code =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          details =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 ->
          operation =
            ComparisonOperationVS.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        6 ->
          _operation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 -> valueBase64Binary = compositeDecoder.decodeStringElement(descriptor, i)
        8 ->
          _valueBase64Binary =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        9 -> valueBoolean = compositeDecoder.decodeBooleanElement(descriptor, i)
        10 ->
          _valueBoolean =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        11 -> valueCanonical = compositeDecoder.decodeStringElement(descriptor, i)
        12 ->
          _valueCanonical =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        13 -> valueCode = compositeDecoder.decodeStringElement(descriptor, i)
        14 ->
          _valueCode =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        15 -> valueDate = FhirDate.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        16 ->
          _valueDate =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        17 ->
          valueDateTime =
            FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        18 ->
          _valueDateTime =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        19 ->
          valueDecimal =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        20 ->
          _valueDecimal =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        21 -> valueId = compositeDecoder.decodeStringElement(descriptor, i)
        22 ->
          _valueId =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        23 ->
          valueInstant =
            FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        24 ->
          _valueInstant =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        25 -> valueInteger = compositeDecoder.decodeIntElement(descriptor, i)
        26 ->
          _valueInteger =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        27 -> valueInteger64 = compositeDecoder.decodeStringElement(descriptor, i).toLong()
        28 ->
          _valueInteger64 =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        29 -> valueMarkdown = compositeDecoder.decodeStringElement(descriptor, i)
        30 ->
          _valueMarkdown =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        31 -> valueOid = compositeDecoder.decodeStringElement(descriptor, i)
        32 ->
          _valueOid =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        33 -> valuePositiveInt = compositeDecoder.decodeIntElement(descriptor, i)
        34 ->
          _valuePositiveInt =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        35 -> valueString = compositeDecoder.decodeStringElement(descriptor, i)
        36 ->
          _valueString =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        37 ->
          valueTime =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              LocalTimeSerializer,
              null,
            )
        38 ->
          _valueTime =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        39 -> valueUnsignedInt = compositeDecoder.decodeIntElement(descriptor, i)
        40 ->
          _valueUnsignedInt =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        41 -> valueUri = compositeDecoder.decodeStringElement(descriptor, i)
        42 ->
          _valueUri =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        43 -> valueUrl = compositeDecoder.decodeStringElement(descriptor, i)
        44 ->
          _valueUrl =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        45 -> valueUuid = compositeDecoder.decodeStringElement(descriptor, i)
        46 ->
          _valueUuid =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        47 ->
          valueAddress =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AddressSerializer,
              null,
            )
        48 ->
          valueAge =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, AgeSerializer, null)
        49 ->
          valueAnnotation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AnnotationSerializer,
              null,
            )
        50 ->
          valueAttachment =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AttachmentSerializer,
              null,
            )
        51 ->
          valueCodeableConcept =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        52 ->
          valueCodeableReference =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        53 ->
          valueCoding =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodingSerializer,
              null,
            )
        54 ->
          valueContactPoint =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ContactPointSerializer,
              null,
            )
        55 ->
          valueCount =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, CountSerializer, null)
        56 ->
          valueDistance =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DistanceSerializer,
              null,
            )
        57 ->
          valueDuration =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DurationSerializer,
              null,
            )
        58 ->
          valueHumanName =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              HumanNameSerializer,
              null,
            )
        59 ->
          valueIdentifier =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              IdentifierSerializer,
              null,
            )
        60 ->
          valueMoney =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, MoneySerializer, null)
        61 ->
          valuePeriod =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              PeriodSerializer,
              null,
            )
        62 ->
          valueQuantity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        63 ->
          valueRange =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        64 ->
          valueRatio =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RatioSerializer, null)
        65 ->
          valueRatioRange =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              RatioRangeSerializer,
              null,
            )
        66 ->
          valueReference =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        67 ->
          valueSampledData =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SampledDataSerializer,
              null,
            )
        68 ->
          valueSignature =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SignatureSerializer,
              null,
            )
        69 ->
          valueTiming =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              TimingSerializer,
              null,
            )
        70 ->
          valueContactDetail =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ContactDetailSerializer,
              null,
            )
        71 ->
          valueDataRequirement =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DataRequirementSerializer,
              null,
            )
        72 ->
          valueExpression =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExpressionSerializer,
              null,
            )
        73 ->
          valueParameterDefinition =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ParameterDefinitionSerializer,
              null,
            )
        74 ->
          valueRelatedArtifact =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              RelatedArtifactSerializer,
              null,
            )
        75 ->
          valueTriggerDefinition =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              TriggerDefinitionSerializer,
              null,
            )
        76 ->
          valueUsageContext =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              UsageContextSerializer,
              null,
            )
        77 ->
          valueAvailability =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AvailabilitySerializer,
              null,
            )
        78 ->
          valueExtendedContactDetail =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExtendedContactDetailSerializer,
              null,
            )
        79 ->
          valueVirtualServiceDetail =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              VirtualServiceDetailSerializer,
              null,
            )
        80 ->
          valueDosage =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DosageSerializer,
              null,
            )
        81 ->
          valueMeta =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, MetaSerializer, null)
        82 -> text = compositeDecoder.decodeStringElement(descriptor, i)
        83 ->
          _text =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return DosageCondition(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      code = required(code, "DosageCondition", "code"),
      details = details,
      operation = Enumeration.of(operation, _operation),
      `value` =
        DosageCondition.Value.from(
          Base64Binary.of(valueBase64Binary, _valueBase64Binary),
          ModelBoolean.of(valueBoolean, _valueBoolean),
          Canonical.of(valueCanonical, _valueCanonical),
          Code.of(valueCode, _valueCode),
          Date.of(valueDate, _valueDate),
          DateTime.of(valueDateTime, _valueDateTime),
          Decimal.of(valueDecimal, _valueDecimal),
          Id.of(valueId, _valueId),
          Instant.of(valueInstant, _valueInstant),
          Integer.of(valueInteger, _valueInteger),
          Integer64.of(valueInteger64, _valueInteger64),
          Markdown.of(valueMarkdown, _valueMarkdown),
          Oid.of(valueOid, _valueOid),
          PositiveInt.of(valuePositiveInt, _valuePositiveInt),
          ModelString.of(valueString, _valueString),
          Time.of(valueTime, _valueTime),
          UnsignedInt.of(valueUnsignedInt, _valueUnsignedInt),
          Uri.of(valueUri, _valueUri),
          Url.of(valueUrl, _valueUrl),
          Uuid.of(valueUuid, _valueUuid),
          valueAddress,
          valueAge,
          valueAnnotation,
          valueAttachment,
          valueCodeableConcept,
          valueCodeableReference,
          valueCoding,
          valueContactPoint,
          valueCount,
          valueDistance,
          valueDuration,
          valueHumanName,
          valueIdentifier,
          valueMoney,
          valuePeriod,
          valueQuantity,
          valueRange,
          valueRatio,
          valueRatioRange,
          valueReference,
          valueSampledData,
          valueSignature,
          valueTiming,
          valueContactDetail,
          valueDataRequirement,
          valueExpression,
          valueParameterDefinition,
          valueRelatedArtifact,
          valueTriggerDefinition,
          valueUsageContext,
          valueAvailability,
          valueExtendedContactDetail,
          valueVirtualServiceDetail,
          valueDosage,
          valueMeta,
        ),
      text = ModelString.of(text, _text),
    )
  }

  override fun serialize(encoder: Encoder, `value`: DosageCondition) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      2,
      ExtensionSerializer.listSerializer,
      value.modifierExtension,
    )
    compositeEncoder.encodeSerializableElement(descriptor, 3, CodeableConceptSerializer, value.code)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.details,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.operation?.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.operation)
    when (val choice = value.`value`) {
      null -> {}
      is DosageCondition.Value.Base64Binary -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 7, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 8, choice.value)
      }
      is DosageCondition.Value.Boolean -> {
        compositeEncoder.encodeBooleanIfNotNull(descriptor, 9, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 10, choice.value)
      }
      is DosageCondition.Value.Canonical -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 11, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 12, choice.value)
      }
      is DosageCondition.Value.Code -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 13, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 14, choice.value)
      }
      is DosageCondition.Value.Date -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 15, choice.value.value?.toString())
        compositeEncoder.encodeElementIfNotNull(descriptor, 16, choice.value)
      }
      is DosageCondition.Value.DateTime -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 17, choice.value.value?.toString())
        compositeEncoder.encodeElementIfNotNull(descriptor, 18, choice.value)
      }
      is DosageCondition.Value.Decimal -> {
        compositeEncoder.encodeSerializableIfNotNull(
          descriptor,
          19,
          FhirDecimalSerializer,
          choice.value.value,
        )
        compositeEncoder.encodeElementIfNotNull(descriptor, 20, choice.value)
      }
      is DosageCondition.Value.Id -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 21, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 22, choice.value)
      }
      is DosageCondition.Value.Instant -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 23, choice.value.value?.toString())
        compositeEncoder.encodeElementIfNotNull(descriptor, 24, choice.value)
      }
      is DosageCondition.Value.Integer -> {
        compositeEncoder.encodeIntIfNotNull(descriptor, 25, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 26, choice.value)
      }
      is DosageCondition.Value.Integer64 -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 27, choice.value.value?.toString())
        compositeEncoder.encodeElementIfNotNull(descriptor, 28, choice.value)
      }
      is DosageCondition.Value.Markdown -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 29, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 30, choice.value)
      }
      is DosageCondition.Value.Oid -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 31, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 32, choice.value)
      }
      is DosageCondition.Value.PositiveInt -> {
        compositeEncoder.encodeIntIfNotNull(descriptor, 33, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 34, choice.value)
      }
      is DosageCondition.Value.String -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 35, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 36, choice.value)
      }
      is DosageCondition.Value.Time -> {
        compositeEncoder.encodeSerializableIfNotNull(
          descriptor,
          37,
          LocalTimeSerializer,
          choice.value.value,
        )
        compositeEncoder.encodeElementIfNotNull(descriptor, 38, choice.value)
      }
      is DosageCondition.Value.UnsignedInt -> {
        compositeEncoder.encodeIntIfNotNull(descriptor, 39, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 40, choice.value)
      }
      is DosageCondition.Value.Uri -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 41, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 42, choice.value)
      }
      is DosageCondition.Value.Url -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 43, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 44, choice.value)
      }
      is DosageCondition.Value.Uuid -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 45, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 46, choice.value)
      }
      is DosageCondition.Value.Address -> {
        compositeEncoder.encodeSerializableElement(descriptor, 47, AddressSerializer, choice.value)
      }
      is DosageCondition.Value.Age -> {
        compositeEncoder.encodeSerializableElement(descriptor, 48, AgeSerializer, choice.value)
      }
      is DosageCondition.Value.Annotation -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          49,
          AnnotationSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Attachment -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          50,
          AttachmentSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.CodeableConcept -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          51,
          CodeableConceptSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.CodeableReference -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          52,
          CodeableReferenceSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Coding -> {
        compositeEncoder.encodeSerializableElement(descriptor, 53, CodingSerializer, choice.value)
      }
      is DosageCondition.Value.ContactPoint -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          54,
          ContactPointSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Count -> {
        compositeEncoder.encodeSerializableElement(descriptor, 55, CountSerializer, choice.value)
      }
      is DosageCondition.Value.Distance -> {
        compositeEncoder.encodeSerializableElement(descriptor, 56, DistanceSerializer, choice.value)
      }
      is DosageCondition.Value.Duration -> {
        compositeEncoder.encodeSerializableElement(descriptor, 57, DurationSerializer, choice.value)
      }
      is DosageCondition.Value.HumanName -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          58,
          HumanNameSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Identifier -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          59,
          IdentifierSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Money -> {
        compositeEncoder.encodeSerializableElement(descriptor, 60, MoneySerializer, choice.value)
      }
      is DosageCondition.Value.Period -> {
        compositeEncoder.encodeSerializableElement(descriptor, 61, PeriodSerializer, choice.value)
      }
      is DosageCondition.Value.Quantity -> {
        compositeEncoder.encodeSerializableElement(descriptor, 62, QuantitySerializer, choice.value)
      }
      is DosageCondition.Value.Range -> {
        compositeEncoder.encodeSerializableElement(descriptor, 63, RangeSerializer, choice.value)
      }
      is DosageCondition.Value.Ratio -> {
        compositeEncoder.encodeSerializableElement(descriptor, 64, RatioSerializer, choice.value)
      }
      is DosageCondition.Value.RatioRange -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          65,
          RatioRangeSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Reference -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          66,
          ReferenceSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.SampledData -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          67,
          SampledDataSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Signature -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          68,
          SignatureSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Timing -> {
        compositeEncoder.encodeSerializableElement(descriptor, 69, TimingSerializer, choice.value)
      }
      is DosageCondition.Value.ContactDetail -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          70,
          ContactDetailSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.DataRequirement -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          71,
          DataRequirementSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Expression -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          72,
          ExpressionSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.ParameterDefinition -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          73,
          ParameterDefinitionSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.RelatedArtifact -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          74,
          RelatedArtifactSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.TriggerDefinition -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          75,
          TriggerDefinitionSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.UsageContext -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          76,
          UsageContextSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Availability -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          77,
          AvailabilitySerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.ExtendedContactDetail -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          78,
          ExtendedContactDetailSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.VirtualServiceDetail -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          79,
          VirtualServiceDetailSerializer,
          choice.value,
        )
      }
      is DosageCondition.Value.Dosage -> {
        compositeEncoder.encodeSerializableElement(descriptor, 80, DosageSerializer, choice.value)
      }
      is DosageCondition.Value.Meta -> {
        compositeEncoder.encodeSerializableElement(descriptor, 81, MetaSerializer, choice.value)
      }
    }
    compositeEncoder.encodeStringIfNotNull(descriptor, 82, value.text?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 83, value.text)
    compositeEncoder.endStructure(descriptor)
  }
}
