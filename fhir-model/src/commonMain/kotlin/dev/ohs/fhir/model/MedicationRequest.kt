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

import dev.ohs.fhir.model.serializers.MedicationRequestDispenseRequestInitialFillSerializer
import dev.ohs.fhir.model.serializers.MedicationRequestDispenseRequestSerializer
import dev.ohs.fhir.model.serializers.MedicationRequestSerializer
import dev.ohs.fhir.model.serializers.MedicationRequestSubstitutionSerializer
import dev.ohs.fhir.model.terminologies.MedicationRequestIntent
import dev.ohs.fhir.model.terminologies.MedicationrequestStatus
import dev.ohs.fhir.model.terminologies.RequestPriority
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * An order or request for both supply of the medication and the instructions for administration of
 * the medication to a patient. The resource is called "MedicationRequest" rather than
 * "MedicationPrescription" or "MedicationOrder" to generalize the use across inpatient and
 * outpatient settings, including care plans, etc., and to harmonize with workflow patterns.
 */
@Serializable(with = MedicationRequestSerializer::class)
@SerialName("MedicationRequest")
public data class MedicationRequest(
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
  /**
   * Identifiers associated with this medication request that are defined by business processes
   * and/or used to refer to it when a direct URL reference to the resource itself is not
   * appropriate. They are business identifiers assigned to this resource by the performer or other
   * systems and remain constant as the resource is updated and propagates from server to server.
   *
   * This is a business identifier, not a resource identifier.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * Whenever the medication request is being issued because of another request, eg. a procedure
   * that is being planned (ServiceRequest) and MedicationRequests are known to be needed, this
   * element documents those requests.
   */
  public val basedOn: List<Reference> = listOf(),
  /** Reference to an order/prescription that is being replaced by this MedicationRequest. */
  public val priorPrescription: Reference? = null,
  /**
   * A shared identifier common to multiple independent Request instances that were
   * activated/authorized more or less simultaneously by a single author. The presence of the same
   * identifier on each request ties those requests together and may have business ramifications in
   * terms of reporting of results, billing, etc. E.g. a requisition number shared by a set of lab
   * tests ordered together, or a prescription number shared by all meds ordered at one time.
   */
  public val groupIdentifier: Identifier? = null,
  /**
   * A code specifying the current state of the order. Generally, this will be active or completed
   * state.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid.
   *
   * Clinical decision support systems should take the status into account when determining which
   * medications to include in their algorithms.
   */
  public val status: Enumeration<MedicationrequestStatus>,
  /**
   * Captures the reason for the current state of the MedicationRequest.
   *
   * This is generally only used for "exception" statuses such as "suspended" or "cancelled". The
   * reason why the MedicationRequest was created at all is captured in reasonCode, not here.
   */
  public val statusReason: CodeableConcept? = null,
  /** The date (and perhaps time) when the status was changed. */
  public val statusChanged: DateTime? = null,
  /**
   * Whether the request is a proposal, plan, or an original order.
   *
   * This element is expected to be immutable. E.g. A 'proposal' instance should never change to be
   * a 'plan' instance or 'order' instance. Instead, a new instance 'basedOn' the prior instance
   * should be created with the new 'intent' value. It is expected that the type of requester will
   * be restricted for different stages of a MedicationRequest. For example, Proposals can be
   * created by a patient, relatedPerson, Practitioner or Device. Plans can be created by
   * Practitioners, Patients, RelatedPersons and Devices. Original orders can be created by a
   * Practitioner only.
   *
   * An instance-order is an instantiation of a request or order and may be used to populate
   * Medication Administration Record.
   *
   * This element is labeled as a modifier because the intent alters when and how the resource is
   * actually applicable.
   */
  public val intent: Enumeration<MedicationRequestIntent>,
  /**
   * An arbitrary categorization or grouping of the medication request. It could be used for
   * indicating where meds are intended to be administered, eg. in an inpatient setting or in a
   * patient's home, or a legal category of the medication.
   *
   * The category can be used to include where the medication is expected to be consumed or other
   * types of requests. The exemplar value set represents where the meds are intended to be
   * administered and is just one example of request categorization.
   *
   * The committee will revisit these codes, expecting to use a codesystem from
   * [terminology.hl7.org](http://terminology.hl7.org).
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * Indicates how quickly the Medication Request should be addressed with respect to other
   * requests.
   */
  public val priority: Enumeration<RequestPriority>? = null,
  /**
   * If true, indicates the provider is ordering a patient should not take the specified medication.
   * The reason for this order can be provided in the .reason element. A MedicationRequest with
   * .doNotPerform = true will not result in any dispense or administration. A request not to take
   * or administer medication is a standalone request, and does not update any other medication
   * request. When true, active orders that may exist for the same medication are expected to be
   * canceled/ended, and new orders for the same medication are not expected.
   *
   * If do not perform is not specified, the request is a positive request (e.g., "do perform").
   *
   * The attributes provided with the request qualify what is not to be done.
   *
   * If a performerType is specified, then the "do not" request only applies to performers of that
   * type.
   *
   * Qualifiers include: code, subject, occurrence, performerType and performer.
   *
   * For example:
   *
   * * doNotPerform=true + code=Lithium → "do not give Lithium" (any other med is ok)
   *
   * * doNotPerform=true + dosage.timing.when=lunch → "do not give at lunch" (not impacting giving
   *   at other times)
   *
   * * doNotPerform=true + dosage.route=oral → "do not give orally" (not impacting other routes)
   */
  public val doNotPerform: Boolean? = null,
  /**
   * Identifies the medication being requested. This is a link to a resource that represents the
   * medication which may be the details of the medication or simply an attribute carrying a code
   * that identifies the medication from a known list of medications.
   *
   * If only a code is specified, then it needs to be a code for a specific product. If more
   * information is required, then the use of the Medication resource is recommended. For example,
   * if you require form or lot number or if the medication is compounded or extemporaneously
   * prepared, then you must reference the Medication resource.
   */
  public val medication: CodeableReference,
  /**
   * The individual or group for whom the medication has been requested.
   *
   * The subject on a medication request is mandatory. For the secondary use case where the actual
   * subject is not provided, there still must be an anonymized subject specified.
   */
  public val subject: Reference,
  /**
   * The person or organization who provided the information about this request, if the source is
   * someone other than the requestor. The informationSource element is generally used when details
   * of a prescription are being reported by someone who is not the requestor, e.g., I indicate that
   * I received a prescription for a med out of my jurisdiction and the details are recorded in the
   * system as a MedicationRequest. Normally when this element is populated, the .isRecordOfRequest
   * element would be set to "true".
   *
   * MedicationStatement is indeed intended to capture that the patient is on a given medication, or
   * is expected/planned to be on, whether this is reported by the patient or any other entity. In
   * some cases, however, there has been a need for MedicationRequest.isRecordOfRequest and
   * .informationSource to represent that an order exists, as reported by someone. The
   * informationSource is therefore not the "original requester", but the reporter of that
   * MedicationRequest.
   */
  public val informationSource: List<Reference> = listOf(),
  /**
   * The Encounter during which this [x] was created or to which the creation of this record is
   * tightly associated.
   *
   * This will typically be the encounter the event occurred within, but some activities may be
   * initiated prior to or after the official completion of an encounter but still be tied to the
   * context of the encounter." If there is a need to link to episodes of care they will be handled
   * with an extension.
   */
  public val encounter: Reference? = null,
  /**
   * Information to support fulfilling (i.e. dispensing or administering) of the medication, for
   * example, patient height and weight, a MedicationStatement for the patient).
   *
   * This attribute can be used to reference a MedicationStatement about the patients' medication
   * use.
   */
  public val supportingInformation: List<Reference> = listOf(),
  /** The date (and perhaps time) when the prescription was initially written or authored on. */
  public val authoredOn: DateTime? = null,
  /**
   * The individual, organization, or device that initiated the request and has responsibility for
   * its activation.
   */
  public val requester: Reference? = null,
  /**
   * The information in this instance is a record of the Medication Request and is not request or
   * order itself and should not be considered as such, i.e. the information should not be used for
   * medication dispense | supply and administration.
   *
   * If not populated, then assume that this is the original record and not reported
   */
  public val isRecordOfRequest: Boolean? = null,
  /**
   * Indicates the type of performer of the administration of the medication.
   *
   * If specified without indicating a performer, this indicates that the performer must be of the
   * specified type. If specified with a performer then it indicates the requirements of the
   * performer if the designated performer is not available.
   */
  public val performerType: CodeableConcept? = null,
  /**
   * The specified desired performer of the medication treatment (e.g. the performer of the
   * medication administration). For devices, this is the device that is intended to perform the
   * administration of the medication. An IV Pump would be an example of a device that is performing
   * the administration. Both the IV Pump and the practitioner that set the rate or bolus on the
   * pump can be listed as performers.
   */
  public val performer: List<Reference> = listOf(),
  /**
   * The intended type of device that is to be used for the administration of the medication (for
   * example, PCA Pump).
   */
  public val device: List<CodeableReference> = listOf(),
  /**
   * The person who entered the order on behalf of another individual for example in the case of a
   * verbal or a telephone order.
   */
  public val recorder: Reference? = null,
  /**
   * When the medication request was issued as a result of something that occurred, i.e. a lab test
   * or a performed procedure, this documents those reasons.
   *
   * This could be a diagnosis code. If a full condition record exists or additional detail is
   * needed, use reasonReference.
   */
  public val reason: List<CodeableReference> = listOf(),
  /**
   * The description of the overall pattern of the administration of the medication to the patient.
   *
   * This attribute should not be confused with the protocol of the medication.
   */
  public val courseOfTherapyType: CodeableConcept? = null,
  /**
   * Insurance plans, coverage extensions, pre-authorizations and/or pre-determinations that may be
   * required for delivering the requested service.
   */
  public val insurance: List<Reference> = listOf(),
  /**
   * Extra information about the prescription that could not be conveyed by the other attributes.
   */
  public val note: List<Annotation> = listOf(),
  /**
   * The period over which the medication is to be taken. Can be specified as a duration or a range.
   * Where there are multiple dosageInstruction lines (for example, tapering doses), this is the
   * earliest date and the latest end date of the dosageInstructions.
   */
  public val effectiveTiming: EffectiveTiming? = null,
  /** Specific instructions for how the medication is to be used by the patient. */
  public val dosageInstruction: DosageDetails? = null,
  /**
   * Indicates the specific details for the dispense or medication supply part of a medication
   * request (also known as a Medication Prescription or Medication Order). Note that this
   * information is not always sent with the order. There may be in some settings (e.g. hospitals)
   * institutional or system support for completing the dispense details in the pharmacy department.
   */
  public val dispenseRequest: DispenseRequest? = null,
  /**
   * Indicates whether or not substitution can or should be part of the dispense. In some cases,
   * substitution must happen, in other cases substitution must not happen. This block explains the
   * prescriber's intent. If nothing is specified substitution may be done.
   */
  public val substitution: Substitution? = null,
  /**
   * Links to Provenance records for past versions of this resource or fulfilling request or event
   * resources that identify key state transitions or updates that are likely to be relevant to a
   * user looking at the current version of the resource.
   *
   * This might not include provenances for all versions of the request – only those deemed
   * "relevant" or important. This SHALL NOT include the provenance associated with this current
   * version of the resource. (If that provenance is deemed to be a "relevant" change, it will need
   * to be added as part of a later update. Until then, it can be queried directly as the provenance
   * that points to this version using _revinclude All Provenances should have some historical
   * version of this Request as their subject.).
   */
  public val eventHistory: List<Reference> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        intent,
        medication.toBuilder(),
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
    builder.priorPrescription = priorPrescription?.toBuilder()
    builder.groupIdentifier = groupIdentifier?.toBuilder()
    builder.statusReason = statusReason?.toBuilder()
    builder.statusChanged = statusChanged?.toBuilder()
    builder.category = category.toBuilderList()
    builder.priority = priority
    builder.doNotPerform = doNotPerform?.toBuilder()
    builder.informationSource = informationSource.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.supportingInformation = supportingInformation.toBuilderList()
    builder.authoredOn = authoredOn?.toBuilder()
    builder.requester = requester?.toBuilder()
    builder.isRecordOfRequest = isRecordOfRequest?.toBuilder()
    builder.performerType = performerType?.toBuilder()
    builder.performer = performer.toBuilderList()
    builder.device = device.toBuilderList()
    builder.recorder = recorder?.toBuilder()
    builder.reason = reason.toBuilderList()
    builder.courseOfTherapyType = courseOfTherapyType?.toBuilder()
    builder.insurance = insurance.toBuilderList()
    builder.note = note.toBuilderList()
    builder.effectiveTiming = effectiveTiming
    builder.dosageInstruction = dosageInstruction?.toBuilder()
    builder.dispenseRequest = dispenseRequest?.toBuilder()
    builder.substitution = substitution?.toBuilder()
    builder.eventHistory = eventHistory.toBuilderList()
    return builder
  }

  /**
   * Indicates the specific details for the dispense or medication supply part of a medication
   * request (also known as a Medication Prescription or Medication Order). Note that this
   * information is not always sent with the order. There may be in some settings (e.g. hospitals)
   * institutional or system support for completing the dispense details in the pharmacy department.
   */
  @Serializable(with = MedicationRequestDispenseRequestSerializer::class)
  public data class DispenseRequest(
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
    /**
     * Indicates the quantity or duration for the first dispense of the medication.
     *
     * If populating this element, either the quantity or the duration must be included.
     */
    public val initialFill: InitialFill? = null,
    /** The minimum period of time that must occur between dispenses of the medication. */
    public val dispenseInterval: Duration? = null,
    /**
     * This indicates the validity period of a prescription (stale dating the Prescription).
     *
     * It reflects the prescribers' perspective for the validity of the prescription. Dispenses must
     * not be made against the prescription outside of this period. The lower-bound of the
     * Dispensing Window signifies the earliest date that the prescription can be filled for the
     * first time. If an upper-bound is not specified then the Prescription is open-ended or will
     * default to a stale-date based on regulations.
     */
    public val validityPeriod: Period? = null,
    /**
     * An integer indicating the number of times, in addition to the original dispense, (aka refills
     * or repeats) that the patient can receive the prescribed medication. Usage Notes: This integer
     * does not include the original order dispense. This means that if an order indicates dispense
     * 30 tablets plus "3 repeats", then the order can be dispensed a total of 4 times and the
     * patient can receive a total of 120 tablets. A prescriber may explicitly say that zero refills
     * are permitted after the initial dispense.
     *
     * If displaying "number of authorized fills", add 1 to this number.
     */
    public val numberOfRepeatsAllowed: UnsignedInt? = null,
    /** The amount that is to be dispensed for one fill. */
    public val quantity: Quantity? = null,
    /**
     * Identifies the period time over which the supplied product is expected to be used, or the
     * length of time the dispense is expected to last.
     *
     * In some situations, this attribute may be used instead of quantity to identify the amount
     * supplied by how long it is expected to last, rather than the physical quantity issued, e.g.
     * 90 days supply of medication (based on an ordered dosage). When possible, it is always better
     * to specify quantity, as this tends to be more precise. expectedSupplyDuration will always be
     * an estimate that can be influenced by external factors.
     */
    public val expectedSupplyDuration: Duration? = null,
    /**
     * Indicates the intended performing Organization that will dispense the medication as specified
     * by the prescriber.
     */
    public val dispenser: Reference? = null,
    /**
     * Provides additional information to the dispenser, for example, counselling to be provided to
     * the patient.
     */
    public val dispenserInstruction: List<CodeableConcept> = listOf(),
    /**
     * Provides information about the type of adherence packaging to be supplied for the medication
     * dispense.
     */
    public val doseAdministrationAid: CodeableConcept? = null,
    /** Identification of the facility/location where the medication is expected to be delivered. */
    public val destination: Reference? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.initialFill = initialFill?.toBuilder()
      builder.dispenseInterval = dispenseInterval?.toBuilder()
      builder.validityPeriod = validityPeriod?.toBuilder()
      builder.numberOfRepeatsAllowed = numberOfRepeatsAllowed?.toBuilder()
      builder.quantity = quantity?.toBuilder()
      builder.expectedSupplyDuration = expectedSupplyDuration?.toBuilder()
      builder.dispenser = dispenser?.toBuilder()
      builder.dispenserInstruction = dispenserInstruction.toBuilderList()
      builder.doseAdministrationAid = doseAdministrationAid?.toBuilder()
      builder.destination = destination?.toBuilder()
      return builder
    }

    /** Indicates the quantity or duration for the first dispense of the medication. */
    @Serializable(with = MedicationRequestDispenseRequestInitialFillSerializer::class)
    public data class InitialFill(
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      override val id: String? = null,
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
      /** The amount or quantity to provide as part of the first dispense. */
      public val quantity: Quantity? = null,
      /** The length of time that the first dispense is expected to last. */
      public val duration: Duration? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.quantity = quantity?.toBuilder()
        builder.duration = duration?.toBuilder()
        return builder
      }

      public class Builder() : FhirBuilder {
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        public var id: String? = null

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

        /** The amount or quantity to provide as part of the first dispense. */
        public var quantity: Quantity.Builder? = null

        /** The length of time that the first dispense is expected to last. */
        public var duration: Duration.Builder? = null

        override fun build(): InitialFill =
          InitialFill(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            quantity = quantity?.build(),
            duration = duration?.build(),
          )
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

      /**
       * Indicates the quantity or duration for the first dispense of the medication.
       *
       * If populating this element, either the quantity or the duration must be included.
       */
      public var initialFill: InitialFill.Builder? = null

      /** The minimum period of time that must occur between dispenses of the medication. */
      public var dispenseInterval: Duration.Builder? = null

      /**
       * This indicates the validity period of a prescription (stale dating the Prescription).
       *
       * It reflects the prescribers' perspective for the validity of the prescription. Dispenses
       * must not be made against the prescription outside of this period. The lower-bound of the
       * Dispensing Window signifies the earliest date that the prescription can be filled for the
       * first time. If an upper-bound is not specified then the Prescription is open-ended or will
       * default to a stale-date based on regulations.
       */
      public var validityPeriod: Period.Builder? = null

      /**
       * An integer indicating the number of times, in addition to the original dispense, (aka
       * refills or repeats) that the patient can receive the prescribed medication. Usage Notes:
       * This integer does not include the original order dispense. This means that if an order
       * indicates dispense 30 tablets plus "3 repeats", then the order can be dispensed a total of
       * 4 times and the patient can receive a total of 120 tablets. A prescriber may explicitly say
       * that zero refills are permitted after the initial dispense.
       *
       * If displaying "number of authorized fills", add 1 to this number.
       */
      public var numberOfRepeatsAllowed: UnsignedInt.Builder? = null

      /** The amount that is to be dispensed for one fill. */
      public var quantity: Quantity.Builder? = null

      /**
       * Identifies the period time over which the supplied product is expected to be used, or the
       * length of time the dispense is expected to last.
       *
       * In some situations, this attribute may be used instead of quantity to identify the amount
       * supplied by how long it is expected to last, rather than the physical quantity issued, e.g.
       * 90 days supply of medication (based on an ordered dosage). When possible, it is always
       * better to specify quantity, as this tends to be more precise. expectedSupplyDuration will
       * always be an estimate that can be influenced by external factors.
       */
      public var expectedSupplyDuration: Duration.Builder? = null

      /**
       * Indicates the intended performing Organization that will dispense the medication as
       * specified by the prescriber.
       */
      public var dispenser: Reference.Builder? = null

      /**
       * Provides additional information to the dispenser, for example, counselling to be provided
       * to the patient.
       */
      public var dispenserInstruction: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Provides information about the type of adherence packaging to be supplied for the
       * medication dispense.
       */
      public var doseAdministrationAid: CodeableConcept.Builder? = null

      /**
       * Identification of the facility/location where the medication is expected to be delivered.
       */
      public var destination: Reference.Builder? = null

      override fun build(): DispenseRequest =
        DispenseRequest(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          initialFill = initialFill?.build(),
          dispenseInterval = dispenseInterval?.build(),
          validityPeriod = validityPeriod?.build(),
          numberOfRepeatsAllowed = numberOfRepeatsAllowed?.build(),
          quantity = quantity?.build(),
          expectedSupplyDuration = expectedSupplyDuration?.build(),
          dispenser = dispenser?.build(),
          dispenserInstruction = dispenserInstruction.buildList(),
          doseAdministrationAid = doseAdministrationAid?.build(),
          destination = destination?.build(),
        )
    }
  }

  /**
   * Indicates whether or not substitution can or should be part of the dispense. In some cases,
   * substitution must happen, in other cases substitution must not happen. This block explains the
   * prescriber's intent. If nothing is specified substitution may be done.
   */
  @Serializable(with = MedicationRequestSubstitutionSerializer::class)
  public data class Substitution(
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
    /**
     * True if the prescriber allows a different drug to be dispensed from what was prescribed.
     *
     * This element is labeled as a modifier because whether substitution is allow or not, it cannot
     * be ignored.
     */
    public val allowed: Allowed,
    /**
     * Indicates the reason for the substitution, or why substitution must or must not be performed.
     */
    public val reason: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(allowed)
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.reason = reason?.toBuilder()
      return builder
    }

    public sealed interface Allowed : FhirChoice {
      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Allowed

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Allowed

      public companion object {
        internal fun from(
          booleanValue: dev.ohs.fhir.model.Boolean?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        ): Allowed? {
          if (booleanValue != null) return Boolean(booleanValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          return null
        }
      }
    }

    public class Builder(
      /**
       * True if the prescriber allows a different drug to be dispensed from what was prescribed.
       *
       * This element is labeled as a modifier because whether substitution is allow or not, it
       * cannot be ignored.
       */
      public var allowed: Allowed
    ) : FhirBuilder {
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

      /**
       * Indicates the reason for the substitution, or why substitution must or must not be
       * performed.
       */
      public var reason: CodeableConcept.Builder? = null

      override fun build(): Substitution =
        Substitution(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          allowed = allowed,
          reason = reason?.build(),
        )
    }
  }

  public sealed interface EffectiveTiming : FhirChoice {
    public fun asDuration(): Duration? = this as? Duration

    public fun asRange(): Range? = this as? Range

    public fun asPeriod(): Period? = this as? Period

    public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : EffectiveTiming

    public data class Range(override val `value`: dev.ohs.fhir.model.Range) : EffectiveTiming

    public data class Period(override val `value`: dev.ohs.fhir.model.Period) : EffectiveTiming

    public companion object {
      internal fun from(
        durationValue: dev.ohs.fhir.model.Duration?,
        rangeValue: dev.ohs.fhir.model.Range?,
        periodValue: dev.ohs.fhir.model.Period?,
      ): EffectiveTiming? {
        if (durationValue != null) return Duration(durationValue)
        if (rangeValue != null) return Range(rangeValue)
        if (periodValue != null) return Period(periodValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * A code specifying the current state of the order. Generally, this will be active or completed
     * state.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid.
     *
     * Clinical decision support systems should take the status into account when determining which
     * medications to include in their algorithms.
     */
    public var status: Enumeration<MedicationrequestStatus>,
    /**
     * Whether the request is a proposal, plan, or an original order.
     *
     * This element is expected to be immutable. E.g. A 'proposal' instance should never change to
     * be a 'plan' instance or 'order' instance. Instead, a new instance 'basedOn' the prior
     * instance should be created with the new 'intent' value. It is expected that the type of
     * requester will be restricted for different stages of a MedicationRequest. For example,
     * Proposals can be created by a patient, relatedPerson, Practitioner or Device. Plans can be
     * created by Practitioners, Patients, RelatedPersons and Devices. Original orders can be
     * created by a Practitioner only.
     *
     * An instance-order is an instantiation of a request or order and may be used to populate
     * Medication Administration Record.
     *
     * This element is labeled as a modifier because the intent alters when and how the resource is
     * actually applicable.
     */
    public var intent: Enumeration<MedicationRequestIntent>,
    /**
     * Identifies the medication being requested. This is a link to a resource that represents the
     * medication which may be the details of the medication or simply an attribute carrying a code
     * that identifies the medication from a known list of medications.
     *
     * If only a code is specified, then it needs to be a code for a specific product. If more
     * information is required, then the use of the Medication resource is recommended. For example,
     * if you require form or lot number or if the medication is compounded or extemporaneously
     * prepared, then you must reference the Medication resource.
     */
    public var medication: CodeableReference.Builder,
    /**
     * The individual or group for whom the medication has been requested.
     *
     * The subject on a medication request is mandatory. For the secondary use case where the actual
     * subject is not provided, there still must be an anonymized subject specified.
     */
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

    /**
     * Identifiers associated with this medication request that are defined by business processes
     * and/or used to refer to it when a direct URL reference to the resource itself is not
     * appropriate. They are business identifiers assigned to this resource by the performer or
     * other systems and remain constant as the resource is updated and propagates from server to
     * server.
     *
     * This is a business identifier, not a resource identifier.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Whenever the medication request is being issued because of another request, eg. a procedure
     * that is being planned (ServiceRequest) and MedicationRequests are known to be needed, this
     * element documents those requests.
     */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /** Reference to an order/prescription that is being replaced by this MedicationRequest. */
    public var priorPrescription: Reference.Builder? = null

    /**
     * A shared identifier common to multiple independent Request instances that were
     * activated/authorized more or less simultaneously by a single author. The presence of the same
     * identifier on each request ties those requests together and may have business ramifications
     * in terms of reporting of results, billing, etc. E.g. a requisition number shared by a set of
     * lab tests ordered together, or a prescription number shared by all meds ordered at one time.
     */
    public var groupIdentifier: Identifier.Builder? = null

    /**
     * Captures the reason for the current state of the MedicationRequest.
     *
     * This is generally only used for "exception" statuses such as "suspended" or "cancelled". The
     * reason why the MedicationRequest was created at all is captured in reasonCode, not here.
     */
    public var statusReason: CodeableConcept.Builder? = null

    /** The date (and perhaps time) when the status was changed. */
    public var statusChanged: DateTime.Builder? = null

    /**
     * An arbitrary categorization or grouping of the medication request. It could be used for
     * indicating where meds are intended to be administered, eg. in an inpatient setting or in a
     * patient's home, or a legal category of the medication.
     *
     * The category can be used to include where the medication is expected to be consumed or other
     * types of requests. The exemplar value set represents where the meds are intended to be
     * administered and is just one example of request categorization.
     *
     * The committee will revisit these codes, expecting to use a codesystem from
     * [terminology.hl7.org](http://terminology.hl7.org).
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Indicates how quickly the Medication Request should be addressed with respect to other
     * requests.
     */
    public var priority: Enumeration<RequestPriority>? = null

    /**
     * If true, indicates the provider is ordering a patient should not take the specified
     * medication. The reason for this order can be provided in the .reason element. A
     * MedicationRequest with .doNotPerform = true will not result in any dispense or
     * administration. A request not to take or administer medication is a standalone request, and
     * does not update any other medication request. When true, active orders that may exist for the
     * same medication are expected to be canceled/ended, and new orders for the same medication are
     * not expected.
     *
     * If do not perform is not specified, the request is a positive request (e.g., "do perform").
     *
     * The attributes provided with the request qualify what is not to be done.
     *
     * If a performerType is specified, then the "do not" request only applies to performers of that
     * type.
     *
     * Qualifiers include: code, subject, occurrence, performerType and performer.
     *
     * For example:
     *
     * * doNotPerform=true + code=Lithium → "do not give Lithium" (any other med is ok)
     *
     * * doNotPerform=true + dosage.timing.when=lunch → "do not give at lunch" (not impacting giving
     *   at other times)
     *
     * * doNotPerform=true + dosage.route=oral → "do not give orally" (not impacting other routes)
     */
    public var doNotPerform: Boolean.Builder? = null

    /**
     * The person or organization who provided the information about this request, if the source is
     * someone other than the requestor. The informationSource element is generally used when
     * details of a prescription are being reported by someone who is not the requestor, e.g., I
     * indicate that I received a prescription for a med out of my jurisdiction and the details are
     * recorded in the system as a MedicationRequest. Normally when this element is populated, the
     * .isRecordOfRequest element would be set to "true".
     *
     * MedicationStatement is indeed intended to capture that the patient is on a given medication,
     * or is expected/planned to be on, whether this is reported by the patient or any other entity.
     * In some cases, however, there has been a need for MedicationRequest.isRecordOfRequest and
     * .informationSource to represent that an order exists, as reported by someone. The
     * informationSource is therefore not the "original requester", but the reporter of that
     * MedicationRequest.
     */
    public var informationSource: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The Encounter during which this [x] was created or to which the creation of this record is
     * tightly associated.
     *
     * This will typically be the encounter the event occurred within, but some activities may be
     * initiated prior to or after the official completion of an encounter but still be tied to the
     * context of the encounter." If there is a need to link to episodes of care they will be
     * handled with an extension.
     */
    public var encounter: Reference.Builder? = null

    /**
     * Information to support fulfilling (i.e. dispensing or administering) of the medication, for
     * example, patient height and weight, a MedicationStatement for the patient).
     *
     * This attribute can be used to reference a MedicationStatement about the patients' medication
     * use.
     */
    public var supportingInformation: MutableList<Reference.Builder> = mutableListOf()

    /** The date (and perhaps time) when the prescription was initially written or authored on. */
    public var authoredOn: DateTime.Builder? = null

    /**
     * The individual, organization, or device that initiated the request and has responsibility for
     * its activation.
     */
    public var requester: Reference.Builder? = null

    /**
     * The information in this instance is a record of the Medication Request and is not request or
     * order itself and should not be considered as such, i.e. the information should not be used
     * for medication dispense | supply and administration.
     *
     * If not populated, then assume that this is the original record and not reported
     */
    public var isRecordOfRequest: Boolean.Builder? = null

    /**
     * Indicates the type of performer of the administration of the medication.
     *
     * If specified without indicating a performer, this indicates that the performer must be of the
     * specified type. If specified with a performer then it indicates the requirements of the
     * performer if the designated performer is not available.
     */
    public var performerType: CodeableConcept.Builder? = null

    /**
     * The specified desired performer of the medication treatment (e.g. the performer of the
     * medication administration). For devices, this is the device that is intended to perform the
     * administration of the medication. An IV Pump would be an example of a device that is
     * performing the administration. Both the IV Pump and the practitioner that set the rate or
     * bolus on the pump can be listed as performers.
     */
    public var performer: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The intended type of device that is to be used for the administration of the medication (for
     * example, PCA Pump).
     */
    public var device: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * The person who entered the order on behalf of another individual for example in the case of a
     * verbal or a telephone order.
     */
    public var recorder: Reference.Builder? = null

    /**
     * When the medication request was issued as a result of something that occurred, i.e. a lab
     * test or a performed procedure, this documents those reasons.
     *
     * This could be a diagnosis code. If a full condition record exists or additional detail is
     * needed, use reasonReference.
     */
    public var reason: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * The description of the overall pattern of the administration of the medication to the
     * patient.
     *
     * This attribute should not be confused with the protocol of the medication.
     */
    public var courseOfTherapyType: CodeableConcept.Builder? = null

    /**
     * Insurance plans, coverage extensions, pre-authorizations and/or pre-determinations that may
     * be required for delivering the requested service.
     */
    public var insurance: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Extra information about the prescription that could not be conveyed by the other attributes.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * The period over which the medication is to be taken. Can be specified as a duration or a
     * range. Where there are multiple dosageInstruction lines (for example, tapering doses), this
     * is the earliest date and the latest end date of the dosageInstructions.
     */
    public var effectiveTiming: EffectiveTiming? = null

    /** Specific instructions for how the medication is to be used by the patient. */
    public var dosageInstruction: DosageDetails.Builder? = null

    /**
     * Indicates the specific details for the dispense or medication supply part of a medication
     * request (also known as a Medication Prescription or Medication Order). Note that this
     * information is not always sent with the order. There may be in some settings (e.g. hospitals)
     * institutional or system support for completing the dispense details in the pharmacy
     * department.
     */
    public var dispenseRequest: DispenseRequest.Builder? = null

    /**
     * Indicates whether or not substitution can or should be part of the dispense. In some cases,
     * substitution must happen, in other cases substitution must not happen. This block explains
     * the prescriber's intent. If nothing is specified substitution may be done.
     */
    public var substitution: Substitution.Builder? = null

    /**
     * Links to Provenance records for past versions of this resource or fulfilling request or event
     * resources that identify key state transitions or updates that are likely to be relevant to a
     * user looking at the current version of the resource.
     *
     * This might not include provenances for all versions of the request – only those deemed
     * "relevant" or important. This SHALL NOT include the provenance associated with this current
     * version of the resource. (If that provenance is deemed to be a "relevant" change, it will
     * need to be added as part of a later update. Until then, it can be queried directly as the
     * provenance that points to this version using _revinclude All Provenances should have some
     * historical version of this Request as their subject.).
     */
    public var eventHistory: MutableList<Reference.Builder> = mutableListOf()

    override fun build(): MedicationRequest =
      MedicationRequest(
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
        priorPrescription = priorPrescription?.build(),
        groupIdentifier = groupIdentifier?.build(),
        status = status,
        statusReason = statusReason?.build(),
        statusChanged = statusChanged?.build(),
        intent = intent,
        category = category.buildList(),
        priority = priority,
        doNotPerform = doNotPerform?.build(),
        medication = medication.build(),
        subject = subject.build(),
        informationSource = informationSource.buildList(),
        encounter = encounter?.build(),
        supportingInformation = supportingInformation.buildList(),
        authoredOn = authoredOn?.build(),
        requester = requester?.build(),
        isRecordOfRequest = isRecordOfRequest?.build(),
        performerType = performerType?.build(),
        performer = performer.buildList(),
        device = device.buildList(),
        recorder = recorder?.build(),
        reason = reason.buildList(),
        courseOfTherapyType = courseOfTherapyType?.build(),
        insurance = insurance.buildList(),
        note = note.buildList(),
        effectiveTiming = effectiveTiming,
        dosageInstruction = dosageInstruction?.build(),
        dispenseRequest = dispenseRequest?.build(),
        substitution = substitution?.build(),
        eventHistory = eventHistory.buildList(),
      )
  }
}
