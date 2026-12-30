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

import dev.ohs.fhir.model.serializers.ExplanationOfBenefitAccidentSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitAddItemBodySiteSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitAddItemDetailSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitAddItemDetailSubDetailSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitAddItemSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitBenefitBalanceFinancialSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitBenefitBalanceSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitCareTeamSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitDiagnosisSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitEventSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitInsuranceSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitItemAdjudicationSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitItemBodySiteSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitItemDetailSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitItemDetailSubDetailSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitItemReviewOutcomeSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitItemSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitPayeeSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitPaymentSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitProcedureSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitProcessNoteSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitRelatedSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitSupportingInfoSerializer
import dev.ohs.fhir.model.serializers.ExplanationOfBenefitTotalSerializer
import dev.ohs.fhir.model.terminologies.ClaimProcessingCodes
import dev.ohs.fhir.model.terminologies.ExplanationOfBenefitStatus
import dev.ohs.fhir.model.terminologies.Use
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * This resource provides: the claim details; adjudication details from the processing of a Claim;
 * and optionally account balance information, for informing the subscriber of the benefits
 * provided.
 */
@Serializable(with = ExplanationOfBenefitSerializer::class)
@SerialName("ExplanationOfBenefit")
public data class ExplanationOfBenefit(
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
  /** A unique identifier assigned to this explanation of benefit. */
  public val identifier: List<Identifier> = listOf(),
  /**
   * Trace number for tracking purposes. May be defined at the jurisdiction level or between trading
   * partners.
   */
  public val traceNumber: List<Identifier> = listOf(),
  /**
   * The status of the resource instance.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid.
   */
  public val status: Enumeration<ExplanationOfBenefitStatus>,
  /**
   * Used to indicate why the status has changed.
   *
   * Implementation guides may consider adding invariants such that if status = cancelled,
   * statusReason SHALL be supplied.
   */
  public val statusReason: String? = null,
  /**
   * The category of claim, e.g. oral, pharmacy, vision, institutional, professional.
   *
   * The majority of jurisdictions use: oral, pharmacy, vision, professional and institutional, or
   * variants on those terms, as the general styles of claims. The valueset is extensible to
   * accommodate other jurisdictional requirements.
   */
  public val type: CodeableConcept,
  /**
   * A finer grained suite of claim type codes which may convey additional information such as
   * Inpatient vs Outpatient and/or a specialty service.
   *
   * This may contain the local bill type codes such as the US UB-04 bill type code.
   */
  public val subType: CodeableConcept? = null,
  /**
   * A code to indicate whether the nature of the request is: Claim - A request to an Insurer to
   * adjudicate the supplied charges for health care goods and services under the identified policy
   * and to pay the determined Benefit amount, if any; Preauthorization - A request to an Insurer to
   * adjudicate the supplied proposed future charges for health care goods and services under the
   * identified policy and to approve the services and provide the expected benefit amounts and
   * potentially to reserve funds to pay the benefits when Claims for the indicated services are
   * later submitted; or, Pre-determination - A request to an Insurer to adjudicate the supplied
   * 'what if' charges for health care goods and services under the identified policy and report
   * back what the Benefit payable would be had the services actually been provided.
   */
  public val use: Enumeration<Use>,
  /**
   * The party/group to whom the professional services and/or products have been supplied or are
   * being considered and for whom actual for forecast reimbursement is sought.
   */
  public val subject: Reference,
  /**
   * The period for which charges are being submitted.
   *
   * Typically this would be today or in the past for a claim, and today or in the future for
   * preauthorizations and prodeterminations. Typically line item dates of service should fall
   * within the billing period if one is specified.
   */
  public val billablePeriod: Period? = null,
  /** The date this resource was created. */
  public val created: DateTime,
  /** Individual who created the claim, predetermination or preauthorization. */
  public val enterer: Reference? = null,
  /** The party responsible for authorization, adjudication and reimbursement. */
  public val insurer: Reference? = null,
  /**
   * The provider which is responsible for the claim, predetermination or preauthorization.
   *
   * Typically this field would be 1..1 where this party is accountable for the data content within
   * the claim but is not necessarily the facility, provider group or practitioner who provided the
   * products and services listed within this claim resource. This field is the Billing Provider,
   * for example, a facility, provider group, lab or practitioner.
   */
  public val provider: Reference? = null,
  /**
   * The provider-required urgency of processing the request. Typical values include: stat, normal
   * deferred.
   *
   * If a claim processor is unable to complete the processing as per the priority then they should
   * generate an error and not process the request.
   */
  public val priority: CodeableConcept? = null,
  /**
   * A code to indicate whether and for whom funds are to be reserved for future claims.
   *
   * This field is only used for preauthorizations.
   */
  public val fundsReserveRequested: CodeableConcept? = null,
  /**
   * A code, used only on a response to a preauthorization, to indicate whether the benefits payable
   * have been reserved and for whom.
   *
   * Fund would be release by a future claim quoting the preAuthRef of this response. Examples of
   * values include: provider, patient, none.
   */
  public val fundsReserve: CodeableConcept? = null,
  /**
   * Other claims which are related to this claim such as prior submissions or claims for related
   * services or for the same event.
   *
   * For example, for the original treatment and follow-up exams.
   */
  public val related: List<Related> = listOf(),
  /**
   * Request is the document/authorization given to the claim author for them to provide products
   * and services for which consideration (reimbursement) is sought. Could be a RX for medications,
   * an 'order' for oxygen or wheelchair or physiotherapy treatments.
   */
  public val request: Reference? = null,
  /** Information code for an event with a corresponding date or period. */
  public val event: List<Event> = listOf(),
  /**
   * The party to be reimbursed for cost of the products and services according to the terms of the
   * policy.
   *
   * Often billing providers agree to receive the benefits payable to reduce the near-term costs to
   * the patient. The insurer may decline to pay the provider and may choose to pay the subscriber
   * instead.
   */
  public val payee: Payee? = null,
  /**
   * The referral information received by the claim author, it is not to be used when the author
   * generates a referral for a patient. A copy of that referral may be provided as supporting
   * information. Some insurers require proof of referral to pay for services or to pay specialist
   * rates for services.
   *
   * The referral resource which lists the date, practitioner, reason and other supporting
   * information.
   */
  public val referral: Reference? = null,
  /** Healthcare encounters related to this claim. */
  public val encounter: List<Reference> = listOf(),
  /** Facility where the services were provided. */
  public val facility: Reference? = null,
  /**
   * The business identifier for the instance of the adjudication request: claim predetermination or
   * preauthorization.
   */
  public val claim: Reference? = null,
  /**
   * The business identifier for the instance of the adjudication response: claim, predetermination
   * or preauthorization response.
   */
  public val claimResponse: Reference? = null,
  /**
   * The outcome of the claim, predetermination, or preauthorization processing.
   *
   * The resource may be used to indicate that the Claim/Preauthorization/Pre-determination has been
   * received but processing has not begun (queued); that it has been processed and one or more
   * errors have been detected (error); no errors were detected and some of the adjudication
   * processing has been performed (partial); or all of the adjudication processing has completed
   * without errors (complete).
   */
  public val outcome: Enumeration<ClaimProcessingCodes>,
  /**
   * The result of the claim, predetermination, or preauthorization adjudication.
   *
   * The element is used to indicate the current state of the adjudication overall for the claim
   * resource, for example: the request has been held (pended) for adjudication processing, for
   * manual review or other reasons; that it has been processed and will be paid, or the outstanding
   * paid, as submitted (approved); that no amount will be paid (denied); or that some amount
   * between zero and the submitted amoutn will be paid (partial).
   */
  public val decision: CodeableConcept? = null,
  /** A human readable description of the status of the adjudication. */
  public val disposition: String? = null,
  /**
   * Reference from the Insurer which is used in later communications which refers to this
   * adjudication.
   *
   * This value is only present on preauthorization adjudications.
   */
  public val preAuthRef: List<String> = listOf(),
  /**
   * The timeframe during which the supplied preauthorization reference may be quoted on claims to
   * obtain the adjudication as provided.
   *
   * This value is only present on preauthorization adjudications.
   */
  public val preAuthRefPeriod: List<Period> = listOf(),
  /**
   * A package billing code or bundle code used to group products and services to a particular
   * health condition (such as heart attack) which is based on a predetermined grouping code system.
   *
   * For example DRG (Diagnosis Related Group) or a bundled billing code. A patient may have a
   * diagnosis of a Myocardial Infarction and a DRG for HeartAttack would be assigned. The Claim
   * item (and possible subsequent claims) would refer to the DRG for those line items that were for
   * services related to the heart attack event.
   */
  public val diagnosisRelatedGroup: CodeableConcept? = null,
  /** The members of the team who provided the products and services. */
  public val careTeam: List<CareTeam> = listOf(),
  /**
   * Additional information codes regarding exceptions, special considerations, the condition,
   * situation, prior or concurrent issues.
   *
   * Often there are multiple jurisdiction specific valuesets which are required.
   */
  public val supportingInfo: List<SupportingInfo> = listOf(),
  /** Information about diagnoses relevant to the claim items. */
  public val diagnosis: List<Diagnosis> = listOf(),
  /** Procedures performed on the patient relevant to the billing items with the claim. */
  public val procedure: List<Procedure> = listOf(),
  /**
   * This indicates the relative order of a series of EOBs related to different coverages for the
   * same suite of services.
   */
  public val precedence: PositiveInt? = null,
  /**
   * Financial instruments for reimbursement for the health care products and services specified on
   * the claim.
   *
   * All insurance coverages for the patient which may be applicable for reimbursement, of the
   * products and services listed in the claim, are typically provided in the claim to allow
   * insurers to confirm the ordering of the insurance coverages relative to local 'coordination of
   * benefit' rules. One coverage (and only one) with 'focal=true' is to be used in the adjudication
   * of this claim. Coverages appearing before the focal Coverage in the list, and where
   * 'Coverage.subrogation=false', should provide a reference to the ClaimResponse containing the
   * adjudication results of the prior claim.
   */
  public val insurance: List<Insurance> = listOf(),
  /**
   * Details of a accident which resulted in injuries which required the products and services
   * listed in the claim.
   */
  public val accident: Accident? = null,
  /**
   * The amount paid by the patient, in total at the claim claim level or specifically for the item
   * and detail level, to the provider for goods and services.
   */
  public val patientPaid: Money? = null,
  /**
   * A claim line. Either a simple (a product or service) or a 'group' of details which can also be
   * a simple items or groups of sub-details.
   */
  public val item: List<Item> = listOf(),
  /** The first-tier service adjudications for payer added product or service lines. */
  public val addItem: List<AddItem> = listOf(),
  /**
   * The adjudication results which are presented at the header level rather than at the line-item
   * or add-item levels.
   */
  public val adjudication: List<Item.Adjudication> = listOf(),
  /**
   * Categorized monetary totals for the adjudication.
   *
   * Totals for amounts submitted, co-pays, benefits payable etc.
   */
  public val total: List<Total> = listOf(),
  /** Payment details for the adjudication of the claim. */
  public val payment: Payment? = null,
  /**
   * A code for the form to be used for printing the content.
   *
   * May be needed to identify specific jurisdictional forms.
   */
  public val formCode: CodeableConcept? = null,
  /**
   * The actual form, by reference or inclusion, for printing the content or an EOB.
   *
   * Needed to permit insurers to include the actual form.
   */
  public val form: Attachment? = null,
  /** A note that describes or explains adjudication results in a human readable form. */
  public val processNote: List<ProcessNote> = listOf(),
  /**
   * The term of the benefits documented in this response.
   *
   * Not applicable when use=claim.
   */
  public val benefitPeriod: Period? = null,
  /** Balance by Benefit Category. */
  public val benefitBalance: List<BenefitBalance> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        type.toBuilder(),
        use,
        subject.toBuilder(),
        created.toBuilder(),
        outcome,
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
    builder.traceNumber = traceNumber.toBuilderList()
    builder.statusReason = statusReason?.toBuilder()
    builder.subType = subType?.toBuilder()
    builder.billablePeriod = billablePeriod?.toBuilder()
    builder.enterer = enterer?.toBuilder()
    builder.insurer = insurer?.toBuilder()
    builder.provider = provider?.toBuilder()
    builder.priority = priority?.toBuilder()
    builder.fundsReserveRequested = fundsReserveRequested?.toBuilder()
    builder.fundsReserve = fundsReserve?.toBuilder()
    builder.related = related.toBuilderList()
    builder.request = request?.toBuilder()
    builder.event = event.toBuilderList()
    builder.payee = payee?.toBuilder()
    builder.referral = referral?.toBuilder()
    builder.encounter = encounter.toBuilderList()
    builder.facility = facility?.toBuilder()
    builder.claim = claim?.toBuilder()
    builder.claimResponse = claimResponse?.toBuilder()
    builder.decision = decision?.toBuilder()
    builder.disposition = disposition?.toBuilder()
    builder.preAuthRef = preAuthRef.toBuilderList()
    builder.preAuthRefPeriod = preAuthRefPeriod.toBuilderList()
    builder.diagnosisRelatedGroup = diagnosisRelatedGroup?.toBuilder()
    builder.careTeam = careTeam.toBuilderList()
    builder.supportingInfo = supportingInfo.toBuilderList()
    builder.diagnosis = diagnosis.toBuilderList()
    builder.procedure = procedure.toBuilderList()
    builder.precedence = precedence?.toBuilder()
    builder.insurance = insurance.toBuilderList()
    builder.accident = accident?.toBuilder()
    builder.patientPaid = patientPaid?.toBuilder()
    builder.item = item.toBuilderList()
    builder.addItem = addItem.toBuilderList()
    builder.adjudication = adjudication.toBuilderList()
    builder.total = total.toBuilderList()
    builder.payment = payment?.toBuilder()
    builder.formCode = formCode?.toBuilder()
    builder.form = form?.toBuilder()
    builder.processNote = processNote.toBuilderList()
    builder.benefitPeriod = benefitPeriod?.toBuilder()
    builder.benefitBalance = benefitBalance.toBuilderList()
    return builder
  }

  /**
   * Other claims which are related to this claim such as prior submissions or claims for related
   * services or for the same event.
   */
  @Serializable(with = ExplanationOfBenefitRelatedSerializer::class)
  public data class Related(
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
    /** Reference to a related Claim or ExplanationOfBenefit as a representation of a claim. */
    public val claim: Reference? = null,
    /**
     * A code to convey how the claims are related.
     *
     * For example, prior claim or umbrella.
     */
    public val relationship: CodeableConcept? = null,
    /**
     * An alternate organizational reference to the case or file to which this particular claim
     * pertains.
     *
     * For example, Property/Casualty insurer claim number or Workers Compensation case number.
     */
    public val reference: Identifier? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.claim = claim?.toBuilder()
      builder.relationship = relationship?.toBuilder()
      builder.reference = reference?.toBuilder()
      return builder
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

      /** Reference to a related Claim or ExplanationOfBenefit as a representation of a claim. */
      public var claim: Reference.Builder? = null

      /**
       * A code to convey how the claims are related.
       *
       * For example, prior claim or umbrella.
       */
      public var relationship: CodeableConcept.Builder? = null

      /**
       * An alternate organizational reference to the case or file to which this particular claim
       * pertains.
       *
       * For example, Property/Casualty insurer claim number or Workers Compensation case number.
       */
      public var reference: Identifier.Builder? = null

      override fun build(): Related =
        Related(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          claim = claim?.build(),
          relationship = relationship?.build(),
          reference = reference?.build(),
        )
    }
  }

  /** Information code for an event with a corresponding date or period. */
  @Serializable(with = ExplanationOfBenefitEventSerializer::class)
  public data class Event(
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
    /** A coded event such as when a service is expected or a card printed. */
    public val type: CodeableConcept,
    /**
     * A date or period in the past or future indicating when the event occurred or is expectd to
     * occur.
     */
    public val `when`: When,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          type.toBuilder(),
          `when`,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public sealed interface When : FhirChoice {
      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asPeriod(): Period? = this as? Period

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : When

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : When

      public companion object {
        internal fun from(
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          periodValue: dev.ohs.fhir.model.Period?,
        ): When? {
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (periodValue != null) return Period(periodValue)
          return null
        }
      }
    }

    public class Builder(
      /** A coded event such as when a service is expected or a card printed. */
      public var type: CodeableConcept.Builder,
      /**
       * A date or period in the past or future indicating when the event occurred or is expectd to
       * occur.
       */
      public var `when`: When,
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

      override fun build(): Event =
        Event(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          `when` = `when`,
        )
    }
  }

  /**
   * The party to be reimbursed for cost of the products and services according to the terms of the
   * policy.
   */
  @Serializable(with = ExplanationOfBenefitPayeeSerializer::class)
  public data class Payee(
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
    /** Type of Party to be reimbursed: Subscriber, billing provider, other. */
    public val type: CodeableConcept? = null,
    /**
     * Reference to the individual or organization to whom any payment will be made.
     *
     * Not required if the payee is 'subscriber' or 'provider'.
     */
    public val party: Reference? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.party = party?.toBuilder()
      return builder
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

      /** Type of Party to be reimbursed: Subscriber, billing provider, other. */
      public var type: CodeableConcept.Builder? = null

      /**
       * Reference to the individual or organization to whom any payment will be made.
       *
       * Not required if the payee is 'subscriber' or 'provider'.
       */
      public var party: Reference.Builder? = null

      override fun build(): Payee =
        Payee(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          party = party?.build(),
        )
    }
  }

  /** The members of the team who provided the products and services. */
  @Serializable(with = ExplanationOfBenefitCareTeamSerializer::class)
  public data class CareTeam(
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
    /** A number to uniquely identify care team entries. */
    public val sequence: PositiveInt,
    /** Member of the team who provided the product or service. */
    public val provider: Reference,
    /**
     * The lead, assisting or supervising practitioner and their discipline if a multidisciplinary
     * team.
     *
     * Role might not be required when there is only a single provider listed.
     */
    public val role: CodeableConcept? = null,
    /** The specialization of the practitioner or provider which is applicable for this service. */
    public val specialty: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(sequence.toBuilder(), provider.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.role = role?.toBuilder()
      builder.specialty = specialty?.toBuilder()
      return builder
    }

    public class Builder(
      /** A number to uniquely identify care team entries. */
      public var sequence: PositiveInt.Builder,
      /** Member of the team who provided the product or service. */
      public var provider: Reference.Builder,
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
       * The lead, assisting or supervising practitioner and their discipline if a multidisciplinary
       * team.
       *
       * Role might not be required when there is only a single provider listed.
       */
      public var role: CodeableConcept.Builder? = null

      /**
       * The specialization of the practitioner or provider which is applicable for this service.
       */
      public var specialty: CodeableConcept.Builder? = null

      override fun build(): CareTeam =
        CareTeam(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          sequence = sequence.build(),
          provider = provider.build(),
          role = role?.build(),
          specialty = specialty?.build(),
        )
    }
  }

  /**
   * Additional information codes regarding exceptions, special considerations, the condition,
   * situation, prior or concurrent issues.
   */
  @Serializable(with = ExplanationOfBenefitSupportingInfoSerializer::class)
  public data class SupportingInfo(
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
    /** A number to uniquely identify supporting information entries. */
    public val sequence: PositiveInt,
    /**
     * The general class of the information supplied: information; exception; accident, employment;
     * onset, etc.
     *
     * This may contain a category for the local bill type codes.
     */
    public val category: CodeableConcept,
    /** A finer classification within the more general category. */
    public val subCategory: CodeableConcept? = null,
    /**
     * System and code pertaining to the specific information regarding special conditions relating
     * to the setting, treatment or patient for which care is sought.
     *
     * This may contain the local bill type codes such as the US UB-04 bill type code.
     */
    public val code: CodeableConcept? = null,
    /** The date when or period to which this information refers. */
    public val timing: Timing? = null,
    /**
     * Additional data or information such as resources, documents, images etc. including references
     * to the data or the actual inclusion of the data.
     *
     * Could be used to provide references to other resources, document. For example, could contain
     * a PDF in an Attachment of the Police Report for an Accident.
     */
    public val `value`: Value? = null,
    /**
     * Provides the reason in the situation where a reason code is required in addition to the
     * content.
     *
     * For example: the reason for the additional stay, or why a tooth is missing.
     */
    public val reason: Coding? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(sequence.toBuilder(), category.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.subCategory = subCategory?.toBuilder()
      builder.code = code?.toBuilder()
      builder.timing = timing
      builder.`value` = `value`
      builder.reason = reason?.toBuilder()
      return builder
    }

    public sealed interface Timing : FhirChoice {
      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asPeriod(): Period? = this as? Period

      public fun asTiming(): Timing? = this as? Timing

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) :
        SupportingInfo.Timing

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) :
        SupportingInfo.Timing

      public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) :
        SupportingInfo.Timing

      public companion object {
        internal fun from(
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          periodValue: dev.ohs.fhir.model.Period?,
          timingValue: dev.ohs.fhir.model.Timing?,
        ): SupportingInfo.Timing? {
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (periodValue != null) return Period(periodValue)
          if (timingValue != null) return Timing(timingValue)
          return null
        }
      }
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
      /** A number to uniquely identify supporting information entries. */
      public var sequence: PositiveInt.Builder,
      /**
       * The general class of the information supplied: information; exception; accident,
       * employment; onset, etc.
       *
       * This may contain a category for the local bill type codes.
       */
      public var category: CodeableConcept.Builder,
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

      /** A finer classification within the more general category. */
      public var subCategory: CodeableConcept.Builder? = null

      /**
       * System and code pertaining to the specific information regarding special conditions
       * relating to the setting, treatment or patient for which care is sought.
       *
       * This may contain the local bill type codes such as the US UB-04 bill type code.
       */
      public var code: CodeableConcept.Builder? = null

      /** The date when or period to which this information refers. */
      public var timing: Timing? = null

      /**
       * Additional data or information such as resources, documents, images etc. including
       * references to the data or the actual inclusion of the data.
       *
       * Could be used to provide references to other resources, document. For example, could
       * contain a PDF in an Attachment of the Police Report for an Accident.
       */
      public var `value`: Value? = null

      /**
       * Provides the reason in the situation where a reason code is required in addition to the
       * content.
       *
       * For example: the reason for the additional stay, or why a tooth is missing.
       */
      public var reason: Coding.Builder? = null

      override fun build(): SupportingInfo =
        SupportingInfo(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          sequence = sequence.build(),
          category = category.build(),
          subCategory = subCategory?.build(),
          code = code?.build(),
          timing = timing,
          `value` = `value`,
          reason = reason?.build(),
        )
    }
  }

  /** Information about diagnoses relevant to the claim items. */
  @Serializable(with = ExplanationOfBenefitDiagnosisSerializer::class)
  public data class Diagnosis(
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
     * A number to uniquely identify diagnosis entries.
     *
     * Diagnosis are presented in list order to their expected importance: primary, secondary, etc.
     */
    public val sequence: PositiveInt,
    /**
     * The nature of illness or problem in a coded form or as a reference to an external defined
     * Condition.
     */
    public val diagnosis: CodeableReference,
    /**
     * When the condition was observed or the relative ranking.
     *
     * For example: admitting, primary, secondary, discharge.
     */
    public val type: List<CodeableConcept> = listOf(),
    /** Indication of whether the diagnosis was present on admission to a facility. */
    public val onAdmission: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(sequence.toBuilder(), diagnosis.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type.toBuilderList()
      builder.onAdmission = onAdmission?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * A number to uniquely identify diagnosis entries.
       *
       * Diagnosis are presented in list order to their expected importance: primary, secondary,
       * etc.
       */
      public var sequence: PositiveInt.Builder,
      /**
       * The nature of illness or problem in a coded form or as a reference to an external defined
       * Condition.
       */
      public var diagnosis: CodeableReference.Builder,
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
       * When the condition was observed or the relative ranking.
       *
       * For example: admitting, primary, secondary, discharge.
       */
      public var type: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** Indication of whether the diagnosis was present on admission to a facility. */
      public var onAdmission: CodeableConcept.Builder? = null

      override fun build(): Diagnosis =
        Diagnosis(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          sequence = sequence.build(),
          diagnosis = diagnosis.build(),
          type = type.buildList(),
          onAdmission = onAdmission?.build(),
        )
    }
  }

  /** Procedures performed on the patient relevant to the billing items with the claim. */
  @Serializable(with = ExplanationOfBenefitProcedureSerializer::class)
  public data class Procedure(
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
    /** A number to uniquely identify procedure entries. */
    public val sequence: PositiveInt,
    /** When the condition was observed or the relative ranking. */
    public val type: List<CodeableConcept> = listOf(),
    /** Date and optionally time the procedure was performed. */
    public val date: DateTime? = null,
    /**
     * The code or reference to a Procedure resource which identifies the clinical intervention
     * performed.
     */
    public val procedure: CodeableReference,
    /** Unique Device Identifiers associated with this line item. */
    public val udi: List<Reference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(sequence.toBuilder(), procedure.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type.toBuilderList()
      builder.date = date?.toBuilder()
      builder.udi = udi.toBuilderList()
      return builder
    }

    public class Builder(
      /** A number to uniquely identify procedure entries. */
      public var sequence: PositiveInt.Builder,
      /**
       * The code or reference to a Procedure resource which identifies the clinical intervention
       * performed.
       */
      public var procedure: CodeableReference.Builder,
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

      /** When the condition was observed or the relative ranking. */
      public var type: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** Date and optionally time the procedure was performed. */
      public var date: DateTime.Builder? = null

      /** Unique Device Identifiers associated with this line item. */
      public var udi: MutableList<Reference.Builder> = mutableListOf()

      override fun build(): Procedure =
        Procedure(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          sequence = sequence.build(),
          type = type.buildList(),
          date = date?.build(),
          procedure = procedure.build(),
          udi = udi.buildList(),
        )
    }
  }

  /**
   * Financial instruments for reimbursement for the health care products and services specified on
   * the claim.
   */
  @Serializable(with = ExplanationOfBenefitInsuranceSerializer::class)
  public data class Insurance(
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
     * A flag to indicate that this Coverage is to be used for adjudication of this claim when set
     * to true.
     *
     * A patient may (will) have multiple insurance policies which provide reimbursement for
     * healthcare services and products. For example, a person may also be covered by their spouse's
     * policy and both appear in the list (and may be from the same insurer). This flag will be set
     * to true for only one of the listed policies and that policy will be used for adjudicating
     * this claim. Other claims would be created to request adjudication against the other listed
     * policies.
     */
    public val focal: Boolean,
    /**
     * Reference to the insurance card level information contained in the Coverage resource. The
     * coverage issuing insurer will use these details to locate the patient's actual coverage
     * within the insurer's information system.
     */
    public val coverage: Reference,
    /**
     * Reference numbers previously provided by the insurer to the provider to be quoted on
     * subsequent claims containing services or products related to the prior authorization.
     *
     * This value is an alphanumeric string that may be provided over the phone, via text, via
     * paper, or within a ClaimResponse resource and is not a FHIR Identifier.
     */
    public val preAuthRef: List<String> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(focal.toBuilder(), coverage.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.preAuthRef = preAuthRef.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * A flag to indicate that this Coverage is to be used for adjudication of this claim when set
       * to true.
       *
       * A patient may (will) have multiple insurance policies which provide reimbursement for
       * healthcare services and products. For example, a person may also be covered by their
       * spouse's policy and both appear in the list (and may be from the same insurer). This flag
       * will be set to true for only one of the listed policies and that policy will be used for
       * adjudicating this claim. Other claims would be created to request adjudication against the
       * other listed policies.
       */
      public var focal: Boolean.Builder,
      /**
       * Reference to the insurance card level information contained in the Coverage resource. The
       * coverage issuing insurer will use these details to locate the patient's actual coverage
       * within the insurer's information system.
       */
      public var coverage: Reference.Builder,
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
       * Reference numbers previously provided by the insurer to the provider to be quoted on
       * subsequent claims containing services or products related to the prior authorization.
       *
       * This value is an alphanumeric string that may be provided over the phone, via text, via
       * paper, or within a ClaimResponse resource and is not a FHIR Identifier.
       */
      public var preAuthRef: MutableList<String.Builder> = mutableListOf()

      override fun build(): Insurance =
        Insurance(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          focal = focal.build(),
          coverage = coverage.build(),
          preAuthRef = preAuthRef.buildList(),
        )
    }
  }

  /**
   * Details of a accident which resulted in injuries which required the products and services
   * listed in the claim.
   */
  @Serializable(with = ExplanationOfBenefitAccidentSerializer::class)
  public data class Accident(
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
     * Date of an accident event related to the products and services contained in the claim.
     *
     * The date of the accident has to precede the dates of the products and services but within a
     * reasonable timeframe.
     */
    public val date: Date? = null,
    /**
     * The type or context of the accident event for the purposes of selection of potential
     * insurance coverages and determination of coordination between insurers.
     */
    public val type: CodeableConcept? = null,
    /** The physical location of the accident event. */
    public val location: Location? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.date = date?.toBuilder()
      builder.type = type?.toBuilder()
      builder.location = location
      return builder
    }

    public sealed interface Location : FhirChoice {
      public fun asAddress(): Address? = this as? Address

      public fun asReference(): Reference? = this as? Reference

      public data class Address(override val `value`: dev.ohs.fhir.model.Address) : Location

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Location

      public companion object {
        internal fun from(
          addressValue: dev.ohs.fhir.model.Address?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Location? {
          if (addressValue != null) return Address(addressValue)
          if (referenceValue != null) return Reference(referenceValue)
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
       * Date of an accident event related to the products and services contained in the claim.
       *
       * The date of the accident has to precede the dates of the products and services but within a
       * reasonable timeframe.
       */
      public var date: Date.Builder? = null

      /**
       * The type or context of the accident event for the purposes of selection of potential
       * insurance coverages and determination of coordination between insurers.
       */
      public var type: CodeableConcept.Builder? = null

      /** The physical location of the accident event. */
      public var location: Location? = null

      override fun build(): Accident =
        Accident(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          date = date?.build(),
          type = type?.build(),
          location = location,
        )
    }
  }

  /**
   * A claim line. Either a simple (a product or service) or a 'group' of details which can also be
   * a simple items or groups of sub-details.
   */
  @Serializable(with = ExplanationOfBenefitItemSerializer::class)
  public data class Item(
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
    /** A number to uniquely identify item entries. */
    public val sequence: PositiveInt,
    /** Care team members related to this service or product. */
    public val careTeamSequence: List<PositiveInt> = listOf(),
    /** Diagnoses applicable for this service or product. */
    public val diagnosisSequence: List<PositiveInt> = listOf(),
    /** Procedures applicable for this service or product. */
    public val procedureSequence: List<PositiveInt> = listOf(),
    /**
     * Exceptions, special conditions and supporting information applicable for this service or
     * product.
     */
    public val informationSequence: List<PositiveInt> = listOf(),
    /**
     * Trace number for tracking purposes. May be defined at the jurisdiction level or between
     * trading partners.
     */
    public val traceNumber: List<Identifier> = listOf(),
    /**
     * The party to whom the professional services and/or products have been supplied or are being
     * considered and for whom actual for facast reimbursement is sought.
     *
     * Profilers should consider making this element required when the backbone .subject is a group.
     */
    public val subject: Reference? = null,
    /** The type of revenue or cost center providing the product and/or service. */
    public val revenue: CodeableConcept? = null,
    /**
     * Code to identify the general type of benefits under which products and services are provided.
     *
     * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
     */
    public val category: CodeableConcept? = null,
    /**
     * When the value is a group code then this item collects a set of related item details,
     * otherwise this contains the product, service, drug or other billing code for the item. This
     * element may be the start of a range of .productOrService codes used in conjunction with
     * .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not used.
     *
     * If this is an actual service or product line, i.e. not a Group, then use code to indicate the
     * Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN, RxNorm,
     * ACHI, CCI). If a grouping item then use a group code to indicate the type of thing being
     * grouped e.g. 'glasses' or 'compound'.
     */
    public val productOrService: CodeableConcept? = null,
    /**
     * This contains the end of a range of product, service, drug or other billing codes for the
     * item. This element is not used when the .productOrService is a group code. This value may
     * only be present when a .productOfService code has been provided to convey the start of the
     * range. Typically this value may be used only with preauthorizations and not with claims.
     */
    public val productOrServiceEnd: CodeableConcept? = null,
    /** Request or Referral for Goods or Service to be rendered. */
    public val request: List<Reference> = listOf(),
    /**
     * Item typification or modifiers codes to convey additional context for the product or service.
     *
     * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for Medical
     * whether the treatment was outside the clinic or out of office hours.
     */
    public val modifier: List<CodeableConcept> = listOf(),
    /**
     * Identifies the program under which this may be recovered.
     *
     * For example: Neonatal program, child dental program or drug users recovery program.
     */
    public val programCode: List<CodeableConcept> = listOf(),
    /** The date or dates when the service or product was supplied, performed or completed. */
    public val serviced: Serviced? = null,
    /** Where the product or service was provided. */
    public val location: Location? = null,
    /**
     * The amount paid by the patient, in total at the claim claim level or specifically for the
     * item and detail level, to the provider for goods and services.
     */
    public val patientPaid: Money? = null,
    /** The number of repetitions of a service or product. */
    public val quantity: Quantity? = null,
    /**
     * If the item is not a group then this is the fee for the product or service, otherwise this is
     * the total of the fees for the details of the group.
     */
    public val unitPrice: Money? = null,
    /**
     * A real number that represents a multiplier used in determining the overall value of services
     * delivered and/or goods received. The concept of a Factor allows for a discount or surcharge
     * multiplier to be applied to a monetary amount.
     *
     * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
     */
    public val factor: Decimal? = null,
    /** The total of taxes applicable for this product or service. */
    public val tax: Money? = null,
    /**
     * The total amount claimed for the group (if a grouper) or the line item. Net = unit price *
     * quantity * factor.
     *
     * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
     * assumed to be 1 if not supplied.
     */
    public val net: Money? = null,
    /** Unique Device Identifiers associated with this line item. */
    public val udi: List<Reference> = listOf(),
    /** Physical location where the service is performed or applies. */
    public val bodySite: List<BodySite> = listOf(),
    /** Healthcare encounters related to this claim. */
    public val encounter: List<Reference> = listOf(),
    /** The numbers associated with notes below which apply to the adjudication of this item. */
    public val noteNumber: List<PositiveInt> = listOf(),
    /** The high-level results of the adjudication if adjudication has been performed. */
    public val reviewOutcome: ReviewOutcome? = null,
    /**
     * If this item is a group then the values here are a summary of the adjudication of the detail
     * items. If this item is a simple product or service then this is the result of the
     * adjudication of this item.
     */
    public val adjudication: List<Adjudication> = listOf(),
    /** Second-tier of goods and services. */
    public val detail: List<Detail> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(sequence.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.careTeamSequence = careTeamSequence.toBuilderList()
      builder.diagnosisSequence = diagnosisSequence.toBuilderList()
      builder.procedureSequence = procedureSequence.toBuilderList()
      builder.informationSequence = informationSequence.toBuilderList()
      builder.traceNumber = traceNumber.toBuilderList()
      builder.subject = subject?.toBuilder()
      builder.revenue = revenue?.toBuilder()
      builder.category = category?.toBuilder()
      builder.productOrService = productOrService?.toBuilder()
      builder.productOrServiceEnd = productOrServiceEnd?.toBuilder()
      builder.request = request.toBuilderList()
      builder.modifier = modifier.toBuilderList()
      builder.programCode = programCode.toBuilderList()
      builder.serviced = serviced
      builder.location = location
      builder.patientPaid = patientPaid?.toBuilder()
      builder.quantity = quantity?.toBuilder()
      builder.unitPrice = unitPrice?.toBuilder()
      builder.factor = factor?.toBuilder()
      builder.tax = tax?.toBuilder()
      builder.net = net?.toBuilder()
      builder.udi = udi.toBuilderList()
      builder.bodySite = bodySite.toBuilderList()
      builder.encounter = encounter.toBuilderList()
      builder.noteNumber = noteNumber.toBuilderList()
      builder.reviewOutcome = reviewOutcome?.toBuilder()
      builder.adjudication = adjudication.toBuilderList()
      builder.detail = detail.toBuilderList()
      return builder
    }

    /** Physical location where the service is performed or applies. */
    @Serializable(with = ExplanationOfBenefitItemBodySiteSerializer::class)
    public data class BodySite(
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
      /**
       * Physical service site on the patient (limb, tooth, etc.).
       *
       * For example: Providing a tooth code, allows an insurer to identify a provider performing a
       * filling on a tooth that was previously removed.
       */
      public val site: List<CodeableReference>,
      /** A region or surface of the bodySite, e.g. limb region or tooth surface(s). */
      public val subSite: List<CodeableConcept> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(site.toBuilderList())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.subSite = subSite.toBuilderList()
        return builder
      }

      public class Builder(
        /**
         * Physical service site on the patient (limb, tooth, etc.).
         *
         * For example: Providing a tooth code, allows an insurer to identify a provider performing
         * a filling on a tooth that was previously removed.
         */
        public var site: MutableList<CodeableReference.Builder>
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

        /** A region or surface of the bodySite, e.g. limb region or tooth surface(s). */
        public var subSite: MutableList<CodeableConcept.Builder> = mutableListOf()

        override fun build(): BodySite =
          BodySite(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            site = site.buildList(),
            subSite = subSite.buildList(),
          )
      }
    }

    /** The high-level results of the adjudication if adjudication has been performed. */
    @Serializable(with = ExplanationOfBenefitItemReviewOutcomeSerializer::class)
    public data class ReviewOutcome(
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
      /**
       * The result of the claim, predetermination, or preauthorization adjudication.
       *
       * The element is used to indicate the current state of the adjudication overall for the claim
       * resource, for example: the request has been held (pended) for adjudication processing, for
       * manual review or other reasons; that it has been processed and will be paid, or the
       * outstanding paid, as submitted (approved); that no amount will be paid (denied); or that
       * some amount between zero and the submitted amount will be paid (partial).
       */
      public val decision: CodeableConcept? = null,
      /**
       * The reasons for the result of the claim, predetermination, or preauthorization
       * adjudication.
       */
      public val reason: List<CodeableConcept> = listOf(),
      /**
       * Reference from the Insurer which is used in later communications which refers to this
       * adjudication.
       *
       * This value is only present on preauthorization adjudications.
       */
      public val preAuthRef: String? = null,
      /** The time frame during which this authorization is effective. */
      public val preAuthPeriod: Period? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.decision = decision?.toBuilder()
        builder.reason = reason.toBuilderList()
        builder.preAuthRef = preAuthRef?.toBuilder()
        builder.preAuthPeriod = preAuthPeriod?.toBuilder()
        return builder
      }

      public class Builder() : FhirBuilder {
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

        /**
         * The result of the claim, predetermination, or preauthorization adjudication.
         *
         * The element is used to indicate the current state of the adjudication overall for the
         * claim resource, for example: the request has been held (pended) for adjudication
         * processing, for manual review or other reasons; that it has been processed and will be
         * paid, or the outstanding paid, as submitted (approved); that no amount will be paid
         * (denied); or that some amount between zero and the submitted amount will be paid
         * (partial).
         */
        public var decision: CodeableConcept.Builder? = null

        /**
         * The reasons for the result of the claim, predetermination, or preauthorization
         * adjudication.
         */
        public var reason: MutableList<CodeableConcept.Builder> = mutableListOf()

        /**
         * Reference from the Insurer which is used in later communications which refers to this
         * adjudication.
         *
         * This value is only present on preauthorization adjudications.
         */
        public var preAuthRef: String.Builder? = null

        /** The time frame during which this authorization is effective. */
        public var preAuthPeriod: Period.Builder? = null

        override fun build(): ReviewOutcome =
          ReviewOutcome(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            decision = decision?.build(),
            reason = reason.buildList(),
            preAuthRef = preAuthRef?.build(),
            preAuthPeriod = preAuthPeriod?.build(),
          )
      }
    }

    /**
     * If this item is a group then the values here are a summary of the adjudication of the detail
     * items. If this item is a simple product or service then this is the result of the
     * adjudication of this item.
     */
    @Serializable(with = ExplanationOfBenefitItemAdjudicationSerializer::class)
    public data class Adjudication(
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
      /**
       * A code to indicate the information type of this adjudication record. Information types may
       * include: the value submitted, maximum values or percentages allowed or payable under the
       * plan, amounts that the patient is responsible for in-aggregate or pertaining to this item,
       * amounts paid by other coverages, and the benefit payable for this item.
       *
       * For example, codes indicating: Co-Pay, deductible, eligible, benefit, tax, etc.
       */
      public val category: CodeableConcept,
      /**
       * A code supporting the understanding of the adjudication result and explaining variance from
       * expected amount.
       *
       * For example, may indicate that the funds for this benefit type have been exhausted.
       */
      public val reason: CodeableConcept? = null,
      /**
       * Monetary amount associated with the category.
       *
       * For example, amount submitted, eligible amount, co-payment, and benefit payable.
       */
      public val amount: Money? = null,
      /**
       * A non-monetary value associated with the category. Mutually exclusive to the amount element
       * above.
       *
       * For example: eligible percentage or co-payment percentage.
       */
      public val quantity: Quantity? = null,
      /**
       * The date and time the adjudication decision occured.
       *
       * Implementation Guide authors may choose to require this element based on local regulatory
       * requirements.
       */
      public val decisionDate: DateTime? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(category.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.reason = reason?.toBuilder()
        builder.amount = amount?.toBuilder()
        builder.quantity = quantity?.toBuilder()
        builder.decisionDate = decisionDate?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * A code to indicate the information type of this adjudication record. Information types
         * may include: the value submitted, maximum values or percentages allowed or payable under
         * the plan, amounts that the patient is responsible for in-aggregate or pertaining to this
         * item, amounts paid by other coverages, and the benefit payable for this item.
         *
         * For example, codes indicating: Co-Pay, deductible, eligible, benefit, tax, etc.
         */
        public var category: CodeableConcept.Builder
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

        /**
         * A code supporting the understanding of the adjudication result and explaining variance
         * from expected amount.
         *
         * For example, may indicate that the funds for this benefit type have been exhausted.
         */
        public var reason: CodeableConcept.Builder? = null

        /**
         * Monetary amount associated with the category.
         *
         * For example, amount submitted, eligible amount, co-payment, and benefit payable.
         */
        public var amount: Money.Builder? = null

        /**
         * A non-monetary value associated with the category. Mutually exclusive to the amount
         * element above.
         *
         * For example: eligible percentage or co-payment percentage.
         */
        public var quantity: Quantity.Builder? = null

        /**
         * The date and time the adjudication decision occured.
         *
         * Implementation Guide authors may choose to require this element based on local regulatory
         * requirements.
         */
        public var decisionDate: DateTime.Builder? = null

        override fun build(): Adjudication =
          Adjudication(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            category = category.build(),
            reason = reason?.build(),
            amount = amount?.build(),
            quantity = quantity?.build(),
            decisionDate = decisionDate?.build(),
          )
      }
    }

    /** Second-tier of goods and services. */
    @Serializable(with = ExplanationOfBenefitItemDetailSerializer::class)
    public data class Detail(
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
      /**
       * A claim detail line. Either a simple (a product or service) or a 'group' of sub-details
       * which are simple items.
       */
      public val sequence: PositiveInt,
      /**
       * Trace number for tracking purposes. May be defined at the jurisdiction level or between
       * trading partners.
       */
      public val traceNumber: List<Identifier> = listOf(),
      /** The type of revenue or cost center providing the product and/or service. */
      public val revenue: CodeableConcept? = null,
      /**
       * Code to identify the general type of benefits under which products and services are
       * provided.
       *
       * Examples include: Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
       */
      public val category: CodeableConcept? = null,
      /**
       * When the value is a group code then this item collects a set of related item details,
       * otherwise this contains the product, service, drug or other billing code for the item. This
       * element may be the start of a range of .productOrService codes used in conjunction with
       * .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not used.
       *
       * If this is an actual service or product line, i.e. not a Group, then use code to indicate
       * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
       * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of thing
       * being grouped e.g. 'glasses' or 'compound'.
       */
      public val productOrService: CodeableConcept? = null,
      /**
       * This contains the end of a range of product, service, drug or other billing codes for the
       * item. This element is not used when the .productOrService is a group code. This value may
       * only be present when a .productOfService code has been provided to convey the start of the
       * range. Typically this value may be used only with preauthorizations and not with claims.
       */
      public val productOrServiceEnd: CodeableConcept? = null,
      /**
       * Item typification or modifiers codes to convey additional context for the product or
       * service.
       *
       * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
       * Medical whether the treatment was outside the clinic or out of office hours.
       */
      public val modifier: List<CodeableConcept> = listOf(),
      /**
       * Identifies the program under which this may be recovered.
       *
       * For example: Neonatal program, child dental program or drug users recovery program.
       */
      public val programCode: List<CodeableConcept> = listOf(),
      /**
       * The amount paid by the patient, in total at the claim claim level or specifically for the
       * item and detail level, to the provider for goods and services.
       */
      public val patientPaid: Money? = null,
      /** The number of repetitions of a service or product. */
      public val quantity: Quantity? = null,
      /**
       * If the item is not a group then this is the fee for the product or service, otherwise this
       * is the total of the fees for the details of the group.
       */
      public val unitPrice: Money? = null,
      /**
       * A real number that represents a multiplier used in determining the overall value of
       * services delivered and/or goods received. The concept of a Factor allows for a discount or
       * surcharge multiplier to be applied to a monetary amount.
       *
       * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
       */
      public val factor: Decimal? = null,
      /** The total of taxes applicable for this product or service. */
      public val tax: Money? = null,
      /**
       * The total amount claimed for the group (if a grouper) or the line item.detail. Net = unit
       * price * quantity * factor.
       *
       * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
       * assumed to be 1 if not supplied.
       */
      public val net: Money? = null,
      /** Unique Device Identifiers associated with this line item. */
      public val udi: List<Reference> = listOf(),
      /** The numbers associated with notes below which apply to the adjudication of this item. */
      public val noteNumber: List<PositiveInt> = listOf(),
      /** The high-level results of the adjudication if adjudication has been performed. */
      public val reviewOutcome: ReviewOutcome? = null,
      /** The adjudication results. */
      public val adjudication: List<Adjudication> = listOf(),
      /** Third-tier of goods and services. */
      public val subDetail: List<SubDetail> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(sequence.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.traceNumber = traceNumber.toBuilderList()
        builder.revenue = revenue?.toBuilder()
        builder.category = category?.toBuilder()
        builder.productOrService = productOrService?.toBuilder()
        builder.productOrServiceEnd = productOrServiceEnd?.toBuilder()
        builder.modifier = modifier.toBuilderList()
        builder.programCode = programCode.toBuilderList()
        builder.patientPaid = patientPaid?.toBuilder()
        builder.quantity = quantity?.toBuilder()
        builder.unitPrice = unitPrice?.toBuilder()
        builder.factor = factor?.toBuilder()
        builder.tax = tax?.toBuilder()
        builder.net = net?.toBuilder()
        builder.udi = udi.toBuilderList()
        builder.noteNumber = noteNumber.toBuilderList()
        builder.reviewOutcome = reviewOutcome?.toBuilder()
        builder.adjudication = adjudication.toBuilderList()
        builder.subDetail = subDetail.toBuilderList()
        return builder
      }

      /** Third-tier of goods and services. */
      @Serializable(with = ExplanationOfBenefitItemDetailSubDetailSerializer::class)
      public data class SubDetail(
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        override val id: kotlin.String? = null,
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
        override val extension: List<Extension> = listOf(),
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
        override val modifierExtension: List<Extension> = listOf(),
        /**
         * A claim detail line. Either a simple (a product or service) or a 'group' of sub-details
         * which are simple items.
         */
        public val sequence: PositiveInt,
        /**
         * Trace number for tracking purposes. May be defined at the jurisdiction level or between
         * trading partners.
         */
        public val traceNumber: List<Identifier> = listOf(),
        /** The type of revenue or cost center providing the product and/or service. */
        public val revenue: CodeableConcept? = null,
        /**
         * Code to identify the general type of benefits under which products and services are
         * provided.
         *
         * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
         */
        public val category: CodeableConcept? = null,
        /**
         * When the value is a group code then this item collects a set of related item details,
         * otherwise this contains the product, service, drug or other billing code for the item.
         * This element may be the start of a range of .productOrService codes used in conjunction
         * with .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not
         * used.
         *
         * If this is an actual service or product line, i.e. not a Group, then use code to indicate
         * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
         * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of
         * thing being grouped e.g. 'glasses' or 'compound'.
         */
        public val productOrService: CodeableConcept? = null,
        /**
         * This contains the end of a range of product, service, drug or other billing codes for the
         * item. This element is not used when the .productOrService is a group code. This value may
         * only be present when a .productOfService code has been provided to convey the start of
         * the range. Typically this value may be used only with preauthorizations and not with
         * claims.
         */
        public val productOrServiceEnd: CodeableConcept? = null,
        /**
         * Item typification or modifiers codes to convey additional context for the product or
         * service.
         *
         * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
         * Medical whether the treatment was outside the clinic or outside of office hours.
         */
        public val modifier: List<CodeableConcept> = listOf(),
        /**
         * Identifies the program under which this may be recovered.
         *
         * For example: Neonatal program, child dental program or drug users recovery program.
         */
        public val programCode: List<CodeableConcept> = listOf(),
        /**
         * The amount paid by the patient, in total at the claim claim level or specifically for the
         * item and detail level, to the provider for goods and services.
         */
        public val patientPaid: Money? = null,
        /** The number of repetitions of a service or product. */
        public val quantity: Quantity? = null,
        /**
         * If the item is not a group then this is the fee for the product or service, otherwise
         * this is the total of the fees for the details of the group.
         */
        public val unitPrice: Money? = null,
        /**
         * A real number that represents a multiplier used in determining the overall value of
         * services delivered and/or goods received. The concept of a Factor allows for a discount
         * or surcharge multiplier to be applied to a monetary amount.
         *
         * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
         */
        public val factor: Decimal? = null,
        /** The total of taxes applicable for this product or service. */
        public val tax: Money? = null,
        /**
         * The total amount claimed for the line item.detail.subDetail. Net = unit price *
         * quantity * factor.
         *
         * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
         * assumed to be 1 if not supplied.
         */
        public val net: Money? = null,
        /** Unique Device Identifiers associated with this line item. */
        public val udi: List<Reference> = listOf(),
        /** The numbers associated with notes below which apply to the adjudication of this item. */
        public val noteNumber: List<PositiveInt> = listOf(),
        /** The high-level results of the adjudication if adjudication has been performed. */
        public val reviewOutcome: ReviewOutcome? = null,
        /** The adjudication results. */
        public val adjudication: List<Adjudication> = listOf(),
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder(sequence.toBuilder())
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.traceNumber = traceNumber.toBuilderList()
          builder.revenue = revenue?.toBuilder()
          builder.category = category?.toBuilder()
          builder.productOrService = productOrService?.toBuilder()
          builder.productOrServiceEnd = productOrServiceEnd?.toBuilder()
          builder.modifier = modifier.toBuilderList()
          builder.programCode = programCode.toBuilderList()
          builder.patientPaid = patientPaid?.toBuilder()
          builder.quantity = quantity?.toBuilder()
          builder.unitPrice = unitPrice?.toBuilder()
          builder.factor = factor?.toBuilder()
          builder.tax = tax?.toBuilder()
          builder.net = net?.toBuilder()
          builder.udi = udi.toBuilderList()
          builder.noteNumber = noteNumber.toBuilderList()
          builder.reviewOutcome = reviewOutcome?.toBuilder()
          builder.adjudication = adjudication.toBuilderList()
          return builder
        }

        public class Builder(
          /**
           * A claim detail line. Either a simple (a product or service) or a 'group' of sub-details
           * which are simple items.
           */
          public var sequence: PositiveInt.Builder
        ) : FhirBuilder {
          /**
           * Unique id for the element within a resource (for internal references). This may be any
           * string value that does not contain spaces.
           */
          public var id: kotlin.String? = null

          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element. To make the use of extensions safe and managable, there is a
           * strict set of governance applied to the definition and use of extensions. Though any
           * implementer can define an extension, there is a set of requirements that SHALL be met
           * as part of the definition of the extension.
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var extension: MutableList<Extension.Builder> = mutableListOf()

          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element and that modifies the understanding of the element in which
           * it is contained and/or the understanding of the containing element's descendants.
           * Usually modifier elements provide negation or qualification. To make the use of
           * extensions safe and managable, there is a strict set of governance applied to the
           * definition and use of extensions. Though any implementer can define an extension, there
           * is a set of requirements that SHALL be met as part of the definition of the extension.
           * Applications processing a resource are required to check for modifier extensions.
           *
           * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
           * DomainResource (including cannot change the meaning of modifierExtension itself).
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

          /**
           * Trace number for tracking purposes. May be defined at the jurisdiction level or between
           * trading partners.
           */
          public var traceNumber: MutableList<Identifier.Builder> = mutableListOf()

          /** The type of revenue or cost center providing the product and/or service. */
          public var revenue: CodeableConcept.Builder? = null

          /**
           * Code to identify the general type of benefits under which products and services are
           * provided.
           *
           * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
           */
          public var category: CodeableConcept.Builder? = null

          /**
           * When the value is a group code then this item collects a set of related item details,
           * otherwise this contains the product, service, drug or other billing code for the item.
           * This element may be the start of a range of .productOrService codes used in conjunction
           * with .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not
           * used.
           *
           * If this is an actual service or product line, i.e. not a Group, then use code to
           * indicate the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10,
           * NCPDP, DIN, RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate
           * the type of thing being grouped e.g. 'glasses' or 'compound'.
           */
          public var productOrService: CodeableConcept.Builder? = null

          /**
           * This contains the end of a range of product, service, drug or other billing codes for
           * the item. This element is not used when the .productOrService is a group code. This
           * value may only be present when a .productOfService code has been provided to convey the
           * start of the range. Typically this value may be used only with preauthorizations and
           * not with claims.
           */
          public var productOrServiceEnd: CodeableConcept.Builder? = null

          /**
           * Item typification or modifiers codes to convey additional context for the product or
           * service.
           *
           * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
           * Medical whether the treatment was outside the clinic or outside of office hours.
           */
          public var modifier: MutableList<CodeableConcept.Builder> = mutableListOf()

          /**
           * Identifies the program under which this may be recovered.
           *
           * For example: Neonatal program, child dental program or drug users recovery program.
           */
          public var programCode: MutableList<CodeableConcept.Builder> = mutableListOf()

          /**
           * The amount paid by the patient, in total at the claim claim level or specifically for
           * the item and detail level, to the provider for goods and services.
           */
          public var patientPaid: Money.Builder? = null

          /** The number of repetitions of a service or product. */
          public var quantity: Quantity.Builder? = null

          /**
           * If the item is not a group then this is the fee for the product or service, otherwise
           * this is the total of the fees for the details of the group.
           */
          public var unitPrice: Money.Builder? = null

          /**
           * A real number that represents a multiplier used in determining the overall value of
           * services delivered and/or goods received. The concept of a Factor allows for a discount
           * or surcharge multiplier to be applied to a monetary amount.
           *
           * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
           */
          public var factor: Decimal.Builder? = null

          /** The total of taxes applicable for this product or service. */
          public var tax: Money.Builder? = null

          /**
           * The total amount claimed for the line item.detail.subDetail. Net = unit price *
           * quantity * factor.
           *
           * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
           * assumed to be 1 if not supplied.
           */
          public var net: Money.Builder? = null

          /** Unique Device Identifiers associated with this line item. */
          public var udi: MutableList<Reference.Builder> = mutableListOf()

          /**
           * The numbers associated with notes below which apply to the adjudication of this item.
           */
          public var noteNumber: MutableList<PositiveInt.Builder> = mutableListOf()

          /** The high-level results of the adjudication if adjudication has been performed. */
          public var reviewOutcome: ReviewOutcome.Builder? = null

          /** The adjudication results. */
          public var adjudication: MutableList<Adjudication.Builder> = mutableListOf()

          override fun build(): SubDetail =
            SubDetail(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              sequence = sequence.build(),
              traceNumber = traceNumber.buildList(),
              revenue = revenue?.build(),
              category = category?.build(),
              productOrService = productOrService?.build(),
              productOrServiceEnd = productOrServiceEnd?.build(),
              modifier = modifier.buildList(),
              programCode = programCode.buildList(),
              patientPaid = patientPaid?.build(),
              quantity = quantity?.build(),
              unitPrice = unitPrice?.build(),
              factor = factor?.build(),
              tax = tax?.build(),
              net = net?.build(),
              udi = udi.buildList(),
              noteNumber = noteNumber.buildList(),
              reviewOutcome = reviewOutcome?.build(),
              adjudication = adjudication.buildList(),
            )
        }
      }

      public class Builder(
        /**
         * A claim detail line. Either a simple (a product or service) or a 'group' of sub-details
         * which are simple items.
         */
        public var sequence: PositiveInt.Builder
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

        /**
         * Trace number for tracking purposes. May be defined at the jurisdiction level or between
         * trading partners.
         */
        public var traceNumber: MutableList<Identifier.Builder> = mutableListOf()

        /** The type of revenue or cost center providing the product and/or service. */
        public var revenue: CodeableConcept.Builder? = null

        /**
         * Code to identify the general type of benefits under which products and services are
         * provided.
         *
         * Examples include: Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
         */
        public var category: CodeableConcept.Builder? = null

        /**
         * When the value is a group code then this item collects a set of related item details,
         * otherwise this contains the product, service, drug or other billing code for the item.
         * This element may be the start of a range of .productOrService codes used in conjunction
         * with .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not
         * used.
         *
         * If this is an actual service or product line, i.e. not a Group, then use code to indicate
         * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
         * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of
         * thing being grouped e.g. 'glasses' or 'compound'.
         */
        public var productOrService: CodeableConcept.Builder? = null

        /**
         * This contains the end of a range of product, service, drug or other billing codes for the
         * item. This element is not used when the .productOrService is a group code. This value may
         * only be present when a .productOfService code has been provided to convey the start of
         * the range. Typically this value may be used only with preauthorizations and not with
         * claims.
         */
        public var productOrServiceEnd: CodeableConcept.Builder? = null

        /**
         * Item typification or modifiers codes to convey additional context for the product or
         * service.
         *
         * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
         * Medical whether the treatment was outside the clinic or out of office hours.
         */
        public var modifier: MutableList<CodeableConcept.Builder> = mutableListOf()

        /**
         * Identifies the program under which this may be recovered.
         *
         * For example: Neonatal program, child dental program or drug users recovery program.
         */
        public var programCode: MutableList<CodeableConcept.Builder> = mutableListOf()

        /**
         * The amount paid by the patient, in total at the claim claim level or specifically for the
         * item and detail level, to the provider for goods and services.
         */
        public var patientPaid: Money.Builder? = null

        /** The number of repetitions of a service or product. */
        public var quantity: Quantity.Builder? = null

        /**
         * If the item is not a group then this is the fee for the product or service, otherwise
         * this is the total of the fees for the details of the group.
         */
        public var unitPrice: Money.Builder? = null

        /**
         * A real number that represents a multiplier used in determining the overall value of
         * services delivered and/or goods received. The concept of a Factor allows for a discount
         * or surcharge multiplier to be applied to a monetary amount.
         *
         * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
         */
        public var factor: Decimal.Builder? = null

        /** The total of taxes applicable for this product or service. */
        public var tax: Money.Builder? = null

        /**
         * The total amount claimed for the group (if a grouper) or the line item.detail. Net = unit
         * price * quantity * factor.
         *
         * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
         * assumed to be 1 if not supplied.
         */
        public var net: Money.Builder? = null

        /** Unique Device Identifiers associated with this line item. */
        public var udi: MutableList<Reference.Builder> = mutableListOf()

        /** The numbers associated with notes below which apply to the adjudication of this item. */
        public var noteNumber: MutableList<PositiveInt.Builder> = mutableListOf()

        /** The high-level results of the adjudication if adjudication has been performed. */
        public var reviewOutcome: ReviewOutcome.Builder? = null

        /** The adjudication results. */
        public var adjudication: MutableList<Adjudication.Builder> = mutableListOf()

        /** Third-tier of goods and services. */
        public var subDetail: MutableList<SubDetail.Builder> = mutableListOf()

        override fun build(): Detail =
          Detail(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            sequence = sequence.build(),
            traceNumber = traceNumber.buildList(),
            revenue = revenue?.build(),
            category = category?.build(),
            productOrService = productOrService?.build(),
            productOrServiceEnd = productOrServiceEnd?.build(),
            modifier = modifier.buildList(),
            programCode = programCode.buildList(),
            patientPaid = patientPaid?.build(),
            quantity = quantity?.build(),
            unitPrice = unitPrice?.build(),
            factor = factor?.build(),
            tax = tax?.build(),
            net = net?.build(),
            udi = udi.buildList(),
            noteNumber = noteNumber.buildList(),
            reviewOutcome = reviewOutcome?.build(),
            adjudication = adjudication.buildList(),
            subDetail = subDetail.buildList(),
          )
      }
    }

    public sealed interface Serviced : FhirChoice {
      public fun asDate(): Date? = this as? Date

      public fun asPeriod(): Period? = this as? Period

      public data class Date(override val `value`: dev.ohs.fhir.model.Date) : Serviced

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Serviced

      public companion object {
        internal fun from(
          dateValue: dev.ohs.fhir.model.Date?,
          periodValue: dev.ohs.fhir.model.Period?,
        ): Serviced? {
          if (dateValue != null) return Date(dateValue)
          if (periodValue != null) return Period(periodValue)
          return null
        }
      }
    }

    public sealed interface Location : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asAddress(): Address? = this as? Address

      public fun asReference(): Reference? = this as? Reference

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Location

      public data class Address(override val `value`: dev.ohs.fhir.model.Address) : Location

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Location

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          addressValue: dev.ohs.fhir.model.Address?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Location? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (addressValue != null) return Address(addressValue)
          if (referenceValue != null) return Reference(referenceValue)
          return null
        }
      }
    }

    public class Builder(
      /** A number to uniquely identify item entries. */
      public var sequence: PositiveInt.Builder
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

      /** Care team members related to this service or product. */
      public var careTeamSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /** Diagnoses applicable for this service or product. */
      public var diagnosisSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /** Procedures applicable for this service or product. */
      public var procedureSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * Exceptions, special conditions and supporting information applicable for this service or
       * product.
       */
      public var informationSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * Trace number for tracking purposes. May be defined at the jurisdiction level or between
       * trading partners.
       */
      public var traceNumber: MutableList<Identifier.Builder> = mutableListOf()

      /**
       * The party to whom the professional services and/or products have been supplied or are being
       * considered and for whom actual for facast reimbursement is sought.
       *
       * Profilers should consider making this element required when the backbone .subject is a
       * group.
       */
      public var subject: Reference.Builder? = null

      /** The type of revenue or cost center providing the product and/or service. */
      public var revenue: CodeableConcept.Builder? = null

      /**
       * Code to identify the general type of benefits under which products and services are
       * provided.
       *
       * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
       */
      public var category: CodeableConcept.Builder? = null

      /**
       * When the value is a group code then this item collects a set of related item details,
       * otherwise this contains the product, service, drug or other billing code for the item. This
       * element may be the start of a range of .productOrService codes used in conjunction with
       * .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not used.
       *
       * If this is an actual service or product line, i.e. not a Group, then use code to indicate
       * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
       * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of thing
       * being grouped e.g. 'glasses' or 'compound'.
       */
      public var productOrService: CodeableConcept.Builder? = null

      /**
       * This contains the end of a range of product, service, drug or other billing codes for the
       * item. This element is not used when the .productOrService is a group code. This value may
       * only be present when a .productOfService code has been provided to convey the start of the
       * range. Typically this value may be used only with preauthorizations and not with claims.
       */
      public var productOrServiceEnd: CodeableConcept.Builder? = null

      /** Request or Referral for Goods or Service to be rendered. */
      public var request: MutableList<Reference.Builder> = mutableListOf()

      /**
       * Item typification or modifiers codes to convey additional context for the product or
       * service.
       *
       * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
       * Medical whether the treatment was outside the clinic or out of office hours.
       */
      public var modifier: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Identifies the program under which this may be recovered.
       *
       * For example: Neonatal program, child dental program or drug users recovery program.
       */
      public var programCode: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The date or dates when the service or product was supplied, performed or completed. */
      public var serviced: Serviced? = null

      /** Where the product or service was provided. */
      public var location: Location? = null

      /**
       * The amount paid by the patient, in total at the claim claim level or specifically for the
       * item and detail level, to the provider for goods and services.
       */
      public var patientPaid: Money.Builder? = null

      /** The number of repetitions of a service or product. */
      public var quantity: Quantity.Builder? = null

      /**
       * If the item is not a group then this is the fee for the product or service, otherwise this
       * is the total of the fees for the details of the group.
       */
      public var unitPrice: Money.Builder? = null

      /**
       * A real number that represents a multiplier used in determining the overall value of
       * services delivered and/or goods received. The concept of a Factor allows for a discount or
       * surcharge multiplier to be applied to a monetary amount.
       *
       * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
       */
      public var factor: Decimal.Builder? = null

      /** The total of taxes applicable for this product or service. */
      public var tax: Money.Builder? = null

      /**
       * The total amount claimed for the group (if a grouper) or the line item. Net = unit price *
       * quantity * factor.
       *
       * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
       * assumed to be 1 if not supplied.
       */
      public var net: Money.Builder? = null

      /** Unique Device Identifiers associated with this line item. */
      public var udi: MutableList<Reference.Builder> = mutableListOf()

      /** Physical location where the service is performed or applies. */
      public var bodySite: MutableList<BodySite.Builder> = mutableListOf()

      /** Healthcare encounters related to this claim. */
      public var encounter: MutableList<Reference.Builder> = mutableListOf()

      /** The numbers associated with notes below which apply to the adjudication of this item. */
      public var noteNumber: MutableList<PositiveInt.Builder> = mutableListOf()

      /** The high-level results of the adjudication if adjudication has been performed. */
      public var reviewOutcome: ReviewOutcome.Builder? = null

      /**
       * If this item is a group then the values here are a summary of the adjudication of the
       * detail items. If this item is a simple product or service then this is the result of the
       * adjudication of this item.
       */
      public var adjudication: MutableList<Adjudication.Builder> = mutableListOf()

      /** Second-tier of goods and services. */
      public var detail: MutableList<Detail.Builder> = mutableListOf()

      override fun build(): Item =
        Item(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          sequence = sequence.build(),
          careTeamSequence = careTeamSequence.buildList(),
          diagnosisSequence = diagnosisSequence.buildList(),
          procedureSequence = procedureSequence.buildList(),
          informationSequence = informationSequence.buildList(),
          traceNumber = traceNumber.buildList(),
          subject = subject?.build(),
          revenue = revenue?.build(),
          category = category?.build(),
          productOrService = productOrService?.build(),
          productOrServiceEnd = productOrServiceEnd?.build(),
          request = request.buildList(),
          modifier = modifier.buildList(),
          programCode = programCode.buildList(),
          serviced = serviced,
          location = location,
          patientPaid = patientPaid?.build(),
          quantity = quantity?.build(),
          unitPrice = unitPrice?.build(),
          factor = factor?.build(),
          tax = tax?.build(),
          net = net?.build(),
          udi = udi.buildList(),
          bodySite = bodySite.buildList(),
          encounter = encounter.buildList(),
          noteNumber = noteNumber.buildList(),
          reviewOutcome = reviewOutcome?.build(),
          adjudication = adjudication.buildList(),
          detail = detail.buildList(),
        )
    }
  }

  /** The first-tier service adjudications for payer added product or service lines. */
  @Serializable(with = ExplanationOfBenefitAddItemSerializer::class)
  public data class AddItem(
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
    /** Claim items which this service line is intended to replace. */
    public val itemSequence: List<PositiveInt> = listOf(),
    /**
     * The sequence number of the details within the claim item which this line is intended to
     * replace.
     */
    public val detailSequence: List<PositiveInt> = listOf(),
    /**
     * The sequence number of the sub-details woithin the details within the claim item which this
     * line is intended to replace.
     */
    public val subDetailSequence: List<PositiveInt> = listOf(),
    /**
     * Trace number for tracking purposes. May be defined at the jurisdiction level or between
     * trading partners.
     */
    public val traceNumber: List<Identifier> = listOf(),
    /**
     * The party to whom the professional services and/or products have been supplied or are being
     * considered and for whom actual for facast reimbursement is sought.
     *
     * Profilers should consider making this element required when the backbone .subject is a group.
     */
    public val subject: Reference? = null,
    /**
     * Exceptions, special conditions and supporting information applicable for this service or
     * product.
     */
    public val informationSequence: List<PositiveInt> = listOf(),
    /** The providers who are authorized for the services rendered to the patient. */
    public val provider: List<Reference> = listOf(),
    /** The type of revenue or cost center providing the product and/or service. */
    public val revenue: CodeableConcept? = null,
    /**
     * Code to identify the general type of benefits under which products and services are provided.
     *
     * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
     */
    public val category: CodeableConcept? = null,
    /**
     * When the value is a group code then this item collects a set of related item details,
     * otherwise this contains the product, service, drug or other billing code for the item. This
     * element may be the start of a range of .productOrService codes used in conjunction with
     * .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not used.
     *
     * If this is an actual service or product line, i.e. not a Group, then use code to indicate the
     * Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN, RxNorm,
     * ACHI, CCI). If a grouping item then use a group code to indicate the type of thing being
     * grouped e.g. 'glasses' or 'compound'.
     */
    public val productOrService: CodeableConcept? = null,
    /**
     * This contains the end of a range of product, service, drug or other billing codes for the
     * item. This element is not used when the .productOrService is a group code. This value may
     * only be present when a .productOfService code has been provided to convey the start of the
     * range. Typically this value may be used only with preauthorizations and not with claims.
     */
    public val productOrServiceEnd: CodeableConcept? = null,
    /** Request or Referral for Goods or Service to be rendered. */
    public val request: List<Reference> = listOf(),
    /**
     * Item typification or modifiers codes to convey additional context for the product or service.
     *
     * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for Medical
     * whether the treatment was outside the clinic or out of office hours.
     */
    public val modifier: List<CodeableConcept> = listOf(),
    /**
     * Identifies the program under which this may be recovered.
     *
     * For example: Neonatal program, child dental program or drug users recovery program.
     */
    public val programCode: List<CodeableConcept> = listOf(),
    /** The date or dates when the service or product was supplied, performed or completed. */
    public val serviced: Serviced? = null,
    /** Where the product or service was provided. */
    public val location: Location? = null,
    /**
     * The amount paid by the patient, in total at the claim claim level or specifically for the
     * item and detail level, to the provider for goods and services.
     */
    public val patientPaid: Money? = null,
    /** The number of repetitions of a service or product. */
    public val quantity: Quantity? = null,
    /**
     * If the item is not a group then this is the fee for the product or service, otherwise this is
     * the total of the fees for the details of the group.
     */
    public val unitPrice: Money? = null,
    /**
     * A real number that represents a multiplier used in determining the overall value of services
     * delivered and/or goods received. The concept of a Factor allows for a discount or surcharge
     * multiplier to be applied to a monetary amount.
     *
     * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
     */
    public val factor: Decimal? = null,
    /** The total of taxes applicable for this product or service. */
    public val tax: Money? = null,
    /**
     * The total amount claimed for the group (if a grouper) or the addItem. Net = unit price *
     * quantity * factor.
     *
     * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
     * assumed to be 1 if not supplied.
     */
    public val net: Money? = null,
    /** Physical location where the service is performed or applies. */
    public val bodySite: List<BodySite> = listOf(),
    /** The numbers associated with notes below which apply to the adjudication of this item. */
    public val noteNumber: List<PositiveInt> = listOf(),
    /** The high-level results of the adjudication if adjudication has been performed. */
    public val reviewOutcome: Item.ReviewOutcome? = null,
    /** The adjudication results. */
    public val adjudication: List<Item.Adjudication> = listOf(),
    /** The second-tier service adjudications for payer added services. */
    public val detail: List<Detail> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.itemSequence = itemSequence.toBuilderList()
      builder.detailSequence = detailSequence.toBuilderList()
      builder.subDetailSequence = subDetailSequence.toBuilderList()
      builder.traceNumber = traceNumber.toBuilderList()
      builder.subject = subject?.toBuilder()
      builder.informationSequence = informationSequence.toBuilderList()
      builder.provider = provider.toBuilderList()
      builder.revenue = revenue?.toBuilder()
      builder.category = category?.toBuilder()
      builder.productOrService = productOrService?.toBuilder()
      builder.productOrServiceEnd = productOrServiceEnd?.toBuilder()
      builder.request = request.toBuilderList()
      builder.modifier = modifier.toBuilderList()
      builder.programCode = programCode.toBuilderList()
      builder.serviced = serviced
      builder.location = location
      builder.patientPaid = patientPaid?.toBuilder()
      builder.quantity = quantity?.toBuilder()
      builder.unitPrice = unitPrice?.toBuilder()
      builder.factor = factor?.toBuilder()
      builder.tax = tax?.toBuilder()
      builder.net = net?.toBuilder()
      builder.bodySite = bodySite.toBuilderList()
      builder.noteNumber = noteNumber.toBuilderList()
      builder.reviewOutcome = reviewOutcome?.toBuilder()
      builder.adjudication = adjudication.toBuilderList()
      builder.detail = detail.toBuilderList()
      return builder
    }

    /** Physical location where the service is performed or applies. */
    @Serializable(with = ExplanationOfBenefitAddItemBodySiteSerializer::class)
    public data class BodySite(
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
      /**
       * Physical service site on the patient (limb, tooth, etc.).
       *
       * For example, providing a tooth code allows an insurer to identify a provider performing a
       * filling on a tooth that was previously removed.
       */
      public val site: List<CodeableReference>,
      /** A region or surface of the bodySite, e.g. limb region or tooth surface(s). */
      public val subSite: List<CodeableConcept> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(site.toBuilderList())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.subSite = subSite.toBuilderList()
        return builder
      }

      public class Builder(
        /**
         * Physical service site on the patient (limb, tooth, etc.).
         *
         * For example, providing a tooth code allows an insurer to identify a provider performing a
         * filling on a tooth that was previously removed.
         */
        public var site: MutableList<CodeableReference.Builder>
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

        /** A region or surface of the bodySite, e.g. limb region or tooth surface(s). */
        public var subSite: MutableList<CodeableConcept.Builder> = mutableListOf()

        override fun build(): BodySite =
          BodySite(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            site = site.buildList(),
            subSite = subSite.buildList(),
          )
      }
    }

    /** The second-tier service adjudications for payer added services. */
    @Serializable(with = ExplanationOfBenefitAddItemDetailSerializer::class)
    public data class Detail(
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
      /**
       * Trace number for tracking purposes. May be defined at the jurisdiction level or between
       * trading partners.
       */
      public val traceNumber: List<Identifier> = listOf(),
      /** The type of revenue or cost center providing the product and/or service. */
      public val revenue: CodeableConcept? = null,
      /**
       * When the value is a group code then this item collects a set of related item details,
       * otherwise this contains the product, service, drug or other billing code for the item. This
       * element may be the start of a range of .productOrService codes used in conjunction with
       * .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not used.
       *
       * If this is an actual service or product line, i.e. not a Group, then use code to indicate
       * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
       * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of thing
       * being grouped e.g. 'glasses' or 'compound'.
       */
      public val productOrService: CodeableConcept? = null,
      /**
       * This contains the end of a range of product, service, drug or other billing codes for the
       * item. This element is not used when the .productOrService is a group code. This value may
       * only be present when a .productOfService code has been provided to convey the start of the
       * range. Typically this value may be used only with preauthorizations and not with claims.
       */
      public val productOrServiceEnd: CodeableConcept? = null,
      /**
       * Item typification or modifiers codes to convey additional context for the product or
       * service.
       *
       * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
       * Medical whether the treatment was outside the clinic or out of office hours.
       */
      public val modifier: List<CodeableConcept> = listOf(),
      /**
       * The amount paid by the patient, in total at the claim claim level or specifically for the
       * item and detail level, to the provider for goods and services.
       */
      public val patientPaid: Money? = null,
      /** The number of repetitions of a service or product. */
      public val quantity: Quantity? = null,
      /**
       * If the item is not a group then this is the fee for the product or service, otherwise this
       * is the total of the fees for the details of the group.
       */
      public val unitPrice: Money? = null,
      /**
       * A real number that represents a multiplier used in determining the overall value of
       * services delivered and/or goods received. The concept of a Factor allows for a discount or
       * surcharge multiplier to be applied to a monetary amount.
       *
       * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
       */
      public val factor: Decimal? = null,
      /** The total of taxes applicable for this product or service. */
      public val tax: Money? = null,
      /**
       * The total amount claimed for the group (if a grouper) or the addItem.detail. Net = unit
       * price * quantity * factor.
       *
       * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
       * assumed to be 1 if not supplied.
       */
      public val net: Money? = null,
      /** The numbers associated with notes below which apply to the adjudication of this item. */
      public val noteNumber: List<PositiveInt> = listOf(),
      /** The high-level results of the adjudication if adjudication has been performed. */
      public val reviewOutcome: Item.ReviewOutcome? = null,
      /** The adjudication results. */
      public val adjudication: List<Item.Adjudication> = listOf(),
      /** The third-tier service adjudications for payer added services. */
      public val subDetail: List<SubDetail> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.traceNumber = traceNumber.toBuilderList()
        builder.revenue = revenue?.toBuilder()
        builder.productOrService = productOrService?.toBuilder()
        builder.productOrServiceEnd = productOrServiceEnd?.toBuilder()
        builder.modifier = modifier.toBuilderList()
        builder.patientPaid = patientPaid?.toBuilder()
        builder.quantity = quantity?.toBuilder()
        builder.unitPrice = unitPrice?.toBuilder()
        builder.factor = factor?.toBuilder()
        builder.tax = tax?.toBuilder()
        builder.net = net?.toBuilder()
        builder.noteNumber = noteNumber.toBuilderList()
        builder.reviewOutcome = reviewOutcome?.toBuilder()
        builder.adjudication = adjudication.toBuilderList()
        builder.subDetail = subDetail.toBuilderList()
        return builder
      }

      /** The third-tier service adjudications for payer added services. */
      @Serializable(with = ExplanationOfBenefitAddItemDetailSubDetailSerializer::class)
      public data class SubDetail(
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        override val id: kotlin.String? = null,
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
        override val extension: List<Extension> = listOf(),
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
        override val modifierExtension: List<Extension> = listOf(),
        /**
         * Trace number for tracking purposes. May be defined at the jurisdiction level or between
         * trading partners.
         */
        public val traceNumber: List<Identifier> = listOf(),
        /** The type of revenue or cost center providing the product and/or service. */
        public val revenue: CodeableConcept? = null,
        /**
         * When the value is a group code then this item collects a set of related item details,
         * otherwise this contains the product, service, drug or other billing code for the item.
         * This element may be the start of a range of .productOrService codes used in conjunction
         * with .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not
         * used.
         *
         * If this is an actual service or product line, i.e. not a Group, then use code to indicate
         * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
         * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of
         * thing being grouped e.g. 'glasses' or 'compound'.
         */
        public val productOrService: CodeableConcept? = null,
        /**
         * This contains the end of a range of product, service, drug or other billing codes for the
         * item. This element is not used when the .productOrService is a group code. This value may
         * only be present when a .productOfService code has been provided to convey the start of
         * the range. Typically this value may be used only with preauthorizations and not with
         * claims.
         */
        public val productOrServiceEnd: CodeableConcept? = null,
        /**
         * Item typification or modifiers codes to convey additional context for the product or
         * service.
         *
         * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
         * Medical whether the treatment was outside the clinic or out of office hours.
         */
        public val modifier: List<CodeableConcept> = listOf(),
        /**
         * The amount paid by the patient, in total at the claim claim level or specifically for the
         * item and detail level, to the provider for goods and services.
         */
        public val patientPaid: Money? = null,
        /** The number of repetitions of a service or product. */
        public val quantity: Quantity? = null,
        /**
         * If the item is not a group then this is the fee for the product or service, otherwise
         * this is the total of the fees for the details of the group.
         */
        public val unitPrice: Money? = null,
        /**
         * A real number that represents a multiplier used in determining the overall value of
         * services delivered and/or goods received. The concept of a Factor allows for a discount
         * or surcharge multiplier to be applied to a monetary amount.
         *
         * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
         */
        public val factor: Decimal? = null,
        /** The total of taxes applicable for this product or service. */
        public val tax: Money? = null,
        /**
         * The total amount claimed for the addItem.detail.subDetail. Net = unit price * quantity *
         * factor.
         *
         * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
         * assumed to be 1 if not supplied.
         */
        public val net: Money? = null,
        /** The numbers associated with notes below which apply to the adjudication of this item. */
        public val noteNumber: List<PositiveInt> = listOf(),
        /** The high-level results of the adjudication if adjudication has been performed. */
        public val reviewOutcome: Item.ReviewOutcome? = null,
        /** The adjudication results. */
        public val adjudication: List<Item.Adjudication> = listOf(),
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.traceNumber = traceNumber.toBuilderList()
          builder.revenue = revenue?.toBuilder()
          builder.productOrService = productOrService?.toBuilder()
          builder.productOrServiceEnd = productOrServiceEnd?.toBuilder()
          builder.modifier = modifier.toBuilderList()
          builder.patientPaid = patientPaid?.toBuilder()
          builder.quantity = quantity?.toBuilder()
          builder.unitPrice = unitPrice?.toBuilder()
          builder.factor = factor?.toBuilder()
          builder.tax = tax?.toBuilder()
          builder.net = net?.toBuilder()
          builder.noteNumber = noteNumber.toBuilderList()
          builder.reviewOutcome = reviewOutcome?.toBuilder()
          builder.adjudication = adjudication.toBuilderList()
          return builder
        }

        public class Builder() : FhirBuilder {
          /**
           * Unique id for the element within a resource (for internal references). This may be any
           * string value that does not contain spaces.
           */
          public var id: kotlin.String? = null

          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element. To make the use of extensions safe and managable, there is a
           * strict set of governance applied to the definition and use of extensions. Though any
           * implementer can define an extension, there is a set of requirements that SHALL be met
           * as part of the definition of the extension.
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var extension: MutableList<Extension.Builder> = mutableListOf()

          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element and that modifies the understanding of the element in which
           * it is contained and/or the understanding of the containing element's descendants.
           * Usually modifier elements provide negation or qualification. To make the use of
           * extensions safe and managable, there is a strict set of governance applied to the
           * definition and use of extensions. Though any implementer can define an extension, there
           * is a set of requirements that SHALL be met as part of the definition of the extension.
           * Applications processing a resource are required to check for modifier extensions.
           *
           * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
           * DomainResource (including cannot change the meaning of modifierExtension itself).
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

          /**
           * Trace number for tracking purposes. May be defined at the jurisdiction level or between
           * trading partners.
           */
          public var traceNumber: MutableList<Identifier.Builder> = mutableListOf()

          /** The type of revenue or cost center providing the product and/or service. */
          public var revenue: CodeableConcept.Builder? = null

          /**
           * When the value is a group code then this item collects a set of related item details,
           * otherwise this contains the product, service, drug or other billing code for the item.
           * This element may be the start of a range of .productOrService codes used in conjunction
           * with .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not
           * used.
           *
           * If this is an actual service or product line, i.e. not a Group, then use code to
           * indicate the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10,
           * NCPDP, DIN, RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate
           * the type of thing being grouped e.g. 'glasses' or 'compound'.
           */
          public var productOrService: CodeableConcept.Builder? = null

          /**
           * This contains the end of a range of product, service, drug or other billing codes for
           * the item. This element is not used when the .productOrService is a group code. This
           * value may only be present when a .productOfService code has been provided to convey the
           * start of the range. Typically this value may be used only with preauthorizations and
           * not with claims.
           */
          public var productOrServiceEnd: CodeableConcept.Builder? = null

          /**
           * Item typification or modifiers codes to convey additional context for the product or
           * service.
           *
           * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
           * Medical whether the treatment was outside the clinic or out of office hours.
           */
          public var modifier: MutableList<CodeableConcept.Builder> = mutableListOf()

          /**
           * The amount paid by the patient, in total at the claim claim level or specifically for
           * the item and detail level, to the provider for goods and services.
           */
          public var patientPaid: Money.Builder? = null

          /** The number of repetitions of a service or product. */
          public var quantity: Quantity.Builder? = null

          /**
           * If the item is not a group then this is the fee for the product or service, otherwise
           * this is the total of the fees for the details of the group.
           */
          public var unitPrice: Money.Builder? = null

          /**
           * A real number that represents a multiplier used in determining the overall value of
           * services delivered and/or goods received. The concept of a Factor allows for a discount
           * or surcharge multiplier to be applied to a monetary amount.
           *
           * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
           */
          public var factor: Decimal.Builder? = null

          /** The total of taxes applicable for this product or service. */
          public var tax: Money.Builder? = null

          /**
           * The total amount claimed for the addItem.detail.subDetail. Net = unit price *
           * quantity * factor.
           *
           * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
           * assumed to be 1 if not supplied.
           */
          public var net: Money.Builder? = null

          /**
           * The numbers associated with notes below which apply to the adjudication of this item.
           */
          public var noteNumber: MutableList<PositiveInt.Builder> = mutableListOf()

          /** The high-level results of the adjudication if adjudication has been performed. */
          public var reviewOutcome: Item.ReviewOutcome.Builder? = null

          /** The adjudication results. */
          public var adjudication: MutableList<Item.Adjudication.Builder> = mutableListOf()

          override fun build(): SubDetail =
            SubDetail(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              traceNumber = traceNumber.buildList(),
              revenue = revenue?.build(),
              productOrService = productOrService?.build(),
              productOrServiceEnd = productOrServiceEnd?.build(),
              modifier = modifier.buildList(),
              patientPaid = patientPaid?.build(),
              quantity = quantity?.build(),
              unitPrice = unitPrice?.build(),
              factor = factor?.build(),
              tax = tax?.build(),
              net = net?.build(),
              noteNumber = noteNumber.buildList(),
              reviewOutcome = reviewOutcome?.build(),
              adjudication = adjudication.buildList(),
            )
        }
      }

      public class Builder() : FhirBuilder {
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

        /**
         * Trace number for tracking purposes. May be defined at the jurisdiction level or between
         * trading partners.
         */
        public var traceNumber: MutableList<Identifier.Builder> = mutableListOf()

        /** The type of revenue or cost center providing the product and/or service. */
        public var revenue: CodeableConcept.Builder? = null

        /**
         * When the value is a group code then this item collects a set of related item details,
         * otherwise this contains the product, service, drug or other billing code for the item.
         * This element may be the start of a range of .productOrService codes used in conjunction
         * with .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not
         * used.
         *
         * If this is an actual service or product line, i.e. not a Group, then use code to indicate
         * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
         * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of
         * thing being grouped e.g. 'glasses' or 'compound'.
         */
        public var productOrService: CodeableConcept.Builder? = null

        /**
         * This contains the end of a range of product, service, drug or other billing codes for the
         * item. This element is not used when the .productOrService is a group code. This value may
         * only be present when a .productOfService code has been provided to convey the start of
         * the range. Typically this value may be used only with preauthorizations and not with
         * claims.
         */
        public var productOrServiceEnd: CodeableConcept.Builder? = null

        /**
         * Item typification or modifiers codes to convey additional context for the product or
         * service.
         *
         * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
         * Medical whether the treatment was outside the clinic or out of office hours.
         */
        public var modifier: MutableList<CodeableConcept.Builder> = mutableListOf()

        /**
         * The amount paid by the patient, in total at the claim claim level or specifically for the
         * item and detail level, to the provider for goods and services.
         */
        public var patientPaid: Money.Builder? = null

        /** The number of repetitions of a service or product. */
        public var quantity: Quantity.Builder? = null

        /**
         * If the item is not a group then this is the fee for the product or service, otherwise
         * this is the total of the fees for the details of the group.
         */
        public var unitPrice: Money.Builder? = null

        /**
         * A real number that represents a multiplier used in determining the overall value of
         * services delivered and/or goods received. The concept of a Factor allows for a discount
         * or surcharge multiplier to be applied to a monetary amount.
         *
         * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
         */
        public var factor: Decimal.Builder? = null

        /** The total of taxes applicable for this product or service. */
        public var tax: Money.Builder? = null

        /**
         * The total amount claimed for the group (if a grouper) or the addItem.detail. Net = unit
         * price * quantity * factor.
         *
         * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
         * assumed to be 1 if not supplied.
         */
        public var net: Money.Builder? = null

        /** The numbers associated with notes below which apply to the adjudication of this item. */
        public var noteNumber: MutableList<PositiveInt.Builder> = mutableListOf()

        /** The high-level results of the adjudication if adjudication has been performed. */
        public var reviewOutcome: Item.ReviewOutcome.Builder? = null

        /** The adjudication results. */
        public var adjudication: MutableList<Item.Adjudication.Builder> = mutableListOf()

        /** The third-tier service adjudications for payer added services. */
        public var subDetail: MutableList<SubDetail.Builder> = mutableListOf()

        override fun build(): Detail =
          Detail(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            traceNumber = traceNumber.buildList(),
            revenue = revenue?.build(),
            productOrService = productOrService?.build(),
            productOrServiceEnd = productOrServiceEnd?.build(),
            modifier = modifier.buildList(),
            patientPaid = patientPaid?.build(),
            quantity = quantity?.build(),
            unitPrice = unitPrice?.build(),
            factor = factor?.build(),
            tax = tax?.build(),
            net = net?.build(),
            noteNumber = noteNumber.buildList(),
            reviewOutcome = reviewOutcome?.build(),
            adjudication = adjudication.buildList(),
            subDetail = subDetail.buildList(),
          )
      }
    }

    public sealed interface Serviced : FhirChoice {
      public fun asDate(): Date? = this as? Date

      public fun asPeriod(): Period? = this as? Period

      public data class Date(override val `value`: dev.ohs.fhir.model.Date) : Serviced

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Serviced

      public companion object {
        internal fun from(
          dateValue: dev.ohs.fhir.model.Date?,
          periodValue: dev.ohs.fhir.model.Period?,
        ): Serviced? {
          if (dateValue != null) return Date(dateValue)
          if (periodValue != null) return Period(periodValue)
          return null
        }
      }
    }

    public sealed interface Location : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asAddress(): Address? = this as? Address

      public fun asReference(): Reference? = this as? Reference

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Location

      public data class Address(override val `value`: dev.ohs.fhir.model.Address) : Location

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Location

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          addressValue: dev.ohs.fhir.model.Address?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Location? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (addressValue != null) return Address(addressValue)
          if (referenceValue != null) return Reference(referenceValue)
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

      /** Claim items which this service line is intended to replace. */
      public var itemSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * The sequence number of the details within the claim item which this line is intended to
       * replace.
       */
      public var detailSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * The sequence number of the sub-details woithin the details within the claim item which this
       * line is intended to replace.
       */
      public var subDetailSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * Trace number for tracking purposes. May be defined at the jurisdiction level or between
       * trading partners.
       */
      public var traceNumber: MutableList<Identifier.Builder> = mutableListOf()

      /**
       * The party to whom the professional services and/or products have been supplied or are being
       * considered and for whom actual for facast reimbursement is sought.
       *
       * Profilers should consider making this element required when the backbone .subject is a
       * group.
       */
      public var subject: Reference.Builder? = null

      /**
       * Exceptions, special conditions and supporting information applicable for this service or
       * product.
       */
      public var informationSequence: MutableList<PositiveInt.Builder> = mutableListOf()

      /** The providers who are authorized for the services rendered to the patient. */
      public var provider: MutableList<Reference.Builder> = mutableListOf()

      /** The type of revenue or cost center providing the product and/or service. */
      public var revenue: CodeableConcept.Builder? = null

      /**
       * Code to identify the general type of benefits under which products and services are
       * provided.
       *
       * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
       */
      public var category: CodeableConcept.Builder? = null

      /**
       * When the value is a group code then this item collects a set of related item details,
       * otherwise this contains the product, service, drug or other billing code for the item. This
       * element may be the start of a range of .productOrService codes used in conjunction with
       * .productOrServiceEnd or it may be a solo element where .productOrServiceEnd is not used.
       *
       * If this is an actual service or product line, i.e. not a Group, then use code to indicate
       * the Professional Service or Product supplied (e.g. CTP, HCPCS, USCLS, ICD10, NCPDP, DIN,
       * RxNorm, ACHI, CCI). If a grouping item then use a group code to indicate the type of thing
       * being grouped e.g. 'glasses' or 'compound'.
       */
      public var productOrService: CodeableConcept.Builder? = null

      /**
       * This contains the end of a range of product, service, drug or other billing codes for the
       * item. This element is not used when the .productOrService is a group code. This value may
       * only be present when a .productOfService code has been provided to convey the start of the
       * range. Typically this value may be used only with preauthorizations and not with claims.
       */
      public var productOrServiceEnd: CodeableConcept.Builder? = null

      /** Request or Referral for Goods or Service to be rendered. */
      public var request: MutableList<Reference.Builder> = mutableListOf()

      /**
       * Item typification or modifiers codes to convey additional context for the product or
       * service.
       *
       * For example, in Oral whether the treatment is cosmetic or associated with TMJ, or for
       * Medical whether the treatment was outside the clinic or out of office hours.
       */
      public var modifier: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Identifies the program under which this may be recovered.
       *
       * For example: Neonatal program, child dental program or drug users recovery program.
       */
      public var programCode: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The date or dates when the service or product was supplied, performed or completed. */
      public var serviced: Serviced? = null

      /** Where the product or service was provided. */
      public var location: Location? = null

      /**
       * The amount paid by the patient, in total at the claim claim level or specifically for the
       * item and detail level, to the provider for goods and services.
       */
      public var patientPaid: Money.Builder? = null

      /** The number of repetitions of a service or product. */
      public var quantity: Quantity.Builder? = null

      /**
       * If the item is not a group then this is the fee for the product or service, otherwise this
       * is the total of the fees for the details of the group.
       */
      public var unitPrice: Money.Builder? = null

      /**
       * A real number that represents a multiplier used in determining the overall value of
       * services delivered and/or goods received. The concept of a Factor allows for a discount or
       * surcharge multiplier to be applied to a monetary amount.
       *
       * To show a 10% senior's discount, the value entered is: 0.90 (1.00 - 0.10).
       */
      public var factor: Decimal.Builder? = null

      /** The total of taxes applicable for this product or service. */
      public var tax: Money.Builder? = null

      /**
       * The total amount claimed for the group (if a grouper) or the addItem. Net = unit price *
       * quantity * factor.
       *
       * For example, the formula: quantity * unitPrice * factor = net. Quantity and factor are
       * assumed to be 1 if not supplied.
       */
      public var net: Money.Builder? = null

      /** Physical location where the service is performed or applies. */
      public var bodySite: MutableList<BodySite.Builder> = mutableListOf()

      /** The numbers associated with notes below which apply to the adjudication of this item. */
      public var noteNumber: MutableList<PositiveInt.Builder> = mutableListOf()

      /** The high-level results of the adjudication if adjudication has been performed. */
      public var reviewOutcome: Item.ReviewOutcome.Builder? = null

      /** The adjudication results. */
      public var adjudication: MutableList<Item.Adjudication.Builder> = mutableListOf()

      /** The second-tier service adjudications for payer added services. */
      public var detail: MutableList<Detail.Builder> = mutableListOf()

      override fun build(): AddItem =
        AddItem(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          itemSequence = itemSequence.buildList(),
          detailSequence = detailSequence.buildList(),
          subDetailSequence = subDetailSequence.buildList(),
          traceNumber = traceNumber.buildList(),
          subject = subject?.build(),
          informationSequence = informationSequence.buildList(),
          provider = provider.buildList(),
          revenue = revenue?.build(),
          category = category?.build(),
          productOrService = productOrService?.build(),
          productOrServiceEnd = productOrServiceEnd?.build(),
          request = request.buildList(),
          modifier = modifier.buildList(),
          programCode = programCode.buildList(),
          serviced = serviced,
          location = location,
          patientPaid = patientPaid?.build(),
          quantity = quantity?.build(),
          unitPrice = unitPrice?.build(),
          factor = factor?.build(),
          tax = tax?.build(),
          net = net?.build(),
          bodySite = bodySite.buildList(),
          noteNumber = noteNumber.buildList(),
          reviewOutcome = reviewOutcome?.build(),
          adjudication = adjudication.buildList(),
          detail = detail.buildList(),
        )
    }
  }

  /** Categorized monetary totals for the adjudication. */
  @Serializable(with = ExplanationOfBenefitTotalSerializer::class)
  public data class Total(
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
     * A code to indicate the information type of this adjudication record. Information types may
     * include: the value submitted, maximum values or percentages allowed or payable under the
     * plan, amounts that the patient is responsible for in aggregate or pertaining to this item,
     * amounts paid by other coverages, and the benefit payable for this item.
     *
     * For example, codes indicating: Co-Pay, deductible, eligible, benefit, tax, etc.
     */
    public val category: CodeableConcept,
    /** Monetary total amount associated with the category. */
    public val amount: Money,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(category.toBuilder(), amount.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * A code to indicate the information type of this adjudication record. Information types may
       * include: the value submitted, maximum values or percentages allowed or payable under the
       * plan, amounts that the patient is responsible for in aggregate or pertaining to this item,
       * amounts paid by other coverages, and the benefit payable for this item.
       *
       * For example, codes indicating: Co-Pay, deductible, eligible, benefit, tax, etc.
       */
      public var category: CodeableConcept.Builder,
      /** Monetary total amount associated with the category. */
      public var amount: Money.Builder,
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

      override fun build(): Total =
        Total(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          category = category.build(),
          amount = amount.build(),
        )
    }
  }

  /** Payment details for the adjudication of the claim. */
  @Serializable(with = ExplanationOfBenefitPaymentSerializer::class)
  public data class Payment(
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
    /** Whether this represents partial or complete payment of the benefits payable. */
    public val type: CodeableConcept? = null,
    /**
     * Total amount of all adjustments to this payment included in this transaction which are not
     * related to this claim's adjudication.
     *
     * Insurers will deduct amounts owing from the provider (adjustment), such as a prior
     * overpayment, from the amount owing to the provider (benefits payable) when payment is made to
     * the provider.
     */
    public val adjustment: Money? = null,
    /** Reason for the payment adjustment. */
    public val adjustmentReason: CodeableConcept? = null,
    /** Estimated date the payment will be issued or the actual issue date of payment. */
    public val date: Date? = null,
    /** Benefits payable less any payment adjustment. */
    public val amount: Money? = null,
    /**
     * Issuer's unique identifier for the payment instrument.
     *
     * For example: EFT number or check number.
     */
    public val identifier: Identifier? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.adjustment = adjustment?.toBuilder()
      builder.adjustmentReason = adjustmentReason?.toBuilder()
      builder.date = date?.toBuilder()
      builder.amount = amount?.toBuilder()
      builder.identifier = identifier?.toBuilder()
      return builder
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

      /** Whether this represents partial or complete payment of the benefits payable. */
      public var type: CodeableConcept.Builder? = null

      /**
       * Total amount of all adjustments to this payment included in this transaction which are not
       * related to this claim's adjudication.
       *
       * Insurers will deduct amounts owing from the provider (adjustment), such as a prior
       * overpayment, from the amount owing to the provider (benefits payable) when payment is made
       * to the provider.
       */
      public var adjustment: Money.Builder? = null

      /** Reason for the payment adjustment. */
      public var adjustmentReason: CodeableConcept.Builder? = null

      /** Estimated date the payment will be issued or the actual issue date of payment. */
      public var date: Date.Builder? = null

      /** Benefits payable less any payment adjustment. */
      public var amount: Money.Builder? = null

      /**
       * Issuer's unique identifier for the payment instrument.
       *
       * For example: EFT number or check number.
       */
      public var identifier: Identifier.Builder? = null

      override fun build(): Payment =
        Payment(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          adjustment = adjustment?.build(),
          adjustmentReason = adjustmentReason?.build(),
          date = date?.build(),
          amount = amount?.build(),
          identifier = identifier?.build(),
        )
    }
  }

  /** A note that describes or explains adjudication results in a human readable form. */
  @Serializable(with = ExplanationOfBenefitProcessNoteSerializer::class)
  public data class ProcessNote(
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
    /** A code to indicate the business purpose of the note. */
    public val `class`: CodeableConcept? = null,
    /** A number to uniquely identify a note entry. */
    public val number: PositiveInt? = null,
    /** The business purpose of the note text. */
    public val type: CodeableConcept? = null,
    /** The explanation or description associated with the processing. */
    public val text: Markdown? = null,
    /**
     * A code to define the language used in the text of the note.
     *
     * Only required if the language is different from the resource language.
     */
    public val language: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.`class` = `class`?.toBuilder()
      builder.number = number?.toBuilder()
      builder.type = type?.toBuilder()
      builder.text = text?.toBuilder()
      builder.language = language?.toBuilder()
      return builder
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

      /** A code to indicate the business purpose of the note. */
      public var `class`: CodeableConcept.Builder? = null

      /** A number to uniquely identify a note entry. */
      public var number: PositiveInt.Builder? = null

      /** The business purpose of the note text. */
      public var type: CodeableConcept.Builder? = null

      /** The explanation or description associated with the processing. */
      public var text: Markdown.Builder? = null

      /**
       * A code to define the language used in the text of the note.
       *
       * Only required if the language is different from the resource language.
       */
      public var language: CodeableConcept.Builder? = null

      override fun build(): ProcessNote =
        ProcessNote(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          `class` = `class`?.build(),
          number = number?.build(),
          type = type?.build(),
          text = text?.build(),
          language = language?.build(),
        )
    }
  }

  /** Balance by Benefit Category. */
  @Serializable(with = ExplanationOfBenefitBenefitBalanceSerializer::class)
  public data class BenefitBalance(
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
     * Code to identify the general type of benefits under which products and services are provided.
     *
     * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
     */
    public val category: CodeableConcept,
    /**
     * True if the indicated class of service is excluded from the plan, missing or False indicates
     * the product or service is included in the coverage.
     */
    public val excluded: Boolean? = null,
    /**
     * A short name or tag for the benefit.
     *
     * For example: MED01, or DENT2.
     */
    public val name: String? = null,
    /**
     * A richer description of the benefit or services covered.
     *
     * For example, 'DENT2 covers 100% of basic, 50% of major but excludes Ortho, Implants and
     * Cosmetic services'.
     */
    public val description: String? = null,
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
    /** Benefits Used to date. */
    public val financial: List<Financial> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(category.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.excluded = excluded?.toBuilder()
      builder.name = name?.toBuilder()
      builder.description = description?.toBuilder()
      builder.network = network?.toBuilder()
      builder.unit = unit?.toBuilder()
      builder.term = term?.toBuilder()
      builder.financial = financial.toBuilderList()
      return builder
    }

    /** Benefits Used to date. */
    @Serializable(with = ExplanationOfBenefitBenefitBalanceFinancialSerializer::class)
    public data class Financial(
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
      /**
       * Classification of benefit being provided.
       *
       * For example: deductible, visits, benefit amount.
       */
      public val type: CodeableConcept,
      /** The quantity of the benefit which is permitted under the coverage. */
      public val allowed: Allowed? = null,
      /** The quantity of the benefit which have been consumed to date. */
      public val used: Used? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(type.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.allowed = allowed
        builder.used = used
        return builder
      }

      public sealed interface Allowed : FhirChoice {
        public fun asUnsignedInt(): UnsignedInt? = this as? UnsignedInt

        public fun asString(): String? = this as? String

        public fun asMoney(): Money? = this as? Money

        public data class UnsignedInt(override val `value`: dev.ohs.fhir.model.UnsignedInt) :
          Allowed

        public data class String(override val `value`: dev.ohs.fhir.model.String) : Allowed

        public data class Money(override val `value`: dev.ohs.fhir.model.Money) : Allowed

        public companion object {
          internal fun from(
            unsignedIntValue: dev.ohs.fhir.model.UnsignedInt?,
            stringValue: dev.ohs.fhir.model.String?,
            moneyValue: dev.ohs.fhir.model.Money?,
          ): Allowed? {
            if (unsignedIntValue != null) return UnsignedInt(unsignedIntValue)
            if (stringValue != null) return String(stringValue)
            if (moneyValue != null) return Money(moneyValue)
            return null
          }
        }
      }

      public sealed interface Used : FhirChoice {
        public fun asUnsignedInt(): UnsignedInt? = this as? UnsignedInt

        public fun asMoney(): Money? = this as? Money

        public data class UnsignedInt(override val `value`: dev.ohs.fhir.model.UnsignedInt) : Used

        public data class Money(override val `value`: dev.ohs.fhir.model.Money) : Used

        public companion object {
          internal fun from(
            unsignedIntValue: dev.ohs.fhir.model.UnsignedInt?,
            moneyValue: dev.ohs.fhir.model.Money?,
          ): Used? {
            if (unsignedIntValue != null) return UnsignedInt(unsignedIntValue)
            if (moneyValue != null) return Money(moneyValue)
            return null
          }
        }
      }

      public class Builder(
        /**
         * Classification of benefit being provided.
         *
         * For example: deductible, visits, benefit amount.
         */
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

        /** The quantity of the benefit which is permitted under the coverage. */
        public var allowed: Allowed? = null

        /** The quantity of the benefit which have been consumed to date. */
        public var used: Used? = null

        override fun build(): Financial =
          Financial(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            type = type.build(),
            allowed = allowed,
            used = used,
          )
      }
    }

    public class Builder(
      /**
       * Code to identify the general type of benefits under which products and services are
       * provided.
       *
       * Examples include Medical Care, Periodontics, Renal Dialysis, Vision Coverage.
       */
      public var category: CodeableConcept.Builder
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
       * True if the indicated class of service is excluded from the plan, missing or False
       * indicates the product or service is included in the coverage.
       */
      public var excluded: Boolean.Builder? = null

      /**
       * A short name or tag for the benefit.
       *
       * For example: MED01, or DENT2.
       */
      public var name: String.Builder? = null

      /**
       * A richer description of the benefit or services covered.
       *
       * For example, 'DENT2 covers 100% of basic, 50% of major but excludes Ortho, Implants and
       * Cosmetic services'.
       */
      public var description: String.Builder? = null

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

      /** Benefits Used to date. */
      public var financial: MutableList<Financial.Builder> = mutableListOf()

      override fun build(): BenefitBalance =
        BenefitBalance(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          category = category.build(),
          excluded = excluded?.build(),
          name = name?.build(),
          description = description?.build(),
          network = network?.build(),
          unit = unit?.build(),
          term = term?.build(),
          financial = financial.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The status of the resource instance.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid.
     */
    public var status: Enumeration<ExplanationOfBenefitStatus>,
    /**
     * The category of claim, e.g. oral, pharmacy, vision, institutional, professional.
     *
     * The majority of jurisdictions use: oral, pharmacy, vision, professional and institutional, or
     * variants on those terms, as the general styles of claims. The valueset is extensible to
     * accommodate other jurisdictional requirements.
     */
    public var type: CodeableConcept.Builder,
    /**
     * A code to indicate whether the nature of the request is: Claim - A request to an Insurer to
     * adjudicate the supplied charges for health care goods and services under the identified
     * policy and to pay the determined Benefit amount, if any; Preauthorization - A request to an
     * Insurer to adjudicate the supplied proposed future charges for health care goods and services
     * under the identified policy and to approve the services and provide the expected benefit
     * amounts and potentially to reserve funds to pay the benefits when Claims for the indicated
     * services are later submitted; or, Pre-determination - A request to an Insurer to adjudicate
     * the supplied 'what if' charges for health care goods and services under the identified policy
     * and report back what the Benefit payable would be had the services actually been provided.
     */
    public var use: Enumeration<Use>,
    /**
     * The party/group to whom the professional services and/or products have been supplied or are
     * being considered and for whom actual for forecast reimbursement is sought.
     */
    public var subject: Reference.Builder,
    /** The date this resource was created. */
    public var created: DateTime.Builder,
    /**
     * The outcome of the claim, predetermination, or preauthorization processing.
     *
     * The resource may be used to indicate that the Claim/Preauthorization/Pre-determination has
     * been received but processing has not begun (queued); that it has been processed and one or
     * more errors have been detected (error); no errors were detected and some of the adjudication
     * processing has been performed (partial); or all of the adjudication processing has completed
     * without errors (complete).
     */
    public var outcome: Enumeration<ClaimProcessingCodes>,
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

    /** A unique identifier assigned to this explanation of benefit. */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Trace number for tracking purposes. May be defined at the jurisdiction level or between
     * trading partners.
     */
    public var traceNumber: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Used to indicate why the status has changed.
     *
     * Implementation guides may consider adding invariants such that if status = cancelled,
     * statusReason SHALL be supplied.
     */
    public var statusReason: String.Builder? = null

    /**
     * A finer grained suite of claim type codes which may convey additional information such as
     * Inpatient vs Outpatient and/or a specialty service.
     *
     * This may contain the local bill type codes such as the US UB-04 bill type code.
     */
    public var subType: CodeableConcept.Builder? = null

    /**
     * The period for which charges are being submitted.
     *
     * Typically this would be today or in the past for a claim, and today or in the future for
     * preauthorizations and prodeterminations. Typically line item dates of service should fall
     * within the billing period if one is specified.
     */
    public var billablePeriod: Period.Builder? = null

    /** Individual who created the claim, predetermination or preauthorization. */
    public var enterer: Reference.Builder? = null

    /** The party responsible for authorization, adjudication and reimbursement. */
    public var insurer: Reference.Builder? = null

    /**
     * The provider which is responsible for the claim, predetermination or preauthorization.
     *
     * Typically this field would be 1..1 where this party is accountable for the data content
     * within the claim but is not necessarily the facility, provider group or practitioner who
     * provided the products and services listed within this claim resource. This field is the
     * Billing Provider, for example, a facility, provider group, lab or practitioner.
     */
    public var provider: Reference.Builder? = null

    /**
     * The provider-required urgency of processing the request. Typical values include: stat, normal
     * deferred.
     *
     * If a claim processor is unable to complete the processing as per the priority then they
     * should generate an error and not process the request.
     */
    public var priority: CodeableConcept.Builder? = null

    /**
     * A code to indicate whether and for whom funds are to be reserved for future claims.
     *
     * This field is only used for preauthorizations.
     */
    public var fundsReserveRequested: CodeableConcept.Builder? = null

    /**
     * A code, used only on a response to a preauthorization, to indicate whether the benefits
     * payable have been reserved and for whom.
     *
     * Fund would be release by a future claim quoting the preAuthRef of this response. Examples of
     * values include: provider, patient, none.
     */
    public var fundsReserve: CodeableConcept.Builder? = null

    /**
     * Other claims which are related to this claim such as prior submissions or claims for related
     * services or for the same event.
     *
     * For example, for the original treatment and follow-up exams.
     */
    public var related: MutableList<Related.Builder> = mutableListOf()

    /**
     * Request is the document/authorization given to the claim author for them to provide products
     * and services for which consideration (reimbursement) is sought. Could be a RX for
     * medications, an 'order' for oxygen or wheelchair or physiotherapy treatments.
     */
    public var request: Reference.Builder? = null

    /** Information code for an event with a corresponding date or period. */
    public var event: MutableList<Event.Builder> = mutableListOf()

    /**
     * The party to be reimbursed for cost of the products and services according to the terms of
     * the policy.
     *
     * Often billing providers agree to receive the benefits payable to reduce the near-term costs
     * to the patient. The insurer may decline to pay the provider and may choose to pay the
     * subscriber instead.
     */
    public var payee: Payee.Builder? = null

    /**
     * The referral information received by the claim author, it is not to be used when the author
     * generates a referral for a patient. A copy of that referral may be provided as supporting
     * information. Some insurers require proof of referral to pay for services or to pay specialist
     * rates for services.
     *
     * The referral resource which lists the date, practitioner, reason and other supporting
     * information.
     */
    public var referral: Reference.Builder? = null

    /** Healthcare encounters related to this claim. */
    public var encounter: MutableList<Reference.Builder> = mutableListOf()

    /** Facility where the services were provided. */
    public var facility: Reference.Builder? = null

    /**
     * The business identifier for the instance of the adjudication request: claim predetermination
     * or preauthorization.
     */
    public var claim: Reference.Builder? = null

    /**
     * The business identifier for the instance of the adjudication response: claim,
     * predetermination or preauthorization response.
     */
    public var claimResponse: Reference.Builder? = null

    /**
     * The result of the claim, predetermination, or preauthorization adjudication.
     *
     * The element is used to indicate the current state of the adjudication overall for the claim
     * resource, for example: the request has been held (pended) for adjudication processing, for
     * manual review or other reasons; that it has been processed and will be paid, or the
     * outstanding paid, as submitted (approved); that no amount will be paid (denied); or that some
     * amount between zero and the submitted amoutn will be paid (partial).
     */
    public var decision: CodeableConcept.Builder? = null

    /** A human readable description of the status of the adjudication. */
    public var disposition: String.Builder? = null

    /**
     * Reference from the Insurer which is used in later communications which refers to this
     * adjudication.
     *
     * This value is only present on preauthorization adjudications.
     */
    public var preAuthRef: MutableList<String.Builder> = mutableListOf()

    /**
     * The timeframe during which the supplied preauthorization reference may be quoted on claims to
     * obtain the adjudication as provided.
     *
     * This value is only present on preauthorization adjudications.
     */
    public var preAuthRefPeriod: MutableList<Period.Builder> = mutableListOf()

    /**
     * A package billing code or bundle code used to group products and services to a particular
     * health condition (such as heart attack) which is based on a predetermined grouping code
     * system.
     *
     * For example DRG (Diagnosis Related Group) or a bundled billing code. A patient may have a
     * diagnosis of a Myocardial Infarction and a DRG for HeartAttack would be assigned. The Claim
     * item (and possible subsequent claims) would refer to the DRG for those line items that were
     * for services related to the heart attack event.
     */
    public var diagnosisRelatedGroup: CodeableConcept.Builder? = null

    /** The members of the team who provided the products and services. */
    public var careTeam: MutableList<CareTeam.Builder> = mutableListOf()

    /**
     * Additional information codes regarding exceptions, special considerations, the condition,
     * situation, prior or concurrent issues.
     *
     * Often there are multiple jurisdiction specific valuesets which are required.
     */
    public var supportingInfo: MutableList<SupportingInfo.Builder> = mutableListOf()

    /** Information about diagnoses relevant to the claim items. */
    public var diagnosis: MutableList<Diagnosis.Builder> = mutableListOf()

    /** Procedures performed on the patient relevant to the billing items with the claim. */
    public var procedure: MutableList<Procedure.Builder> = mutableListOf()

    /**
     * This indicates the relative order of a series of EOBs related to different coverages for the
     * same suite of services.
     */
    public var precedence: PositiveInt.Builder? = null

    /**
     * Financial instruments for reimbursement for the health care products and services specified
     * on the claim.
     *
     * All insurance coverages for the patient which may be applicable for reimbursement, of the
     * products and services listed in the claim, are typically provided in the claim to allow
     * insurers to confirm the ordering of the insurance coverages relative to local 'coordination
     * of benefit' rules. One coverage (and only one) with 'focal=true' is to be used in the
     * adjudication of this claim. Coverages appearing before the focal Coverage in the list, and
     * where 'Coverage.subrogation=false', should provide a reference to the ClaimResponse
     * containing the adjudication results of the prior claim.
     */
    public var insurance: MutableList<Insurance.Builder> = mutableListOf()

    /**
     * Details of a accident which resulted in injuries which required the products and services
     * listed in the claim.
     */
    public var accident: Accident.Builder? = null

    /**
     * The amount paid by the patient, in total at the claim claim level or specifically for the
     * item and detail level, to the provider for goods and services.
     */
    public var patientPaid: Money.Builder? = null

    /**
     * A claim line. Either a simple (a product or service) or a 'group' of details which can also
     * be a simple items or groups of sub-details.
     */
    public var item: MutableList<Item.Builder> = mutableListOf()

    /** The first-tier service adjudications for payer added product or service lines. */
    public var addItem: MutableList<AddItem.Builder> = mutableListOf()

    /**
     * The adjudication results which are presented at the header level rather than at the line-item
     * or add-item levels.
     */
    public var adjudication: MutableList<Item.Adjudication.Builder> = mutableListOf()

    /**
     * Categorized monetary totals for the adjudication.
     *
     * Totals for amounts submitted, co-pays, benefits payable etc.
     */
    public var total: MutableList<Total.Builder> = mutableListOf()

    /** Payment details for the adjudication of the claim. */
    public var payment: Payment.Builder? = null

    /**
     * A code for the form to be used for printing the content.
     *
     * May be needed to identify specific jurisdictional forms.
     */
    public var formCode: CodeableConcept.Builder? = null

    /**
     * The actual form, by reference or inclusion, for printing the content or an EOB.
     *
     * Needed to permit insurers to include the actual form.
     */
    public var form: Attachment.Builder? = null

    /** A note that describes or explains adjudication results in a human readable form. */
    public var processNote: MutableList<ProcessNote.Builder> = mutableListOf()

    /**
     * The term of the benefits documented in this response.
     *
     * Not applicable when use=claim.
     */
    public var benefitPeriod: Period.Builder? = null

    /** Balance by Benefit Category. */
    public var benefitBalance: MutableList<BenefitBalance.Builder> = mutableListOf()

    override fun build(): ExplanationOfBenefit =
      ExplanationOfBenefit(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        traceNumber = traceNumber.buildList(),
        status = status,
        statusReason = statusReason?.build(),
        type = type.build(),
        subType = subType?.build(),
        use = use,
        subject = subject.build(),
        billablePeriod = billablePeriod?.build(),
        created = created.build(),
        enterer = enterer?.build(),
        insurer = insurer?.build(),
        provider = provider?.build(),
        priority = priority?.build(),
        fundsReserveRequested = fundsReserveRequested?.build(),
        fundsReserve = fundsReserve?.build(),
        related = related.buildList(),
        request = request?.build(),
        event = event.buildList(),
        payee = payee?.build(),
        referral = referral?.build(),
        encounter = encounter.buildList(),
        facility = facility?.build(),
        claim = claim?.build(),
        claimResponse = claimResponse?.build(),
        outcome = outcome,
        decision = decision?.build(),
        disposition = disposition?.build(),
        preAuthRef = preAuthRef.buildList(),
        preAuthRefPeriod = preAuthRefPeriod.buildList(),
        diagnosisRelatedGroup = diagnosisRelatedGroup?.build(),
        careTeam = careTeam.buildList(),
        supportingInfo = supportingInfo.buildList(),
        diagnosis = diagnosis.buildList(),
        procedure = procedure.buildList(),
        precedence = precedence?.build(),
        insurance = insurance.buildList(),
        accident = accident?.build(),
        patientPaid = patientPaid?.build(),
        item = item.buildList(),
        addItem = addItem.buildList(),
        adjudication = adjudication.buildList(),
        total = total.buildList(),
        payment = payment?.build(),
        formCode = formCode?.build(),
        form = form?.build(),
        processNote = processNote.buildList(),
        benefitPeriod = benefitPeriod?.build(),
        benefitBalance = benefitBalance.buildList(),
      )
  }
}
