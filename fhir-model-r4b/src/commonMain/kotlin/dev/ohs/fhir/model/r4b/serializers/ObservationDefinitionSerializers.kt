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
import dev.ohs.fhir.model.r4b.Code
import dev.ohs.fhir.model.r4b.CodeableConcept
import dev.ohs.fhir.model.r4b.Decimal
import dev.ohs.fhir.model.r4b.Element
import dev.ohs.fhir.model.r4b.Enumeration
import dev.ohs.fhir.model.r4b.Extension
import dev.ohs.fhir.model.r4b.FhirDecimal
import dev.ohs.fhir.model.r4b.FhirResourceSerializer
import dev.ohs.fhir.model.r4b.Identifier
import dev.ohs.fhir.model.r4b.Integer
import dev.ohs.fhir.model.r4b.Meta
import dev.ohs.fhir.model.r4b.Narrative
import dev.ohs.fhir.model.r4b.ObservationDefinition
import dev.ohs.fhir.model.r4b.Range
import dev.ohs.fhir.model.r4b.Reference
import dev.ohs.fhir.model.r4b.Resource
import dev.ohs.fhir.model.r4b.ResourcePolymorphicSerializer
import dev.ohs.fhir.model.r4b.String as R4bString
import dev.ohs.fhir.model.r4b.Uri
import dev.ohs.fhir.model.r4b.terminologies.AdministrativeGender
import dev.ohs.fhir.model.r4b.terminologies.ObservationDataType
import dev.ohs.fhir.model.r4b.terminologies.ObservationRangeCategory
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

