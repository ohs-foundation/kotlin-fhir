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

import dev.ohs.fhir.model.Boolean as ModelBoolean
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CodeableReference
import dev.ohs.fhir.model.Dosage
import dev.ohs.fhir.model.DosageCondition
import dev.ohs.fhir.model.DosageSafety
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Expression
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.Quantity
import dev.ohs.fhir.model.Range
import dev.ohs.fhir.model.Ratio
import dev.ohs.fhir.model.String as ModelString
import dev.ohs.fhir.model.Timing
import kotlin.Boolean as KotlinBoolean
import kotlin.OptIn
import kotlin.String as KotlinString
import kotlin.Suppress
import kotlin.collections.List
import kotlin.jvm.JvmField
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.listSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object DosageDoseAndRateSerializer : FhirSerializer<Dosage.DoseAndRate> {
  override val descriptor: SerialDescriptor = buildDescriptor("DoseAndRate", this)

  @JvmField
  internal val listSerializer: KSerializer<List<Dosage.DoseAndRate>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement(
      "extension",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ExtensionSerializer)),
    )
    b.optionalElement("type", lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer))
    b.optionalElement("doseRange", lazyDescriptor(LazyDescriptorId.RangeSerializer))
    b.optionalElement("doseQuantity", lazyDescriptor(LazyDescriptorId.QuantitySerializer))
    b.optionalElement("doseExpression", lazyDescriptor(LazyDescriptorId.ExpressionSerializer))
    b.optionalElement("rateRatio", lazyDescriptor(LazyDescriptorId.RatioSerializer))
    b.optionalElement("rateRange", lazyDescriptor(LazyDescriptorId.RangeSerializer))
    b.optionalElement("rateQuantity", lazyDescriptor(LazyDescriptorId.QuantitySerializer))
    b.optionalElement("rateExpression", lazyDescriptor(LazyDescriptorId.ExpressionSerializer))
  }

  override fun deserialize(decoder: Decoder): Dosage.DoseAndRate {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var type: CodeableConcept? = null
    var doseRange: Range? = null
    var doseQuantity: Quantity? = null
    var doseExpression: Expression? = null
    var rateRatio: Ratio? = null
    var rateRange: Range? = null
    var rateQuantity: Quantity? = null
    var rateExpression: Expression? = null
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
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        3 ->
          doseRange =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        4 ->
          doseQuantity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        5 ->
          doseExpression =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExpressionSerializer,
              null,
            )
        6 ->
          rateRatio =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RatioSerializer, null)
        7 ->
          rateRange =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        8 ->
          rateQuantity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        9 ->
          rateExpression =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExpressionSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return Dosage.DoseAndRate(
      id = id,
      extension = listOrEmpty(extension),
      type = type,
      dose = Dosage.DoseAndRate.Dose.from(doseRange, doseQuantity, doseExpression),
      rate = Dosage.DoseAndRate.Rate.from(rateRatio, rateRange, rateQuantity, rateExpression),
    )
  }

  override fun serialize(encoder: Encoder, `value`: Dosage.DoseAndRate) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      2,
      CodeableConceptSerializer,
      value.type,
    )
    when (val choice = value.dose) {
      null -> {}
      is Dosage.DoseAndRate.Dose.Range -> {
        compositeEncoder.encodeSerializableElement(descriptor, 3, RangeSerializer, choice.value)
      }
      is Dosage.DoseAndRate.Dose.Quantity -> {
        compositeEncoder.encodeSerializableElement(descriptor, 4, QuantitySerializer, choice.value)
      }
      is Dosage.DoseAndRate.Dose.Expression -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          5,
          ExpressionSerializer,
          choice.value,
        )
      }
    }
    when (val choice = value.rate) {
      null -> {}
      is Dosage.DoseAndRate.Rate.Ratio -> {
        compositeEncoder.encodeSerializableElement(descriptor, 6, RatioSerializer, choice.value)
      }
      is Dosage.DoseAndRate.Rate.Range -> {
        compositeEncoder.encodeSerializableElement(descriptor, 7, RangeSerializer, choice.value)
      }
      is Dosage.DoseAndRate.Rate.Quantity -> {
        compositeEncoder.encodeSerializableElement(descriptor, 8, QuantitySerializer, choice.value)
      }
      is Dosage.DoseAndRate.Rate.Expression -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          9,
          ExpressionSerializer,
          choice.value,
        )
      }
    }
    compositeEncoder.endStructure(descriptor)
  }
}

