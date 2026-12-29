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

import dev.ohs.fhir.model.r4b.CodeableConcept
import dev.ohs.fhir.model.r4b.Extension
import dev.ohs.fhir.model.r4b.Identifier
import dev.ohs.fhir.model.r4b.ProductShelfLife
import dev.ohs.fhir.model.r4b.Quantity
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
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object ProductShelfLifeSerializer : FhirSerializer<ProductShelfLife> {
  override val descriptor: SerialDescriptor = buildDescriptor("ProductShelfLife", this)

  @JvmField
  internal val listSerializer: KSerializer<List<ProductShelfLife>> = FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("identifier", IdentifierSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.optionalElement("period", QuantitySerializer.descriptor)
    b.optionalElement(
      "specialPrecautionsForStorage",
      CodeableConceptSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): ProductShelfLife {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: String? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var identifier: Identifier? = null
    var type: CodeableConcept? = null
    var period: Quantity? = null
    var specialPrecautionsForStorage: List<CodeableConcept>? = null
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
            modifierExtension =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ExtensionSerializer.listSerializer,
                null,
              )
          3 ->
            identifier =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                IdentifierSerializer,
                null,
              )
          4 ->
            type =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          5 ->
            period =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                QuantitySerializer,
                null,
              )
          6 ->
            specialPrecautionsForStorage =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer.listSerializer,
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
    return ProductShelfLife(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      identifier = identifier,
      type = required(type, "ProductShelfLife", "type"),
      period = required(period, "ProductShelfLife", "period"),
      specialPrecautionsForStorage = listOrEmpty(specialPrecautionsForStorage),
    )
  }

  override fun serialize(encoder: Encoder, `value`: ProductShelfLife) {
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
      IdentifierSerializer,
      value.identifier,
    )
    compositeEncoder.encodeSerializableElement(descriptor, 4, CodeableConceptSerializer, value.type)
    compositeEncoder.encodeSerializableElement(descriptor, 5, QuantitySerializer, value.period)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      6,
      CodeableConceptSerializer.listSerializer,
      value.specialPrecautionsForStorage,
    )
    compositeEncoder.endStructure(descriptor)
  }
}
