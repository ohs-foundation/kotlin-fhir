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

import dev.ohs.fhir.model.r4b.Boolean as R4bBoolean
import dev.ohs.fhir.model.r4b.Canonical
import dev.ohs.fhir.model.r4b.Code
import dev.ohs.fhir.model.r4b.CodeableConcept
import dev.ohs.fhir.model.r4b.Coding
import dev.ohs.fhir.model.r4b.ContactDetail
import dev.ohs.fhir.model.r4b.DateTime
import dev.ohs.fhir.model.r4b.Element
import dev.ohs.fhir.model.r4b.ElementDefinition
import dev.ohs.fhir.model.r4b.Enumeration
import dev.ohs.fhir.model.r4b.Extension
import dev.ohs.fhir.model.r4b.FhirDateTime
import dev.ohs.fhir.model.r4b.FhirResourceSerializer
import dev.ohs.fhir.model.r4b.Id
import dev.ohs.fhir.model.r4b.Identifier
import dev.ohs.fhir.model.r4b.Markdown
import dev.ohs.fhir.model.r4b.Meta
import dev.ohs.fhir.model.r4b.Narrative
import dev.ohs.fhir.model.r4b.Resource
import dev.ohs.fhir.model.r4b.ResourcePolymorphicSerializer
import dev.ohs.fhir.model.r4b.String as R4bString
import dev.ohs.fhir.model.r4b.StructureDefinition
import dev.ohs.fhir.model.r4b.Uri
import dev.ohs.fhir.model.r4b.UsageContext
import dev.ohs.fhir.model.r4b.terminologies.ExtensionContextType
import dev.ohs.fhir.model.r4b.terminologies.FHIRVersion
import dev.ohs.fhir.model.r4b.terminologies.PublicationStatus
import dev.ohs.fhir.model.r4b.terminologies.StructureDefinitionKind
import dev.ohs.fhir.model.r4b.terminologies.TypeDerivationRule
import kotlin.Boolean as KotlinBoolean
import kotlin.Exception
import kotlin.Int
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
import kotlinx.serialization.encoding.CompositeEncoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object StructureDefinitionMappingSerializer : FhirSerializer<StructureDefinition.Mapping> {
  override val descriptor: SerialDescriptor = buildDescriptor("Mapping", this)

  @JvmField
  internal val listSerializer: KSerializer<List<StructureDefinition.Mapping>> =
    FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("identity")
    b.strPrim("uri")
    b.strPrim("name")
    b.strPrim("comment")
  }

  override fun deserialize(decoder: Decoder): StructureDefinition.Mapping {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var identity: KotlinString? = null
    var _identity: Element? = null
    var uri: KotlinString? = null
    var _uri: Element? = null
    var name: KotlinString? = null
    var _name: Element? = null
    var comment: KotlinString? = null
    var _comment: Element? = null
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
          3 -> identity = compositeDecoder.decodeStringElement(descriptor, i)
          4 ->
            _identity =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          5 -> uri = compositeDecoder.decodeStringElement(descriptor, i)
          6 ->
            _uri =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          7 -> name = compositeDecoder.decodeStringElement(descriptor, i)
          8 ->
            _name =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          9 -> comment = compositeDecoder.decodeStringElement(descriptor, i)
          10 ->
            _comment =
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
    return StructureDefinition.Mapping(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      identity = required(Id.of(identity, _identity), "StructureDefinition.Mapping", "identity"),
      uri = Uri.of(uri, _uri),
      name = R4bString.of(name, _name),
      comment = R4bString.of(comment, _comment),
    )
  }

  override fun serialize(encoder: Encoder, `value`: StructureDefinition.Mapping) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.identity.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.identity)
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.uri?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.uri)
    compositeEncoder.encodeStringIfNotNull(descriptor, 7, value.name?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.name)
    compositeEncoder.encodeStringIfNotNull(descriptor, 9, value.comment?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 10, value.comment)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object StructureDefinitionContextSerializer : FhirSerializer<StructureDefinition.Context> {
  override val descriptor: SerialDescriptor = buildDescriptor("Context", this)

  @JvmField
  internal val listSerializer: KSerializer<List<StructureDefinition.Context>> =
    FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("type")
    b.strPrim("expression")
  }

  override fun deserialize(decoder: Decoder): StructureDefinition.Context {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var type: ExtensionContextType? = null
    var _type: Element? = null
    var expression: KotlinString? = null
    var _expression: Element? = null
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
            type =
              ExtensionContextType.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
          4 ->
            _type =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          5 -> expression = compositeDecoder.decodeStringElement(descriptor, i)
          6 ->
            _expression =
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
    return StructureDefinition.Context(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      type = required(Enumeration.of(type, _type), "StructureDefinition.Context", "type"),
      expression =
        required(
          R4bString.of(expression, _expression),
          "StructureDefinition.Context",
          "expression",
        ),
    )
  }

  override fun serialize(encoder: Encoder, `value`: StructureDefinition.Context) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.type.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.type)
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.expression.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.expression)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object StructureDefinitionSnapshotSerializer :
  FhirSerializer<StructureDefinition.Snapshot> {
  override val descriptor: SerialDescriptor = buildDescriptor("Snapshot", this)

  @JvmField
  internal val listSerializer: KSerializer<List<StructureDefinition.Snapshot>> =
    FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("element", ElementDefinitionSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): StructureDefinition.Snapshot {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var element: List<ElementDefinition>? = null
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
            element =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementDefinitionSerializer.listSerializer,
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
    return StructureDefinition.Snapshot(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      element = listOrEmpty(element),
    )
  }

  override fun serialize(encoder: Encoder, `value`: StructureDefinition.Snapshot) {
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
      ElementDefinitionSerializer.listSerializer,
      value.element,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object StructureDefinitionDifferentialSerializer :
  FhirSerializer<StructureDefinition.Differential> {
  override val descriptor: SerialDescriptor = buildDescriptor("Differential", this)

  @JvmField
  internal val listSerializer: KSerializer<List<StructureDefinition.Differential>> =
    FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("element", ElementDefinitionSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): StructureDefinition.Differential {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var element: List<ElementDefinition>? = null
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
            element =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementDefinitionSerializer.listSerializer,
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
    return StructureDefinition.Differential(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      element = listOrEmpty(element),
    )
  }

  override fun serialize(encoder: Encoder, `value`: StructureDefinition.Differential) {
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
      ElementDefinitionSerializer.listSerializer,
      value.element,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object StructureDefinitionSerializer : FhirResourceSerializer<StructureDefinition> {
  override val descriptor: SerialDescriptor = buildResourceDescriptor("StructureDefinition")

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("meta", MetaSerializer.descriptor)
    b.strPrim("implicitRules")
    b.strPrim("language")
    b.optionalElement("text", NarrativeSerializer.descriptor)
    b.optionalElement(
      "contained",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.ResourcePolymorphicSerializer)),
    )
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("url")
    b.optionalElement("identifier", IdentifierSerializer.listSerializer.descriptor)
    b.strPrim("version")
    b.strPrim("name")
    b.strPrim("title")
    b.strPrim("status")
    b.boolPrim("experimental")
    b.strPrim("date")
    b.strPrim("publisher")
    b.optionalElement("contact", ContactDetailSerializer.listSerializer.descriptor)
    b.strPrim("description")
    b.optionalElement("useContext", UsageContextSerializer.listSerializer.descriptor)
    b.optionalElement("jurisdiction", CodeableConceptSerializer.listSerializer.descriptor)
    b.strPrim("purpose")
    b.strPrim("copyright")
    b.optionalElement("keyword", CodingSerializer.listSerializer.descriptor)
    b.strPrim("fhirVersion")
    b.optionalElement("mapping", StructureDefinitionMappingSerializer.listSerializer.descriptor)
    b.strPrim("kind")
    b.boolPrim("abstract")
    b.optionalElement("context", StructureDefinitionContextSerializer.listSerializer.descriptor)
    b.strPrimList("contextInvariant")
    b.strPrim("type")
    b.strPrim("baseDefinition")
    b.strPrim("derivation")
    b.optionalElement("snapshot", StructureDefinitionSnapshotSerializer.descriptor)
    b.optionalElement("differential", StructureDefinitionDifferentialSerializer.descriptor)
  }

  override fun deserializeInternal(
    compositeDecoder: CompositeDecoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
  ): StructureDefinition {
    var id: KotlinString? = null
    var meta: Meta? = null
    var implicitRules: KotlinString? = null
    var _implicitRules: Element? = null
    var language: KotlinString? = null
    var _language: Element? = null
    var text: Narrative? = null
    var contained: List<Resource>? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var url: KotlinString? = null
    var _url: Element? = null
    var identifier: List<Identifier>? = null
    var version: KotlinString? = null
    var _version: Element? = null
    var name: KotlinString? = null
    var _name: Element? = null
    var title: KotlinString? = null
    var _title: Element? = null
    var status: PublicationStatus? = null
    var _status: Element? = null
    var experimental: KotlinBoolean? = null
    var _experimental: Element? = null
    var date: FhirDateTime? = null
    var _date: Element? = null
    var publisher: KotlinString? = null
    var _publisher: Element? = null
    var contact: List<ContactDetail>? = null
    var description: KotlinString? = null
    var _description: Element? = null
    var useContext: List<UsageContext>? = null
    var jurisdiction: List<CodeableConcept>? = null
    var purpose: KotlinString? = null
    var _purpose: Element? = null
    var copyright: KotlinString? = null
    var _copyright: Element? = null
    var keyword: List<Coding>? = null
    var fhirVersion: FHIRVersion? = null
    var _fhirVersion: Element? = null
    var mapping: List<StructureDefinition.Mapping>? = null
    var kind: StructureDefinitionKind? = null
    var _kind: Element? = null
    var `abstract`: KotlinBoolean? = null
    var _abstract: Element? = null
    var context: List<StructureDefinition.Context>? = null
    var contextInvariant: List<KotlinString?>? = null
    var _contextInvariant: List<Element?>? = null
    var type: KotlinString? = null
    var _type: Element? = null
    var baseDefinition: KotlinString? = null
    var _baseDefinition: Element? = null
    var derivation: TypeDerivationRule? = null
    var _derivation: Element? = null
    var snapshot: StructureDefinition.Snapshot? = null
    var differential: StructureDefinition.Differential? = null
    while (true) {
      val i = compositeDecoder.decodeElementIndex(descriptor)
      if (i == CompositeDecoder.DECODE_DONE) break
      try {
        when (i - descriptorOffset) {
          -1 -> compositeDecoder.decodeStringElement(descriptor, i)
          0 -> id = compositeDecoder.decodeStringElement(descriptor, i)
          1 ->
            meta =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                MetaSerializer,
                null,
              )
          2 -> implicitRules = compositeDecoder.decodeStringElement(descriptor, i)
          3 ->
            _implicitRules =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          4 -> language = compositeDecoder.decodeStringElement(descriptor, i)
          5 ->
            _language =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          6 ->
            text =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                NarrativeSerializer,
                null,
              )
          7 ->
            contained =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ResourcePolymorphicSerializer.listSerializer,
                null,
              )
          8 ->
            extension =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ExtensionSerializer.listSerializer,
                null,
              )
          9 ->
            modifierExtension =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ExtensionSerializer.listSerializer,
                null,
              )
          10 -> url = compositeDecoder.decodeStringElement(descriptor, i)
          11 ->
            _url =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          12 ->
            identifier =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                IdentifierSerializer.listSerializer,
                null,
              )
          13 -> version = compositeDecoder.decodeStringElement(descriptor, i)
          14 ->
            _version =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          15 -> name = compositeDecoder.decodeStringElement(descriptor, i)
          16 ->
            _name =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          17 -> title = compositeDecoder.decodeStringElement(descriptor, i)
          18 ->
            _title =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          19 ->
            status = PublicationStatus.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
          20 ->
            _status =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          21 -> experimental = compositeDecoder.decodeBooleanElement(descriptor, i)
          22 ->
            _experimental =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          23 -> date = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
          24 ->
            _date =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          25 -> publisher = compositeDecoder.decodeStringElement(descriptor, i)
          26 ->
            _publisher =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          27 ->
            contact =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ContactDetailSerializer.listSerializer,
                null,
              )
          28 -> description = compositeDecoder.decodeStringElement(descriptor, i)
          29 ->
            _description =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          30 ->
            useContext =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                UsageContextSerializer.listSerializer,
                null,
              )
          31 ->
            jurisdiction =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer.listSerializer,
                null,
              )
          32 -> purpose = compositeDecoder.decodeStringElement(descriptor, i)
          33 ->
            _purpose =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          34 -> copyright = compositeDecoder.decodeStringElement(descriptor, i)
          35 ->
            _copyright =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          36 ->
            keyword =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodingSerializer.listSerializer,
                null,
              )
          37 ->
            fhirVersion = FHIRVersion.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
          38 ->
            _fhirVersion =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          39 ->
            mapping =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                StructureDefinitionMappingSerializer.listSerializer,
                null,
              )
          40 ->
            kind =
              StructureDefinitionKind.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
          41 ->
            _kind =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          42 -> `abstract` = compositeDecoder.decodeBooleanElement(descriptor, i)
          43 ->
            _abstract =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          44 ->
            context =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                StructureDefinitionContextSerializer.listSerializer,
                null,
              )
          45 ->
            contextInvariant =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                stringNullableListSerializer,
                null,
              )
          46 ->
            _contextInvariant =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer.nullableListSerializer,
                null,
              )
          47 -> type = compositeDecoder.decodeStringElement(descriptor, i)
          48 ->
            _type =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          49 -> baseDefinition = compositeDecoder.decodeStringElement(descriptor, i)
          50 ->
            _baseDefinition =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          51 ->
            derivation =
              TypeDerivationRule.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
          52 ->
            _derivation =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          53 ->
            snapshot =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                StructureDefinitionSnapshotSerializer,
                null,
              )
          54 ->
            differential =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                StructureDefinitionDifferentialSerializer,
                null,
              )
          else -> unknownIndex(descriptor, i)
        }
      } catch (e: Exception) {
        throw withPath(e, descriptor, i)
      }
    }
    val contextInvariant_ =
      List(maxSize(contextInvariant, _contextInvariant)) { index ->
        entryRequired(
          R4bString.of(at(contextInvariant, index), at(_contextInvariant, index)),
          "StructureDefinition",
          "contextInvariant",
          index,
        )
      }
    return StructureDefinition(
      id = id,
      meta = meta,
      implicitRules = Uri.of(implicitRules, _implicitRules),
      language = Code.of(language, _language),
      text = text,
      contained = listOrEmpty(contained),
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      url = required(Uri.of(url, _url), "StructureDefinition", "url"),
      identifier = listOrEmpty(identifier),
      version = R4bString.of(version, _version),
      name = required(R4bString.of(name, _name), "StructureDefinition", "name"),
      title = R4bString.of(title, _title),
      status = required(Enumeration.of(status, _status), "StructureDefinition", "status"),
      experimental = R4bBoolean.of(experimental, _experimental),
      date = DateTime.of(date, _date),
      publisher = R4bString.of(publisher, _publisher),
      contact = listOrEmpty(contact),
      description = Markdown.of(description, _description),
      useContext = listOrEmpty(useContext),
      jurisdiction = listOrEmpty(jurisdiction),
      purpose = Markdown.of(purpose, _purpose),
      copyright = Markdown.of(copyright, _copyright),
      keyword = listOrEmpty(keyword),
      fhirVersion = Enumeration.of(fhirVersion, _fhirVersion),
      mapping = listOrEmpty(mapping),
      kind = required(Enumeration.of(kind, _kind), "StructureDefinition", "kind"),
      `abstract` =
        required(R4bBoolean.of(`abstract`, _abstract), "StructureDefinition", "abstract"),
      context = listOrEmpty(context),
      contextInvariant = contextInvariant_,
      type = required(Uri.of(type, _type), "StructureDefinition", "type"),
      baseDefinition = Canonical.of(baseDefinition, _baseDefinition),
      derivation = Enumeration.of(derivation, _derivation),
      snapshot = snapshot,
      differential = differential,
    )
  }

  override fun serializeInternal(
    compositeEncoder: CompositeEncoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
    `value`: StructureDefinition,
  ) {
    compositeEncoder.encodeStringIfNotNull(descriptor, 0 + descriptorOffset, value.id)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      1 + descriptorOffset,
      MetaSerializer,
      value.meta,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      2 + descriptorOffset,
      value.implicitRules?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 3 + descriptorOffset, value.implicitRules)
    compositeEncoder.encodeStringIfNotNull(descriptor, 4 + descriptorOffset, value.language?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5 + descriptorOffset, value.language)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6 + descriptorOffset,
      NarrativeSerializer,
      value.text,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      7 + descriptorOffset,
      ResourcePolymorphicSerializer.listSerializer,
      value.contained,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      8 + descriptorOffset,
      ExtensionSerializer.listSerializer,
      value.extension,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9 + descriptorOffset,
      ExtensionSerializer.listSerializer,
      value.modifierExtension,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 10 + descriptorOffset, value.url.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 11 + descriptorOffset, value.url)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12 + descriptorOffset,
      IdentifierSerializer.listSerializer,
      value.identifier,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 13 + descriptorOffset, value.version?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 14 + descriptorOffset, value.version)
    compositeEncoder.encodeStringIfNotNull(descriptor, 15 + descriptorOffset, value.name.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 16 + descriptorOffset, value.name)
    compositeEncoder.encodeStringIfNotNull(descriptor, 17 + descriptorOffset, value.title?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 18 + descriptorOffset, value.title)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      19 + descriptorOffset,
      value.status.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 20 + descriptorOffset, value.status)
    compositeEncoder.encodeBooleanIfNotNull(
      descriptor,
      21 + descriptorOffset,
      value.experimental?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 22 + descriptorOffset, value.experimental)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      23 + descriptorOffset,
      value.date?.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 24 + descriptorOffset, value.date)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      25 + descriptorOffset,
      value.publisher?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 26 + descriptorOffset, value.publisher)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      27 + descriptorOffset,
      ContactDetailSerializer.listSerializer,
      value.contact,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      28 + descriptorOffset,
      value.description?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 29 + descriptorOffset, value.description)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      30 + descriptorOffset,
      UsageContextSerializer.listSerializer,
      value.useContext,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      31 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.jurisdiction,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 32 + descriptorOffset, value.purpose?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 33 + descriptorOffset, value.purpose)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      34 + descriptorOffset,
      value.copyright?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 35 + descriptorOffset, value.copyright)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      36 + descriptorOffset,
      CodingSerializer.listSerializer,
      value.keyword,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      37 + descriptorOffset,
      value.fhirVersion?.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 38 + descriptorOffset, value.fhirVersion)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      39 + descriptorOffset,
      StructureDefinitionMappingSerializer.listSerializer,
      value.mapping,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      40 + descriptorOffset,
      value.kind.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 41 + descriptorOffset, value.kind)
    compositeEncoder.encodeBooleanIfNotNull(
      descriptor,
      42 + descriptorOffset,
      value.`abstract`.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 43 + descriptorOffset, value.`abstract`)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      44 + descriptorOffset,
      StructureDefinitionContextSerializer.listSerializer,
      value.context,
    )
    if (!value.contextInvariant.isEmpty()) {
      compositeEncoder.encodeNullableListIfNotNull(
        descriptor,
        45 + descriptorOffset,
        stringNullableListSerializer,
        value.contextInvariant.map { it.value },
      )
      compositeEncoder.encodePrimitiveElementList(
        descriptor,
        46 + descriptorOffset,
        value.contextInvariant,
      )
    }
    compositeEncoder.encodeStringIfNotNull(descriptor, 47 + descriptorOffset, value.type.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 48 + descriptorOffset, value.type)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      49 + descriptorOffset,
      value.baseDefinition?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 50 + descriptorOffset, value.baseDefinition)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      51 + descriptorOffset,
      value.derivation?.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 52 + descriptorOffset, value.derivation)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      53 + descriptorOffset,
      StructureDefinitionSnapshotSerializer,
      value.snapshot,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      54 + descriptorOffset,
      StructureDefinitionDifferentialSerializer,
      value.differential,
    )
  }
}
