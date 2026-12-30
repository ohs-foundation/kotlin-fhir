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

import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Duration
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.Range
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelativeTime
import dev.ohs.fhir.model.String as ModelString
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
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object RelativeTimeSerializer : FhirSerializer<RelativeTime> {
  override val descriptor: SerialDescriptor = buildDescriptor("RelativeTime", this)

  @JvmField internal val listSerializer: KSerializer<List<RelativeTime>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("contextReference", ReferenceSerializer.descriptor)
    b.strPrim("contextDefinition")
    b.strPrim("contextPath")
    b.optionalElement("contextCode", CodeableConceptSerializer.descriptor)
    b.optionalElement("offsetDuration", DurationSerializer.descriptor)
    b.optionalElement("offsetRange", RangeSerializer.descriptor)
    b.strPrim("text")
  }

  override fun deserialize(decoder: Decoder): RelativeTime {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var contextReference: Reference? = null
    var contextDefinition: KotlinString? = null
    var _contextDefinition: Element? = null
    var contextPath: KotlinString? = null
    var _contextPath: Element? = null
    var contextCode: CodeableConcept? = null
    var offsetDuration: Duration? = null
    var offsetRange: Range? = null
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
          contextReference =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        4 -> contextDefinition = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _contextDefinition =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 -> contextPath = compositeDecoder.decodeStringElement(descriptor, i)
        7 ->
          _contextPath =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          contextCode =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        9 ->
          offsetDuration =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              DurationSerializer,
              null,
            )
        10 ->
          offsetRange =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        11 -> text = compositeDecoder.decodeStringElement(descriptor, i)
        12 ->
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
    return RelativeTime(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      contextReference = contextReference,
      contextDefinition = Canonical.of(contextDefinition, _contextDefinition),
      contextPath = ModelString.of(contextPath, _contextPath),
      contextCode = contextCode,
      offset = RelativeTime.Offset.from(offsetDuration, offsetRange),
      text = ModelString.of(text, _text),
    )
  }

  override fun serialize(encoder: Encoder, `value`: RelativeTime) {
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
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      3,
      ReferenceSerializer,
      value.contextReference,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.contextDefinition?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.contextDefinition)
    compositeEncoder.encodeStringIfNotNull(descriptor, 6, value.contextPath?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.contextPath)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      8,
      CodeableConceptSerializer,
      value.contextCode,
    )
    when (val choice = value.offset) {
      null -> {}
      is RelativeTime.Offset.Duration -> {
        compositeEncoder.encodeSerializableElement(descriptor, 9, DurationSerializer, choice.value)
      }
      is RelativeTime.Offset.Range -> {
        compositeEncoder.encodeSerializableElement(descriptor, 10, RangeSerializer, choice.value)
      }
    }
    compositeEncoder.encodeStringIfNotNull(descriptor, 11, value.text?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 12, value.text)
    compositeEncoder.endStructure(descriptor)
  }
}
