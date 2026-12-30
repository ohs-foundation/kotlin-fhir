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

import dev.ohs.fhir.model.serializers.CoverageClassSerializer
import dev.ohs.fhir.model.serializers.CoverageCostToBeneficiaryExceptionSerializer
import dev.ohs.fhir.model.serializers.CoverageCostToBeneficiarySerializer
import dev.ohs.fhir.model.serializers.CoveragePaymentBySerializer
import dev.ohs.fhir.model.serializers.CoverageSerializer
import dev.ohs.fhir.model.terminologies.FinancialResourceStatusCodes
import dev.ohs.fhir.model.terminologies.Kind
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Financial instrument which may be used to reimburse or pay for health care products and services.
 * Includes both insurance and self-payment.
 */
@Serializable(with = CoverageSerializer::class)
@SerialName("Coverage")
public data class Coverage(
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
  /**
   * The identifier of the coverage as issued by the insurer.
   *
   * The main (and possibly only) identifier for the coverage - often referred to as a Member Id,
   * Certificate number, Personal Health Number or Case ID. May be constructed as the concatenation
   * of the Coverage.SubscriberID and the Coverage.dependent. Note that not all insurers issue
   * unique member IDs therefore searches may result in multiple responses.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The status of the resource instance. The status element does not indicate whether the policy
   * reflected in the instance is in-force at any particular point in time, that would be conveyed
   * via the 'period' element.
   *
   * This element is labeled as a modifier because the status contains the code entered-in-error
   * that marks the coverage as not currently valid.
   */
  public val status: Enumeration<FinancialResourceStatusCodes>,
  /**
   * Used to indicate why the status has changed.
   *
   * Implementation guides may consider adding invariants such that if status = cancelled,
   * statusReason SHALL be supplied.
   */
  public val statusReason: CodeableConcept? = null,
  /** The nature of the coverage be it insurance, or cash payment such as self-pay. */
  public val kind: Enumeration<Kind>,
  /** Link to the paying party and optionally what specifically they will be responsible to pay. */
  public val paymentBy: List<PaymentBy> = listOf(),
  /**
   * The type of coverage: social program, medical plan, accident coverage (workers compensation,
   * auto), group health or payment by an individual or organization.
   */
  public val type: CodeableConcept? = null,
  /**
   * The party who 'owns' the insurance policy.
   *
   * For example: may be an individual, corporation or the subscriber's employer.
   */
  public val policyHolder: Reference? = null,
  /**
   * The party who has signed-up for or 'owns' the contractual relationship to the policy or to whom
   * the benefit of the policy for services rendered to them or their family is due.
   *
   * May be self or a parent in the case of dependents. A subscriber is only required on certain
   * types of policies not all policies and that it is appropriate to have just a policyholder and a
   * beneficiary when no other party can join that policy instance.
   */
  public val subscriber: Reference? = null,
  /** The insurer assigned ID for the Subscriber. */
  public val subscriberId: List<Identifier> = listOf(),
  /**
   * The party who receives products or services which may be paid for in whole or in part by
   * insurance or through self payment.
   */
  public val beneficiary: Reference,
  /**
   * A designator for a dependent under the coverage.
   *
   * Sometimes the member number is constructed from the subscriberId and the dependent number.
   */
  public val dependent: String? = null,
  /**
   * The relationship of beneficiary (patient) to the subscriber.
   *
   * Typically, an individual uses policies which are theirs (relationship='self') before policies
   * owned by others.
   */
  public val relationship: CodeableConcept? = null,
  /**
   * Time period during which the coverage is in force. A missing start date indicates the start
   * date isn't known, a missing end date means the coverage is continuing to be in force. When
   * non-contiguous periods of coverage need to be documented it is recommended that this is
   * accomplished through the use of an extension,rather than complicating coverage period
   * calculations for many users of the Coverage resource.
   */
  public val period: Period? = null,
  /**
   * The program or plan underwriter, payer, insurance company.
   *
   * May provide multiple identifiers such as insurance company identifier or business identifier
   * (BIN number).
   */
  public val insurer: Reference? = null,
  /**
   * A suite of underwriter specific classifiers.
   *
   * For example, class may be used to identify a class of coverage or employer group, policy, or
   * plan.
   */
  public val `class`: List<Class> = listOf(),
  /**
   * The order of applicability of this coverage relative to other coverages which are currently in
   * force. Note, there may be gaps in the numbering and this does not imply primary, secondary etc.
   * as the specific positioning of coverages depends upon the episode of care. For example; a
   * patient might have (0) auto insurance (1) their own health insurance and (2) spouse's health
   * insurance. When claiming for treatments which were not the result of an auto accident then only
   * coverages (1) and (2) above would be applicable and would apply in the order specified in
   * parenthesis. Coverage.order conveys the Coordination of Benefit (COB) ordering of coverage
   * independent of use-case, for a use-case dependent set of Coverages see
   * Account.coverage.priority.
   */
  public val order: PositiveInt? = null,
  /**
   * The insurer-specific identifier for the insurer-defined network of providers to which the
   * beneficiary may seek treatment which will be covered at the 'in-network' rate, otherwise 'out
   * of network' terms and conditions apply.
   */
  public val network: Reference? = null,
  /**
   * A suite of codes indicating the cost category and associated amount which have been detailed in
   * the policy and may have been included on the health card.
   *
   * For example by knowing the patient visit co-pay, the provider can collect the amount prior to
   * undertaking treatment.
   */
  public val costToBeneficiary: List<CostToBeneficiary> = listOf(),
  /**
   * When 'subrogation=true' this insurance instance has been included not for adjudication but to
   * provide insurers with the details to recover costs.
   *
   * Typically, automotive and worker's compensation policies would be flagged with
   * 'subrogation=true' to enable healthcare payers to collect against accident claims.
   */
  public val subrogation: Boolean? = null,
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        kind,
        beneficiary.toBuilder(),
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
    builder.statusReason = statusReason?.toBuilder()
    builder.paymentBy = paymentBy.toBuilderList()
    builder.type = type?.toBuilder()
    builder.policyHolder = policyHolder?.toBuilder()
    builder.subscriber = subscriber?.toBuilder()
    builder.subscriberId = subscriberId.toBuilderList()
    builder.dependent = dependent?.toBuilder()
    builder.relationship = relationship?.toBuilder()
    builder.period = period?.toBuilder()
    builder.insurer = insurer?.toBuilder()
    builder.`class` = `class`.toBuilderList()
    builder.order = order?.toBuilder()
    builder.network = network?.toBuilder()
    builder.costToBeneficiary = costToBeneficiary.toBuilderList()
    builder.subrogation = subrogation?.toBuilder()
    return builder
  }

  /** Link to the paying party and optionally what specifically they will be responsible to pay. */
  @Serializable(with = CoveragePaymentBySerializer::class)
  public data class PaymentBy(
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
    /** The list of parties providing non-insurance payment for the treatment costs. */
    public val party: Reference,
    /** Description of the financial responsibility. */
    public val responsibility: String? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(party.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.responsibility = responsibility?.toBuilder()
      return builder
    }

    public class Builder(
      /** The list of parties providing non-insurance payment for the treatment costs. */
      public var party: Reference.Builder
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

      /** Description of the financial responsibility. */
      public var responsibility: String.Builder? = null

      override fun build(): PaymentBy =
        PaymentBy(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          party = party.build(),
          responsibility = responsibility?.build(),
        )
    }
  }

  /** A suite of underwriter specific classifiers. */
  @Serializable(with = CoverageClassSerializer::class)
  public data class Class(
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
    /**
     * The type of classification for which an insurer-specific class label or number and optional
     * name is provided. For example, type may be used to identify a class of coverage or employer
     * group, policy, or plan.
     */
    public val type: CodeableConcept,
    /**
     * The alphanumeric identifier associated with the insurer issued label.
     *
     * For example, the Group or Plan number.
     */
    public val `value`: Identifier? = null,
    /**
     * The coded term associated with the insurer issued label.
     *
     * For example, Bronze, Silver, Gold.
     */
    public val code: Coding? = null,
    /** A short description for the class. */
    public val name: String? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.`value` = `value`?.toBuilder()
      builder.code = code?.toBuilder()
      builder.name = name?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * The type of classification for which an insurer-specific class label or number and optional
       * name is provided. For example, type may be used to identify a class of coverage or employer
       * group, policy, or plan.
       */
      public var type: CodeableConcept.Builder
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

      /**
       * The alphanumeric identifier associated with the insurer issued label.
       *
       * For example, the Group or Plan number.
       */
      public var `value`: Identifier.Builder? = null

      /**
       * The coded term associated with the insurer issued label.
       *
       * For example, Bronze, Silver, Gold.
       */
      public var code: Coding.Builder? = null

      /** A short description for the class. */
      public var name: String.Builder? = null

      override fun build(): Class =
        Class(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          `value` = `value`?.build(),
          code = code?.build(),
          name = name?.build(),
        )
    }
  }

  /**
   * A suite of codes indicating the cost category and associated amount which have been detailed in
   * the policy and may have been included on the health card.
   */
  @Serializable(with = CoverageCostToBeneficiarySerializer::class)
  public data class CostToBeneficiary(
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
    /**
     * The category of patient centric costs associated with treatment.
     *
     * For example visit, specialist visits, emergency, inpatient care, etc.
     */
    public val type: CodeableConcept? = null,
    /**
     * Code to identify the general type of benefits under which products and services are provided.
     *
     * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
     */
    public val category: CodeableConcept? = null,
    /**
     * Is a flag to indicate whether the benefits refer to in-network providers or out-of-network
     * providers.
     */
    public val network: CodeableConcept? = null,
    /** Indicates if the benefits apply to an individual or to the family. */
    public val unit: CodeableConcept? = null,
    /**
     * The term or period of the values such as 'maximum lifetime benefit' or 'maximum annual
     * visits'.
     */
    public val term: CodeableConcept? = null,
    /**
     * The amount due from the patient for the cost category.
     *
     * Amount may be expressed as a percentage of the service/product cost or a fixed amount of
     * currency.
     */
    public val `value`: Value? = null,
    /**
     * A suite of codes indicating exceptions or reductions to patient costs and their effective
     * periods.
     */
    public val exception: List<Exception> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.category = category?.toBuilder()
      builder.network = network?.toBuilder()
      builder.unit = unit?.toBuilder()
      builder.term = term?.toBuilder()
      builder.`value` = `value`
      builder.exception = exception.toBuilderList()
      return builder
    }

    /**
     * A suite of codes indicating exceptions or reductions to patient costs and their effective
     * periods.
     */
    @Serializable(with = CoverageCostToBeneficiaryExceptionSerializer::class)
    public data class Exception(
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      override val id: kotlin.String? = null,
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
      override val extension: List<Extension> = listOf(),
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
      override val modifierExtension: List<Extension> = listOf(),
      /** The code for the specific exception. */
      public val type: CodeableConcept,
      /** The timeframe the exception is in force. */
      public val period: Period? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(type.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.period = period?.toBuilder()
        return builder
      }

      public class Builder(
        /** The code for the specific exception. */
        public var type: CodeableConcept.Builder
      ) : FhirBuilder {
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        public var id: kotlin.String? = null

        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element. To make the use of extensions safe and managable, there is a strict set
         * of governance applied to the definition and use of extensions. Though any implementer can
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
         * May be used to represent additional information that is not part of the basic definition
         * of the element and that modifies the understanding of the element in which it is
         * contained and/or the understanding of the containing element's descendants. Usually
         * modifier elements provide negation or qualification. To make the use of extensions safe
         * and managable, there is a strict set of governance applied to the definition and use of
         * extensions. Though any implementer can define an extension, there is a set of
         * requirements that SHALL be met as part of the definition of the extension. Applications
         * processing a resource are required to check for modifier extensions.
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

        /** The timeframe the exception is in force. */
        public var period: Period.Builder? = null

        override fun build(): Exception =
          Exception(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            type = type.build(),
            period = period?.build(),
          )
      }
    }

    public sealed interface Value : FhirChoice {
      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asMoney(): Money? = this as? Money

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Money(override val `value`: dev.ohs.fhir.model.Money) : Value

      public companion object {
        internal fun from(
          quantityValue: dev.ohs.fhir.model.Quantity?,
          moneyValue: dev.ohs.fhir.model.Money?,
        ): Value? {
          if (quantityValue != null) return Quantity(quantityValue)
          if (moneyValue != null) return Money(moneyValue)
          return null
        }
      }
    }

    public class Builder() : FhirBuilder {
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

      /**
       * The category of patient centric costs associated with treatment.
       *
       * For example visit, specialist visits, emergency, inpatient care, etc.
       */
      public var type: CodeableConcept.Builder? = null

      /**
       * Code to identify the general type of benefits under which products and services are
       * provided.
       *
       * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
       */
      public var category: CodeableConcept.Builder? = null

      /**
       * Is a flag to indicate whether the benefits refer to in-network providers or out-of-network
       * providers.
       */
      public var network: CodeableConcept.Builder? = null

      /** Indicates if the benefits apply to an individual or to the family. */
      public var unit: CodeableConcept.Builder? = null

      /**
       * The term or period of the values such as 'maximum lifetime benefit' or 'maximum annual
       * visits'.
       */
      public var term: CodeableConcept.Builder? = null

      /**
       * The amount due from the patient for the cost category.
       *
       * Amount may be expressed as a percentage of the service/product cost or a fixed amount of
       * currency.
       */
      public var `value`: Value? = null

      /**
       * A suite of codes indicating exceptions or reductions to patient costs and their effective
       * periods.
       */
      public var exception: MutableList<Exception.Builder> = mutableListOf()

      override fun build(): CostToBeneficiary =
        CostToBeneficiary(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          category = category?.build(),
          network = network?.build(),
          unit = unit?.build(),
          term = term?.build(),
          `value` = `value`,
          exception = exception.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The status of the resource instance. The status element does not indicate whether the policy
     * reflected in the instance is in-force at any particular point in time, that would be conveyed
     * via the 'period' element.
     *
     * This element is labeled as a modifier because the status contains the code entered-in-error
     * that marks the coverage as not currently valid.
     */
    public var status: Enumeration<FinancialResourceStatusCodes>,
    /** The nature of the coverage be it insurance, or cash payment such as self-pay. */
    public var kind: Enumeration<Kind>,
    /**
     * The party who receives products or services which may be paid for in whole or in part by
     * insurance or through self payment.
     */
    public var beneficiary: Reference.Builder,
  ) : DomainResource.Builder() {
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

    /**
     * The identifier of the coverage as issued by the insurer.
     *
     * The main (and possibly only) identifier for the coverage - often referred to as a Member Id,
     * Certificate number, Personal Health Number or Case ID. May be constructed as the
     * concatenation of the Coverage.SubscriberID and the Coverage.dependent. Note that not all
     * insurers issue unique member IDs therefore searches may result in multiple responses.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Used to indicate why the status has changed.
     *
     * Implementation guides may consider adding invariants such that if status = cancelled,
     * statusReason SHALL be supplied.
     */
    public var statusReason: CodeableConcept.Builder? = null

    /**
     * Link to the paying party and optionally what specifically they will be responsible to pay.
     */
    public var paymentBy: MutableList<PaymentBy.Builder> = mutableListOf()

    /**
     * The type of coverage: social program, medical plan, accident coverage (workers compensation,
     * auto), group health or payment by an individual or organization.
     */
    public var type: CodeableConcept.Builder? = null

    /**
     * The party who 'owns' the insurance policy.
     *
     * For example: may be an individual, corporation or the subscriber's employer.
     */
    public var policyHolder: Reference.Builder? = null

    /**
     * The party who has signed-up for or 'owns' the contractual relationship to the policy or to
     * whom the benefit of the policy for services rendered to them or their family is due.
     *
     * May be self or a parent in the case of dependents. A subscriber is only required on certain
     * types of policies not all policies and that it is appropriate to have just a policyholder and
     * a beneficiary when no other party can join that policy instance.
     */
    public var subscriber: Reference.Builder? = null

    /** The insurer assigned ID for the Subscriber. */
    public var subscriberId: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * A designator for a dependent under the coverage.
     *
     * Sometimes the member number is constructed from the subscriberId and the dependent number.
     */
    public var dependent: String.Builder? = null

    /**
     * The relationship of beneficiary (patient) to the subscriber.
     *
     * Typically, an individual uses policies which are theirs (relationship='self') before policies
     * owned by others.
     */
    public var relationship: CodeableConcept.Builder? = null

    /**
     * Time period during which the coverage is in force. A missing start date indicates the start
     * date isn't known, a missing end date means the coverage is continuing to be in force. When
     * non-contiguous periods of coverage need to be documented it is recommended that this is
     * accomplished through the use of an extension,rather than complicating coverage period
     * calculations for many users of the Coverage resource.
     */
    public var period: Period.Builder? = null

    /**
     * The program or plan underwriter, payer, insurance company.
     *
     * May provide multiple identifiers such as insurance company identifier or business identifier
     * (BIN number).
     */
    public var insurer: Reference.Builder? = null

    /**
     * A suite of underwriter specific classifiers.
     *
     * For example, class may be used to identify a class of coverage or employer group, policy, or
     * plan.
     */
    public var `class`: MutableList<Class.Builder> = mutableListOf()

    /**
     * The order of applicability of this coverage relative to other coverages which are currently
     * in force. Note, there may be gaps in the numbering and this does not imply primary, secondary
     * etc. as the specific positioning of coverages depends upon the episode of care. For example;
     * a patient might have (0) auto insurance (1) their own health insurance and (2) spouse's
     * health insurance. When claiming for treatments which were not the result of an auto accident
     * then only coverages (1) and (2) above would be applicable and would apply in the order
     * specified in parenthesis. Coverage.order conveys the Coordination of Benefit (COB) ordering
     * of coverage independent of use-case, for a use-case dependent set of Coverages see
     * Account.coverage.priority.
     */
    public var order: PositiveInt.Builder? = null

    /**
     * The insurer-specific identifier for the insurer-defined network of providers to which the
     * beneficiary may seek treatment which will be covered at the 'in-network' rate, otherwise 'out
     * of network' terms and conditions apply.
     */
    public var network: Reference.Builder? = null

    /**
     * A suite of codes indicating the cost category and associated amount which have been detailed
     * in the policy and may have been included on the health card.
     *
     * For example by knowing the patient visit co-pay, the provider can collect the amount prior to
     * undertaking treatment.
     */
    public var costToBeneficiary: MutableList<CostToBeneficiary.Builder> = mutableListOf()

    /**
     * When 'subrogation=true' this insurance instance has been included not for adjudication but to
     * provide insurers with the details to recover costs.
     *
     * Typically, automotive and worker's compensation policies would be flagged with
     * 'subrogation=true' to enable healthcare payers to collect against accident claims.
     */
    public var subrogation: Boolean.Builder? = null

    override fun build(): Coverage =
      Coverage(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        status = status,
        statusReason = statusReason?.build(),
        kind = kind,
        paymentBy = paymentBy.buildList(),
        type = type?.build(),
        policyHolder = policyHolder?.build(),
        subscriber = subscriber?.build(),
        subscriberId = subscriberId.buildList(),
        beneficiary = beneficiary.build(),
        dependent = dependent?.build(),
        relationship = relationship?.build(),
        period = period?.build(),
        insurer = insurer?.build(),
        `class` = `class`.buildList(),
        order = order?.build(),
        network = network?.build(),
        costToBeneficiary = costToBeneficiary.buildList(),
        subrogation = subrogation?.build(),
      )
  }
}
