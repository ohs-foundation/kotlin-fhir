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

package dev.ohs.fhir.model

import dev.ohs.fhir.model.serializers.ParametersParameterSerializer
import dev.ohs.fhir.model.serializers.ParametersSerializer
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * This resource is used to pass information into and back from an operation (whether invoked
 * directly from REST or within a messaging environment). It is not persisted or allowed to be
 * referenced by other resources except as described in the definition of the Parameters resource.
 */
@Serializable(with = ParametersSerializer::class)
@SerialName("Parameters")
public data class Parameters(
  /**
   * The logical id of the resource, as used in the URL for the resource. Once assigned, this value
   * never changes.
   *
   * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
   * like the create and conditional update. Otherwise, the use of the resource id depends on the
   * given use case.
   */
  override val id: kotlin.String? = null,
  /**
   * The metadata about the resource. This is content that is maintained by the infrastructure.
   * Changes to the content might not always be associated with version changes to the resource.
   */
  override val meta: Meta? = null,
  /**
   * A reference to a set of rules that were followed when the resource was constructed, and which
   * must be understood when processing the content. Often, this is a reference to an implementation
   * guide that defines the special rules along with other profiles etc. For DomainResources, if
   * more than one implicitRules policy applies, additional policies may be conveyed using the
   * [additionalImplicitRules](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-additionalImplicitRules.html)
   * extension.
   *
   * Asserting this rule set restricts the content to be only understood by a limited set of trading
   * partners. This inherently limits the usefulness of the data in the long term. However, the
   * existing health eco-system is highly fractured, and not yet ready to define, collect, and
   * exchange data in a generally computable sense. Wherever possible, implementers and/or
   * specification writers should avoid using this element. Often, when used, the URL is a reference
   * to an implementation guide that defines these special rules as part of its narrative along with
   * other profiles, value sets, etc.
   */
  override val implicitRules: Uri? = null,
  /**
   * The base language in which the resource is written.
   *
   * Language is provided to support indexing and accessibility (typically, services such as text to
   * speech use the language tag). The html language tag in the narrative applies to the narrative.
   * The language tag on the resource may be used to specify the language of other presentations
   * generated from the data in the resource. Not all the content has to be in the base language.
   * The Resource.language should not be assumed to apply to the narrative automatically. If a
   * language is specified, it should it also be specified on the div element in the html (see rules
   * in HTML5 for information about the relationship between xml:lang and the html lang attribute).
   */
  override val language: Code? = null,
  /** A parameter passed to or received from the operation. */
  public val parameter: List<Parameter> = listOf(),
) : Resource() {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.parameter = parameter.toBuilderList()
    return builder
  }

  /** A parameter passed to or received from the operation. */
  @Serializable(with = ParametersParameterSerializer::class)
  public data class Parameter(
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    override val id: kotlin.String? = null,
    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the element. To make the use of extensions safe and managable, there is a strict set of
     * governance applied to the definition and use of extensions. Though any implementer can define
     * an extension, there is a set of requirements that SHALL be met as part of the definition of
     * the extension.
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    override val extension: List<Extension> = listOf(),
    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the element and that modifies the understanding of the element in which it is contained
     * and/or the understanding of the containing element's descendants. Usually modifier elements
     * provide negation or qualification. To make the use of extensions safe and managable, there is
     * a strict set of governance applied to the definition and use of extensions. Though any
     * implementer can define an extension, there is a set of requirements that SHALL be met as part
     * of the definition of the extension. Applications processing a resource are required to check
     * for modifier extensions.
     *
     * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
     * DomainResource (including cannot change the meaning of modifierExtension itself).
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    override val modifierExtension: List<Extension> = listOf(),
    /** The name of the parameter (reference to the operation definition). */
    public val name: String,
    /** Conveys the content if the parameter is a data type. */
    public val `value`: Value? = null,
    /**
     * Conveys the content if the parameter is a whole resource.
     *
     * This may be a resource defined in the FHIR specification, or an
     * [additional resource](resource.html#additional). When resolving references in resources, the
     * operation definition may specify how references may be resolved between parameters. If a
     * reference cannot be resolved between the parameters, the application should fall back to its
     * general resource resolution methods.
     */
    public val resource: Resource? = null,
    /** A named part of a multi-part parameter. */
    public val part: List<Parameter> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(name.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.`value` = `value`
      builder.resource = resource?.toBuilder()
      builder.part = part.toBuilderList()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asBase64Binary(): Base64Binary? = this as? Base64Binary

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asCanonical(): Canonical? = this as? Canonical

      public fun asCode(): Code? = this as? Code

      public fun asDate(): Date? = this as? Date

      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asDecimal(): Decimal? = this as? Decimal

      public fun asId(): Id? = this as? Id

      public fun asInstant(): Instant? = this as? Instant

      public fun asInteger(): Integer? = this as? Integer

      public fun asInteger64(): Integer64? = this as? Integer64

      public fun asMarkdown(): Markdown? = this as? Markdown

      public fun asOid(): Oid? = this as? Oid

      public fun asPositiveInt(): PositiveInt? = this as? PositiveInt

      public fun asString(): String? = this as? String

      public fun asTime(): Time? = this as? Time

      public fun asUnsignedInt(): UnsignedInt? = this as? UnsignedInt

      public fun asUri(): Uri? = this as? Uri

      public fun asUrl(): Url? = this as? Url

      public fun asUuid(): Uuid? = this as? Uuid

      public fun asAddress(): Address? = this as? Address

      public fun asAge(): Age? = this as? Age

      public fun asAnnotation(): Annotation? = this as? Annotation

      public fun asAttachment(): Attachment? = this as? Attachment

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asCodeableReference(): CodeableReference? = this as? CodeableReference

      public fun asCoding(): Coding? = this as? Coding

      public fun asContactPoint(): ContactPoint? = this as? ContactPoint

      public fun asCount(): Count? = this as? Count

      public fun asDistance(): Distance? = this as? Distance

      public fun asDuration(): Duration? = this as? Duration

      public fun asHumanName(): HumanName? = this as? HumanName

      public fun asIdentifier(): Identifier? = this as? Identifier

      public fun asMoney(): Money? = this as? Money

      public fun asPeriod(): Period? = this as? Period

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asRatio(): Ratio? = this as? Ratio

      public fun asRatioRange(): RatioRange? = this as? RatioRange

      public fun asReference(): Reference? = this as? Reference

      public fun asSampledData(): SampledData? = this as? SampledData

      public fun asSignature(): Signature? = this as? Signature

      public fun asTiming(): Timing? = this as? Timing

      public fun asContactDetail(): ContactDetail? = this as? ContactDetail

      public fun asDataRequirement(): DataRequirement? = this as? DataRequirement

      public fun asExpression(): Expression? = this as? Expression

      public fun asParameterDefinition(): ParameterDefinition? = this as? ParameterDefinition

      public fun asRelatedArtifact(): RelatedArtifact? = this as? RelatedArtifact

      public fun asTriggerDefinition(): TriggerDefinition? = this as? TriggerDefinition

      public fun asUsageContext(): UsageContext? = this as? UsageContext

      public fun asAvailability(): Availability? = this as? Availability

      public fun asExtendedContactDetail(): ExtendedContactDetail? = this as? ExtendedContactDetail

      public fun asVirtualServiceDetail(): VirtualServiceDetail? = this as? VirtualServiceDetail

      public fun asDosage(): Dosage? = this as? Dosage

      public fun asMeta(): Meta? = this as? Meta

      public data class Base64Binary(override val `value`: dev.ohs.fhir.model.Base64Binary) : Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Value

      public data class Code(override val `value`: dev.ohs.fhir.model.Code) : Value

      public data class Date(override val `value`: dev.ohs.fhir.model.Date) : Value

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Value

      public data class Decimal(override val `value`: dev.ohs.fhir.model.Decimal) : Value

      public data class Id(override val `value`: dev.ohs.fhir.model.Id) : Value

      public data class Instant(override val `value`: dev.ohs.fhir.model.Instant) : Value

      public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Value

      public data class Integer64(override val `value`: dev.ohs.fhir.model.Integer64) : Value

      public data class Markdown(override val `value`: dev.ohs.fhir.model.Markdown) : Value

      public data class Oid(override val `value`: dev.ohs.fhir.model.Oid) : Value

      public data class PositiveInt(override val `value`: dev.ohs.fhir.model.PositiveInt) : Value

      public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

      public data class Time(override val `value`: dev.ohs.fhir.model.Time) : Value

      public data class UnsignedInt(override val `value`: dev.ohs.fhir.model.UnsignedInt) : Value

      public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : Value

      public data class Url(override val `value`: dev.ohs.fhir.model.Url) : Value

      public data class Uuid(override val `value`: dev.ohs.fhir.model.Uuid) : Value

      public data class Address(override val `value`: dev.ohs.fhir.model.Address) : Value

      public data class Age(override val `value`: dev.ohs.fhir.model.Age) : Value

      public data class Annotation(override val `value`: dev.ohs.fhir.model.Annotation) : Value

      public data class Attachment(override val `value`: dev.ohs.fhir.model.Attachment) : Value

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class CodeableReference(
        override val `value`: dev.ohs.fhir.model.CodeableReference
      ) : Value

      public data class Coding(override val `value`: dev.ohs.fhir.model.Coding) : Value

      public data class ContactPoint(override val `value`: dev.ohs.fhir.model.ContactPoint) : Value

      public data class Count(override val `value`: dev.ohs.fhir.model.Count) : Value

      public data class Distance(override val `value`: dev.ohs.fhir.model.Distance) : Value

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : Value

      public data class HumanName(override val `value`: dev.ohs.fhir.model.HumanName) : Value

      public data class Identifier(override val `value`: dev.ohs.fhir.model.Identifier) : Value

      public data class Money(override val `value`: dev.ohs.fhir.model.Money) : Value

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Value

      public data class RatioRange(override val `value`: dev.ohs.fhir.model.RatioRange) : Value

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

      public data class SampledData(override val `value`: dev.ohs.fhir.model.SampledData) : Value

      public data class Signature(override val `value`: dev.ohs.fhir.model.Signature) : Value

      public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) : Value

      public data class ContactDetail(override val `value`: dev.ohs.fhir.model.ContactDetail) :
        Value

      public data class DataRequirement(override val `value`: dev.ohs.fhir.model.DataRequirement) :
        Value

      public data class Expression(override val `value`: dev.ohs.fhir.model.Expression) : Value

      public data class ParameterDefinition(
        override val `value`: dev.ohs.fhir.model.ParameterDefinition
      ) : Value

      public data class RelatedArtifact(override val `value`: dev.ohs.fhir.model.RelatedArtifact) :
        Value

      public data class TriggerDefinition(
        override val `value`: dev.ohs.fhir.model.TriggerDefinition
      ) : Value

      public data class UsageContext(override val `value`: dev.ohs.fhir.model.UsageContext) : Value

      public data class Availability(override val `value`: dev.ohs.fhir.model.Availability) : Value

      public data class ExtendedContactDetail(
        override val `value`: dev.ohs.fhir.model.ExtendedContactDetail
      ) : Value

      public data class VirtualServiceDetail(
        override val `value`: dev.ohs.fhir.model.VirtualServiceDetail
      ) : Value

      public data class Dosage(override val `value`: dev.ohs.fhir.model.Dosage) : Value

      public data class Meta(override val `value`: dev.ohs.fhir.model.Meta) : Value

      public companion object {
        internal fun from(
          base64BinaryValue: dev.ohs.fhir.model.Base64Binary?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          canonicalValue: dev.ohs.fhir.model.Canonical?,
          codeValue: dev.ohs.fhir.model.Code?,
          dateValue: dev.ohs.fhir.model.Date?,
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          decimalValue: dev.ohs.fhir.model.Decimal?,
          idValue: dev.ohs.fhir.model.Id?,
          instantValue: dev.ohs.fhir.model.Instant?,
          integerValue: dev.ohs.fhir.model.Integer?,
          integer64Value: dev.ohs.fhir.model.Integer64?,
          markdownValue: dev.ohs.fhir.model.Markdown?,
          oidValue: dev.ohs.fhir.model.Oid?,
          positiveIntValue: dev.ohs.fhir.model.PositiveInt?,
          stringValue: dev.ohs.fhir.model.String?,
          timeValue: dev.ohs.fhir.model.Time?,
          unsignedIntValue: dev.ohs.fhir.model.UnsignedInt?,
          uriValue: dev.ohs.fhir.model.Uri?,
          urlValue: dev.ohs.fhir.model.Url?,
          uuidValue: dev.ohs.fhir.model.Uuid?,
          addressValue: dev.ohs.fhir.model.Address?,
          ageValue: dev.ohs.fhir.model.Age?,
          annotationValue: dev.ohs.fhir.model.Annotation?,
          attachmentValue: dev.ohs.fhir.model.Attachment?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          codeableReferenceValue: dev.ohs.fhir.model.CodeableReference?,
          codingValue: dev.ohs.fhir.model.Coding?,
          contactPointValue: dev.ohs.fhir.model.ContactPoint?,
          countValue: dev.ohs.fhir.model.Count?,
          distanceValue: dev.ohs.fhir.model.Distance?,
          durationValue: dev.ohs.fhir.model.Duration?,
          humanNameValue: dev.ohs.fhir.model.HumanName?,
          identifierValue: dev.ohs.fhir.model.Identifier?,
          moneyValue: dev.ohs.fhir.model.Money?,
          periodValue: dev.ohs.fhir.model.Period?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          ratioValue: dev.ohs.fhir.model.Ratio?,
          ratioRangeValue: dev.ohs.fhir.model.RatioRange?,
          referenceValue: dev.ohs.fhir.model.Reference?,
          sampledDataValue: dev.ohs.fhir.model.SampledData?,
          signatureValue: dev.ohs.fhir.model.Signature?,
          timingValue: dev.ohs.fhir.model.Timing?,
          contactDetailValue: dev.ohs.fhir.model.ContactDetail?,
          dataRequirementValue: dev.ohs.fhir.model.DataRequirement?,
          expressionValue: dev.ohs.fhir.model.Expression?,
          parameterDefinitionValue: dev.ohs.fhir.model.ParameterDefinition?,
          relatedArtifactValue: dev.ohs.fhir.model.RelatedArtifact?,
          triggerDefinitionValue: dev.ohs.fhir.model.TriggerDefinition?,
          usageContextValue: dev.ohs.fhir.model.UsageContext?,
          availabilityValue: dev.ohs.fhir.model.Availability?,
          extendedContactDetailValue: dev.ohs.fhir.model.ExtendedContactDetail?,
          virtualServiceDetailValue: dev.ohs.fhir.model.VirtualServiceDetail?,
          dosageValue: dev.ohs.fhir.model.Dosage?,
          metaValue: dev.ohs.fhir.model.Meta?,
        ): Value? {
          if (base64BinaryValue != null) return Base64Binary(base64BinaryValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (canonicalValue != null) return Canonical(canonicalValue)
          if (codeValue != null) return Code(codeValue)
          if (dateValue != null) return Date(dateValue)
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (decimalValue != null) return Decimal(decimalValue)
          if (idValue != null) return Id(idValue)
          if (instantValue != null) return Instant(instantValue)
          if (integerValue != null) return Integer(integerValue)
          if (integer64Value != null) return Integer64(integer64Value)
          if (markdownValue != null) return Markdown(markdownValue)
          if (oidValue != null) return Oid(oidValue)
          if (positiveIntValue != null) return PositiveInt(positiveIntValue)
          if (stringValue != null) return String(stringValue)
          if (timeValue != null) return Time(timeValue)
          if (unsignedIntValue != null) return UnsignedInt(unsignedIntValue)
          if (uriValue != null) return Uri(uriValue)
          if (urlValue != null) return Url(urlValue)
          if (uuidValue != null) return Uuid(uuidValue)
          if (addressValue != null) return Address(addressValue)
          if (ageValue != null) return Age(ageValue)
          if (annotationValue != null) return Annotation(annotationValue)
          if (attachmentValue != null) return Attachment(attachmentValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (codeableReferenceValue != null) return CodeableReference(codeableReferenceValue)
          if (codingValue != null) return Coding(codingValue)
          if (contactPointValue != null) return ContactPoint(contactPointValue)
          if (countValue != null) return Count(countValue)
          if (distanceValue != null) return Distance(distanceValue)
          if (durationValue != null) return Duration(durationValue)
          if (humanNameValue != null) return HumanName(humanNameValue)
          if (identifierValue != null) return Identifier(identifierValue)
          if (moneyValue != null) return Money(moneyValue)
          if (periodValue != null) return Period(periodValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (ratioValue != null) return Ratio(ratioValue)
          if (ratioRangeValue != null) return RatioRange(ratioRangeValue)
          if (referenceValue != null) return Reference(referenceValue)
          if (sampledDataValue != null) return SampledData(sampledDataValue)
          if (signatureValue != null) return Signature(signatureValue)
          if (timingValue != null) return Timing(timingValue)
          if (contactDetailValue != null) return ContactDetail(contactDetailValue)
          if (dataRequirementValue != null) return DataRequirement(dataRequirementValue)
          if (expressionValue != null) return Expression(expressionValue)
          if (parameterDefinitionValue != null) return ParameterDefinition(parameterDefinitionValue)
          if (relatedArtifactValue != null) return RelatedArtifact(relatedArtifactValue)
          if (triggerDefinitionValue != null) return TriggerDefinition(triggerDefinitionValue)
          if (usageContextValue != null) return UsageContext(usageContextValue)
          if (availabilityValue != null) return Availability(availabilityValue)
          if (extendedContactDetailValue != null)
            return ExtendedContactDetail(extendedContactDetailValue)
          if (virtualServiceDetailValue != null)
            return VirtualServiceDetail(virtualServiceDetailValue)
          if (dosageValue != null) return Dosage(dosageValue)
          if (metaValue != null) return Meta(metaValue)
          return null
        }
      }
    }

    public class Builder(
      /** The name of the parameter (reference to the operation definition). */
      public var name: String.Builder
    ) : FhirBuilder {
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      public var id: kotlin.String? = null

      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element. To make the use of extensions safe and managable, there is a strict set of
       * governance applied to the definition and use of extensions. Though any implementer can
       * define an extension, there is a set of requirements that SHALL be met as part of the
       * definition of the extension.
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      public var extension: MutableList<Extension.Builder> = mutableListOf()

      /**
       * May be used to represent additional information that is not part of the basic definition of
       * the element and that modifies the understanding of the element in which it is contained
       * and/or the understanding of the containing element's descendants. Usually modifier elements
       * provide negation or qualification. To make the use of extensions safe and managable, there
       * is a strict set of governance applied to the definition and use of extensions. Though any
       * implementer can define an extension, there is a set of requirements that SHALL be met as
       * part of the definition of the extension. Applications processing a resource are required to
       * check for modifier extensions.
       *
       * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
       * DomainResource (including cannot change the meaning of modifierExtension itself).
       *
       * There can be no stigma associated with the use of extensions by any application, project,
       * or standard - regardless of the institution or jurisdiction that uses or defines the
       * extensions. The use of extensions is what allows the FHIR specification to retain a core
       * level of simplicity for everyone.
       */
      public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

      /** Conveys the content if the parameter is a data type. */
      public var `value`: Value? = null

      /**
       * Conveys the content if the parameter is a whole resource.
       *
       * This may be a resource defined in the FHIR specification, or an
       * [additional resource](resource.html#additional). When resolving references in resources,
       * the operation definition may specify how references may be resolved between parameters. If
       * a reference cannot be resolved between the parameters, the application should fall back to
       * its general resource resolution methods.
       */
      public var resource: Resource.Builder? = null

      /** A named part of a multi-part parameter. */
      public var part: MutableList<Builder> = mutableListOf()

      override fun build(): Parameter =
        Parameter(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          name = name.build(),
          `value` = `value`,
          resource = resource?.build(),
          part = part.buildList(),
        )
    }
  }

  public class Builder() : Resource.Builder() {
    /**
     * The logical id of the resource, as used in the URL for the resource. Once assigned, this
     * value never changes.
     *
     * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
     * like the create and conditional update. Otherwise, the use of the resource id depends on the
     * given use case.
     */
    override var id: kotlin.String? = null

    /**
     * The metadata about the resource. This is content that is maintained by the infrastructure.
     * Changes to the content might not always be associated with version changes to the resource.
     */
    public var meta: Meta.Builder? = null

    /**
     * A reference to a set of rules that were followed when the resource was constructed, and which
     * must be understood when processing the content. Often, this is a reference to an
     * implementation guide that defines the special rules along with other profiles etc. For
     * DomainResources, if more than one implicitRules policy applies, additional policies may be
     * conveyed using the
     * [additionalImplicitRules](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-additionalImplicitRules.html)
     * extension.
     *
     * Asserting this rule set restricts the content to be only understood by a limited set of
     * trading partners. This inherently limits the usefulness of the data in the long term.
     * However, the existing health eco-system is highly fractured, and not yet ready to define,
     * collect, and exchange data in a generally computable sense. Wherever possible, implementers
     * and/or specification writers should avoid using this element. Often, when used, the URL is a
     * reference to an implementation guide that defines these special rules as part of its
     * narrative along with other profiles, value sets, etc.
     */
    public var implicitRules: Uri.Builder? = null

    /**
     * The base language in which the resource is written.
     *
     * Language is provided to support indexing and accessibility (typically, services such as text
     * to speech use the language tag). The html language tag in the narrative applies to the
     * narrative. The language tag on the resource may be used to specify the language of other
     * presentations generated from the data in the resource. Not all the content has to be in the
     * base language. The Resource.language should not be assumed to apply to the narrative
     * automatically. If a language is specified, it should it also be specified on the div element
     * in the html (see rules in HTML5 for information about the relationship between xml:lang and
     * the html lang attribute).
     */
    public var language: Code.Builder? = null

    /** A parameter passed to or received from the operation. */
    public var parameter: MutableList<Parameter.Builder> = mutableListOf()

    override fun build(): Parameters =
      Parameters(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        parameter = parameter.buildList(),
      )
  }
}
