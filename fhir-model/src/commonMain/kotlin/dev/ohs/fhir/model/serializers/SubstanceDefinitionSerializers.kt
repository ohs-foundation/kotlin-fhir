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

import dev.ohs.fhir.model.Annotation
import dev.ohs.fhir.model.Attachment
import dev.ohs.fhir.model.Boolean as ModelBoolean
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CodeableReference
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.FhirDate
import dev.ohs.fhir.model.FhirDateTime
import dev.ohs.fhir.model.FhirResourceSerializer
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Integer
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.Meta
import dev.ohs.fhir.model.Narrative
import dev.ohs.fhir.model.Quantity
import dev.ohs.fhir.model.Range
import dev.ohs.fhir.model.Ratio
import dev.ohs.fhir.model.RatioRange
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.Resource
import dev.ohs.fhir.model.ResourcePolymorphicSerializer
import dev.ohs.fhir.model.String as ModelString
import dev.ohs.fhir.model.SubstanceDefinition
import dev.ohs.fhir.model.Uri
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

internal object SubstanceDefinitionMoietySerializer : FhirSerializer<SubstanceDefinition.Moiety> {
  override val descriptor: SerialDescriptor = buildDescriptor("Moiety", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Moiety>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("role", CodeableConceptSerializer.descriptor)
    b.optionalElement("identifier", IdentifierSerializer.listSerializer.descriptor)
    b.strPrim("name")
    b.optionalElement("stereochemistry", CodeableConceptSerializer.descriptor)
    b.optionalElement("opticalActivity", CodeableConceptSerializer.descriptor)
    b.strPrim("molecularFormula")
    b.optionalElement("amountQuantity", QuantitySerializer.descriptor)
    b.strPrim("amountString")
    b.optionalElement("measurementType", CodeableConceptSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Moiety {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var role: CodeableConcept? = null
    var identifier: List<Identifier>? = null
    var name: KotlinString? = null
    var _name: Element? = null
    var stereochemistry: CodeableConcept? = null
    var opticalActivity: CodeableConcept? = null
    var molecularFormula: KotlinString? = null
    var _molecularFormula: Element? = null
    var amountQuantity: Quantity? = null
    var amountString: KotlinString? = null
    var _amountString: Element? = null
    var measurementType: CodeableConcept? = null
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
          role =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          identifier =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              IdentifierSerializer.listSerializer,
              null,
            )
        5 -> name = compositeDecoder.decodeStringElement(descriptor, i)
        6 ->
          _name =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 ->
          stereochemistry =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        8 ->
          opticalActivity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        9 -> molecularFormula = compositeDecoder.decodeStringElement(descriptor, i)
        10 ->
          _molecularFormula =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        11 ->
          amountQuantity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        12 -> amountString = compositeDecoder.decodeStringElement(descriptor, i)
        13 ->
          _amountString =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        14 ->
          measurementType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Moiety(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      role = role,
      identifier = listOrEmpty(identifier),
      name = ModelString.of(name, _name),
      stereochemistry = stereochemistry,
      opticalActivity = opticalActivity,
      molecularFormula = ModelString.of(molecularFormula, _molecularFormula),
      amount =
        SubstanceDefinition.Moiety.Amount.from(
          amountQuantity,
          ModelString.of(amountString, _amountString),
        ),
      measurementType = measurementType,
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Moiety) {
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
      value.role,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      4,
      IdentifierSerializer.listSerializer,
      value.identifier,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.name?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.name)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      7,
      CodeableConceptSerializer,
      value.stereochemistry,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      8,
      CodeableConceptSerializer,
      value.opticalActivity,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 9, value.molecularFormula?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 10, value.molecularFormula)
    when (val choice = value.amount) {
      null -> {}
      is SubstanceDefinition.Moiety.Amount.Quantity -> {
        compositeEncoder.encodeSerializableElement(descriptor, 11, QuantitySerializer, choice.value)
      }
      is SubstanceDefinition.Moiety.Amount.String -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 12, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 13, choice.value)
      }
    }
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      14,
      CodeableConceptSerializer,
      value.measurementType,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionCharacterizationSerializer :
  FhirSerializer<SubstanceDefinition.Characterization> {
  override val descriptor: SerialDescriptor = buildDescriptor("Characterization", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Characterization>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("technique", CodeableConceptSerializer.descriptor)
    b.optionalElement("form", CodeableConceptSerializer.descriptor)
    b.strPrim("description")
    b.optionalElement("file", AttachmentSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Characterization {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var technique: CodeableConcept? = null
    var form: CodeableConcept? = null
    var description: KotlinString? = null
    var _description: Element? = null
    var `file`: List<Attachment>? = null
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
          technique =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          form =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 -> description = compositeDecoder.decodeStringElement(descriptor, i)
        6 ->
          _description =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 ->
          `file` =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AttachmentSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Characterization(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      technique = technique,
      form = form,
      description = Markdown.of(description, _description),
      `file` = listOrEmpty(`file`),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Characterization) {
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
      value.technique,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.form,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.description?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.description)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      7,
      AttachmentSerializer.listSerializer,
      value.`file`,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionPropertySerializer :
  FhirSerializer<SubstanceDefinition.Property> {
  override val descriptor: SerialDescriptor = buildDescriptor("Property", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Property>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.optionalElement("valueCodeableConcept", CodeableConceptSerializer.descriptor)
    b.optionalElement("valueQuantity", QuantitySerializer.descriptor)
    b.optionalElement("valueRange", RangeSerializer.descriptor)
    b.strPrim("valueDate")
    b.boolPrim("valueBoolean")
    b.optionalElement("valueAttachment", AttachmentSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Property {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var type: CodeableConcept? = null
    var valueCodeableConcept: CodeableConcept? = null
    var valueQuantity: Quantity? = null
    var valueRange: Range? = null
    var valueDate: FhirDate? = null
    var _valueDate: Element? = null
    var valueBoolean: KotlinBoolean? = null
    var _valueBoolean: Element? = null
    var valueAttachment: Attachment? = null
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
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          valueCodeableConcept =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 ->
          valueQuantity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        6 ->
          valueRange =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        7 -> valueDate = FhirDate.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        8 ->
          _valueDate =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        9 -> valueBoolean = compositeDecoder.decodeBooleanElement(descriptor, i)
        10 ->
          _valueBoolean =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        11 ->
          valueAttachment =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AttachmentSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Property(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      type = required(type, "SubstanceDefinition.Property", "type"),
      `value` =
        SubstanceDefinition.Property.Value.from(
          valueCodeableConcept,
          valueQuantity,
          valueRange,
          Date.of(valueDate, _valueDate),
          ModelBoolean.of(valueBoolean, _valueBoolean),
          valueAttachment,
        ),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Property) {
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
    compositeEncoder.encodeSerializableElement(descriptor, 3, CodeableConceptSerializer, value.type)
    when (val choice = value.`value`) {
      null -> {}
      is SubstanceDefinition.Property.Value.CodeableConcept -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          4,
          CodeableConceptSerializer,
          choice.value,
        )
      }
      is SubstanceDefinition.Property.Value.Quantity -> {
        compositeEncoder.encodeSerializableElement(descriptor, 5, QuantitySerializer, choice.value)
      }
      is SubstanceDefinition.Property.Value.Range -> {
        compositeEncoder.encodeSerializableElement(descriptor, 6, RangeSerializer, choice.value)
      }
      is SubstanceDefinition.Property.Value.Date -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 7, choice.value.value?.toString())
        compositeEncoder.encodeElementIfNotNull(descriptor, 8, choice.value)
      }
      is SubstanceDefinition.Property.Value.Boolean -> {
        compositeEncoder.encodeBooleanIfNotNull(descriptor, 9, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 10, choice.value)
      }
      is SubstanceDefinition.Property.Value.Attachment -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          11,
          AttachmentSerializer,
          choice.value,
        )
      }
    }
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionMolecularWeightSerializer :
  FhirSerializer<SubstanceDefinition.MolecularWeight> {
  override val descriptor: SerialDescriptor = buildDescriptor("MolecularWeight", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.MolecularWeight>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("method", CodeableConceptSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.optionalElement("amount", QuantitySerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.MolecularWeight {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var method: CodeableConcept? = null
    var type: CodeableConcept? = null
    var amount: Quantity? = null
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
          method =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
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
          amount =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.MolecularWeight(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      method = method,
      type = type,
      amount = required(amount, "SubstanceDefinition.MolecularWeight", "amount"),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.MolecularWeight) {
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
      value.method,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.type,
    )
    compositeEncoder.encodeSerializableElement(descriptor, 5, QuantitySerializer, value.amount)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionStructureSerializer :
  FhirSerializer<SubstanceDefinition.Structure> {
  override val descriptor: SerialDescriptor = buildDescriptor("Structure", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Structure>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("stereochemistry", CodeableConceptSerializer.descriptor)
    b.optionalElement("opticalActivity", CodeableConceptSerializer.descriptor)
    b.strPrim("molecularFormula")
    b.strPrim("molecularFormulaByMoiety")
    b.optionalElement(
      "molecularWeight",
      lazyDescriptor(LazyDescriptorId.SubstanceDefinitionMolecularWeightSerializer),
    )
    b.optionalElement("technique", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("sourceDocument", ReferenceSerializer.listSerializer.descriptor)
    b.optionalElement(
      "representation",
      SubstanceDefinitionStructureRepresentationSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Structure {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var stereochemistry: CodeableConcept? = null
    var opticalActivity: CodeableConcept? = null
    var molecularFormula: KotlinString? = null
    var _molecularFormula: Element? = null
    var molecularFormulaByMoiety: KotlinString? = null
    var _molecularFormulaByMoiety: Element? = null
    var molecularWeight: SubstanceDefinition.MolecularWeight? = null
    var technique: List<CodeableConcept>? = null
    var sourceDocument: List<Reference>? = null
    var representation: List<SubstanceDefinition.Structure.Representation>? = null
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
          stereochemistry =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          opticalActivity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 -> molecularFormula = compositeDecoder.decodeStringElement(descriptor, i)
        6 ->
          _molecularFormula =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 -> molecularFormulaByMoiety = compositeDecoder.decodeStringElement(descriptor, i)
        8 ->
          _molecularFormulaByMoiety =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        9 ->
          molecularWeight =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionMolecularWeightSerializer,
              null,
            )
        10 ->
          technique =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        11 ->
          sourceDocument =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        12 ->
          representation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionStructureRepresentationSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Structure(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      stereochemistry = stereochemistry,
      opticalActivity = opticalActivity,
      molecularFormula = ModelString.of(molecularFormula, _molecularFormula),
      molecularFormulaByMoiety =
        ModelString.of(molecularFormulaByMoiety, _molecularFormulaByMoiety),
      molecularWeight = molecularWeight,
      technique = listOrEmpty(technique),
      sourceDocument = listOrEmpty(sourceDocument),
      representation = listOrEmpty(representation),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Structure) {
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
      value.stereochemistry,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.opticalActivity,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.molecularFormula?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.molecularFormula)
    compositeEncoder.encodeStringIfNotNull(descriptor, 7, value.molecularFormulaByMoiety?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.molecularFormulaByMoiety)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      9,
      SubstanceDefinitionMolecularWeightSerializer,
      value.molecularWeight,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      10,
      CodeableConceptSerializer.listSerializer,
      value.technique,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      11,
      ReferenceSerializer.listSerializer,
      value.sourceDocument,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12,
      SubstanceDefinitionStructureRepresentationSerializer.listSerializer,
      value.representation,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionStructureRepresentationSerializer :
  FhirSerializer<SubstanceDefinition.Structure.Representation> {
  override val descriptor: SerialDescriptor = buildDescriptor("Representation", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Structure.Representation>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.strPrim("representation")
    b.optionalElement("format", CodeableConceptSerializer.descriptor)
    b.optionalElement("document", ReferenceSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Structure.Representation {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var type: CodeableConcept? = null
    var representation: KotlinString? = null
    var _representation: Element? = null
    var format: CodeableConcept? = null
    var document: Reference? = null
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
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 -> representation = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _representation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 ->
          format =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        7 ->
          document =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Structure.Representation(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      type = type,
      representation = ModelString.of(representation, _representation),
      format = format,
      document = document,
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Structure.Representation) {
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
      value.type,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.representation?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.representation)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      CodeableConceptSerializer,
      value.format,
    )
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 7, ReferenceSerializer, value.document)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionCodeSerializer : FhirSerializer<SubstanceDefinition.Code> {
  override val descriptor: SerialDescriptor = buildDescriptor("Code", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Code>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("code", CodeableConceptSerializer.descriptor)
    b.optionalElement("status", CodeableConceptSerializer.descriptor)
    b.strPrim("statusDate")
    b.optionalElement("note", AnnotationSerializer.listSerializer.descriptor)
    b.optionalElement("source", ReferenceSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Code {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var code: CodeableConcept? = null
    var status: CodeableConcept? = null
    var statusDate: FhirDateTime? = null
    var _statusDate: Element? = null
    var note: List<Annotation>? = null
    var source: List<Reference>? = null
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
          status =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 ->
          statusDate = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        6 ->
          _statusDate =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 ->
          note =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AnnotationSerializer.listSerializer,
              null,
            )
        8 ->
          source =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Code(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      code = code,
      status = status,
      statusDate = DateTime.of(statusDate, _statusDate),
      note = listOrEmpty(note),
      source = listOrEmpty(source),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Code) {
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
      value.code,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.status,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.statusDate?.value?.toString())
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.statusDate)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      7,
      AnnotationSerializer.listSerializer,
      value.note,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      8,
      ReferenceSerializer.listSerializer,
      value.source,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNameSerializer : FhirSerializer<SubstanceDefinition.Name> {
  override val descriptor: SerialDescriptor = buildDescriptor("Name", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Name>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("name")
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.optionalElement("status", CodeableConceptSerializer.descriptor)
    b.boolPrim("preferred")
    b.optionalElement("language", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("domain", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("jurisdiction", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement(
      "synonym",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.SubstanceDefinitionNameSerializer)),
    )
    b.optionalElement(
      "translation",
      listSerialDescriptor(lazyDescriptor(LazyDescriptorId.SubstanceDefinitionNameSerializer)),
    )
    b.optionalElement(
      "official",
      SubstanceDefinitionNameOfficialSerializer.listSerializer.descriptor,
    )
    b.optionalElement("source", ReferenceSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Name {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var name: KotlinString? = null
    var _name: Element? = null
    var type: CodeableConcept? = null
    var status: CodeableConcept? = null
    var preferred: KotlinBoolean? = null
    var _preferred: Element? = null
    var language: List<CodeableConcept>? = null
    var domain: List<CodeableConcept>? = null
    var jurisdiction: List<CodeableConcept>? = null
    var synonym: List<SubstanceDefinition.Name>? = null
    var translation: List<SubstanceDefinition.Name>? = null
    var official: List<SubstanceDefinition.Name.Official>? = null
    var source: List<Reference>? = null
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
        3 -> name = compositeDecoder.decodeStringElement(descriptor, i)
        4 ->
          _name =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 ->
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        6 ->
          status =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        7 -> preferred = compositeDecoder.decodeBooleanElement(descriptor, i)
        8 ->
          _preferred =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        9 ->
          language =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        10 ->
          domain =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        11 ->
          jurisdiction =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        12 ->
          synonym =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNameSerializer.listSerializer,
              null,
            )
        13 ->
          translation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNameSerializer.listSerializer,
              null,
            )
        14 ->
          official =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNameOfficialSerializer.listSerializer,
              null,
            )
        15 ->
          source =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Name(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      name = required(ModelString.of(name, _name), "SubstanceDefinition.Name", "name"),
      type = type,
      status = status,
      preferred = ModelBoolean.of(preferred, _preferred),
      language = listOrEmpty(language),
      domain = listOrEmpty(domain),
      jurisdiction = listOrEmpty(jurisdiction),
      synonym = listOrEmpty(synonym),
      translation = listOrEmpty(translation),
      official = listOrEmpty(official),
      source = listOrEmpty(source),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Name) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.name.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.name)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      5,
      CodeableConceptSerializer,
      value.type,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      CodeableConceptSerializer,
      value.status,
    )
    compositeEncoder.encodeBooleanIfNotNull(descriptor, 7, value.preferred?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.preferred)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9,
      CodeableConceptSerializer.listSerializer,
      value.language,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      10,
      CodeableConceptSerializer.listSerializer,
      value.domain,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      11,
      CodeableConceptSerializer.listSerializer,
      value.jurisdiction,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12,
      SubstanceDefinitionNameSerializer.listSerializer,
      value.synonym,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      13,
      SubstanceDefinitionNameSerializer.listSerializer,
      value.translation,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      14,
      SubstanceDefinitionNameOfficialSerializer.listSerializer,
      value.official,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      15,
      ReferenceSerializer.listSerializer,
      value.source,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNameOfficialSerializer :
  FhirSerializer<SubstanceDefinition.Name.Official> {
  override val descriptor: SerialDescriptor = buildDescriptor("Official", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Name.Official>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("authority", CodeableConceptSerializer.descriptor)
    b.optionalElement("status", CodeableConceptSerializer.descriptor)
    b.strPrim("date")
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Name.Official {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var authority: CodeableConcept? = null
    var status: CodeableConcept? = null
    var date: FhirDateTime? = null
    var _date: Element? = null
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
          authority =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          status =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 -> date = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        6 ->
          _date =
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
    return SubstanceDefinition.Name.Official(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      authority = authority,
      status = status,
      date = DateTime.of(date, _date),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Name.Official) {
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
      value.authority,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.status,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.date?.value?.toString())
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.date)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionRelationshipSerializer :
  FhirSerializer<SubstanceDefinition.Relationship> {
  override val descriptor: SerialDescriptor = buildDescriptor("Relationship", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Relationship>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("substanceDefinitionReference", ReferenceSerializer.descriptor)
    b.optionalElement("substanceDefinitionCodeableConcept", CodeableConceptSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.boolPrim("isDefining")
    b.optionalElement("amountQuantity", QuantitySerializer.descriptor)
    b.optionalElement("amountRatio", RatioSerializer.descriptor)
    b.optionalElement("amountRatioRange", RatioRangeSerializer.descriptor)
    b.strPrim("amountString")
    b.optionalElement("amountRange", RangeSerializer.descriptor)
    b.optionalElement("comparator", CodeableConceptSerializer.descriptor)
    b.optionalElement("measurementType", CodeableConceptSerializer.descriptor)
    b.optionalElement("interaction", CodeableConceptSerializer.descriptor)
    b.optionalElement("organism", CodeableConceptSerializer.descriptor)
    b.optionalElement("organismType", CodeableConceptSerializer.descriptor)
    b.optionalElement("source", ReferenceSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Relationship {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var substanceDefinitionReference: Reference? = null
    var substanceDefinitionCodeableConcept: CodeableConcept? = null
    var type: CodeableConcept? = null
    var isDefining: KotlinBoolean? = null
    var _isDefining: Element? = null
    var amountQuantity: Quantity? = null
    var amountRatio: Ratio? = null
    var amountRatioRange: RatioRange? = null
    var amountString: KotlinString? = null
    var _amountString: Element? = null
    var amountRange: Range? = null
    var comparator: CodeableConcept? = null
    var measurementType: CodeableConcept? = null
    var interaction: CodeableConcept? = null
    var organism: CodeableConcept? = null
    var organismType: CodeableConcept? = null
    var source: List<Reference>? = null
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
          substanceDefinitionReference =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        4 ->
          substanceDefinitionCodeableConcept =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 ->
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        6 -> isDefining = compositeDecoder.decodeBooleanElement(descriptor, i)
        7 ->
          _isDefining =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          amountQuantity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        9 ->
          amountRatio =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RatioSerializer, null)
        10 ->
          amountRatioRange =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              RatioRangeSerializer,
              null,
            )
        11 -> amountString = compositeDecoder.decodeStringElement(descriptor, i)
        12 ->
          _amountString =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        13 ->
          amountRange =
            compositeDecoder.decodeNullableSerializableElement(descriptor, i, RangeSerializer, null)
        14 ->
          comparator =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        15 ->
          measurementType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        16 ->
          interaction =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        17 ->
          organism =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        18 ->
          organismType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        19 ->
          source =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Relationship(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      substanceDefinition =
        SubstanceDefinition.Relationship.SubstanceDefinition.from(
          substanceDefinitionReference,
          substanceDefinitionCodeableConcept,
        ),
      type = required(type, "SubstanceDefinition.Relationship", "type"),
      isDefining = ModelBoolean.of(isDefining, _isDefining),
      amount =
        SubstanceDefinition.Relationship.Amount.from(
          amountQuantity,
          amountRatio,
          amountRatioRange,
          ModelString.of(amountString, _amountString),
          amountRange,
        ),
      comparator = comparator,
      measurementType = measurementType,
      interaction = interaction,
      organism = organism,
      organismType = organismType,
      source = listOrEmpty(source),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Relationship) {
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
    when (val choice = value.substanceDefinition) {
      null -> {}
      is SubstanceDefinition.Relationship.SubstanceDefinition.Reference -> {
        compositeEncoder.encodeSerializableElement(descriptor, 3, ReferenceSerializer, choice.value)
      }
      is SubstanceDefinition.Relationship.SubstanceDefinition.CodeableConcept -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          4,
          CodeableConceptSerializer,
          choice.value,
        )
      }
    }
    compositeEncoder.encodeSerializableElement(descriptor, 5, CodeableConceptSerializer, value.type)
    compositeEncoder.encodeBooleanIfNotNull(descriptor, 6, value.isDefining?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.isDefining)
    when (val choice = value.amount) {
      null -> {}
      is SubstanceDefinition.Relationship.Amount.Quantity -> {
        compositeEncoder.encodeSerializableElement(descriptor, 8, QuantitySerializer, choice.value)
      }
      is SubstanceDefinition.Relationship.Amount.Ratio -> {
        compositeEncoder.encodeSerializableElement(descriptor, 9, RatioSerializer, choice.value)
      }
      is SubstanceDefinition.Relationship.Amount.RatioRange -> {
        compositeEncoder.encodeSerializableElement(
          descriptor,
          10,
          RatioRangeSerializer,
          choice.value,
        )
      }
      is SubstanceDefinition.Relationship.Amount.String -> {
        compositeEncoder.encodeStringIfNotNull(descriptor, 11, choice.value.value)
        compositeEncoder.encodeElementIfNotNull(descriptor, 12, choice.value)
      }
      is SubstanceDefinition.Relationship.Amount.Range -> {
        compositeEncoder.encodeSerializableElement(descriptor, 13, RangeSerializer, choice.value)
      }
    }
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      14,
      CodeableConceptSerializer,
      value.comparator,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      15,
      CodeableConceptSerializer,
      value.measurementType,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      16,
      CodeableConceptSerializer,
      value.interaction,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      17,
      CodeableConceptSerializer,
      value.organism,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      18,
      CodeableConceptSerializer,
      value.organismType,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      19,
      ReferenceSerializer.listSerializer,
      value.source,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionSourceMaterialSerializer :
  FhirSerializer<SubstanceDefinition.SourceMaterial> {
  override val descriptor: SerialDescriptor = buildDescriptor("SourceMaterial", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.SourceMaterial>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.optionalElement("genus", CodeableConceptSerializer.descriptor)
    b.optionalElement("species", CodeableConceptSerializer.descriptor)
    b.optionalElement("part", CodeableConceptSerializer.descriptor)
    b.optionalElement("countryOfOrigin", CodeableConceptSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.SourceMaterial {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var type: CodeableConcept? = null
    var genus: CodeableConcept? = null
    var species: CodeableConcept? = null
    var part: CodeableConcept? = null
    var countryOfOrigin: List<CodeableConcept>? = null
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
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          genus =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 ->
          species =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        6 ->
          part =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        7 ->
          countryOfOrigin =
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
    return SubstanceDefinition.SourceMaterial(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      type = type,
      genus = genus,
      species = species,
      part = part,
      countryOfOrigin = listOrEmpty(countryOfOrigin),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.SourceMaterial) {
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
      value.type,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.genus,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      5,
      CodeableConceptSerializer,
      value.species,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      CodeableConceptSerializer,
      value.part,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      7,
      CodeableConceptSerializer.listSerializer,
      value.countryOfOrigin,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNucleicAcidSerializer :
  FhirSerializer<SubstanceDefinition.NucleicAcid> {
  override val descriptor: SerialDescriptor = buildDescriptor("NucleicAcid", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.NucleicAcid>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("sequenceType", CodeableConceptSerializer.descriptor)
    b.intPrim("numberOfSubunits")
    b.strPrim("areaOfHybridisation")
    b.optionalElement("oligoNucleotideType", CodeableConceptSerializer.descriptor)
    b.optionalElement(
      "subunit",
      SubstanceDefinitionNucleicAcidSubunitSerializer.listSerializer.descriptor,
    )
    b.optionalElement(
      "gene",
      SubstanceDefinitionNucleicAcidGeneSerializer.listSerializer.descriptor,
    )
    b.optionalElement(
      "geneElement",
      SubstanceDefinitionNucleicAcidGeneElementSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.NucleicAcid {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var sequenceType: CodeableConcept? = null
    var numberOfSubunits: Int? = null
    var _numberOfSubunits: Element? = null
    var areaOfHybridisation: KotlinString? = null
    var _areaOfHybridisation: Element? = null
    var oligoNucleotideType: CodeableConcept? = null
    var subunit: List<SubstanceDefinition.NucleicAcid.Subunit>? = null
    var gene: List<SubstanceDefinition.NucleicAcid.Gene>? = null
    var geneElement: List<SubstanceDefinition.NucleicAcid.GeneElement>? = null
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
          sequenceType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 -> numberOfSubunits = compositeDecoder.decodeIntElement(descriptor, i)
        5 ->
          _numberOfSubunits =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 -> areaOfHybridisation = compositeDecoder.decodeStringElement(descriptor, i)
        7 ->
          _areaOfHybridisation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          oligoNucleotideType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        9 ->
          subunit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNucleicAcidSubunitSerializer.listSerializer,
              null,
            )
        10 ->
          gene =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNucleicAcidGeneSerializer.listSerializer,
              null,
            )
        11 ->
          geneElement =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNucleicAcidGeneElementSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.NucleicAcid(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      sequenceType = sequenceType,
      numberOfSubunits = Integer.of(numberOfSubunits, _numberOfSubunits),
      areaOfHybridisation = ModelString.of(areaOfHybridisation, _areaOfHybridisation),
      oligoNucleotideType = oligoNucleotideType,
      subunit = listOrEmpty(subunit),
      gene = listOrEmpty(gene),
      geneElement = listOrEmpty(geneElement),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.NucleicAcid) {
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
      value.sequenceType,
    )
    compositeEncoder.encodeIntIfNotNull(descriptor, 4, value.numberOfSubunits?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.numberOfSubunits)
    compositeEncoder.encodeStringIfNotNull(descriptor, 6, value.areaOfHybridisation?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.areaOfHybridisation)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      8,
      CodeableConceptSerializer,
      value.oligoNucleotideType,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9,
      SubstanceDefinitionNucleicAcidSubunitSerializer.listSerializer,
      value.subunit,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      10,
      SubstanceDefinitionNucleicAcidGeneSerializer.listSerializer,
      value.gene,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      11,
      SubstanceDefinitionNucleicAcidGeneElementSerializer.listSerializer,
      value.geneElement,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNucleicAcidSubunitSerializer :
  FhirSerializer<SubstanceDefinition.NucleicAcid.Subunit> {
  override val descriptor: SerialDescriptor = buildDescriptor("Subunit", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.NucleicAcid.Subunit>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.intPrim("subunit")
    b.strPrim("sequence")
    b.intPrim("length")
    b.optionalElement("sequenceAttachment", AttachmentSerializer.descriptor)
    b.optionalElement("fivePrime", CodeableConceptSerializer.descriptor)
    b.optionalElement("threePrime", CodeableConceptSerializer.descriptor)
    b.optionalElement(
      "linkage",
      SubstanceDefinitionNucleicAcidSubunitLinkageSerializer.listSerializer.descriptor,
    )
    b.optionalElement(
      "sugar",
      SubstanceDefinitionNucleicAcidSubunitSugarSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.NucleicAcid.Subunit {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var subunit: Int? = null
    var _subunit: Element? = null
    var sequence: KotlinString? = null
    var _sequence: Element? = null
    var length: Int? = null
    var _length: Element? = null
    var sequenceAttachment: Attachment? = null
    var fivePrime: CodeableConcept? = null
    var threePrime: CodeableConcept? = null
    var linkage: List<SubstanceDefinition.NucleicAcid.Subunit.Linkage>? = null
    var sugar: List<SubstanceDefinition.NucleicAcid.Subunit.Sugar>? = null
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
        3 -> subunit = compositeDecoder.decodeIntElement(descriptor, i)
        4 ->
          _subunit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 -> sequence = compositeDecoder.decodeStringElement(descriptor, i)
        6 ->
          _sequence =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 -> length = compositeDecoder.decodeIntElement(descriptor, i)
        8 ->
          _length =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        9 ->
          sequenceAttachment =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AttachmentSerializer,
              null,
            )
        10 ->
          fivePrime =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        11 ->
          threePrime =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        12 ->
          linkage =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNucleicAcidSubunitLinkageSerializer.listSerializer,
              null,
            )
        13 ->
          sugar =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNucleicAcidSubunitSugarSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.NucleicAcid.Subunit(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      subunit = Integer.of(subunit, _subunit),
      sequence = ModelString.of(sequence, _sequence),
      length = Integer.of(length, _length),
      sequenceAttachment = sequenceAttachment,
      fivePrime = fivePrime,
      threePrime = threePrime,
      linkage = listOrEmpty(linkage),
      sugar = listOrEmpty(sugar),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.NucleicAcid.Subunit) {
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
    compositeEncoder.encodeIntIfNotNull(descriptor, 3, value.subunit?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.subunit)
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.sequence?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.sequence)
    compositeEncoder.encodeIntIfNotNull(descriptor, 7, value.length?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.length)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      9,
      AttachmentSerializer,
      value.sequenceAttachment,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      10,
      CodeableConceptSerializer,
      value.fivePrime,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      11,
      CodeableConceptSerializer,
      value.threePrime,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12,
      SubstanceDefinitionNucleicAcidSubunitLinkageSerializer.listSerializer,
      value.linkage,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      13,
      SubstanceDefinitionNucleicAcidSubunitSugarSerializer.listSerializer,
      value.sugar,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNucleicAcidSubunitLinkageSerializer :
  FhirSerializer<SubstanceDefinition.NucleicAcid.Subunit.Linkage> {
  override val descriptor: SerialDescriptor = buildDescriptor("Linkage", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.NucleicAcid.Subunit.Linkage>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("connectivity")
    b.optionalElement("substance", CodeableReferenceSerializer.descriptor)
    b.strPrim("residueSite")
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.NucleicAcid.Subunit.Linkage {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var connectivity: KotlinString? = null
    var _connectivity: Element? = null
    var substance: CodeableReference? = null
    var residueSite: KotlinString? = null
    var _residueSite: Element? = null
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
        3 -> connectivity = compositeDecoder.decodeStringElement(descriptor, i)
        4 ->
          _connectivity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 ->
          substance =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        6 -> residueSite = compositeDecoder.decodeStringElement(descriptor, i)
        7 ->
          _residueSite =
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
    return SubstanceDefinition.NucleicAcid.Subunit.Linkage(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      connectivity = ModelString.of(connectivity, _connectivity),
      substance = substance,
      residueSite = ModelString.of(residueSite, _residueSite),
    )
  }

  override fun serialize(
    encoder: Encoder,
    `value`: SubstanceDefinition.NucleicAcid.Subunit.Linkage,
  ) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.connectivity?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.connectivity)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      5,
      CodeableReferenceSerializer,
      value.substance,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 6, value.residueSite?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.residueSite)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNucleicAcidSubunitSugarSerializer :
  FhirSerializer<SubstanceDefinition.NucleicAcid.Subunit.Sugar> {
  override val descriptor: SerialDescriptor = buildDescriptor("Sugar", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.NucleicAcid.Subunit.Sugar>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("substance", CodeableReferenceSerializer.descriptor)
    b.strPrim("residueSite")
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.NucleicAcid.Subunit.Sugar {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var substance: CodeableReference? = null
    var residueSite: KotlinString? = null
    var _residueSite: Element? = null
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
          substance =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        4 -> residueSite = compositeDecoder.decodeStringElement(descriptor, i)
        5 ->
          _residueSite =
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
    return SubstanceDefinition.NucleicAcid.Subunit.Sugar(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      substance = substance,
      residueSite = ModelString.of(residueSite, _residueSite),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.NucleicAcid.Subunit.Sugar) {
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
      CodeableReferenceSerializer,
      value.substance,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.residueSite?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.residueSite)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNucleicAcidGeneSerializer :
  FhirSerializer<SubstanceDefinition.NucleicAcid.Gene> {
  override val descriptor: SerialDescriptor = buildDescriptor("Gene", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.NucleicAcid.Gene>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("sequenceOrigin", CodeableConceptSerializer.descriptor)
    b.optionalElement("gene", CodeableReferenceSerializer.descriptor)
    b.optionalElement("source", ReferenceSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.NucleicAcid.Gene {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var sequenceOrigin: CodeableConcept? = null
    var gene: CodeableReference? = null
    var source: List<Reference>? = null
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
          sequenceOrigin =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          gene =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        5 ->
          source =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.NucleicAcid.Gene(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      sequenceOrigin = sequenceOrigin,
      gene = gene,
      source = listOrEmpty(source),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.NucleicAcid.Gene) {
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
      value.sequenceOrigin,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableReferenceSerializer,
      value.gene,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      5,
      ReferenceSerializer.listSerializer,
      value.source,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionNucleicAcidGeneElementSerializer :
  FhirSerializer<SubstanceDefinition.NucleicAcid.GeneElement> {
  override val descriptor: SerialDescriptor = buildDescriptor("GeneElement", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.NucleicAcid.GeneElement>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.optionalElement("element", CodeableReferenceSerializer.descriptor)
    b.optionalElement("source", ReferenceSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.NucleicAcid.GeneElement {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var type: CodeableConcept? = null
    var element: CodeableReference? = null
    var source: List<Reference>? = null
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
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          element =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        5 ->
          source =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.NucleicAcid.GeneElement(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      type = type,
      element = element,
      source = listOrEmpty(source),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.NucleicAcid.GeneElement) {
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
      value.type,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableReferenceSerializer,
      value.element,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      5,
      ReferenceSerializer.listSerializer,
      value.source,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionPolymerSerializer : FhirSerializer<SubstanceDefinition.Polymer> {
  override val descriptor: SerialDescriptor = buildDescriptor("Polymer", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Polymer>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("class", CodeableConceptSerializer.descriptor)
    b.optionalElement("geometry", CodeableConceptSerializer.descriptor)
    b.optionalElement("copolymerConnectivity", CodeableConceptSerializer.listSerializer.descriptor)
    b.strPrim("modification")
    b.optionalElement(
      "monomerSet",
      SubstanceDefinitionPolymerMonomerSetSerializer.listSerializer.descriptor,
    )
    b.optionalElement(
      "repeat",
      SubstanceDefinitionPolymerRepeatSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Polymer {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var `class`: CodeableConcept? = null
    var geometry: CodeableConcept? = null
    var copolymerConnectivity: List<CodeableConcept>? = null
    var modification: KotlinString? = null
    var _modification: Element? = null
    var monomerSet: List<SubstanceDefinition.Polymer.MonomerSet>? = null
    var repeat: List<SubstanceDefinition.Polymer.Repeat>? = null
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
          `class` =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          geometry =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 ->
          copolymerConnectivity =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        6 -> modification = compositeDecoder.decodeStringElement(descriptor, i)
        7 ->
          _modification =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          monomerSet =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionPolymerMonomerSetSerializer.listSerializer,
              null,
            )
        9 ->
          repeat =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionPolymerRepeatSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Polymer(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      `class` = `class`,
      geometry = geometry,
      copolymerConnectivity = listOrEmpty(copolymerConnectivity),
      modification = ModelString.of(modification, _modification),
      monomerSet = listOrEmpty(monomerSet),
      repeat = listOrEmpty(repeat),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Polymer) {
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
      value.`class`,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.geometry,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      5,
      CodeableConceptSerializer.listSerializer,
      value.copolymerConnectivity,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 6, value.modification?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.modification)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      8,
      SubstanceDefinitionPolymerMonomerSetSerializer.listSerializer,
      value.monomerSet,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9,
      SubstanceDefinitionPolymerRepeatSerializer.listSerializer,
      value.repeat,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionPolymerMonomerSetSerializer :
  FhirSerializer<SubstanceDefinition.Polymer.MonomerSet> {
  override val descriptor: SerialDescriptor = buildDescriptor("MonomerSet", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Polymer.MonomerSet>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("ratioType", CodeableConceptSerializer.descriptor)
    b.optionalElement(
      "startingMaterial",
      SubstanceDefinitionPolymerMonomerSetStartingMaterialSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Polymer.MonomerSet {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var ratioType: CodeableConcept? = null
    var startingMaterial: List<SubstanceDefinition.Polymer.MonomerSet.StartingMaterial>? = null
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
          ratioType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 ->
          startingMaterial =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionPolymerMonomerSetStartingMaterialSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Polymer.MonomerSet(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      ratioType = ratioType,
      startingMaterial = listOrEmpty(startingMaterial),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Polymer.MonomerSet) {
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
      value.ratioType,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      4,
      SubstanceDefinitionPolymerMonomerSetStartingMaterialSerializer.listSerializer,
      value.startingMaterial,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionPolymerMonomerSetStartingMaterialSerializer :
  FhirSerializer<SubstanceDefinition.Polymer.MonomerSet.StartingMaterial> {
  override val descriptor: SerialDescriptor = buildDescriptor("StartingMaterial", this)

  @JvmField
  internal val listSerializer:
    KSerializer<List<SubstanceDefinition.Polymer.MonomerSet.StartingMaterial>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("code", CodeableReferenceSerializer.descriptor)
    b.optionalElement("category", CodeableConceptSerializer.descriptor)
    b.boolPrim("isDefining")
    b.optionalElement("amount", QuantitySerializer.descriptor)
  }

  override fun deserialize(
    decoder: Decoder
  ): SubstanceDefinition.Polymer.MonomerSet.StartingMaterial {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var code: CodeableReference? = null
    var category: CodeableConcept? = null
    var isDefining: KotlinBoolean? = null
    var _isDefining: Element? = null
    var amount: Quantity? = null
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
              CodeableReferenceSerializer,
              null,
            )
        4 ->
          category =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        5 -> isDefining = compositeDecoder.decodeBooleanElement(descriptor, i)
        6 ->
          _isDefining =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 ->
          amount =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Polymer.MonomerSet.StartingMaterial(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      code = code,
      category = category,
      isDefining = ModelBoolean.of(isDefining, _isDefining),
      amount = amount,
    )
  }

  override fun serialize(
    encoder: Encoder,
    `value`: SubstanceDefinition.Polymer.MonomerSet.StartingMaterial,
  ) {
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
      CodeableReferenceSerializer,
      value.code,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      4,
      CodeableConceptSerializer,
      value.category,
    )
    compositeEncoder.encodeBooleanIfNotNull(descriptor, 5, value.isDefining?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.isDefining)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 7, QuantitySerializer, value.amount)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionPolymerRepeatSerializer :
  FhirSerializer<SubstanceDefinition.Polymer.Repeat> {
  override val descriptor: SerialDescriptor = buildDescriptor("Repeat", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Polymer.Repeat>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("averageMolecularFormula")
    b.optionalElement("repeatUnitAmountType", CodeableConceptSerializer.descriptor)
    b.optionalElement(
      "repeatUnit",
      SubstanceDefinitionPolymerRepeatRepeatUnitSerializer.listSerializer.descriptor,
    )
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Polymer.Repeat {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var averageMolecularFormula: KotlinString? = null
    var _averageMolecularFormula: Element? = null
    var repeatUnitAmountType: CodeableConcept? = null
    var repeatUnit: List<SubstanceDefinition.Polymer.Repeat.RepeatUnit>? = null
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
        3 -> averageMolecularFormula = compositeDecoder.decodeStringElement(descriptor, i)
        4 ->
          _averageMolecularFormula =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 ->
          repeatUnitAmountType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        6 ->
          repeatUnit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionPolymerRepeatRepeatUnitSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Polymer.Repeat(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      averageMolecularFormula = ModelString.of(averageMolecularFormula, _averageMolecularFormula),
      repeatUnitAmountType = repeatUnitAmountType,
      repeatUnit = listOrEmpty(repeatUnit),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Polymer.Repeat) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.averageMolecularFormula?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.averageMolecularFormula)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      5,
      CodeableConceptSerializer,
      value.repeatUnitAmountType,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      6,
      SubstanceDefinitionPolymerRepeatRepeatUnitSerializer.listSerializer,
      value.repeatUnit,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionPolymerRepeatRepeatUnitSerializer :
  FhirSerializer<SubstanceDefinition.Polymer.Repeat.RepeatUnit> {
  override val descriptor: SerialDescriptor = buildDescriptor("RepeatUnit", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Polymer.Repeat.RepeatUnit>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.strPrim("unit")
    b.optionalElement("orientation", CodeableConceptSerializer.descriptor)
    b.intPrim("amount")
    b.optionalElement(
      "degreeOfPolymerisation",
      SubstanceDefinitionPolymerRepeatRepeatUnitDegreeOfPolymerisationSerializer.listSerializer
        .descriptor,
    )
    b.optionalElement(
      "structuralRepresentation",
      listSerialDescriptor(
        lazyDescriptor(LazyDescriptorId.SubstanceDefinitionStructureRepresentationSerializer)
      ),
    )
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Polymer.Repeat.RepeatUnit {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var unit: KotlinString? = null
    var _unit: Element? = null
    var orientation: CodeableConcept? = null
    var amount: Int? = null
    var _amount: Element? = null
    var degreeOfPolymerisation:
      List<SubstanceDefinition.Polymer.Repeat.RepeatUnit.DegreeOfPolymerisation>? =
      null
    var structuralRepresentation: List<SubstanceDefinition.Structure.Representation>? = null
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
        3 -> unit = compositeDecoder.decodeStringElement(descriptor, i)
        4 ->
          _unit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 ->
          orientation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        6 -> amount = compositeDecoder.decodeIntElement(descriptor, i)
        7 ->
          _amount =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          degreeOfPolymerisation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionPolymerRepeatRepeatUnitDegreeOfPolymerisationSerializer
                .listSerializer,
              null,
            )
        9 ->
          structuralRepresentation =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionStructureRepresentationSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Polymer.Repeat.RepeatUnit(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      unit = ModelString.of(unit, _unit),
      orientation = orientation,
      amount = Integer.of(amount, _amount),
      degreeOfPolymerisation = listOrEmpty(degreeOfPolymerisation),
      structuralRepresentation = listOrEmpty(structuralRepresentation),
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Polymer.Repeat.RepeatUnit) {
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
    compositeEncoder.encodeStringIfNotNull(descriptor, 3, value.unit?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.unit)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      5,
      CodeableConceptSerializer,
      value.orientation,
    )
    compositeEncoder.encodeIntIfNotNull(descriptor, 6, value.amount?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.amount)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      8,
      SubstanceDefinitionPolymerRepeatRepeatUnitDegreeOfPolymerisationSerializer.listSerializer,
      value.degreeOfPolymerisation,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9,
      SubstanceDefinitionStructureRepresentationSerializer.listSerializer,
      value.structuralRepresentation,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionPolymerRepeatRepeatUnitDegreeOfPolymerisationSerializer :
  FhirSerializer<SubstanceDefinition.Polymer.Repeat.RepeatUnit.DegreeOfPolymerisation> {
  override val descriptor: SerialDescriptor = buildDescriptor("DegreeOfPolymerisation", this)

  @JvmField
  internal val listSerializer:
    KSerializer<List<SubstanceDefinition.Polymer.Repeat.RepeatUnit.DegreeOfPolymerisation>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("type", CodeableConceptSerializer.descriptor)
    b.intPrim("average")
    b.intPrim("low")
    b.intPrim("high")
  }

  override fun deserialize(
    decoder: Decoder
  ): SubstanceDefinition.Polymer.Repeat.RepeatUnit.DegreeOfPolymerisation {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var type: CodeableConcept? = null
    var average: Int? = null
    var _average: Element? = null
    var low: Int? = null
    var _low: Element? = null
    var high: Int? = null
    var _high: Element? = null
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
          type =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 -> average = compositeDecoder.decodeIntElement(descriptor, i)
        5 ->
          _average =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 -> low = compositeDecoder.decodeIntElement(descriptor, i)
        7 ->
          _low =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 -> high = compositeDecoder.decodeIntElement(descriptor, i)
        9 ->
          _high =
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
    return SubstanceDefinition.Polymer.Repeat.RepeatUnit.DegreeOfPolymerisation(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      type = type,
      average = Integer.of(average, _average),
      low = Integer.of(low, _low),
      high = Integer.of(high, _high),
    )
  }

  override fun serialize(
    encoder: Encoder,
    `value`: SubstanceDefinition.Polymer.Repeat.RepeatUnit.DegreeOfPolymerisation,
  ) {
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
      value.type,
    )
    compositeEncoder.encodeIntIfNotNull(descriptor, 4, value.average?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.average)
    compositeEncoder.encodeIntIfNotNull(descriptor, 6, value.low?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.low)
    compositeEncoder.encodeIntIfNotNull(descriptor, 8, value.high?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 9, value.high)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionProteinSerializer : FhirSerializer<SubstanceDefinition.Protein> {
  override val descriptor: SerialDescriptor = buildDescriptor("Protein", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Protein>> = ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("sequenceType", CodeableConceptSerializer.descriptor)
    b.intPrim("numberOfSubunits")
    b.strPrimList("disulfideLinkage")
    b.optionalElement(
      "subunit",
      SubstanceDefinitionProteinSubunitSerializer.listSerializer.descriptor,
    )
    b.optionalElement(
      "gene",
      SubstanceDefinitionNucleicAcidGeneSerializer.listSerializer.descriptor,
    )
    b.optionalElement("modificationType", CodeableConceptSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Protein {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var sequenceType: CodeableConcept? = null
    var numberOfSubunits: Int? = null
    var _numberOfSubunits: Element? = null
    var disulfideLinkage: List<KotlinString?>? = null
    var _disulfideLinkage: List<Element?>? = null
    var subunit: List<SubstanceDefinition.Protein.Subunit>? = null
    var gene: List<SubstanceDefinition.NucleicAcid.Gene>? = null
    var modificationType: CodeableConcept? = null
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
          sequenceType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 -> numberOfSubunits = compositeDecoder.decodeIntElement(descriptor, i)
        5 ->
          _numberOfSubunits =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 ->
          disulfideLinkage =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              stringNullableListSerializer,
              null,
            )
        7 ->
          _disulfideLinkage =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer.nullableListSerializer,
              null,
            )
        8 ->
          subunit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionProteinSubunitSerializer.listSerializer,
              null,
            )
        9 ->
          gene =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNucleicAcidGeneSerializer.listSerializer,
              null,
            )
        10 ->
          modificationType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    val disulfideLinkage_ =
      List(maxSize(disulfideLinkage, _disulfideLinkage)) { index ->
        entryRequired(
          ModelString.of(at(disulfideLinkage, index), at(_disulfideLinkage, index)),
          "SubstanceDefinition.Protein",
          "disulfideLinkage",
        )
      }
    return SubstanceDefinition.Protein(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      sequenceType = sequenceType,
      numberOfSubunits = Integer.of(numberOfSubunits, _numberOfSubunits),
      disulfideLinkage = disulfideLinkage_,
      subunit = listOrEmpty(subunit),
      gene = listOrEmpty(gene),
      modificationType = modificationType,
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Protein) {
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
      value.sequenceType,
    )
    compositeEncoder.encodeIntIfNotNull(descriptor, 4, value.numberOfSubunits?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.numberOfSubunits)
    if (!value.disulfideLinkage.isEmpty()) {
      compositeEncoder.encodeNullableListIfNotNull(
        descriptor,
        6,
        stringNullableListSerializer,
        value.disulfideLinkage.map { it.value },
      )
      compositeEncoder.encodePrimitiveElementList(descriptor, 7, value.disulfideLinkage)
    }
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      8,
      SubstanceDefinitionProteinSubunitSerializer.listSerializer,
      value.subunit,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      9,
      SubstanceDefinitionNucleicAcidGeneSerializer.listSerializer,
      value.gene,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      10,
      CodeableConceptSerializer,
      value.modificationType,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionProteinSubunitSerializer :
  FhirSerializer<SubstanceDefinition.Protein.Subunit> {
  override val descriptor: SerialDescriptor = buildDescriptor("Subunit", this)

  @JvmField
  internal val listSerializer: KSerializer<List<SubstanceDefinition.Protein.Subunit>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.intPrim("subunit")
    b.strPrim("sequence")
    b.intPrim("length")
    b.optionalElement("sequenceAttachment", AttachmentSerializer.descriptor)
    b.optionalElement("nTerminalModification", CodeableReferenceSerializer.descriptor)
    b.optionalElement("cTerminalModification", CodeableReferenceSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): SubstanceDefinition.Protein.Subunit {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var subunit: Int? = null
    var _subunit: Element? = null
    var sequence: KotlinString? = null
    var _sequence: Element? = null
    var length: Int? = null
    var _length: Element? = null
    var sequenceAttachment: Attachment? = null
    var nTerminalModification: CodeableReference? = null
    var cTerminalModification: CodeableReference? = null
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
        3 -> subunit = compositeDecoder.decodeIntElement(descriptor, i)
        4 ->
          _subunit =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 -> sequence = compositeDecoder.decodeStringElement(descriptor, i)
        6 ->
          _sequence =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        7 -> length = compositeDecoder.decodeIntElement(descriptor, i)
        8 ->
          _length =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        9 ->
          sequenceAttachment =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AttachmentSerializer,
              null,
            )
        10 ->
          nTerminalModification =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        11 ->
          cTerminalModification =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableReferenceSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return SubstanceDefinition.Protein.Subunit(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      subunit = Integer.of(subunit, _subunit),
      sequence = ModelString.of(sequence, _sequence),
      length = Integer.of(length, _length),
      sequenceAttachment = sequenceAttachment,
      nTerminalModification = nTerminalModification,
      cTerminalModification = cTerminalModification,
    )
  }

  override fun serialize(encoder: Encoder, `value`: SubstanceDefinition.Protein.Subunit) {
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
    compositeEncoder.encodeIntIfNotNull(descriptor, 3, value.subunit?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.subunit)
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.sequence?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.sequence)
    compositeEncoder.encodeIntIfNotNull(descriptor, 7, value.length?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 8, value.length)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      9,
      AttachmentSerializer,
      value.sequenceAttachment,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      10,
      CodeableReferenceSerializer,
      value.nTerminalModification,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      11,
      CodeableReferenceSerializer,
      value.cTerminalModification,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object SubstanceDefinitionSerializer : FhirResourceSerializer<SubstanceDefinition> {
  override val descriptor: SerialDescriptor = buildResourceDescriptor("SubstanceDefinition")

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
    b.optionalElement("identifier", IdentifierSerializer.listSerializer.descriptor)
    b.strPrim("version")
    b.optionalElement("status", CodeableConceptSerializer.descriptor)
    b.optionalElement("classification", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("domain", CodeableConceptSerializer.descriptor)
    b.optionalElement("grade", CodeableConceptSerializer.listSerializer.descriptor)
    b.optionalElement("glycosylationType", CodeableConceptSerializer.descriptor)
    b.strPrim("description")
    b.optionalElement("note", AnnotationSerializer.listSerializer.descriptor)
    b.optionalElement("manufacturer", ReferenceSerializer.listSerializer.descriptor)
    b.optionalElement("supplier", ReferenceSerializer.listSerializer.descriptor)
    b.optionalElement("moiety", SubstanceDefinitionMoietySerializer.listSerializer.descriptor)
    b.optionalElement(
      "characterization",
      SubstanceDefinitionCharacterizationSerializer.listSerializer.descriptor,
    )
    b.optionalElement("property", SubstanceDefinitionPropertySerializer.listSerializer.descriptor)
    b.optionalElement(
      "molecularWeight",
      SubstanceDefinitionMolecularWeightSerializer.listSerializer.descriptor,
    )
    b.optionalElement("structure", SubstanceDefinitionStructureSerializer.descriptor)
    b.optionalElement("code", SubstanceDefinitionCodeSerializer.listSerializer.descriptor)
    b.optionalElement("name", SubstanceDefinitionNameSerializer.listSerializer.descriptor)
    b.optionalElement(
      "relationship",
      SubstanceDefinitionRelationshipSerializer.listSerializer.descriptor,
    )
    b.optionalElement("sourceMaterial", SubstanceDefinitionSourceMaterialSerializer.descriptor)
    b.optionalElement("nucleicAcid", SubstanceDefinitionNucleicAcidSerializer.descriptor)
    b.optionalElement("polymer", SubstanceDefinitionPolymerSerializer.descriptor)
    b.optionalElement("protein", SubstanceDefinitionProteinSerializer.descriptor)
  }

  override fun deserializeInternal(
    compositeDecoder: CompositeDecoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
  ): SubstanceDefinition {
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
    var identifier: List<Identifier>? = null
    var version: KotlinString? = null
    var _version: Element? = null
    var status: CodeableConcept? = null
    var classification: List<CodeableConcept>? = null
    var domain: CodeableConcept? = null
    var grade: List<CodeableConcept>? = null
    var glycosylationType: CodeableConcept? = null
    var description: KotlinString? = null
    var _description: Element? = null
    var note: List<Annotation>? = null
    var manufacturer: List<Reference>? = null
    var supplier: List<Reference>? = null
    var moiety: List<SubstanceDefinition.Moiety>? = null
    var characterization: List<SubstanceDefinition.Characterization>? = null
    var `property`: List<SubstanceDefinition.Property>? = null
    var molecularWeight: List<SubstanceDefinition.MolecularWeight>? = null
    var structure: SubstanceDefinition.Structure? = null
    var code: List<SubstanceDefinition.Code>? = null
    var name: List<SubstanceDefinition.Name>? = null
    var relationship: List<SubstanceDefinition.Relationship>? = null
    var sourceMaterial: SubstanceDefinition.SourceMaterial? = null
    var nucleicAcid: SubstanceDefinition.NucleicAcid? = null
    var polymer: SubstanceDefinition.Polymer? = null
    var protein: SubstanceDefinition.Protein? = null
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
        10 ->
          identifier =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              IdentifierSerializer.listSerializer,
              null,
            )
        11 -> version = compositeDecoder.decodeStringElement(descriptor, i)
        12 ->
          _version =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        13 ->
          status =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        14 ->
          classification =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        15 ->
          domain =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        16 ->
          grade =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer.listSerializer,
              null,
            )
        17 ->
          glycosylationType =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        18 -> description = compositeDecoder.decodeStringElement(descriptor, i)
        19 ->
          _description =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        20 ->
          note =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AnnotationSerializer.listSerializer,
              null,
            )
        21 ->
          manufacturer =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        22 ->
          supplier =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        23 ->
          moiety =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionMoietySerializer.listSerializer,
              null,
            )
        24 ->
          characterization =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionCharacterizationSerializer.listSerializer,
              null,
            )
        25 ->
          `property` =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionPropertySerializer.listSerializer,
              null,
            )
        26 ->
          molecularWeight =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionMolecularWeightSerializer.listSerializer,
              null,
            )
        27 ->
          structure =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionStructureSerializer,
              null,
            )
        28 ->
          code =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionCodeSerializer.listSerializer,
              null,
            )
        29 ->
          name =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNameSerializer.listSerializer,
              null,
            )
        30 ->
          relationship =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionRelationshipSerializer.listSerializer,
              null,
            )
        31 ->
          sourceMaterial =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionSourceMaterialSerializer,
              null,
            )
        32 ->
          nucleicAcid =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionNucleicAcidSerializer,
              null,
            )
        33 ->
          polymer =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionPolymerSerializer,
              null,
            )
        34 ->
          protein =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              SubstanceDefinitionProteinSerializer,
              null,
            )
        else -> unknownIndex(descriptor, i)
      }
    }
    return SubstanceDefinition(
      id = id,
      meta = meta,
      implicitRules = Uri.of(implicitRules, _implicitRules),
      language = Code.of(language, _language),
      text = text,
      contained = listOrEmpty(contained),
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      identifier = listOrEmpty(identifier),
      version = ModelString.of(version, _version),
      status = status,
      classification = listOrEmpty(classification),
      domain = domain,
      grade = listOrEmpty(grade),
      glycosylationType = glycosylationType,
      description = Markdown.of(description, _description),
      note = listOrEmpty(note),
      manufacturer = listOrEmpty(manufacturer),
      supplier = listOrEmpty(supplier),
      moiety = listOrEmpty(moiety),
      characterization = listOrEmpty(characterization),
      `property` = listOrEmpty(`property`),
      molecularWeight = listOrEmpty(molecularWeight),
      structure = structure,
      code = listOrEmpty(code),
      name = listOrEmpty(name),
      relationship = listOrEmpty(relationship),
      sourceMaterial = sourceMaterial,
      nucleicAcid = nucleicAcid,
      polymer = polymer,
      protein = protein,
    )
  }

  override fun serializeInternal(
    compositeEncoder: CompositeEncoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
    `value`: SubstanceDefinition,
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
      IdentifierSerializer.listSerializer,
      value.identifier,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 11 + descriptorOffset, value.version?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 12 + descriptorOffset, value.version)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      13 + descriptorOffset,
      CodeableConceptSerializer,
      value.status,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      14 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.classification,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      15 + descriptorOffset,
      CodeableConceptSerializer,
      value.domain,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      16 + descriptorOffset,
      CodeableConceptSerializer.listSerializer,
      value.grade,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      17 + descriptorOffset,
      CodeableConceptSerializer,
      value.glycosylationType,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      18 + descriptorOffset,
      value.description?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 19 + descriptorOffset, value.description)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      20 + descriptorOffset,
      AnnotationSerializer.listSerializer,
      value.note,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      21 + descriptorOffset,
      ReferenceSerializer.listSerializer,
      value.manufacturer,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      22 + descriptorOffset,
      ReferenceSerializer.listSerializer,
      value.supplier,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      23 + descriptorOffset,
      SubstanceDefinitionMoietySerializer.listSerializer,
      value.moiety,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      24 + descriptorOffset,
      SubstanceDefinitionCharacterizationSerializer.listSerializer,
      value.characterization,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      25 + descriptorOffset,
      SubstanceDefinitionPropertySerializer.listSerializer,
      value.`property`,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      26 + descriptorOffset,
      SubstanceDefinitionMolecularWeightSerializer.listSerializer,
      value.molecularWeight,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      27 + descriptorOffset,
      SubstanceDefinitionStructureSerializer,
      value.structure,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      28 + descriptorOffset,
      SubstanceDefinitionCodeSerializer.listSerializer,
      value.code,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      29 + descriptorOffset,
      SubstanceDefinitionNameSerializer.listSerializer,
      value.name,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      30 + descriptorOffset,
      SubstanceDefinitionRelationshipSerializer.listSerializer,
      value.relationship,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      31 + descriptorOffset,
      SubstanceDefinitionSourceMaterialSerializer,
      value.sourceMaterial,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      32 + descriptorOffset,
      SubstanceDefinitionNucleicAcidSerializer,
      value.nucleicAcid,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      33 + descriptorOffset,
      SubstanceDefinitionPolymerSerializer,
      value.polymer,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      34 + descriptorOffset,
      SubstanceDefinitionProteinSerializer,
      value.protein,
    )
  }
}