internal object ObservationDefinitionQuantitativeDetailsSerializer :
  FhirSerializer<ObservationDefinition.QuantitativeDetails> {
  override val descriptor: SerialDescriptor = buildDescriptor("QuantitativeDetails", this)

  @JvmField
  internal val listSerializer: KSerializer<List<ObservationDefinition.QuantitativeDetails>> =
    FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("customaryUnit", CodeableConceptSerializer.descriptor)
    b.optionalElement("unit", CodeableConceptSerializer.descriptor)
    b.prim("conversionFactor", FhirDecimalSerializer.descriptor)
    b.intPrim("decimalPrecision")
  }

  override fun deserialize(decoder: Decoder): ObservationDefinition.QuantitativeDetails {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var customaryUnit: CodeableConcept? = null
    var unit: CodeableConcept? = null
    var conversionFactor: FhirDecimal? = null
    var _conversionFactor: Element? = null
    var decimalPrecision: Int? = null
    var _decimalPrecision: Element? = null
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
            customaryUnit =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          4 ->
            unit =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          5 ->
            conversionFactor =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                FhirDecimalSerializer,
                null,
              )
          6 ->
            _conversionFactor =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          7 -> decimalPrecision = compositeDecoder.decodeIntElement(descriptor, i)
          8 ->
            _decimalPrecision =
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
    return ObservationDefinition.QuantitativeDetails(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      customaryUnit = customaryUnit,
      unit = unit,
      conversionFactor = Decimal.of(conversionFactor, _conversionFactor),
      decimalPrecision = Integer.of(decimalPrecision, _decimalPrecision),
    )
  }

  override fun serialize(encoder: Encoder, `value`: ObservationDefinition.QuantitativeDetails) {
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
      value.customaryUnit,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.unit,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      5,
      FhirDecimalSerializer,
      value.conversionFactor?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.conversionFactor)
    compositeEncoder.encodeIntIfNotNull(descriptor, 7, value.decimalPrecision?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.decimalPrecision)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object ObservationDefinitionQualifiedIntervalSerializer :
  FhirSerializer<ObservationDefinition.QualifiedInterval> {
  override val descriptor: SerialDescriptor = buildDescriptor("QualifiedInterval", this)

  @JvmField
  internal val listSerializer: KSerializer<List<ObservationDefinition.QualifiedInterval>> =
    FhirListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("category")
    b.optionalElement("range", RangeSerializer.descriptor)
    b.optionalElement("context", CodeableConceptSerializer.descriptor)
    b.optionalElement("appliesTo", CodeableConceptSerializer.listSerializer.descriptor)
    b.strPrim("gender")
    b.optionalElement("age", RangeSerializer.descriptor)
    b.optionalElement("gestationalAge", RangeSerializer.descriptor)
    b.strPrim("condition")
  }

  override fun deserialize(decoder: Decoder): ObservationDefinition.QualifiedInterval {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var category: ObservationRangeCategory? = null
    var _category: Element? = null
    var range: Range? = null
    var context: CodeableConcept? = null
    var appliesTo: List<CodeableConcept>? = null
    var gender: AdministrativeGender? = null
    var _gender: Element? = null
    var age: Range? = null
    var gestationalAge: Range? = null
    var condition: KotlinString? = null
    var _condition: Element? = null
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
            category =
              ObservationRangeCategory.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
          4 ->
            _category =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          5 ->
            range =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                RangeSerializer,
                null,
              )
          6 ->
            context =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          7 ->
            appliesTo =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer.listSerializer,
                null,
              )
          8 ->
            gender =
              AdministrativeGender.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
          9 ->
            _gender =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          10 ->
            age =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                RangeSerializer,
                null,
              )
          11 ->
            gestationalAge =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                RangeSerializer,
                null,
              )
          12 -> condition = compositeDecoder.decodeStringElement(descriptor, i)
          13 ->
            _condition =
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
    return ObservationDefinition.QualifiedInterval(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      category = Enumeration.of(category, _category),
      range = range,
      context = context,
      appliesTo = listOrEmpty(appliesTo),
      gender = Enumeration.of(gender, _gender),
      age = age,
      gestationalAge = gestationalAge,
      condition = R4bString.of(condition, _condition),
    )
  }

  override fun serialize(encoder: Encoder, `value`: ObservationDefinition.QualifiedInterval) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.category?.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.category)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 5, RangeSerializer, value.range)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      CodeableConceptSerializer,
      value.context,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      7,
      CodeableConceptSerializer.listSerializer,
      value.appliesTo,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 8, value.gender?.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 9, value.gender)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 10, RangeSerializer, value.age)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      11,
      RangeSerializer,
      value.gestationalAge,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 12, value.condition?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 13, value.condition)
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
    b.optionalElement("category", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("code", CodeableConceptSerializer.descriptor)
    b.optionalElement("identifier", IdentifierSerializer.listSerializer.descriptor)
    b.strPrimList("permittedDataType")
    b.boolPrim("multipleResultsAllowed")
    b.optionalElement("method", CodeableConceptSerializer.descriptor)
    b.strPrim("preferredReportName")
    b.optionalElement(
      "quantitativeDetails",
      ObservationDefinitionQuantitativeDetailsSerializer.descriptor,
    )
    b.optionalElement(
      "qualifiedInterval",
      ObservationDefinitionQualifiedIntervalSerializer.listSerializer.descriptor,
    )
    b.optionalElement("validCodedValueSet", ReferenceSerializer.descriptor)
    b.optionalElement("normalCodedValueSet", ReferenceSerializer.descriptor)
    b.optionalElement("abnormalCodedValueSet", ReferenceSerializer.descriptor)
    b.optionalElement("criticalCodedValueSet", ReferenceSerializer.descriptor)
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
    var category: List<CodeableConcept>? = null
    var code: CodeableConcept? = null
    var identifier: List<Identifier>? = null
    var permittedDataType: List<KotlinString?>? = null
    var _permittedDataType: List<Element?>? = null
    var multipleResultsAllowed: KotlinBoolean? = null
    var _multipleResultsAllowed: Element? = null
    var method: CodeableConcept? = null
    var preferredReportName: KotlinString? = null
    var _preferredReportName: Element? = null
    var quantitativeDetails: ObservationDefinition.QuantitativeDetails? = null
    var qualifiedInterval: List<ObservationDefinition.QualifiedInterval>? = null
    var validCodedValueSet: Reference? = null
    var normalCodedValueSet: Reference? = null
    var abnormalCodedValueSet: Reference? = null
    var criticalCodedValueSet: Reference? = null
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
          10 ->
            category =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer.listSerializer,
                null,
              )
          11 ->
            code =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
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
          13 ->
            permittedDataType =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                stringNullableListSerializer,
                null,
              )
          14 ->
            _permittedDataType =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer.nullableListSerializer,
                null,
              )
          15 -> multipleResultsAllowed = compositeDecoder.decodeBooleanElement(descriptor, i)
          16 ->
            _multipleResultsAllowed =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          17 ->
            method =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                CodeableConceptSerializer,
                null,
              )
          18 -> preferredReportName = compositeDecoder.decodeStringElement(descriptor, i)
          19 ->
            _preferredReportName =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ElementSerializer,
                null,
              )
          20 ->
            quantitativeDetails =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ObservationDefinitionQuantitativeDetailsSerializer,
                null,
              )
          21 ->
            qualifiedInterval =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ObservationDefinitionQualifiedIntervalSerializer.listSerializer,
                null,
              )
          22 ->
            validCodedValueSet =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ReferenceSerializer,
                null,
              )
          23 ->
            normalCodedValueSet =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ReferenceSerializer,
                null,
              )
          24 ->
            abnormalCodedValueSet =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ReferenceSerializer,
                null,
              )
          25 ->
            criticalCodedValueSet =
              compositeDecoder.decodeNullableSerializableElement(
                descriptor,
                i,
                ReferenceSerializer,
                null,
              )
          else -> unknownIndex(descriptor, i)
        }
      } catch (e: Exception) {
        throw withPath(e, descriptor, i)
      }
    }
    val permittedDataType_ =
      List(maxSize(permittedDataType, _permittedDataType)) { index ->
        val permittedDataTypeEntry =
          try {
            at(permittedDataType, index)?.let { ObservationDataType.fromCode(it) }
          } catch (e: Exception) {
            throw withPath(e, "permittedDataType", index)
          }
        entryRequired(
          Enumeration.of(permittedDataTypeEntry, at(_permittedDataType, index)),
          "ObservationDefinition",
          "permittedDataType",
          index,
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
      category = listOrEmpty(category),
      code = required(code, "ObservationDefinition", "code"),
      identifier = listOrEmpty(identifier),
      permittedDataType = permittedDataType_,
      multipleResultsAllowed = R4bBoolean.of(multipleResultsAllowed, _multipleResultsAllowed),
      method = method,
      preferredReportName = R4bString.of(preferredReportName, _preferredReportName),
      quantitativeDetails = quantitativeDetails,
      qualifiedInterval = listOrEmpty(qualifiedInterval),
      validCodedValueSet = validCodedValueSet,
      normalCodedValueSet = normalCodedValueSet,
      abnormalCodedValueSet = abnormalCodedValueSet,
      criticalCodedValueSet = criticalCodedValueSet,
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
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      10 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.category,
    )
    compositeEncoder.encodeSerializableElement(
      descriptor,
      11 + descriptorOffset,
      CodeableConceptSerializer,
      value.code,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12 + descriptorOffset,
      IdentifierSerializer.listSerializer,
      value.identifier,
    )
    if (!value.permittedDataType.isEmpty()) {
      compositeEncoder.encodeNullableListIfNotNull(
        descriptor,
        13 + descriptorOffset,
        stringNullableListSerializer,
        value.permittedDataType.map { it.value?.code },
      )
      compositeEncoder.encodePrimitiveElementList(
        descriptor,
        14 + descriptorOffset,
        value.permittedDataType,
      )
    }
    compositeEncoder.encodeBooleanIfNotNull(
      descriptor,
      15 + descriptorOffset,
      value.multipleResultsAllowed?.value,
    )
    compositeEncoder.encodeElementIfNotNull(
      descriptor,
      16 + descriptorOffset,
      value.multipleResultsAllowed,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      17 + descriptorOffset,
      CodeableConceptSerializer,
      value.method,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      18 + descriptorOffset,
      value.preferredReportName?.value,
    )
    compositeEncoder.encodeElementIfNotNull(
      descriptor,
      19 + descriptorOffset,
      value.preferredReportName,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      20 + descriptorOffset,
      ObservationDefinitionQuantitativeDetailsSerializer,
      value.quantitativeDetails,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      21 + descriptorOffset,
      ObservationDefinitionQualifiedIntervalSerializer.listSerializer,
      value.qualifiedInterval,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      22 + descriptorOffset,
      ReferenceSerializer,
      value.validCodedValueSet,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      23 + descriptorOffset,
      ReferenceSerializer,
      value.normalCodedValueSet,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      24 + descriptorOffset,
      ReferenceSerializer,
      value.abnormalCodedValueSet,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      25 + descriptorOffset,
      ReferenceSerializer,
      value.criticalCodedValueSet,
    )
  }
}
