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
import dev.ohs.fhir.model.r4b.Population
import dev.ohs.fhir.model.r4b.Range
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

internal object PopulationSerializer : FhirSerializer<Population> {
  override val descriptor: SerialDescriptor = buildDescriptor("Population", this)

  @JvmField internal val listSerializer: KSerializer<List<Population>> = FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("ageRange", RangeSerializer.descriptor)
    b.optionalElement("ageCodeableConcept", CodeableConceptSerializer.descriptor)
    b.optionalElement("gender", CodeableConceptSerializer.descriptor)
    b.optionalElement("race", CodeableConceptSerializer.descriptor)
    b.optionalElement("physiologicalCondition", CodeableConceptSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): Population {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: String? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var ageRange: Range? = null
    var ageCodeableConcept: CodeableConcept? = null
    var gender: CodeableConcept? = null
    var race: CodeableConcept? = null
    var physiologicalCondition: CodeableConcept? = null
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
            ageRange =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                RangeSerializer,
                null,
              )
          4 ->
            ageCodeableConcept =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          5 ->
            gender =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          6 ->
            race =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          7 ->
            physiologicalCondition =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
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
    return Population(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      age = Population.Age.from(ageRange, ageCodeableConcept),
      gender = gender,
      race = race,
      physiologicalCondition = physiologicalCondition,
    )
  }

  override fun serialize(encoder: Encoder, `value`: Population) {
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
    when (val choice = value.age) {
      null -> {}
      is Population.Age.Range -> {
        compositeEncoder.encodeSerializableElement(descriptor, 3, RangeSerializer, choice.value)
      }
      is Population.Age.CodeableConcept -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          4,
          CodeableConceptSerializer,
          choice.value,
        )
      }
    }
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      5,
      CodeableConceptSerializer,
      value.gender,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      CodeableConceptSerializer,
      value.race,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      7,
      CodeableConceptSerializer,
      value.physiologicalCondition,
    )
    compositeEncoder.endStructure(descriptor)
  }
}
