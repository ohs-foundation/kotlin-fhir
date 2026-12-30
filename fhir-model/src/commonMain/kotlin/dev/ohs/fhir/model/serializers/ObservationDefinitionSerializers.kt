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
import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CodeableReference
import dev.ohs.fhir.model.Coding
import dev.ohs.fhir.model.ContactDetail
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.FhirDate
import dev.ohs.fhir.model.FhirDateTime
import dev.ohs.fhir.model.FhirResourceSerializer
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.Meta
import dev.ohs.fhir.model.Narrative
import dev.ohs.fhir.model.ObservationDefinition
import dev.ohs.fhir.model.Period
import dev.ohs.fhir.model.Range
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.Resource
import dev.ohs.fhir.model.ResourcePolymorphicSerializer
import dev.ohs.fhir.model.String as ModelString
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.UsageContext
import dev.ohs.fhir.model.terminologies.AdministrativeGender
import dev.ohs.fhir.model.terminologies.ObservationDataType
import dev.ohs.fhir.model.terminologies.ObservationRangeCategory
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Boolean as KotlinBoolean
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
import kotlinx.serialization.encoding.CompositeEncoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

internal object ObservationDefinitionQualifiedValueSerializer :
  FhirSerializer<ObservationDefinition.QualifiedValue> {
  override val descriptor: SerialDescriptor = buildDescriptor("QualifiedValue", this)

  @JvmField
  internal val listSerializer: KSerializer<List<ObservationDefinition.QualifiedValue>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("context", CodeableConceptSerializer.descriptor)
    b.optionalElement("appliesTo", CodeableConceptSerializer.listSerializer.descriptor)
    b.strPrim("sexParameterForClinicalUse")
    b.optionalElement("age", RangeSerializer.descriptor)
    b.optionalElement("gestationalAge", RangeSerializer.descriptor)
    b.strPrim("condition")
    b.strPrim("rangeCategory")
    b.optionalElement("range", RangeSerializer.descriptor)
    b.strPrim("validCodedValueSet")
    b.strPrim("normalCodedValueSet")
    b.strPrim("abnormalCodedValueSet")
    b.strPrim("criticalCodedValueSet")
    b.optionalElement("interpretation", CodeableConceptSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): ObservationDefinition.QualifiedValue {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var context: CodeableConcept? = null
    var appliesTo: List<CodeableConcept>? = null
    var sexParameterForClinicalUse: AdministrativeGender? = null
    var _sexParameterForClinicalUse: Element? = null
    var age: Range? = null
    var gestationalAge: Range? = null
    var condition: KotlinString? = null
    var _condition: Element? = null
    var rangeCategory: ObservationRangeCategory? = null
    var _rangeCategory: Element? = null
    var range: Range? = null
    var validCodedValueSet: KotlinString? = null
    var _validCodedValueSet: Element? = null
    var normalCodedValueSet: KotlinString? = null
    var _normalCodedValueSet: Element? = null
    var abnormalCodedValueSet: KotlinString? = null
    var _abnormalCodedValueSet: Element? = null
    var criticalCodedValueSet: KotlinString? = null
    var _criticalCodedValueSet: Element? = null
    var interpretation: List<CodeableConcept>? = null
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
          context =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          appliesTo =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        5 ->
          sexParameterForClinicalUse =
            AdministrativeGender.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        6 ->
          _sexParameterForClinicalUse =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 ->
          age =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        8 ->
          gestationalAge =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        9 -> condition = compositeDecoder.decodeStringElement(descriptor, i)
        10 ->
          _condition =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        11 ->
          rangeCategory =
            ObservationRangeCategory.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        12 ->
          _rangeCategory =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        13 ->
          range =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        14 -> validCodedValueSet = compositeDecoder.decodeStringElement(descriptor, i)
        15 ->
          _validCodedValueSet =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        16 -> normalCodedValueSet = compositeDecoder.decodeStringElement(descriptor, i)
        17 ->
          _normalCodedValueSet =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        18 -> abnormalCodedValueSet = compositeDecoder.decodeStringElement(descriptor, i)
        19 ->
          _abnormalCodedValueSet =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        20 -> criticalCodedValueSet = compositeDecoder.decodeStringElement(descriptor, i)
        21 ->
          _criticalCodedValueSet =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        22 ->
          interpretation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return ObservationDefinition.QualifiedValue(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      context = context,
      appliesTo = listOrEmpty(appliesTo),
      sexParameterForClinicalUse =
        Enumeration.of(sexParameterForClinicalUse, _sexParameterForClinicalUse),
      age = age,
      gestationalAge = gestationalAge,
      condition = ModelString.of(condition, _condition),
      rangeCategory = Enumeration.of(rangeCategory, _rangeCategory),
      range = range,
      validCodedValueSet = Canonical.of(validCodedValueSet, _validCodedValueSet),
      normalCodedValueSet = Canonical.of(normalCodedValueSet, _normalCodedValueSet),
      abnormalCodedValueSet = Canonical.of(abnormalCodedValueSet, _abnormalCodedValueSet),
      criticalCodedValueSet = Canonical.of(criticalCodedValueSet, _criticalCodedValueSet),
      interpretation = listOrEmpty(interpretation),
    )
  }

  override fun serialize(encoder: Encoder, `value`: ObservationDefinition.QualifiedValue) {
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
      CodeableConceptSerializer,
      value.context,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      4,
      CodeableConceptSerializer.listSerializer,
      value.appliesTo,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      5,
      value.sexParameterForClinicalUse?.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.sexParameterForClinicalUse)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 7, RangeSerializer, value.age)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      8,
      RangeSerializer,
      value.gestationalAge,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 9, value.condition?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 10, value.condition)
    compositeEncoder.encodeStringIfNotNull(descriptor, 11, value.rangeCategory?.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 12, value.rangeCategory)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 13, RangeSerializer, value.range)
    compositeEncoder.encodeStringIfNotNull(descriptor, 14, value.validCodedValueSet?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 15, value.validCodedValueSet)
    compositeEncoder.encodeStringIfNotNull(descriptor, 16, value.normalCodedValueSet?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 17, value.normalCodedValueSet)
    compositeEncoder.encodeStringIfNotNull(descriptor, 18, value.abnormalCodedValueSet?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 19, value.abnormalCodedValueSet)
    compositeEncoder.encodeStringIfNotNull(descriptor, 20, value.criticalCodedValueSet?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 21, value.criticalCodedValueSet)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      22,
      CodeableConceptSerializer.listSerializer,
      value.interpretation,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object ObservationDefinitionComponentSerializer :
  FhirSerializer<ObservationDefinition.Component> {
  override val descriptor: SerialDescriptor = buildDescriptor("Component", this)

  @JvmField
  internal val listSerializer: KSerializer<List<ObservationDefinition.Component>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("code", CodeableConceptSerializer.descriptor)
    b.strPrimList("permittedDataType")
    b.optionalElement("permittedUnit", CodingSerializer.listSerializer.descriptor)
    b.optionalElement(
      "qualifiedValue",
      listSerialDescriptor(
        lazyDescriptor(LazyDescriptorId.ObservationDefinitionQualifiedValueSerializer)
      ),
    )
  }

  override fun deserialize(decoder: Decoder): ObservationDefinition.Component {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var code: CodeableConcept? = null
    var permittedDataType: List<KotlinString?>? = null
    var _permittedDataType: List<Element?>? = null
    var permittedUnit: List<Coding>? = null
    var qualifiedValue: List<ObservationDefinition.QualifiedValue>? = null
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
          code =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          permittedDataType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              stringNullableListSerializer,
              null,
            )
        5 ->
          _permittedDataType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer.nullableListSerializer,
              null,
            )
        6 ->
          permittedUnit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodingSerializer.listSerializer,
              null,
            )
        7 ->
          qualifiedValue =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ObservationDefinitionQualifiedValueSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    val permittedDataType_ =
      List(maxSize(permittedDataType, _permittedDataType)) { index ->
        entryRequired(
          Enumeration.of(
            at(permittedDataType, index)?.let { ObservationDataType.fromCode(it) },
            at(_permittedDataType, index),
          ),
          "ObservationDefinition.Component",
          "permittedDataType",
        )
      }
    return ObservationDefinition.Component(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      code = required(code, "ObservationDefinition.Component", "code"),
      permittedDataType = permittedDataType_,
      permittedUnit = listOrEmpty(permittedUnit),
      qualifiedValue = listOrEmpty(qualifiedValue),
    )
  }

  override fun serialize(encoder: Encoder, `value`: ObservationDefinition.Component) {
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
    compositeEncoder.encodeSerializableElement(descriptor, 3, CodeableConceptSerializer, value.code)
    if (!value.permittedDataType.isEmpty()) {
      compositeEncoder.encodeNullableListIfNotNull(
        descriptor,
        4,
        stringNullableListSerializer,
        value.permittedDataType.map { it.value?.code },
      )
      compositeEncoder.encodePrimitiveElementList(descriptor, 5, value.permittedDataType)
    }
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      6,
      CodingSerializer.listSerializer,
      value.permittedUnit,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      7,
      ObservationDefinitionQualifiedValueSerializer.listSerializer,
      value.qualifiedValue,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object ObservationDefinitionSerializer : FhirResourceSerializer<ObservationDefinition> {
  override val descriptor: SerialDescriptor = buildResourceDescriptor("ObservationDefinition")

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
    b.strPrim("versionAlgorithmString")
    b.optionalElement("versionAlgorithmCoding", CodingSerializer.descriptor)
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
    b.strPrim("copyrightLabel")
    b.strPrim("approvalDate")
    b.strPrim("lastReviewDate")
    b.optionalElement("effectivePeriod", PeriodSerializer.descriptor)
    b.strPrimList("derivedFromCanonical")
    b.strPrimList("derivedFromUri")
    b.optionalElement("subject", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("performerType", CodeableConceptSerializer.descriptor)
    b.optionalElement("category", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("code", CodeableConceptSerializer.descriptor)
    b.strPrimList("permittedDataType")
    b.boolPrim("multipleResultsAllowed")
    b.optionalElement("bodyStructure", CodeableReferenceSerializer.listSerializer.descriptor)
    b.optionalElement("method", CodeableConceptSerializer.descriptor)
    b.optionalElement("specimen", ReferenceSerializer.listSerializer.descriptor)
    b.optionalElement("deviceReference", ReferenceSerializer.descriptor)
    b.strPrim("deviceCanonical")
    b.optionalElement("supportingDevice", CodeableReferenceSerializer.listSerializer.descriptor)
    b.strPrim("preferredReportName")
    b.optionalElement("permittedUnit", CodingSerializer.listSerializer.descriptor)
    b.optionalElement(
      "qualifiedValue",
      ObservationDefinitionQualifiedValueSerializer.listSerializer.descriptor,
    )
    b.optionalElement("hasMember", ReferenceSerializer.listSerializer.descriptor)
    b.optionalElement(
      "component",
      ObservationDefinitionComponentSerializer.listSerializer.descriptor,
    )
  }

  override fun deserializeInternal(
    compositeDecoder: CompositeDecoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
  ): ObservationDefinition {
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
    var versionAlgorithmString: KotlinString? = null
    var _versionAlgorithmString: Element? = null
    var versionAlgorithmCoding: Coding? = null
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
    var copyrightLabel: KotlinString? = null
    var _copyrightLabel: Element? = null
    var approvalDate: FhirDate? = null
    var _approvalDate: Element? = null
    var lastReviewDate: FhirDate? = null
    var _lastReviewDate: Element? = null
    var effectivePeriod: Period? = null
    var derivedFromCanonical: List<KotlinString?>? = null
    var _derivedFromCanonical: List<Element?>? = null
    var derivedFromUri: List<KotlinString?>? = null
    var _derivedFromUri: List<Element?>? = null
    var subject: List<CodeableConcept>? = null
    var performerType: CodeableConcept? = null
    var category: List<CodeableConcept>? = null
    var code: CodeableConcept? = null
    var permittedDataType: List<KotlinString?>? = null
    var _permittedDataType: List<Element?>? = null
    var multipleResultsAllowed: KotlinBoolean? = null
    var _multipleResultsAllowed: Element? = null
    var bodyStructure: List<CodeableReference>? = null
    var method: CodeableConcept? = null
    var specimen: List<Reference>? = null
    var deviceReference: Reference? = null
    var deviceCanonical: KotlinString? = null
    var _deviceCanonical: Element? = null
    var supportingDevice: List<CodeableReference>? = null
    var preferredReportName: KotlinString? = null
    var _preferredReportName: Element? = null
    var permittedUnit: List<Coding>? = null
    var qualifiedValue: List<ObservationDefinition.QualifiedValue>? = null
    var hasMember: List<Reference>? = null
    var component: List<ObservationDefinition.Component>? = null
    while (true) {
      val i = compositeDecoder.decodeElementIndex(descriptor)
      if (i == CompositeDecoder.DECODE_DONE) break
      when (i - descriptorOffset) {
        -1 -> compositeDecoder.decodeStringElement(descriptor, i)
        0 -> id = compositeDecoder.decodeStringElement(descriptor, i)
        1 ->
          meta =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, MetaSerializer, null)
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
        15 -> versionAlgorithmString = compositeDecoder.decodeStringElement(descriptor, i)
        16 ->
          _versionAlgorithmString =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        17 ->
          versionAlgorithmCoding =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodingSerializer,
              null,
            )
        18 -> name = compositeDecoder.decodeStringElement(descriptor, i)
        19 ->
          _name =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        20 -> title = compositeDecoder.decodeStringElement(descriptor, i)
        21 ->
          _title =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        22 ->
          status = PublicationStatus.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        23 ->
          _status =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        24 -> experimental = compositeDecoder.decodeBooleanElement(descriptor, i)
        25 ->
          _experimental =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        26 -> date = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        27 ->
          _date =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        28 -> publisher = compositeDecoder.decodeStringElement(descriptor, i)
        29 ->
          _publisher =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        30 ->
          contact =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ContactDetailSerializer.listSerializer,
              null,
            )
        31 -> description = compositeDecoder.decodeStringElement(descriptor, i)
        32 ->
          _description =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        33 ->
          useContext =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              UsageContextSerializer.listSerializer,
              null,
            )
        34 ->
          jurisdiction =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        35 -> purpose = compositeDecoder.decodeStringElement(descriptor, i)
        36 ->
          _purpose =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        37 -> copyright = compositeDecoder.decodeStringElement(descriptor, i)
        38 ->
          _copyright =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        39 -> copyrightLabel = compositeDecoder.decodeStringElement(descriptor, i)
        40 ->
          _copyrightLabel =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        41 ->
          approvalDate = FhirDate.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        42 ->
          _approvalDate =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        43 ->
          lastReviewDate = FhirDate.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        44 ->
          _lastReviewDate =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        45 ->
          effectivePeriod =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              PeriodSerializer,
              null,
            )
        46 ->
          derivedFromCanonical =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              stringNullableListSerializer,
              null,
            )
        47 ->
          _derivedFromCanonical =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer.nullableListSerializer,
              null,
            )
        48 ->
          derivedFromUri =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              stringNullableListSerializer,
              null,
            )
        49 ->
          _derivedFromUri =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer.nullableListSerializer,
              null,
            )
        50 ->
          subject =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        51 ->
          performerType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        52 ->
          category =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        53 ->
          code =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        54 ->
          permittedDataType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              stringNullableListSerializer,
              null,
            )
        55 ->
          _permittedDataType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer.nullableListSerializer,
              null,
            )
        56 -> multipleResultsAllowed = compositeDecoder.decodeBooleanElement(descriptor, i)
        57 ->
          _multipleResultsAllowed =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        58 ->
          bodyStructure =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer.listSerializer,
              null,
            )
        59 ->
          method =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        60 ->
          specimen =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        61 ->
          deviceReference =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        62 -> deviceCanonical = compositeDecoder.decodeStringElement(descriptor, i)
        63 ->
          _deviceCanonical =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        64 ->
          supportingDevice =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer.listSerializer,
              null,
            )
        65 -> preferredReportName = compositeDecoder.decodeStringElement(descriptor, i)
        66 ->
          _preferredReportName =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        67 ->
          permittedUnit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodingSerializer.listSerializer,
              null,
            )
        68 ->
          qualifiedValue =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ObservationDefinitionQualifiedValueSerializer.listSerializer,
              null,
            )
        69 ->
          hasMember =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        70 ->
          component =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ObservationDefinitionComponentSerializer.listSerializer,
              null,
            )
        else -> unknownIndex(descriptor, i)
      }
    }
    val derivedFromCanonical_ =
      List(maxSize(derivedFromCanonical, _derivedFromCanonical)) { index ->
        entryRequired(
          Canonical.of(at(derivedFromCanonical, index), at(_derivedFromCanonical, index)),
          "ObservationDefinition",
          "derivedFromCanonical",
        )
      }
    val derivedFromUri_ =
      List(maxSize(derivedFromUri, _derivedFromUri)) { index ->
        entryRequired(
          Uri.of(at(derivedFromUri, index), at(_derivedFromUri, index)),
          "ObservationDefinition",
          "derivedFromUri",
        )
      }
    val permittedDataType_ =
      List(maxSize(permittedDataType, _permittedDataType)) { index ->
        entryRequired(
          Enumeration.of(
            at(permittedDataType, index)?.let { ObservationDataType.fromCode(it) },
            at(_permittedDataType, index),
          ),
          "ObservationDefinition",
          "permittedDataType",
        )
      }
    return ObservationDefinition(
      id = id,
      meta = meta,
      implicitRules = Uri.of(implicitRules, _implicitRules),
      language = Code.of(language, _language),
      text = text,
      contained = listOrEmpty(contained),
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      url = Uri.of(url, _url),
      identifier = listOrEmpty(identifier),
      version = ModelString.of(version, _version),
      versionAlgorithm =
        ObservationDefinition.VersionAlgorithm.from(
          ModelString.of(versionAlgorithmString, _versionAlgorithmString),
          versionAlgorithmCoding,
        ),
      name = ModelString.of(name, _name),
      title = ModelString.of(title, _title),
      status = required(Enumeration.of(status, _status), "ObservationDefinition", "status"),
      experimental = ModelBoolean.of(experimental, _experimental),
      date = DateTime.of(date, _date),
      publisher = ModelString.of(publisher, _publisher),
      contact = listOrEmpty(contact),
      description = Markdown.of(description, _description),
      useContext = listOrEmpty(useContext),
      jurisdiction = listOrEmpty(jurisdiction),
      purpose = Markdown.of(purpose, _purpose),
      copyright = Markdown.of(copyright, _copyright),
      copyrightLabel = ModelString.of(copyrightLabel, _copyrightLabel),
      approvalDate = Date.of(approvalDate, _approvalDate),
      lastReviewDate = Date.of(lastReviewDate, _lastReviewDate),
      effectivePeriod = effectivePeriod,
      derivedFromCanonical = derivedFromCanonical_,
      derivedFromUri = derivedFromUri_,
      subject = listOrEmpty(subject),
      performerType = performerType,
      category = listOrEmpty(category),
      code = required(code, "ObservationDefinition", "code"),
      permittedDataType = permittedDataType_,
      multipleResultsAllowed = ModelBoolean.of(multipleResultsAllowed, _multipleResultsAllowed),
      bodyStructure = listOrEmpty(bodyStructure),
      method = method,
      specimen = listOrEmpty(specimen),
      device =
        ObservationDefinition.Device.from(
          deviceReference,
          Canonical.of(deviceCanonical, _deviceCanonical),
        ),
      supportingDevice = listOrEmpty(supportingDevice),
      preferredReportName = ModelString.of(preferredReportName, _preferredReportName),
      permittedUnit = listOrEmpty(permittedUnit),
      qualifiedValue = listOrEmpty(qualifiedValue),
      hasMember = listOrEmpty(hasMember),
      component = listOrEmpty(component),
    )
  }

  override fun serializeInternal(
    compositeEncoder: CompositeEncoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
    `value`: ObservationDefinition,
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 10 + descriptorOffset, value.url?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 11 + descriptorOffset, value.url)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12 + descriptorOffset,
      IdentifierSerializer.listSerializer,
      value.identifier,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 13 + descriptorOffset, value.version?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 14 + descriptorOffset, value.version)
    when (val choice = value.versionAlgorithm) {
      null -> {}
      is ObservationDefinition.VersionAlgorithm.String -> {
        compositeEncoder.encodeStringIfNotNull(
          descriptor,
          15 + descriptorOffset,
          choice.value.value,
        )
        compositeEncoder.encodeElementIfNotNull(descriptor, 16 + descriptorOffset, choice.value)
      }
      is ObservationDefinition.VersionAlgorithm.Coding -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          17 + descriptorOffset,
          CodingSerializer,
          choice.value,
        )
      }
    }
    compositeEncoder.encodeStringIfNotNull(descriptor, 18 + descriptorOffset, value.name?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 19 + descriptorOffset, value.name)
    compositeEncoder.encodeStringIfNotNull(descriptor, 20 + descriptorOffset, value.title?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 21 + descriptorOffset, value.title)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      22 + descriptorOffset,
      value.status.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 23 + descriptorOffset, value.status)
    compositeEncoder.encodeBooleanIfNotNull(
      descriptor,
      24 + descriptorOffset,
      value.experimental?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 25 + descriptorOffset, value.experimental)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      26 + descriptorOffset,
      value.date?.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 27 + descriptorOffset, value.date)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      28 + descriptorOffset,
      value.publisher?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 29 + descriptorOffset, value.publisher)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      30 + descriptorOffset,
      ContactDetailSerializer.listSerializer,
      value.contact,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      31 + descriptorOffset,
      value.description?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 32 + descriptorOffset, value.description)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      33 + descriptorOffset,
      UsageContextSerializer.listSerializer,
      value.useContext,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      34 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.jurisdiction,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 35 + descriptorOffset, value.purpose?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 36 + descriptorOffset, value.purpose)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      37 + descriptorOffset,
      value.copyright?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 38 + descriptorOffset, value.copyright)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      39 + descriptorOffset,
      value.copyrightLabel?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 40 + descriptorOffset, value.copyrightLabel)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      41 + descriptorOffset,
      value.approvalDate?.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 42 + descriptorOffset, value.approvalDate)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      43 + descriptorOffset,
      value.lastReviewDate?.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 44 + descriptorOffset, value.lastReviewDate)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      45 + descriptorOffset,
      PeriodSerializer,
      value.effectivePeriod,
    )
    if (!value.derivedFromCanonical.isEmpty()) {
      compositeEncoder.encodeNullableListIfNotNull(
        descriptor,
        46 + descriptorOffset,
        stringNullableListSerializer,
        value.derivedFromCanonical.map { it.value },
      )
      compositeEncoder.encodePrimitiveElementList(
        descriptor,
        47 + descriptorOffset,
        value.derivedFromCanonical,
      )
    }
    if (!value.derivedFromUri.isEmpty()) {
      compositeEncoder.encodeNullableListIfNotNull(
        descriptor,
        48 + descriptorOffset,
        stringNullableListSerializer,
        value.derivedFromUri.map { it.value },
      )
      compositeEncoder.encodePrimitiveElementList(
        descriptor,
        49 + descriptorOffset,
        value.derivedFromUri,
      )
    }
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      50 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.subject,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      51 + descriptorOffset,
      CodeableConceptSerializer,
      value.performerType,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      52 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.category,
    )
    compositeEncoder.encodeSerializableElement(
      descriptor,
      53 + descriptorOffset,
      CodeableConceptSerializer,
      value.code,
    )
    if (!value.permittedDataType.isEmpty()) {
      compositeEncoder.encodeNullableListIfNotNull(
        descriptor,
        54 + descriptorOffset,
        stringNullableListSerializer,
        value.permittedDataType.map { it.value?.code },
      )
      compositeEncoder.encodePrimitiveElementList(
        descriptor,
        55 + descriptorOffset,
        value.permittedDataType,
      )
    }
    compositeEncoder.encodeBooleanIfNotNull(
      descriptor,
      56 + descriptorOffset,
      value.multipleResultsAllowed?.value,
    )
    compositeEncoder.encodeElementIfNotNull(
      descriptor,
      57 + descriptorOffset,
      value.multipleResultsAllowed,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      58 + descriptorOffset,
      CodeableReferenceSerializer.listSerializer,
      value.bodyStructure,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      59 + descriptorOffset,
      CodeableConceptSerializer,
      value.method,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      60 + descriptorOffset,
      ReferenceSerializer.listSerializer,
      value.specimen,
    )
    when (val choice = value.device) {
      null -> {}
      is ObservationDefinition.Device.Reference -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          61 + descriptorOffset,
          ReferenceSerializer,
          choice.value,
        )
      }
      is ObservationDefinition.Device.Canonical -> {
        compositeEncoder.encodeStringIfNotNull(
          descriptor,
          62 + descriptorOffset,
          choice.value.value,
        )
        compositeEncoder.encodeElementIfNotNull(descriptor, 63 + descriptorOffset, choice.value)
      }
    }
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      64 + descriptorOffset,
      CodeableReferenceSerializer.listSerializer,
      value.supportingDevice,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      65 + descriptorOffset,
      value.preferredReportName?.value,
    )
    compositeEncoder.encodeElementIfNotNull(
      descriptor,
      66 + descriptorOffset,
      value.preferredReportName,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      67 + descriptorOffset,
      CodingSerializer.listSerializer,
      value.permittedUnit,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      68 + descriptorOffset,
      ObservationDefinitionQualifiedValueSerializer.listSerializer,
      value.qualifiedValue,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      69 + descriptorOffset,
      ReferenceSerializer.listSerializer,
      value.hasMember,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      70 + descriptorOffset,
      ObservationDefinitionComponentSerializer.listSerializer,
      value.component,
    )
  }
}
