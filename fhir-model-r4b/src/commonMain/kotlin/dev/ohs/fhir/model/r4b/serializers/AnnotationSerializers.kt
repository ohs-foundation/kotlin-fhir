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

import dev.ohs.fhir.model.r4b.Annotation
import dev.ohs.fhir.model.r4b.DateTime
import dev.ohs.fhir.model.r4b.Element
import dev.ohs.fhir.model.r4b.Extension
import dev.ohs.fhir.model.r4b.FhirDateTime
import dev.ohs.fhir.model.r4b.Markdown
import dev.ohs.fhir.model.r4b.Reference
import dev.ohs.fhir.model.r4b.String as R4bString
import kotlin.Exception
import kotlin.OptIn
import kotlin.String as KotlinString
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

internal object AnnotationSerializer : FhirSerializer<Annotation> {
  override val descriptor: SerialDescriptor = buildDescriptor("Annotation", this)

  @JvmField internal val listSerializer: KSerializer<List<Annotation>> = FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement(
      "extension",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ExtensionSerializer)),
    )
    b.optionalElement("authorReference", lazyDescriptor(LazyDescriptorId.ReferenceSerializer))
    b.strPrim("authorString")
    b.strPrim("time")
    b.strPrim("text")
  }

  override fun deserialize(decoder: Decoder): Annotation {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var authorReference: Reference? = null
    var authorString: KotlinString? = null
    var _authorString: Element? = null
    var time: FhirDateTime? = null
    var _time: Element? = null
    var text: KotlinString? = null
    var _text: Element? = null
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
            authorReference =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ReferenceSerializer,
                null,
              )
          3 -> authorString = compositeDecoder.decodeStringElement(descriptor, i)
          4 ->
            _authorString =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          5 -> time = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
          6 ->
            _time =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          7 -> text = compositeDecoder.decodeStringElement(descriptor, i)
          8 ->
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
      } catch (e: Exception) {
        throw withPath(e, descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return Annotation(
      id = id,
      extension = listOrEmpty(extension),
      author = Annotation.Author.from(authorReference, R4bString.of(authorString, _authorString)),
      time = DateTime.of(time, _time),
      text = required(Markdown.of(text, _text), "Annotation", "text"),
    )
  }

  override fun serialize(encoder: Encoder, `value`: Annotation) {
    val descriptor = this.descriptor
    val compositeEncoder = encoder.beginStructure(descriptor)
    compositeEncoder.encodeStringIfNotNull(descriptor, 0, value.id)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      1,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    when (val choice = value.author) {
      null -> {}
      is Annotation.Author.Reference -> {
        compositeEncoder.encodeSerializableElement(descriptor, 2, ReferenceSerializer, choice.value)
      }
      is Annotation.Author.String -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 3, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 4, choice.value)
      }
    }
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.time?.value?.toString())
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.time)
    compositeEncoder.encodeStringIfNotNull(descriptor, 7, value.text.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.text)
    compositeEncoder.endStructure(descriptor)
  }
}
