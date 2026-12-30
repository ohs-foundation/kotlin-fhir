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

import dev.ohs.fhir.model.serializers.DeviceRequestParameterSerializer
import dev.ohs.fhir.model.serializers.DeviceRequestSerializer
import dev.ohs.fhir.model.terminologies.RequestIntent
import dev.ohs.fhir.model.terminologies.RequestPriority
import dev.ohs.fhir.model.terminologies.RequestStatus
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents a request a device to be provided to a specific patient. The device may be an
 * implantable device to be subsequently implanted, or an external assistive device, such as a
 * walker, to be delivered and subsequently be used.
 */
@Serializable(with = DeviceRequestSerializer::class)
@SerialName("DeviceRequest")
public data class DeviceRequest(
  /**
   * The logical id of the resource, as used in the URL for the resource. Once assigned, this value
   * never changes.
   *
   * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
   * like the create and conditional update. Otherwise, the use of the resource id depends on the
   * given use case.
   */
  override val id: String? = null,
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
  /**
   * A human-readable narrative that contains a summary of the resource and can be used to represent
   * the content of the resource to a human. The narrative need not encode all the structured data,
   * but is required to contain sufficient detail to make it "clinically safe" for a human to just
   * read the narrative. Resource definitions may define what content should be represented in the
   * narrative to ensure clinical safety.
   *
   * Contained resources do not have a narrative. Resources that are not contained SHOULD have a
   * narrative. In some cases, a resource may only have text with little or no additional discrete
   * data (as long as all minOccurs=1 elements are satisfied). This may be necessary for data from
   * legacy systems where information is captured as a "text blob" or where text is additionally
   * entered raw or narrated and encoded information is added later.
   */
  override val text: Narrative? = null,
  /**
   * These resources do not have an independent existence apart from the resource that contains
   * them - they cannot be identified independently, nor can they have their own independent
   * transaction scope. This is allowed to be a Parameters resource if and only if it is referenced
   * by a resource that provides context/meaning.
   *
   * This should never be done when the content can be identified properly, as once identification
   * is lost, it is extremely difficult (and context dependent) to restore it again. Contained
   * resources may have profiles and tags in their meta elements, but SHALL NOT have security
   * labels. Contained resources may be a resource type defined in the FHIR specification, or an
   * [additional resource](resource.html#additional).
   */
  override val contained: List<Resource> = listOf(),
  /**
   * May be used to represent additional information that is not part of the basic definition of the
   * resource. To make the use of extensions safe and managable, there is a strict set of governance
   * applied to the definition and use of extensions. Though any implementer can define an
   * extension, there is a set of requirements that SHALL be met as part of the definition of the
   * extension.
   *
   * There can be no stigma associated with the use of extensions by any application, project, or
   * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
   * The use of extensions is what allows the FHIR specification to retain a core level of
   * simplicity for everyone.
   */
  override val extension: List<Extension> = listOf(),
  /**
   * May be used to represent additional information that is not part of the basic definition of the
   * resource and that modifies the understanding of the element that contains it and/or the
   * understanding of the containing element's descendants. Usually modifier elements provide
   * negation or qualification. To make the use of extensions safe and managable, there is a strict
   * set of governance applied to the definition and use of extensions. Though any implementer is
   * allowed to define an extension, there is a set of requirements that SHALL be met as part of the
   * definition of the extension. Applications processing a resource are required to check for
   * modifier extensions.
   *
   * Modifier extensions SHALL NOT change the meaning of any elements on Resource or DomainResource
   * (including cannot change the meaning of modifierExtension itself).
   *
   * There can be no stigma associated with the use of extensions by any application, project, or
   * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
   * The use of extensions is what allows the FHIR specification to retain a core level of
   * simplicity for everyone.
   */
  override val modifierExtension: List<Extension> = listOf(),
  /** Identifiers assigned to this order by the orderer or by the receiver. */
  public val identifier: List<Identifier> = listOf(),
  /** Plan/proposal/order fulfilled by this request. */
  public val basedOn: List<Reference> = listOf(),
  /** The request takes the place of the referenced completed or terminated request(s). */
  public val replaces: List<Reference> = listOf(),
  /**
   * A shared identifier common to multiple independent Request instances that were
   * activated/authorized more or less simultaneously by a single author. The presence of the same
   * identifier on each request ties those requests together and may have business ramifications in
   * terms of reporting of results, billing, etc. E.g. a requisition number shared by a set of lab
   * tests ordered together, or a prescription number shared by all meds ordered at one time.
   */
  public val groupIdentifier: Identifier? = null,
  /**
   * The status of the request.
   *
   * This element is labeled as a modifier because the status contains the codes revoked and
   * entered-in-error that mark the request as not currently valid.
   */
  public val status: Enumeration<RequestStatus>? = null,
  /**
   * Whether the request is a proposal, plan, an original order or a reflex order.
   *
   * This element is immutable. It cannot be changed for the same resource instance.
   */
  public val intent: Enumeration<RequestIntent>,
  /** Indicates how quickly the request should be addressed with respect to other requests. */
  public val priority: Enumeration<RequestPriority>? = null,
  /**
   * If true, indicates that the provider is asking for the patient to either stop using or to not
   * start using the specified device or category of devices. For example, the patient has undergone
   * surgery and the provider is indicating that the patient should not wear contact lenses.
   *
   * If do not perform is not specified, the request is a positive request e.g. "do perform".
   * DeviceRequest.reason includes the reason for marking the DeviceRequest as 'do not perform'.
   */
  public val doNotPerform: Boolean? = null,
  /** The details of the device to be used. */
  public val product: Product,
  /** The number of devices to be provided. */
  public val quantity: Integer? = null,
  /** Specific parameters for the ordered item. For example, the prism value for lenses. */
  public val parameter: List<Parameter> = listOf(),
  /** The patient who will use the device. */
  public val subject: Reference,
  /** An encounter that provides additional context in which this request is made. */
  public val encounter: Reference? = null,
  /**
   * The timing schedule for the use of the device. The Schedule data type allows many different
   * expressions, for example. "Every 8 hours"; "Three times a day"; "1/2 an hour before breakfast
   * for 10 days from 23-Dec 2011:"; "15 Oct 2013, 17 Oct 2013 and 1 Nov 2013".
   */
  public val occurrence: Occurrence? = null,
  /** When the request transitioned to being actionable. */
  public val authoredOn: DateTime? = null,
  /**
   * The individual or entity who initiated the request and has responsibility for its activation.
   */
  public val requester: Reference? = null,
  /**
   * The desired individual or entity to provide the device to the subject of the request (e.g.,
   * patient, location).
   */
  public val performer: CodeableReference? = null,
  /**
   * The preferred location(s) where the device should actually be used in coded or free text form.
   * E.g. at home or nursing day care center.
   */
  public val location: List<CodeableReference> = listOf(),
  /**
   * Reason or justification for the use of this device.
   *
   * When doNotPerform is true, this is the reason for requesting not to provide the device.
   */
  public val reason: List<CodeableReference> = listOf(),
  /** This status is to indicate whether the request is a PRN or may be given as needed. */
  public val asNeeded: Boolean? = null,
  /** The reason for using the device. */
  public val asNeededFor: CodeableConcept? = null,
  /**
   * Insurance plans, coverage extensions, pre-authorizations and/or pre-determinations that may be
   * required for delivering the requested service.
   */
  public val insurance: List<Reference> = listOf(),
  /**
   * Additional clinical information about the patient that may influence the request fulfilment.
   * For example, this may include where on the subject's body the device will be used (i.e. the
   * target site).
   */
  public val supportingInfo: List<Reference> = listOf(),
  /**
   * Details about this request that were not represented at all or sufficiently in one of the
   * attributes provided in a class. These may include for example a comment, an instruction, or a
   * note associated with the statement.
   */
  public val note: List<Annotation> = listOf(),
  /**
   * Key events in the history of the request.
   *
   * This might not include provenances for all versions of the request - only those deemed
   * "relevant" or important. This SHALL NOT include the Provenance associated with this current
   * version of the resource. (If that provenance is deemed to be a "relevant" change, it will need
   * to be added as part of a later update. Until then, it can be queried directly as the Provenance
   * that points to this version using _revinclude All Provenances should have some historical
   * version of this Request as their subject.
   */
  public val relevantHistory: List<Reference> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        intent,
        product,
        subject.toBuilder(),
      )
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.identifier = identifier.toBuilderList()
    builder.basedOn = basedOn.toBuilderList()
    builder.replaces = replaces.toBuilderList()
    builder.groupIdentifier = groupIdentifier?.toBuilder()
    builder.status = status
    builder.priority = priority
    builder.doNotPerform = doNotPerform?.toBuilder()
    builder.quantity = quantity?.toBuilder()
    builder.parameter = parameter.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.occurrence = occurrence
    builder.authoredOn = authoredOn?.toBuilder()
    builder.requester = requester?.toBuilder()
    builder.performer = performer?.toBuilder()
    builder.location = location.toBuilderList()
    builder.reason = reason.toBuilderList()
    builder.asNeeded = asNeeded?.toBuilder()
    builder.asNeededFor = asNeededFor?.toBuilder()
    builder.insurance = insurance.toBuilderList()
    builder.supportingInfo = supportingInfo.toBuilderList()
    builder.note = note.toBuilderList()
    builder.relevantHistory = relevantHistory.toBuilderList()
    return builder
  }

  /** Specific parameters for the ordered item. For example, the prism value for lenses. */
  @Serializable(with = DeviceRequestParameterSerializer::class)
  public data class Parameter(
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    override val id: String? = null,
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
    /** A code or string that identifies the device detail being asserted. */
    public val code: CodeableConcept? = null,
    /**
     * The value of the device detail.
     *
     * Range means device should have a value that falls somewhere within the specified range.
     */
    public val `value`: Value? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.code = code?.toBuilder()
      builder.`value` = `value`
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asBoolean(): Boolean? = this as? Boolean

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
        ): Value? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (booleanValue != null) return Boolean(booleanValue)
          return null
        }
      }
    }

    public class Builder() : FhirBuilder {
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      public var id: String? = null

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

      /** A code or string that identifies the device detail being asserted. */
      public var code: CodeableConcept.Builder? = null

      /**
       * The value of the device detail.
       *
       * Range means device should have a value that falls somewhere within the specified range.
       */
      public var `value`: Value? = null

      override fun build(): Parameter =
        Parameter(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code?.build(),
          `value` = `value`,
        )
    }
  }

  public sealed interface Product : FhirChoice {
    public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

    public fun asReference(): Reference? = this as? Reference

    public fun asCanonical(): Canonical? = this as? Canonical

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      Product

    public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Product

    public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Product

    public companion object {
      internal fun from(
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        referenceValue: dev.ohs.fhir.model.Reference?,
        canonicalValue: dev.ohs.fhir.model.Canonical?,
      ): Product? {
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        if (referenceValue != null) return Reference(referenceValue)
        if (canonicalValue != null) return Canonical(canonicalValue)
        return null
      }
    }
  }

  public sealed interface Occurrence : FhirChoice {
    public fun asDateTime(): DateTime? = this as? DateTime

    public fun asPeriod(): Period? = this as? Period

    public fun asTiming(): Timing? = this as? Timing

    public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Occurrence

    public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Occurrence

    public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) : Occurrence

    public companion object {
      internal fun from(
        dateTimeValue: dev.ohs.fhir.model.DateTime?,
        periodValue: dev.ohs.fhir.model.Period?,
        timingValue: dev.ohs.fhir.model.Timing?,
      ): Occurrence? {
        if (dateTimeValue != null) return DateTime(dateTimeValue)
        if (periodValue != null) return Period(periodValue)
        if (timingValue != null) return Timing(timingValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * Whether the request is a proposal, plan, an original order or a reflex order.
     *
     * This element is immutable. It cannot be changed for the same resource instance.
     */
    public var intent: Enumeration<RequestIntent>,
    /** The details of the device to be used. */
    public var product: Product,
    /** The patient who will use the device. */
    public var subject: Reference.Builder,
  ) : DomainResource.Builder() {
    /**
     * The logical id of the resource, as used in the URL for the resource. Once assigned, this
     * value never changes.
     *
     * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
     * like the create and conditional update. Otherwise, the use of the resource id depends on the
     * given use case.
     */
    override var id: String? = null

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

    /**
     * A human-readable narrative that contains a summary of the resource and can be used to
     * represent the content of the resource to a human. The narrative need not encode all the
     * structured data, but is required to contain sufficient detail to make it "clinically safe"
     * for a human to just read the narrative. Resource definitions may define what content should
     * be represented in the narrative to ensure clinical safety.
     *
     * Contained resources do not have a narrative. Resources that are not contained SHOULD have a
     * narrative. In some cases, a resource may only have text with little or no additional discrete
     * data (as long as all minOccurs=1 elements are satisfied). This may be necessary for data from
     * legacy systems where information is captured as a "text blob" or where text is additionally
     * entered raw or narrated and encoded information is added later.
     */
    public var text: Narrative.Builder? = null

    /**
     * These resources do not have an independent existence apart from the resource that contains
     * them - they cannot be identified independently, nor can they have their own independent
     * transaction scope. This is allowed to be a Parameters resource if and only if it is
     * referenced by a resource that provides context/meaning.
     *
     * This should never be done when the content can be identified properly, as once identification
     * is lost, it is extremely difficult (and context dependent) to restore it again. Contained
     * resources may have profiles and tags in their meta elements, but SHALL NOT have security
     * labels. Contained resources may be a resource type defined in the FHIR specification, or an
     * [additional resource](resource.html#additional).
     */
    public var contained: MutableList<Resource.Builder> = mutableListOf()

    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the resource. To make the use of extensions safe and managable, there is a strict set of
     * governance applied to the definition and use of extensions. Though any implementer can define
     * an extension, there is a set of requirements that SHALL be met as part of the definition of
     * the extension.
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    public var extension: MutableList<Extension.Builder> = mutableListOf()

    /**
     * May be used to represent additional information that is not part of the basic definition of
     * the resource and that modifies the understanding of the element that contains it and/or the
     * understanding of the containing element's descendants. Usually modifier elements provide
     * negation or qualification. To make the use of extensions safe and managable, there is a
     * strict set of governance applied to the definition and use of extensions. Though any
     * implementer is allowed to define an extension, there is a set of requirements that SHALL be
     * met as part of the definition of the extension. Applications processing a resource are
     * required to check for modifier extensions.
     *
     * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
     * DomainResource (including cannot change the meaning of modifierExtension itself).
     *
     * There can be no stigma associated with the use of extensions by any application, project, or
     * standard - regardless of the institution or jurisdiction that uses or defines the extensions.
     * The use of extensions is what allows the FHIR specification to retain a core level of
     * simplicity for everyone.
     */
    public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

    /** Identifiers assigned to this order by the orderer or by the receiver. */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** Plan/proposal/order fulfilled by this request. */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /** The request takes the place of the referenced completed or terminated request(s). */
    public var replaces: MutableList<Reference.Builder> = mutableListOf()

    /**
     * A shared identifier common to multiple independent Request instances that were
     * activated/authorized more or less simultaneously by a single author. The presence of the same
     * identifier on each request ties those requests together and may have business ramifications
     * in terms of reporting of results, billing, etc. E.g. a requisition number shared by a set of
     * lab tests ordered together, or a prescription number shared by all meds ordered at one time.
     */
    public var groupIdentifier: Identifier.Builder? = null

    /**
     * The status of the request.
     *
     * This element is labeled as a modifier because the status contains the codes revoked and
     * entered-in-error that mark the request as not currently valid.
     */
    public var status: Enumeration<RequestStatus>? = null

    /** Indicates how quickly the request should be addressed with respect to other requests. */
    public var priority: Enumeration<RequestPriority>? = null

    /**
     * If true, indicates that the provider is asking for the patient to either stop using or to not
     * start using the specified device or category of devices. For example, the patient has
     * undergone surgery and the provider is indicating that the patient should not wear contact
     * lenses.
     *
     * If do not perform is not specified, the request is a positive request e.g. "do perform".
     * DeviceRequest.reason includes the reason for marking the DeviceRequest as 'do not perform'.
     */
    public var doNotPerform: Boolean.Builder? = null

    /** The number of devices to be provided. */
    public var quantity: Integer.Builder? = null

    /** Specific parameters for the ordered item. For example, the prism value for lenses. */
    public var parameter: MutableList<Parameter.Builder> = mutableListOf()

    /** An encounter that provides additional context in which this request is made. */
    public var encounter: Reference.Builder? = null

    /**
     * The timing schedule for the use of the device. The Schedule data type allows many different
     * expressions, for example. "Every 8 hours"; "Three times a day"; "1/2 an hour before breakfast
     * for 10 days from 23-Dec 2011:"; "15 Oct 2013, 17 Oct 2013 and 1 Nov 2013".
     */
    public var occurrence: Occurrence? = null

    /** When the request transitioned to being actionable. */
    public var authoredOn: DateTime.Builder? = null

    /**
     * The individual or entity who initiated the request and has responsibility for its activation.
     */
    public var requester: Reference.Builder? = null

    /**
     * The desired individual or entity to provide the device to the subject of the request (e.g.,
     * patient, location).
     */
    public var performer: CodeableReference.Builder? = null

    /**
     * The preferred location(s) where the device should actually be used in coded or free text
     * form. E.g. at home or nursing day care center.
     */
    public var location: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Reason or justification for the use of this device.
     *
     * When doNotPerform is true, this is the reason for requesting not to provide the device.
     */
    public var reason: MutableList<CodeableReference.Builder> = mutableListOf()

    /** This status is to indicate whether the request is a PRN or may be given as needed. */
    public var asNeeded: Boolean.Builder? = null

    /** The reason for using the device. */
    public var asNeededFor: CodeableConcept.Builder? = null

    /**
     * Insurance plans, coverage extensions, pre-authorizations and/or pre-determinations that may
     * be required for delivering the requested service.
     */
    public var insurance: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Additional clinical information about the patient that may influence the request fulfilment.
     * For example, this may include where on the subject's body the device will be used (i.e. the
     * target site).
     */
    public var supportingInfo: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Details about this request that were not represented at all or sufficiently in one of the
     * attributes provided in a class. These may include for example a comment, an instruction, or a
     * note associated with the statement.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * Key events in the history of the request.
     *
     * This might not include provenances for all versions of the request - only those deemed
     * "relevant" or important. This SHALL NOT include the Provenance associated with this current
     * version of the resource. (If that provenance is deemed to be a "relevant" change, it will
     * need to be added as part of a later update. Until then, it can be queried directly as the
     * Provenance that points to this version using _revinclude All Provenances should have some
     * historical version of this Request as their subject.
     */
    public var relevantHistory: MutableList<Reference.Builder> = mutableListOf()

    override fun build(): DeviceRequest =
      DeviceRequest(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        basedOn = basedOn.buildList(),
        replaces = replaces.buildList(),
        groupIdentifier = groupIdentifier?.build(),
        status = status,
        intent = intent,
        priority = priority,
        doNotPerform = doNotPerform?.build(),
        product = product,
        quantity = quantity?.build(),
        parameter = parameter.buildList(),
        subject = subject.build(),
        encounter = encounter?.build(),
        occurrence = occurrence,
        authoredOn = authoredOn?.build(),
        requester = requester?.build(),
        performer = performer?.build(),
        location = location.buildList(),
        reason = reason.buildList(),
        asNeeded = asNeeded?.build(),
        asNeededFor = asNeededFor?.build(),
        insurance = insurance.buildList(),
        supportingInfo = supportingInfo.buildList(),
        note = note.buildList(),
        relevantHistory = relevantHistory.buildList(),
      )
  }
}
