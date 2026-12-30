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
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Decimal
import dev.ohs.fhir.model.Element
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Extension
import dev.ohs.fhir.model.FhirDateTime
import dev.ohs.fhir.model.FhirDecimal
import dev.ohs.fhir.model.FhirResourceSerializer
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Integer
import dev.ohs.fhir.model.Meta
import dev.ohs.fhir.model.Narrative
import dev.ohs.fhir.model.Quantity
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.Resource
import dev.ohs.fhir.model.ResourcePolymorphicSerializer
import dev.ohs.fhir.model.String as ModelString
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.FinancialResourceStatusCodes
import dev.ohs.fhir.model.terminologies.RequestIntent
import dev.ohs.fhir.model.terminologies.RequestPriority
import dev.ohs.fhir.model.terminologies.VisionBase
import dev.ohs.fhir.model.terminologies.VisionEyes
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

internal object VisionPrescriptionLensSpecificationSerializer :
  FhirSerializer<VisionPrescription.LensSpecification> {
  override val descriptor: SerialDescriptor = buildDescriptor("LensSpecification", this)

  @JvmField
  internal val listSerializer: KSerializer<List<VisionPrescription.LensSpecification>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("product", CodeableConceptSerializer.descriptor)
    b.strPrim("eye")
    b.prim("sphere", FhirDecimalSerializer.descriptor)
    b.prim("cylinder", FhirDecimalSerializer.descriptor)
    b.intPrim("axis")
    b.optionalElement(
      "prism",
      VisionPrescriptionLensSpecificationPrismSerializer.listSerializer.descriptor,
    )
    b.prim("add", FhirDecimalSerializer.descriptor)
    b.prim("power", FhirDecimalSerializer.descriptor)
    b.prim("backCurve", FhirDecimalSerializer.descriptor)
    b.prim("diameter", FhirDecimalSerializer.descriptor)
    b.optionalElement("duration", QuantitySerializer.descriptor)
    b.strPrim("color")
    b.strPrim("brand")
    b.optionalElement("note", AnnotationSerializer.listSerializer.descriptor)
  }

  override fun deserialize(decoder: Decoder): VisionPrescription.LensSpecification {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var product: CodeableConcept? = null
    var eye: VisionEyes? = null
    var _eye: Element? = null
    var sphere: FhirDecimal? = null
    var _sphere: Element? = null
    var cylinder: FhirDecimal? = null
    var _cylinder: Element? = null
    var axis: Int? = null
    var _axis: Element? = null
    var prism: List<VisionPrescription.LensSpecification.Prism>? = null
    var add: FhirDecimal? = null
    var _add: Element? = null
    var power: FhirDecimal? = null
    var _power: Element? = null
    var backCurve: FhirDecimal? = null
    var _backCurve: Element? = null
    var diameter: FhirDecimal? = null
    var _diameter: Element? = null
    var duration: Quantity? = null
    var color: KotlinString? = null
    var _color: Element? = null
    var brand: KotlinString? = null
    var _brand: Element? = null
    var note: List<Annotation>? = null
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
          product =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              CodeableConceptSerializer,
              null,
            )
        4 -> eye = VisionEyes.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        5 ->
          _eye =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        6 ->
          sphere =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        7 ->
          _sphere =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        8 ->
          cylinder =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        9 ->
          _cylinder =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        10 -> axis = compositeDecoder.decodeIntElement(descriptor, i)
        11 ->
          _axis =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        12 ->
          prism =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              VisionPrescriptionLensSpecificationPrismSerializer.listSerializer,
              null,
            )
        13 ->
          add =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        14 ->
          _add =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        15 ->
          power =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        16 ->
          _power =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        17 ->
          backCurve =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        18 ->
          _backCurve =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        19 ->
          diameter =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        20 ->
          _diameter =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        21 ->
          duration =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              QuantitySerializer,
              null,
            )
        22 -> color = compositeDecoder.decodeStringElement(descriptor, i)
        23 ->
          _color =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        24 -> brand = compositeDecoder.decodeStringElement(descriptor, i)
        25 ->
          _brand =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        26 ->
          note =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              AnnotationSerializer.listSerializer,
              null,
            )
        CompositeDecoder.DECODE_DONE -> break
        else -> unknownIndex(descriptor, i)
      }
    }
    compositeDecoder.endStructure(descriptor)
    return VisionPrescription.LensSpecification(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      product = required(product, "VisionPrescription.LensSpecification", "product"),
      eye = required(Enumeration.of(eye, _eye), "VisionPrescription.LensSpecification", "eye"),
      sphere = Decimal.of(sphere, _sphere),
      cylinder = Decimal.of(cylinder, _cylinder),
      axis = Integer.of(axis, _axis),
      prism = listOrEmpty(prism),
      add = Decimal.of(add, _add),
      power = Decimal.of(power, _power),
      backCurve = Decimal.of(backCurve, _backCurve),
      diameter = Decimal.of(diameter, _diameter),
      duration = duration,
      color = ModelString.of(color, _color),
      brand = ModelString.of(brand, _brand),
      note = listOrEmpty(note),
    )
  }

  override fun serialize(encoder: Encoder, `value`: VisionPrescription.LensSpecification) {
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
    compositeEncoder.encodeSerializableElement(
      descriptor,
      3,
      CodeableConceptSerializer,
      value.product,
    )
    compositeEncoder.encodeStringIfNotNull(descriptor, 4, value.eye.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 5, value.eye)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      6,
      FhirDecimalSerializer,
      value.sphere?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 7, value.sphere)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      8,
      FhirDecimalSerializer,
      value.cylinder?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 9, value.cylinder)
    compositeEncoder.encodeIntIfNotNull(descriptor, 10, value.axis?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 11, value.axis)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      12,
      VisionPrescriptionLensSpecificationPrismSerializer.listSerializer,
      value.prism,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      13,
      FhirDecimalSerializer,
      value.add?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 14, value.add)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      15,
      FhirDecimalSerializer,
      value.power?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 16, value.power)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      17,
      FhirDecimalSerializer,
      value.backCurve?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 18, value.backCurve)
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      19,
      FhirDecimalSerializer,
      value.diameter?.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 20, value.diameter)
    compositeEncoder.encodeSerializableIfNotNull(descriptor, 21, QuantitySerializer, value.duration)
    compositeEncoder.encodeStringIfNotNull(descriptor, 22, value.color?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 23, value.color)
    compositeEncoder.encodeStringIfNotNull(descriptor, 24, value.brand?.value)
    compositeEncoder.encodeElementIfNotNull(descriptor, 25, value.brand)
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      26,
      AnnotationSerializer.listSerializer,
      value.note,
    )
    compositeEncoder.endStructure(descriptor)
  }
}

