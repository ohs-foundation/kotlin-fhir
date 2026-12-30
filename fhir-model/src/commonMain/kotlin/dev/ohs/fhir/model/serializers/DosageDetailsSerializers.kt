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

import dev.ohs.fhir.model.Dosage
import dev.ohs.fhir.model.DosageDetails
import dev.ohs.fhir.model.DosageSafety
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.Integer
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.RelativeTime
import kotlin.Int
import kotlin.OptIn
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.jvm.JvmField
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object DosageDetailsStepSerializer : FhirSerializer<DosageDetails.Step> {
  override val descriptor: SerialDescriptor = buildDescriptor("Step", this)

  @JvmField
  internal val listSerializer: KSerializer<List<DosageDetails.Step>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("start", RelativeTimeSerializer.descriptor)
    b.optionalElement("end", RelativeTimeSerializer.descriptor)
    b.intPrim("count")
    b.optionalElement("component", DosageSerializer.listSerializer.descriptor)
    b.optionalElement("safety", DosageSafetySerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): DosageDetails.Step {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: String? = null
    var extension: List<Extension>? = null
    var start: RelativeTime? = null
    var end: RelativeTime? = null
    var count: Int? = null
    var _count: Element? = null
    var component: List<Dosage>? = null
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
          start =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              RelativeTimeSerializer,
              null,
            )
        3 ->
          end =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              RelativeTimeSerializer,
              null,
            )
        4 -> count = compositeDecoder.decodeIntElement(descriptor, i)
        5 ->
          _count =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 ->
          component =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DosageSerializer.listSerializer,
              null,
            )
        7 ->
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
    return DosageDetails.Step(
      id = id,
      extension = listOrEmpty(extension),
      start = start,
      end = end,
      count = Integer.of(count, _count),
      component = listOrEmpty(component),
      safety = safety,
    )
  }

  override fun serialize(encoder: Encoder, `value`: DosageDetails.Step) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 2, RelativeTimeSerializer, value.start)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 3, RelativeTimeSerializer, value.end)
    compositeEncoder.encodeIntIfNotNull(descriptor, 4, value.count?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.count)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      6,
      DosageSerializer.listSerializer,
      value.component,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      7,
      DosageSafetySerializer,
      value.safety,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object DosageDetailsSerializer : FhirSerializer<DosageDetails> {
  override val descriptor: SerialDescriptor = buildDescriptor("DosageDetails", this)

  @JvmField internal val listSerializer: KSerializer<List<DosageDetails>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("renderedInstruction")
    b.optionalElement("step", DosageDetailsStepSerializer.listSerializer.descriptor)
    b.optionalElement("safety", DosageSafetySerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): DosageDetails {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: String? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var renderedInstruction: String? = null
    var _renderedInstruction: Element? = null
    var step: List<DosageDetails.Step>? = null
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
        3 -> renderedInstruction = compositeDecoder.decodeStringElement(descriptor, i)
        4 ->
          _renderedInstruction =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 ->
          step =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DosageDetailsStepSerializer.listSerializer,
              null,
            )
        6 ->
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
    return DosageDetails(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      renderedInstruction = Markdown.of(renderedInstruction, _renderedInstruction),
      step = listOrEmpty(step),
      safety = safety,
    )
  }

  override fun serialize(encoder: Encoder, `value`: DosageDetails) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.renderedInstruction?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.renderedInstruction)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      5,
      DosageDetailsStepSerializer.listSerializer,
      value.step,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      DosageSafetySerializer,
      value.safety,
    )
    compositeEncoder.endStructure(descriptor)
  }
}
