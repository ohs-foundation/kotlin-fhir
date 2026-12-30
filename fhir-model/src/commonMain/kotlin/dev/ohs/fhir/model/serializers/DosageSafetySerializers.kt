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

import dev.ohs.fhir.model.DosageSafety
import dev.ohs.fhir.model.Duration
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Expression
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.Integer
import dev.ohs.fhir.model.Quantity
import dev.ohs.fhir.model.String as ModelString
import dev.ohs.fhir.model.terminologies.DoseLimitScopeVS
import kotlin.Int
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

internal object DosageSafetyDoseLimitSerializer : FhirSerializer<DosageSafety.DoseLimit> {
  override val descriptor: SerialDescriptor = buildDescriptor("DoseLimit", this)

  @JvmField
  internal val listSerializer: KSerializer<List<DosageSafety.DoseLimit>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement(
      "extension",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ExtensionSerializer)),
    )
    b.intPrim("valueInteger")
    b.optionalElement("valueQuantity", lazyDescriptor(LazyDescriptorId.QuantitySerializer))
    b.optionalElement("valueExpression", lazyDescriptor(LazyDescriptorId.ExpressionSerializer))
    b.strPrim("scope")
    b.optionalElement("period", lazyDescriptor(LazyDescriptorId.DurationSerializer))
    b.strPrim("text")
  }

  override fun deserialize(decoder: Decoder): DosageSafety.DoseLimit {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var valueInteger: Int? = null
    var _valueInteger: Element? = null
    var valueQuantity: Quantity? = null
    var valueExpression: Expression? = null
    var scope: DoseLimitScopeVS? = null
    var _scope: Element? = null
    var period: Duration? = null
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
        2 -> valueInteger = compositeDecoder.decodeIntElement(descriptor, i)
        3 ->
          _valueInteger =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        4 ->
          valueQuantity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        5 ->
          valueExpression =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ExpressionSerializer,
              null,
            )
        6 -> scope = DoseLimitScopeVS.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        7 ->
          _scope =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          period =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DurationSerializer,
              null,
            )
        9 -> text = compositeDecoder.decodeStringElement(descriptor, i)
        10 ->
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
    return DosageSafety.DoseLimit(
      id = id,
      extension = listOrEmpty(extension),
      `value` =
        required(
          DosageSafety.DoseLimit.Value.from(
            Integer.of(valueInteger, _valueInteger),
            valueQuantity,
            valueExpression,
          ),
          "DosageSafety.DoseLimit",
          "value",
        ),
      scope = required(Enumeration.of(scope, _scope), "DosageSafety.DoseLimit", "scope"),
      period = period,
      text = ModelString.of(text, _text),
    )
  }

  override fun serialize(encoder: Encoder, `value`: DosageSafety.DoseLimit) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    when (val choice = value.`value`) {
      is DosageSafety.DoseLimit.Value.Integer -> {
        compositeEncoder.encodeIntIfNotNull(descriptor, 2, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 3, choice.value)
      }
      is DosageSafety.DoseLimit.Value.Quantity -> {
        compositeEncoder.encodeSerializableElement(descriptor, 4, QuantitySerializer, choice.value)
      }
      is DosageSafety.DoseLimit.Value.Expression -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          5,
          ExpressionSerializer,
          choice.value,
        )
      }
    }
    compositeEncoder.encodeStringIfNotNull(descriptor, 6, value.scope.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.scope)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 8, DurationSerializer, value.period)
    compositeEncoder.encodeStringIfNotNull(descriptor, 9, value.text?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 10, value.text)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object DosageSafetySerializer : FhirSerializer<DosageSafety> {
  override val descriptor: SerialDescriptor = buildDescriptor("DosageSafety", this)

  @JvmField internal val listSerializer: KSerializer<List<DosageSafety>> = ListSerializer(this)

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
    b.optionalElement("doseLimit", DosageSafetyDoseLimitSerializer.listSerializer.descriptor)
    b.strPrim("ifExceeded")
  }

  override fun deserialize(decoder: Decoder): DosageSafety {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var doseLimit: List<DosageSafety.DoseLimit>? = null
    var ifExceeded: KotlinString? = null
    var _ifExceeded: Element? = null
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
          doseLimit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DosageSafetyDoseLimitSerializer.listSerializer,
              null,
            )
        4 -> ifExceeded = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _ifExceeded =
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
    return DosageSafety(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      doseLimit = listOrEmpty(doseLimit),
      ifExceeded = ModelString.of(ifExceeded, _ifExceeded),
    )
  }

  override fun serialize(encoder: Encoder, `value`: DosageSafety) {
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
      DosageSafetyDoseLimitSerializer.listSerializer,
      value.doseLimit,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.ifExceeded?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.ifExceeded)
    compositeEncoder.endStructure(descriptor)
  }
}