internal object VisionPrescriptionLensSpecificationPrismSerializer :
  FhirSerializer<VisionPrescription.LensSpecification.Prism> {
  override val descriptor: SerialDescriptor = buildDescriptor("Prism", this)

  @JvmField
  internal val listSerializer: KSerializer<List<VisionPrescription.LensSpecification.Prism>> =
    ListSerializer(this)

  override fun buildDescriptor(b: ClassSerialDescriptorBuilder) {
    b.str("id")
    b.optionalElement("extension", ExtensionSerializer.listSerializer.descriptor)
    b.optionalElement("modifierExtension", ExtensionSerializer.listSerializer.descriptor)
    b.prim("amount", FhirDecimalSerializer.descriptor)
    b.strPrim("base")
  }

  override fun deserialize(decoder: Decoder): VisionPrescription.LensSpecification.Prism {
    val descriptor = this.descriptor
    val compositeDecoder = decoder.beginStructure(descriptor)
    var id: KotlinString? = null
    var extension: List<Extension>? = null
    var modifierExtension: List<Extension>? = null
    var amount: FhirDecimal? = null
    var _amount: Element? = null
    var base: VisionBase? = null
    var _base: Element? = null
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
          amount =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              FhirDecimalSerializer,
              null,
            )
        4 ->
          _amount =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        5 -> base = VisionBase.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        6 ->
          _base =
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
    return VisionPrescription.LensSpecification.Prism(
      id = id,
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      amount =
        required(
          Decimal.of(amount, _amount),
          "VisionPrescription.LensSpecification.Prism",
          "amount",
        ),
      base =
        required(Enumeration.of(base, _base), "VisionPrescription.LensSpecification.Prism", "base"),
    )
  }

  override fun serialize(encoder: Encoder, `value`: VisionPrescription.LensSpecification.Prism) {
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
      FhirDecimalSerializer,
      value.amount.value,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 4, value.amount)
    compositeEncoder.encodeStringIfNotNull(descriptor, 5, value.base.value?.code)
    compositeEncoder.encodeElementIfNotNull(descriptor, 6, value.base)
    compositeEncoder.endStructure(descriptor)
  }
}

