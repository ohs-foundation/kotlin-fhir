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

package dev.ohs.fhir.model.r4b.serializers

import dev.ohs.fhir.model.r4b.Base64Binary
import dev.ohs.fhir.model.r4b.Code
import dev.ohs.fhir.model.r4b.Coding
import dev.ohs.fhir.model.r4b.Element
import dev.ohs.fhir.model.r4b.Extension
import dev.ohs.fhir.model.r4b.FhirDateTime
import dev.ohs.fhir.model.r4b.Instant
import dev.ohs.fhir.model.r4b.Reference
import dev.ohs.fhir.model.r4b.Signature
import kotlin.Exception
import kotlin.OptIn
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.jvm.JvmField
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.listSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object SignatureSerializer : FhirSerializer<Signature> {
  override val descriptor: SerialDescriptor = buildDescriptor("Signature", this)

  @JvmField internal val listSerializer: KSerializer<List<Signature>> = FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement(
      "extension",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ExtensionSerializer)),
    )
    b.optionalElement(
      "type",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.CodingSerializer)),
    )
    b.strPrim("when")
    b.optionalElement("who", lazyDescriptor(LazyDescriptorId.ReferenceSerializer))
    b.optionalElement("onBehalfOf", lazyDescriptor(LazyDescriptorId.ReferenceSerializer))
    b.strPrim("targetFormat")
    b.strPrim("sigFormat")
    b.strPrim("data")
  }

  override fun deserialize(decoder: Decoder): Signature {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: String? = null
    var extension: List<Extension>? = null
    var type: List<Coding>? = null
    var `when`: FhirDateTime? = null
    var _when: Element? = null
    var who: Reference? = null
    var onBehalfOf: Reference? = null
    var targetFormat: String? = null
    var _targetFormat: Element? = null
    var sigFormat: String? = null
    var _sigFormat: Element? = null
    var `data`: String? = null
    var _data: Element? = null
    while (true) {
      val i = compositeDecoder.decodeElementIndex(descriptor)
      try {
        when (i) {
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
                CodingSerializer.listSerializer,
                null,
              )
          3 -> `when` = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
          4 ->
            _when =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          5 ->
            who =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ReferenceSerializer,
                null,
              )
          6 ->
            onBehalfOf =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ReferenceSerializer,
                null,
              )
          7 -> targetFormat = compositeDecoder.decodeStringElement(descriptor, i)
          8 ->
            _targetFormat =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          9 -> sigFormat = compositeDecoder.decodeStringElement(descriptor, i)
          10 ->
            _sigFormat =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          11 -> `data` = compositeDecoder.decodeStringElement(descriptor, i)
          12 ->
            _data =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          CompositeDecoder.DECODE_DONE -> break
          else -> unknownIndex(descriptor, i)
        }
      } catch (e: Exception) {
        throw withPath(e, descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return Signature(
      id = id,
      extension = listOrEmpty(extension),
      type = listOrEmpty(type),
      `when` = required(Instant.of(`when`, _when), "Signature", "when"),
      who = required(who, "Signature", "who"),
      onBehalfOf = onBehalfOf,
      targetFormat = Code.of(targetFormat, _targetFormat),
      sigFormat = Code.of(sigFormat, _sigFormat),
      `data` = Base64Binary.of(`data`, _data),
    )
  }

  override fun serialize(encoder: Encoder, `value`: Signature) {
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
      CodingSerializer.listSerializer,
      value.type,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.`when`.value?.toString())
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.`when`)
    compositeEncoder.encodeSerializableElement(descriptor, 5, ReferenceSerializer, value.who)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      ReferenceSerializer,
      value.onBehalfOf,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 7, value.targetFormat?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.targetFormat)
    compositeEncoder.encodeStringIfNotNull(descriptor, 9, value.sigFormat?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 10, value.sigFormat)
    compositeEncoder.encodeStringIfNotNull(descriptor, 11, value.`data`?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 12, value.`data`)
    compositeEncoder.endStructure(descriptor)
  }
}
