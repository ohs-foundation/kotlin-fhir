/*
 * Copyright 2025-2026 Open Health Stack Foundation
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

package dev.ohs.fhir.codegen

import java.io.File

/**
 * Emits `SerializerHelpers.kt`, the hand-written-style support file every generated serializer
 * leans on: the `FhirSerializer` interface and `buildDescriptor` entry point, cached primitive and
 * lazy `Element` descriptors, the `str` / `prim` / `primList` descriptor registration helpers,
 * nullable primitive list serializers, `FhirListSerializer`, `CompositeEncoder` helpers, the
 * branch-free decode helpers (`listOrEmpty`, `required`, `entryRequired`, `at`, `maxSize`,
 * `unknownIndex`), and the `withPath` helpers that build the path of a `FhirDecodingException`.
 */
object SerializerHelpersFileSpecGenerator {
  fun writeTo(outputDir: File, serializersPackageName: String) {
    val modelPackageName = serializersPackageName.substringBeforeLast('.')
    val packagePath = serializersPackageName.replace('.', '/')
    val target = File(outputDir, "$packagePath/SerializerHelpers.kt")
    target.parentFile.mkdirs()
    target.writeText(
      """
@file:Suppress("RedundantVisibilityModifier")
@file:OptIn(ExperimentalSerializationApi::class)

package $serializersPackageName

import $modelPackageName.Element
import $modelPackageName.ExtensibleEnumeration
import $modelPackageName.FhirDecodingException
import kotlin.Boolean
import kotlin.Exception
import kotlin.IllegalArgumentException
import kotlin.IllegalStateException
import kotlin.Int
import kotlin.String
import kotlin.collections.ArrayList
import kotlin.collections.List
import kotlin.jvm.JvmField
import kotlin.jvm.JvmName
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.nullable
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.descriptors.listSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.CompositeEncoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder

/**
 * Common supertype of all generated streaming serializers. [buildDescriptor] registers the flat
 * wire-shape elements on a [ClassSerialDescriptorBuilder]; keeping it as a virtual method (rather
 * than a per-serializer lambda) avoids an `invokedynamic` site and bootstrap entry in every
 * generated serializer class.
 */
internal interface FhirSerializer<T> : KSerializer<T> {
  public fun buildDescriptor(b: ClassSerialDescriptorBuilder)
}

/** Builds the class descriptor for a non-resource [FhirSerializer]. */
internal fun buildDescriptor(serialName: String, serializer: FhirSerializer<*>): SerialDescriptor =
  buildClassSerialDescriptor(serialName) { serializer.buildDescriptor(this) }

@JvmField internal val stringDescriptor: SerialDescriptor = String.serializer().descriptor

@JvmField internal val booleanDescriptor: SerialDescriptor = Boolean.serializer().descriptor

@JvmField internal val intDescriptor: SerialDescriptor = Int.serializer().descriptor

@JvmField
internal val booleanNullableListSerializer: KSerializer<List<Boolean?>> =
  ListSerializer(Boolean.serializer().nullable)

@JvmField
internal val intNullableListSerializer: KSerializer<List<Int?>> =
  ListSerializer(Int.serializer().nullable)

@JvmField
internal val stringNullableListSerializer: KSerializer<List<String?>> =
  ListSerializer(String.serializer().nullable)

/**
 * Descriptor of the `_field` companion `Element` carrying id/extensions for a primitive. Resolved
 * lazily so that referencing it from a serializer's initializer never triggers `ElementSerializer`
 * class initialization (which would recurse into `ExtensionSerializer` and back). Nothing in this
 * file's own initializer may read through it either: `ElementSerializer`'s initializer calls back
 * into this file (`buildDescriptor`, `str`), so eagerly resolving it here would create a two-way
 * class-initialization cycle.
 */
@JvmField
internal val lazyElementDescriptor: SerialDescriptor =
  lazyDescriptor(LazyDescriptorId.ElementSerializer)

/**
 * Descriptor of the `_field` companion list (`List<Element?>`) for a repeating primitive. The
 * element descriptor is deliberately NOT wrapped with `.nullable`: that wrapper reads
 * `serialName` / `isNullable` from the delegate eagerly, which would resolve `ElementSerializer`
 * during this file's initialization. kotlinx-json never inspects nested list-element nullability,
 * so the non-nullable element descriptor is wire-equivalent (and matches what cyclic references
 * always used).
 */
@JvmField
internal val lazyElementListDescriptor: SerialDescriptor =
  listSerialDescriptor(lazyElementDescriptor)

internal fun ClassSerialDescriptorBuilder.optionalElement(
  elementName: String,
  descriptor: SerialDescriptor,
) {
  element(elementName, descriptor, isOptional = true)
}

internal fun ClassSerialDescriptorBuilder.str(elementName: String) {
  element(elementName, stringDescriptor, isOptional = true)
}

/** Registers `name` (with [valueDescriptor]) and its `_name` companion `Element` slot. */
internal fun ClassSerialDescriptorBuilder.prim(elementName: String, valueDescriptor: SerialDescriptor) {
  element(elementName, valueDescriptor, isOptional = true)
  element("_" + elementName, lazyElementDescriptor, isOptional = true)
}

internal fun ClassSerialDescriptorBuilder.strPrim(elementName: String) {
  prim(elementName, stringDescriptor)
}

internal fun ClassSerialDescriptorBuilder.boolPrim(elementName: String) {
  prim(elementName, booleanDescriptor)
}

internal fun ClassSerialDescriptorBuilder.intPrim(elementName: String) {
  prim(elementName, intDescriptor)
}

/** Registers a repeating primitive: `name` (with [valueListDescriptor]) and its `_name` list. */
internal fun ClassSerialDescriptorBuilder.primList(
  elementName: String,
  valueListDescriptor: SerialDescriptor,
) {
  element(elementName, valueListDescriptor, isOptional = true)
  element("_" + elementName, lazyElementListDescriptor, isOptional = true)
}

internal fun ClassSerialDescriptorBuilder.strPrimList(elementName: String) {
  primList(elementName, stringNullableListSerializer.descriptor)
}

internal fun ClassSerialDescriptorBuilder.boolPrimList(elementName: String) {
  primList(elementName, booleanNullableListSerializer.descriptor)
}

internal fun ClassSerialDescriptorBuilder.intPrimList(elementName: String) {
  primList(elementName, intNullableListSerializer.descriptor)
}

// ── Decode-side helpers ─────────────────────────────────────────────────────────────────────────
//
// These exist so that the generated `return Model(...)` expression contains no branches: a branch
// evaluated while earlier constructor arguments sit on the operand stack forces the JVM to emit a
// `full_frame` stack-map entry listing every local of the (very large) deserialize method.

internal fun <T> listOrEmpty(list: List<T>?): List<T> = list ?: emptyList()

internal fun <T : Any> required(value: T?, model: String, name: String): T =
  value
    ?: throw FhirDecodingException("Missing required property '${'$'}name' on ${'$'}model", null)
      .prepend(".${'$'}name")

internal fun <T : Any> entryRequired(value: T?, model: String, name: String, index: Int): T =
  value
    ?: throw FhirDecodingException(
        "An entry of '${'$'}name' on ${'$'}model has neither a value nor an id/extension",
        null,
      )
      .prepend(".${'$'}name[${'$'}index]")

internal fun <T> at(list: List<T>?, index: Int): T? = list?.getOrNull(index)

/** Thrown from the decode loop's `else` branch; shared so no serializer carries its own message. */
internal fun unknownIndex(descriptor: SerialDescriptor, index: Int): Nothing =
  throw SerializationException(
    "Unexpected index decoding ${'$'}{descriptor.serialName}: ${'$'}index"
  )

internal fun maxSize(a: List<*>?, b: List<*>?): Int = maxOf(a?.size ?: 0, b?.size ?: 0)

// ── Decode errors ───────────────────────────────────────────────────────────────────────────────
//
// A generated `deserialize` catches what the decoding of one element throws and rethrows what
// `withPath` returns, so the path of a `FhirDecodingException` is built only when decoding fails.

/**
 * Returns the exception to throw for [e], thrown while decoding at [segment] (`.name` or `[index]`):
 * a [FhirDecodingException] gets [segment] in front of its path, an invalid value becomes a
 * [FhirDecodingException] at [segment], and any other exception is returned as it is.
 */
internal fun withPath(e: Exception, segment: String): Exception =
  when {
    e is FhirDecodingException -> e.prepend(segment)
    isInvalidValue(e) -> FhirDecodingException(e.message, e).prepend(segment)
    else -> e
  }

/** [withPath] for the element at [index] of [descriptor]. */
internal fun withPath(e: Exception, descriptor: SerialDescriptor, index: Int): Exception =
  if (e is FhirDecodingException || isInvalidValue(e)) {
    withPath(e, "." + descriptor.getElementName(index))
  } else {
    e
  }

/** [withPath] for the entry at [index] of the repeating element [name]. */
internal fun withPath(e: Exception, name: String, index: Int): Exception =
  withPath(e, ".${'$'}name[${'$'}index]")

/**
 * Whether [e] is what the conversion of a wire value throws (`fromString`, `fromCode`, `toLong`,
 * `parse`) and not an exception of the format.
 */
private fun isInvalidValue(e: Exception): Boolean =
  e !is SerializationException && (e is IllegalArgumentException || e is IllegalStateException)

/**
 * Serializes a list as [ListSerializer] does; when decoding JSON, a [FhirDecodingException] gets
 * the index of the entry that failed.
 */
internal class FhirListSerializer<T>(private val entrySerializer: KSerializer<T>) :
  KSerializer<List<T>> {
  private val listSerializer: KSerializer<List<T>> = ListSerializer(entrySerializer)

  override val descriptor: SerialDescriptor = listSerializer.descriptor

  override fun serialize(encoder: Encoder, value: List<T>) {
    listSerializer.serialize(encoder, value)
  }

  override fun deserialize(decoder: Decoder): List<T> {
    // Other formats keep `ListSerializer`'s own decoding.
    if (decoder !is JsonDecoder) return listSerializer.deserialize(decoder)
    val descriptor = descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    val list = ArrayList<T>()
    while (true) {
      val index = compositeDecoder.decodeElementIndex(descriptor)
      if (index == CompositeDecoder.DECODE_DONE) break
      try {
        list.add(compositeDecoder.decodeSerializableElement(descriptor, index, entrySerializer))
      } catch (e: Exception) {
        throw withPath(e, "[${'$'}index]")
      }
    }
    compositeDecoder.endStructure(descriptor)
    return list
  }
}

// ── Encode-side helpers ─────────────────────────────────────────────────────────────────────────

internal fun CompositeEncoder.encodeStringIfNotNull(
  descriptor: SerialDescriptor,
  index: Int,
  value: String?,
) {
  if (value != null) encodeStringElement(descriptor, index, value)
}

internal fun CompositeEncoder.encodeBooleanIfNotNull(
  descriptor: SerialDescriptor,
  index: Int,
  value: Boolean?,
) {
  if (value != null) encodeBooleanElement(descriptor, index, value)
}

internal fun CompositeEncoder.encodeIntIfNotNull(
  descriptor: SerialDescriptor,
  index: Int,
  value: Int?,
) {
  if (value != null) encodeIntElement(descriptor, index, value)
}

internal fun <T : Any> CompositeEncoder.encodeSerializableIfNotNull(
  descriptor: SerialDescriptor,
  index: Int,
  serializer: SerializationStrategy<T>,
  value: T?,
) {
  if (value != null) encodeSerializableElement(descriptor, index, serializer, value)
}

internal fun <T> CompositeEncoder.encodeListIfNotEmpty(
  descriptor: SerialDescriptor,
  index: Int,
  serializer: SerializationStrategy<List<T>>,
  values: List<T>,
) {
  if (!values.isEmpty()) encodeSerializableElement(descriptor, index, serializer, values)
}

internal fun CompositeEncoder.encodeElementIfNotNull(
  descriptor: SerialDescriptor,
  index: Int,
  element: Element?,
) {
  if (element != null && (element.id != null || element.extension.isNotEmpty())) {
    encodeSerializableElement(
      descriptor,
      index,
      ElementSerializer,
      Element(element.id, element.extension),
    )
  }
}

internal fun CompositeEncoder.encodeElementIfNotNull(
  descriptor: SerialDescriptor,
  index: Int,
  element: ExtensibleEnumeration<*>?,
) {
  val e = element?.toElement()
  if (e != null) {
    encodeSerializableElement(descriptor, index, ElementSerializer, e)
  }
}

internal fun <T : Any> CompositeEncoder.encodeNullableListIfNotNull(
  descriptor: SerialDescriptor,
  index: Int,
  serializer: SerializationStrategy<List<T?>>,
  values: List<T?>,
) {
  if (values.any { it != null }) {
    encodeSerializableElement(descriptor, index, serializer, values)
  }
}

internal fun CompositeEncoder.encodePrimitiveElementList(
  descriptor: SerialDescriptor,
  index: Int,
  elements: List<Element>,
) {
  if (elements.any { it.id != null || it.extension.isNotEmpty() }) {
    encodeSerializableElement(
      descriptor,
      index,
      ElementSerializer.nullableListSerializer,
      elements.map {
        if (it.id != null || it.extension.isNotEmpty()) Element(it.id, it.extension) else null
      },
    )
  }
}

@JvmName("encodeExtensiblePrimitiveElementList")
internal fun CompositeEncoder.encodePrimitiveElementList(
  descriptor: SerialDescriptor,
  index: Int,
  elements: List<ExtensibleEnumeration<*>>,
) {
  if (elements.any { it.id != null || it.extension.isNotEmpty() }) {
    encodeSerializableElement(
      descriptor,
      index,
      ElementSerializer.nullableListSerializer,
      elements.map { it.toElement() },
    )
  }
}
"""
        .trimStart()
    )
  }
}