internal object DosageSerializer : FhirSerializer<Dosage> {
  override val descriptor: SerialDescriptor = buildDescriptor("Dosage", this)

  @JvmField internal val listSerializer: KSerializer<List<Dosage>> = ListSerializer(this)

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
    b.optionalElement(
      "condition",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.DosageConditionSerializer)),
    )
    b.strPrim("text")
    b.optionalElement(
      "additionalInstruction",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer)),
    )
    b.strPrim("patientInstruction")
    b.optionalElement("timing", lazyDescriptor(LazyDescriptorId.TimingSerializer))
    b.boolPrim("asNeeded")
    b.optionalElement(
      "asNeededFor",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer)),
    )
    b.optionalElement("site", lazyDescriptor(LazyDescriptorId.CodeableReferenceSerializer))
    b.optionalElement("route", lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer))
    b.optionalElement("method", lazyDescriptor(LazyDescriptorId.CodeableConceptSerializer))
    b.optionalElement("doseAndRate", DosageDoseAndRateSerializer.listSerializer.descriptor)
    b.optionalElement("safety", lazyDescriptor(LazyDescriptorId.DosageSafetySerializer))
  }

  override fun deserialize(decoder: Decoder): Dosage {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var condition: List<DosageCondition>? = null
    var text: KotlinString? = null
    var _text: Element? = null
    var additionalInstruction: List<CodeableConcept>? = null
    var patientInstruction: KotlinString? = null
    var _patientInstruction: Element? = null
    var timing: Timing? = null
    var asNeeded: KotlinBoolean? = null
    var _asNeeded: Element? = null
    var asNeededFor: List<CodeableConcept>? = null
    var site: CodeableReference? = null
    var route: CodeableConcept? = null
    var method: CodeableConcept? = null
    var doseAndRate: List<Dosage.DoseAndRate>? = null
    var safety: DosageSafety? = null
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
          condition =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DosageConditionSerializer.listSerializer,
              null,
            )
        4 -> text = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _text =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 ->
          additionalInstruction =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        7 -> patientInstruction = compositeDecoder.decodeStringElement(descriptor, i)
        8 ->
          _patientInstruction =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        9 ->
          timing =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              TimingSerializer,
              null,
            )
        10 -> asNeeded = compositeDecoder.decodeBooleanElement(descriptor, i)
        11 ->
          _asNeeded =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        12 ->
          asNeededFor =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        13 ->
          site =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        14 ->
          route =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        15 ->
          method =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        16 ->
          doseAndRate =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DosageDoseAndRateSerializer.listSerializer,
              null,
            )
        17 ->
          safety =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DosageSafetySerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return Dosage(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      condition = listOrEmpty(condition),
      text = ModelString.of(text, _text),
      additionalInstruction = listOrEmpty(additionalInstruction),
      patientInstruction = ModelString.of(patientInstruction, _patientInstruction),
      timing = timing,
      asNeeded = ModelBoolean.of(asNeeded, _asNeeded),
      asNeededFor = listOrEmpty(asNeededFor),
      site = site,
      route = route,
      method = method,
      doseAndRate = listOrEmpty(doseAndRate),
      safety = safety,
    )
  }

  override fun serialize(encoder: Encoder, `value`: Dosage) {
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
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      3,
      DosageConditionSerializer.listSerializer,
      value.condition,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.text?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.text)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      6,
      CodeableConceptSerializer.listSerializer,
      value.additionalInstruction,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 7, value.patientInstruction?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.patientInstruction)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 9, TimingSerializer, value.timing)
    compositeEncoder.encodeBooleanIfNotNull(descriptor, 10, value.asNeeded?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 11, value.asNeeded)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12,
      CodeableConceptSerializer.listSerializer,
      value.asNeededFor,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      13,
      CodeableReferenceSerializer,
      value.site,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      14,
      CodeableConceptSerializer,
      value.route,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      15,
      CodeableConceptSerializer,
      value.method,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      16,
      DosageDoseAndRateSerializer.listSerializer,
      value.doseAndRate,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      17,
      DosageSafetySerializer,
      value.safety,
    )
    compositeEncoder.endStructure(descriptor)
  }
}