internal object VisionPrescriptionSerializer : FhirResourceSerializer<VisionPrescription> {
  override val descriptor: SerialDescriptor = buildResourceDescriptor("VisionPrescription")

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
    b.optionalElement("basedOn", ReferenceSerializer.listSerializer.descriptor)
    b.optionalElement("groupIdentifier", IdentifierSerializer.descriptor)
    b.strPrim("status")
    b.strPrim("intent")
    b.strPrim("priority")
    b.strPrim("created")
    b.optionalElement("patient", ReferenceSerializer.descriptor)
    b.optionalElement("encounter", ReferenceSerializer.descriptor)
    b.strPrim("dateWritten")
    b.strPrim("effectiveEndDate")
    b.optionalElement("prescriber", ReferenceSerializer.descriptor)
    b.optionalElement(
      "lensSpecification",
      VisionPrescriptionLensSpecificationSerializer.listSerializer.descriptor,
    )
  }

  override fun deserializeInternal(
    compositeDecoder: CompositeDecoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
  ): VisionPrescription {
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
    var basedOn: List<Reference>? = null
    var groupIdentifier: Identifier? = null
    var status: FinancialResourceStatusCodes? = null
    var _status: Element? = null
    var intent: RequestIntent? = null
    var _intent: Element? = null
    var priority: RequestPriority? = null
    var _priority: Element? = null
    var created: FhirDateTime? = null
    var _created: Element? = null
    var patient: Reference? = null
    var encounter: Reference? = null
    var dateWritten: FhirDateTime? = null
    var _dateWritten: Element? = null
    var effectiveEndDate: FhirDateTime? = null
    var _effectiveEndDate: Element? = null
    var prescriber: Reference? = null
    var lensSpecification: List<VisionPrescription.LensSpecification>? = null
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
        11 ->
          basedOn =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer.listSerializer,
              null,
            )
        12 ->
          groupIdentifier =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              IdentifierSerializer,
              null,
            )
        13 ->
          status =
            FinancialResourceStatusCodes.fromCode(
              compositeDecoder.decodeStringElement(descriptor, i)
            )
        14 ->
          _status =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        15 -> intent = RequestIntent.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        16 ->
          _intent =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        17 ->
          priority = RequestPriority.fromCode(compositeDecoder.decodeStringElement(descriptor, i))
        18 ->
          _priority =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        19 -> created = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        20 ->
          _created =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        21 ->
          patient =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        22 ->
          encounter =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        23 ->
          dateWritten = FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        24 ->
          _dateWritten =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        25 ->
          effectiveEndDate =
            FhirDateTime.fromString(compositeDecoder.decodeStringElement(descriptor, i))
        26 ->
          _effectiveEndDate =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ElementSerializer,
              null,
            )
        27 ->
          prescriber =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              ReferenceSerializer,
              null,
            )
        28 ->
          lensSpecification =
            compositeDecoder.decodeNullableSerializableElement(
              descriptor,
              i,
              VisionPrescriptionLensSpecificationSerializer.listSerializer,
              null,
            )
        else -> unknownIndex(descriptor, i)
      }
    }
    return VisionPrescription(
      id = id,
      meta = meta,
      implicitRules = Uri.of(implicitRules, _implicitRules),
      language = Code.of(language, _language),
      text = text,
      contained = listOrEmpty(contained),
      extension = listOrEmpty(extension),
      modifierExtension = listOrEmpty(modifierExtension),
      identifier = listOrEmpty(identifier),
      basedOn = listOrEmpty(basedOn),
      groupIdentifier = groupIdentifier,
      status = required(Enumeration.of(status, _status), "VisionPrescription", "status"),
      intent = required(Enumeration.of(intent, _intent), "VisionPrescription", "intent"),
      priority = Enumeration.of(priority, _priority),
      created = required(DateTime.of(created, _created), "VisionPrescription", "created"),
      patient = required(patient, "VisionPrescription", "patient"),
      encounter = encounter,
      dateWritten =
        required(DateTime.of(dateWritten, _dateWritten), "VisionPrescription", "dateWritten"),
      effectiveEndDate = DateTime.of(effectiveEndDate, _effectiveEndDate),
      prescriber = required(prescriber, "VisionPrescription", "prescriber"),
      lensSpecification = listOrEmpty(lensSpecification),
    )
  }

  override fun serializeInternal(
    compositeEncoder: CompositeEncoder,
    descriptor: SerialDescriptor,
    descriptorOffset: Int,
    `value`: VisionPrescription,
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
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      11 + descriptorOffset,
      ReferenceSerializer.listSerializer,
      value.basedOn,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      12 + descriptorOffset,
      IdentifierSerializer,
      value.groupIdentifier,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      13 + descriptorOffset,
      value.status.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 14 + descriptorOffset, value.status)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      15 + descriptorOffset,
      value.intent.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 16 + descriptorOffset, value.intent)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      17 + descriptorOffset,
      value.priority?.value?.code,
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 18 + descriptorOffset, value.priority)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      19 + descriptorOffset,
      value.created.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 20 + descriptorOffset, value.created)
    compositeEncoder.encodeSerializableElement(
      descriptor,
      21 + descriptorOffset,
      ReferenceSerializer,
      value.patient,
    )
    compositeEncoder.encodeSerializableIfNotNull(
      descriptor,
      22 + descriptorOffset,
      ReferenceSerializer,
      value.encounter,
    )
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      23 + descriptorOffset,
      value.dateWritten.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(descriptor, 24 + descriptorOffset, value.dateWritten)
    compositeEncoder.encodeStringIfNotNull(
      descriptor,
      25 + descriptorOffset,
      value.effectiveEndDate?.value?.toString(),
    )
    compositeEncoder.encodeElementIfNotNull(
      descriptor,
      26 + descriptorOffset,
      value.effectiveEndDate,
    )
    compositeEncoder.encodeSerializableElement(
      descriptor,
      27 + descriptorOffset,
      ReferenceSerializer,
      value.prescriber,
    )
    compositeEncoder.encodeListIfNotEmpty(
      descriptor,
      28 + descriptorOffset,
      VisionPrescriptionLensSpecificationSerializer.listSerializer,
      value.lensSpecification,
    )
  }
}
