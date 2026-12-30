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

import dev.ohs.fhir.model.serializers.ServiceRequestOrderDetailParameterSerializer
import dev.ohs.fhir.model.serializers.ServiceRequestOrderDetailSerializer
import dev.ohs.fhir.model.serializers.ServiceRequestPatientInstructionSerializer
import dev.ohs.fhir.model.serializers.ServiceRequestSerializer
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
 * A record of a request for service such as diagnostic investigations, treatments, or operations to
 * be performed.
 */
@Serializable(with = ServiceRequestSerializer::class)
@SerialName("ServiceRequest")
public data class ServiceRequest(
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
   * Identifiers assigned to this order instance by the orderer and/or the receiver and/or order
   * fulfiller.
   *
   * The identifier.type element is used to distinguish between the identifiers assigned by the
   * orderer (known as the 'Placer' in HL7 V2) and the producer of the observations in response to
   * the order (known as the 'Filler' in HL7 V2). For further discussion and examples see the
   * resource notes section below.
   */
  public val identifier: List<Identifier> = listOf(),
  /** Plan/proposal/order fulfilled by this request. */
  public val basedOn: List<Reference> = listOf(),
  /** The request takes the place of the referenced completed or terminated request(s). */
  public val replaces: List<Reference> = listOf(),
  /**
   * A shared identifier common to all service requests that were authorized more or less
   * simultaneously by a single author, representing the composite or group identifier.
   *
   * Requests are linked either by a "basedOn" relationship (i.e. one request is fulfilling another)
   * or by having a common requisition. Requests that are part of the same requisition are generally
   * treated independently from the perspective of changing their state or maintaining them after
   * initial creation.
   */
  public val requisition: Identifier? = null,
  /**
   * The status of the order.
   *
   * The status is generally fully in the control of the requester - they determine whether the
   * order is draft or active and, after it has been activated, competed, revoked or placed on-hold.
   * States relating to the activities of the performer are reflected on either the corresponding
   * event (see [Event Pattern](event.html) for general discussion) or using the [Task](task.html)
   * resource.
   */
  public val status: Enumeration<RequestStatus>,
  /**
   * Provides reason why the service request status is what it is. The statusReason can be used to
   * explain the service request status.
   *
   * This is generally not present when the service request has a status of 'active' or 'completed'.
   * There is potential overlap between ServiceRequest.reason (why the service is being requested)
   * and ServiceRequest.statusReason (why the request is in its current status) early in the
   * performance of the request when the reason for the service request might influence the initial
   * status.
   */
  public val statusReason: List<CodeableConcept> = listOf(),
  /**
   * Whether the request is a proposal, plan, an original order or a reflex order.
   *
   * This element is expected to be immutable. E.g. A 'proposal' instance should never change to be
   * a 'plan' instance or 'order' instance. Instead, a new instance 'basedOn' the prior instance
   * should be created with the new 'intent' value.
   *
   * One exception to this is that the granularity of ServiceRequest.intent is allowed to change.
   * For example, a ServiceRequest identified as an 'order' might later be clarified to be a
   * 'filler-order'. Or, in rarer cases (to meet recipient constraints), the reverse might also
   * occur.
   */
  public val intent: Enumeration<RequestIntent>,
  /**
   * A code that classifies the service for searching, sorting and display purposes (e.g. "Surgical
   * Procedure").
   *
   * There may be multiple axis of categorization depending on the context or use case for
   * retrieving or displaying the resource. The level of granularity is defined by the category
   * concepts in the value set.
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * Indicates how quickly the ServiceRequest should be addressed with respect to other requests.
   */
  public val priority: Enumeration<RequestPriority>? = null,
  /**
   * Set this to true if the record is saying that the service/procedure should NOT be performed.
   *
   * In general, only the code and timeframe will be present, though occasional additional
   * qualifiers such as body site or even performer could be included to narrow the scope of the
   * prohibition. If the ServiceRequest.code and ServiceRequest.doNotPerform both contain negation,
   * that will reinforce prohibition and should not have a double negative interpretation.
   */
  public val doNotPerform: Boolean? = null,
  /**
   * A code or reference that identifies a particular service (i.e., procedure, diagnostic
   * investigation, or panel of investigations) that has been requested.
   *
   * Many laboratory and radiology procedure codes embed the specimen/organ system in the test order
   * name, for example, serum or serum/plasma glucose, or a chest x-ray. The specimen might not be
   * recorded separately from the test code. The PlanDefinition may be used when you want to group
   * multiple activities together (e.g., order set that are part of a plan).
   */
  public val code: CodeableReference? = null,
  /**
   * Additional details and instructions about how the services are to be delivered. For example, an
   * order for a urinary catheter may have an order detail for an external or indwelling catheter,
   * or an order for a bandage may require additional instructions specifying how the bandage should
   * be applied. Questions or additional information to be gathered from a patient may be included
   * here.
   *
   * For existing information to support the delivery of the requested services, use the
   * supportingInformnation.element - e.g. to share information with the lab about a patient's age,
   * gender, or current medications.
   */
  public val orderDetail: List<OrderDetail> = listOf(),
  /**
   * An amount of service being requested.
   *
   * The amount of service being requested can be a quantity (e.g., $1,500 for home modification
   * request), a ratio (e.g., 20 for a request of home visits to occur each month), or a range
   * (e.g., 8-10 for physiotherapy sessions).
   */
  public val quantity: Quantity? = null,
  /**
   * On whom or what the service is to be performed. This is usually a human patient, but can also
   * be requested on animals, groups of humans or animals, devices such as dialysis machines, or
   * even locations (typically for environmental scans).
   */
  public val subject: Reference,
  /**
   * The actual focus of a service request when it is not the subject of record representing
   * something or someone associated with the subject such as a spouse, parent, fetus, or donor. The
   * focus of a service request could also be an existing condition, an intervention, the subject's
   * diet, another service request on the subject, or a body structure such as tumor or implanted
   * device.
   */
  public val focus: List<Reference> = listOf(),
  /**
   * An encounter that provides additional information about the healthcare context in which this
   * request is made.
   */
  public val encounter: Reference? = null,
  /** The date/time at which the requested service should occur. */
  public val occurrence: Occurrence? = null,
  /**
   * Indicates that the service (e.g., procedure, lab test) should be performed when needed (Boolean
   * option).
   */
  public val asNeeded: Boolean? = null,
  /**
   * Indicates specific criteria that need to be met to perform the service (e.g., lab results or
   * symptoms).
   */
  public val asNeededFor: List<CodeableConcept> = listOf(),
  /** When the request transitioned to being actionable. */
  public val authoredOn: DateTime? = null,
  /**
   * The individual who initiated the request and has responsibility for its activation.
   *
   * This not the dispatcher, but rather who is the authorizer. This element is not intended to
   * handle delegation which would generally be managed through the Provenance resource. The
   * requestor is expected to receive the provided results (if any) of the ServiceRequest. If other
   * additional recipients of results are required, use a
   * [CommunicationRequest](./communicationrequest.html) resource based on the ServiceRequest and
   * with the appropriate code in the `CommunicationRequest.category` element. Group is only allowed
   * in the circumstance where the group represents a family or a household, and should not
   * represent groups of Practitioners. In those instances it is preferable to use more specific
   * resources such as Organization.
   */
  public val requester: Reference? = null,
  /**
   * Desired type of performer for doing the requested service.
   *
   * This is a role, not a participation type. In other words, does not describe the task but
   * describes the capacity. For example, “compounding pharmacy”, “psychiatrist” or “internal
   * referral”.
   */
  public val performerType: CodeableConcept? = null,
  /**
   * The desired performer for doing the requested service. For example, the surgeon,
   * dermatopathologist, endoscopist, etc.
   *
   * If multiple performers are present, it is interpreted as a list of *alternative* performers
   * without any preference regardless of order. If order of preference is needed use the
   * [Performer order](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-request-performerOrder.html).
   * Use CareTeam to represent a group of performers (for example, Practitioner A *and* Practitioner
   * B). Group is only allowed in the circumstance where the group represents a family or a
   * household, and should not represent groups of Practitioners. In those instances it is
   * preferable to use more specific resources such as Organization, CareTeam, or HealthcareService
   * instead.
   */
  public val performer: List<Reference> = listOf(),
  /**
   * The preferred location(s) where the procedure should actually happen in coded or free text
   * form. E.g. at home or nursing day care center.
   */
  public val location: List<CodeableReference> = listOf(),
  /**
   * The reason or the indication for requesting the service (e.g., procedure, lab test).
   *
   * This element represents why the request is being made and may be used to decide how the service
   * will be performed, or even if it will be performed at all. To be as specific as possible, a
   * reference to *Observation* or *Condition* should be used if available. Use
   * `reason.concept.text` element if the data is free (uncoded) text as shown in the
   * [CT Scan example](servicerequest-example-di.html).
   */
  public val reason: List<CodeableReference> = listOf(),
  /**
   * Insurance plans, coverage extensions, pre-authorizations and/or pre-determinations that may be
   * needed for delivering the requested service.
   */
  public val insurance: List<Reference> = listOf(),
  /**
   * Additional clinical information about the patient or specimen that may influence the services
   * or their interpretations. This information includes diagnosis, clinical findings and other
   * observations. In laboratory ordering these are typically referred to as 'ask at order entry
   * questions (AOEs).' This includes observations explicitly requested by the producer (filler) to
   * provide context or supporting information needed to complete the order. For example, reporting
   * the amount of inspired oxygen for blood gas measurements.
   *
   * To represent information about how the services are to be delivered, use the orderDetail
   * element.
   */
  public val supportingInfo: List<CodeableReference> = listOf(),
  /** Anatomic location where the procedure should be performed. This is the target site. */
  public val bodyStructure: List<CodeableReference> = listOf(),
  /**
   * Any other notes and comments made about the service request. For example, internal billing
   * notes.
   */
  public val note: List<Annotation> = listOf(),
  /** Instructions in terms that are understood by the patient or consumer. */
  public val patientInstruction: List<PatientInstruction> = listOf(),
  /**
   * Key events in the history of the request.
   *
   * This might not include provenances for all versions of the request – only those deemed
   * “relevant” or important. This SHALL NOT include the Provenance associated with this current
   * version of the resource. (If that provenance is deemed to be a “relevant” change, it will need
   * to be added as part of a later update. Until then, it can be queried directly as the Provenance
   * that points to this version using _revinclude All Provenances should have some historical
   * version of this Request as their subject.
   */
  public val relevantHistory: List<Reference> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        intent,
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
    builder.requisition = requisition?.toBuilder()
    builder.statusReason = statusReason.toBuilderList()
    builder.category = category.toBuilderList()
    builder.priority = priority
    builder.doNotPerform = doNotPerform?.toBuilder()
    builder.code = code?.toBuilder()
    builder.orderDetail = orderDetail.toBuilderList()
    builder.quantity = quantity
    builder.focus = focus.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.occurrence = occurrence
    builder.asNeeded = asNeeded?.toBuilder()
    builder.asNeededFor = asNeededFor.toBuilderList()
    builder.authoredOn = authoredOn?.toBuilder()
    builder.requester = requester?.toBuilder()
    builder.performerType = performerType?.toBuilder()
    builder.performer = performer.toBuilderList()
    builder.location = location.toBuilderList()
    builder.reason = reason.toBuilderList()
    builder.insurance = insurance.toBuilderList()
    builder.supportingInfo = supportingInfo.toBuilderList()
    builder.bodyStructure = bodyStructure.toBuilderList()
    builder.note = note.toBuilderList()
    builder.patientInstruction = patientInstruction.toBuilderList()
    builder.relevantHistory = relevantHistory.toBuilderList()
    return builder
  }

  /**
   * Additional details and instructions about how the services are to be delivered. For example, an
   * order for a urinary catheter may have an order detail for an external or indwelling catheter,
   * or an order for a bandage may require additional instructions specifying how the bandage should
   * be applied. Questions or additional information to be gathered from a patient may be included
   * here.
   */
  @Serializable(with = ServiceRequestOrderDetailSerializer::class)
  public data class OrderDetail(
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
     * Indicates the context of the order details by reference or code when the resource instance is
     * not available.
     *
     * parameterFocusReference is the most common choice type for identifying a specific item or a
     * related request. parameterFocusCanonical is used when a definitional resource (such as
     * DeviceDefinition or PlanDefinition) identifies the type of item.
     * parameterFocusCodeableConcept may be used when the item is identified by a coded value such
     * as a device type or medication code; its specificity is implementation dependent.
     */
    public val parameterFocus: ParameterFocus? = null,
    /** The parameter details for the service being requested. */
    public val parameter: List<Parameter>,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(parameter.toBuilderList())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.parameterFocus = parameterFocus
      return builder
    }

    /** The parameter details for the service being requested. */
    @Serializable(with = ServiceRequestOrderDetailParameterSerializer::class)
    public data class Parameter(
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
      /**
       * A value representing the additional detail or instructions for the order (e.g., catheter
       * insertion, body elevation, descriptive device configuration and/or setting instructions).
       */
      public val code: CodeableConcept,
      /**
       * Indicates a value for the order detail.
       *
       * CodeableConcept values are indented to express concepts that would normally be coded - when
       * a code is not available for a concept, CodeableConcept.text can be used. When the data is a
       * text or not a single identifiable concept, string should be used.
       */
      public val `value`: Value,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder =
          Builder(
            code.toBuilder(),
            `value`,
          )
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        return builder
      }

      public sealed interface Value : FhirChoice {
        public fun asQuantity(): Quantity? = this as? Quantity

        public fun asRatio(): Ratio? = this as? Ratio

        public fun asRange(): Range? = this as? Range

        public fun asBoolean(): Boolean? = this as? Boolean

        public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

        public fun asString(): String? = this as? String

        public fun asPeriod(): Period? = this as? Period

        public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

        public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Value

        public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

        public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

        public data class CodeableConcept(
          override val `value`: dev.ohs.fhir.model.CodeableConcept
        ) : Value

        public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

        public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

        public companion object {
          internal fun from(
            quantityValue: dev.ohs.fhir.model.Quantity?,
            ratioValue: dev.ohs.fhir.model.Ratio?,
            rangeValue: dev.ohs.fhir.model.Range?,
            booleanValue: dev.ohs.fhir.model.Boolean?,
            codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
            stringValue: dev.ohs.fhir.model.String?,
            periodValue: dev.ohs.fhir.model.Period?,
          ): Value? {
            if (quantityValue != null) return Quantity(quantityValue)
            if (ratioValue != null) return Ratio(ratioValue)
            if (rangeValue != null) return Range(rangeValue)
            if (booleanValue != null) return Boolean(booleanValue)
            if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
            if (stringValue != null) return String(stringValue)
            if (periodValue != null) return Period(periodValue)
            return null
          }
        }
      }

      public class Builder(
        /**
         * A value representing the additional detail or instructions for the order (e.g., catheter
         * insertion, body elevation, descriptive device configuration and/or setting instructions).
         */
        public var code: CodeableConcept.Builder,
        /**
         * Indicates a value for the order detail.
         *
         * CodeableConcept values are indented to express concepts that would normally be coded -
         * when a code is not available for a concept, CodeableConcept.text can be used. When the
         * data is a text or not a single identifiable concept, string should be used.
         */
        public var `value`: Value,
      ) : FhirBuilder {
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

        override fun build(): Parameter =
          Parameter(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            code = code.build(),
            `value` = `value`,
          )
      }
    }

    public sealed interface ParameterFocus : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asReference(): Reference? = this as? Reference

      public fun asCanonical(): Canonical? = this as? Canonical

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        ParameterFocus

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) :
        ParameterFocus

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) :
        ParameterFocus

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          referenceValue: dev.ohs.fhir.model.Reference?,
          canonicalValue: dev.ohs.fhir.model.Canonical?,
        ): ParameterFocus? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (referenceValue != null) return Reference(referenceValue)
          if (canonicalValue != null) return Canonical(canonicalValue)
          return null
        }
      }
    }

    public class Builder(
      /** The parameter details for the service being requested. */
      public var parameter: MutableList<Parameter.Builder>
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
       * Indicates the context of the order details by reference or code when the resource instance
       * is not available.
       *
       * parameterFocusReference is the most common choice type for identifying a specific item or a
       * related request. parameterFocusCanonical is used when a definitional resource (such as
       * DeviceDefinition or PlanDefinition) identifies the type of item.
       * parameterFocusCodeableConcept may be used when the item is identified by a coded value such
       * as a device type or medication code; its specificity is implementation dependent.
       */
      public var parameterFocus: ParameterFocus? = null

      override fun build(): OrderDetail =
        OrderDetail(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          parameterFocus = parameterFocus,
          parameter = parameter.buildList(),
        )
    }
  }

  /** Instructions in terms that are understood by the patient or consumer. */
  @Serializable(with = ServiceRequestPatientInstructionSerializer::class)
  public data class PatientInstruction(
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
    /** Instructions in terms that are understood by the patient or consumer. */
    public val instruction: Instruction? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.instruction = instruction
      return builder
    }

    public sealed interface Instruction : FhirChoice {
      public fun asMarkdown(): Markdown? = this as? Markdown

      public fun asReference(): Reference? = this as? Reference

      public data class Markdown(override val `value`: dev.ohs.fhir.model.Markdown) : Instruction

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Instruction

      public companion object {
        internal fun from(
          markdownValue: dev.ohs.fhir.model.Markdown?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Instruction? {
          if (markdownValue != null) return Markdown(markdownValue)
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

      /** Instructions in terms that are understood by the patient or consumer. */
      public var instruction: Instruction? = null

      override fun build(): PatientInstruction =
        PatientInstruction(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          instruction = instruction,
        )
    }
  }

  public sealed interface Quantity : FhirChoice {
    public fun asQuantity(): Quantity? = this as? Quantity

    public fun asRatio(): Ratio? = this as? Ratio

    public fun asRange(): Range? = this as? Range

    public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) :
      ServiceRequest.Quantity

    public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) :
      ServiceRequest.Quantity

    public data class Range(override val `value`: dev.ohs.fhir.model.Range) :
      ServiceRequest.Quantity

    public companion object {
      internal fun from(
        quantityValue: dev.ohs.fhir.model.Quantity?,
        ratioValue: dev.ohs.fhir.model.Ratio?,
        rangeValue: dev.ohs.fhir.model.Range?,
      ): ServiceRequest.Quantity? {
        if (quantityValue != null) return Quantity(quantityValue)
        if (ratioValue != null) return Ratio(ratioValue)
        if (rangeValue != null) return Range(rangeValue)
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
     * The status of the order.
     *
     * The status is generally fully in the control of the requester - they determine whether the
     * order is draft or active and, after it has been activated, competed, revoked or placed
     * on-hold. States relating to the activities of the performer are reflected on either the
     * corresponding event (see [Event Pattern](event.html) for general discussion) or using the
     * [Task](task.html) resource.
     */
    public var status: Enumeration<RequestStatus>,
    /**
     * Whether the request is a proposal, plan, an original order or a reflex order.
     *
     * This element is expected to be immutable. E.g. A 'proposal' instance should never change to
     * be a 'plan' instance or 'order' instance. Instead, a new instance 'basedOn' the prior
     * instance should be created with the new 'intent' value.
     *
     * One exception to this is that the granularity of ServiceRequest.intent is allowed to change.
     * For example, a ServiceRequest identified as an 'order' might later be clarified to be a
     * 'filler-order'. Or, in rarer cases (to meet recipient constraints), the reverse might also
     * occur.
     */
    public var intent: Enumeration<RequestIntent>,
    /**
     * On whom or what the service is to be performed. This is usually a human patient, but can also
     * be requested on animals, groups of humans or animals, devices such as dialysis machines, or
     * even locations (typically for environmental scans).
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
     * Identifiers assigned to this order instance by the orderer and/or the receiver and/or order
     * fulfiller.
     *
     * The identifier.type element is used to distinguish between the identifiers assigned by the
     * orderer (known as the 'Placer' in HL7 V2) and the producer of the observations in response to
     * the order (known as the 'Filler' in HL7 V2). For further discussion and examples see the
     * resource notes section below.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** Plan/proposal/order fulfilled by this request. */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /** The request takes the place of the referenced completed or terminated request(s). */
    public var replaces: MutableList<Reference.Builder> = mutableListOf()

    /**
     * A shared identifier common to all service requests that were authorized more or less
     * simultaneously by a single author, representing the composite or group identifier.
     *
     * Requests are linked either by a "basedOn" relationship (i.e. one request is fulfilling
     * another) or by having a common requisition. Requests that are part of the same requisition
     * are generally treated independently from the perspective of changing their state or
     * maintaining them after initial creation.
     */
    public var requisition: Identifier.Builder? = null

    /**
     * Provides reason why the service request status is what it is. The statusReason can be used to
     * explain the service request status.
     *
     * This is generally not present when the service request has a status of 'active' or
     * 'completed'. There is potential overlap between ServiceRequest.reason (why the service is
     * being requested) and ServiceRequest.statusReason (why the request is in its current status)
     * early in the performance of the request when the reason for the service request might
     * influence the initial status.
     */
    public var statusReason: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * A code that classifies the service for searching, sorting and display purposes (e.g.
     * "Surgical Procedure").
     *
     * There may be multiple axis of categorization depending on the context or use case for
     * retrieving or displaying the resource. The level of granularity is defined by the category
     * concepts in the value set.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Indicates how quickly the ServiceRequest should be addressed with respect to other requests.
     */
    public var priority: Enumeration<RequestPriority>? = null

    /**
     * Set this to true if the record is saying that the service/procedure should NOT be performed.
     *
     * In general, only the code and timeframe will be present, though occasional additional
     * qualifiers such as body site or even performer could be included to narrow the scope of the
     * prohibition. If the ServiceRequest.code and ServiceRequest.doNotPerform both contain
     * negation, that will reinforce prohibition and should not have a double negative
     * interpretation.
     */
    public var doNotPerform: Boolean.Builder? = null

    /**
     * A code or reference that identifies a particular service (i.e., procedure, diagnostic
     * investigation, or panel of investigations) that has been requested.
     *
     * Many laboratory and radiology procedure codes embed the specimen/organ system in the test
     * order name, for example, serum or serum/plasma glucose, or a chest x-ray. The specimen might
     * not be recorded separately from the test code. The PlanDefinition may be used when you want
     * to group multiple activities together (e.g., order set that are part of a plan).
     */
    public var code: CodeableReference.Builder? = null

    /**
     * Additional details and instructions about how the services are to be delivered. For example,
     * an order for a urinary catheter may have an order detail for an external or indwelling
     * catheter, or an order for a bandage may require additional instructions specifying how the
     * bandage should be applied. Questions or additional information to be gathered from a patient
     * may be included here.
     *
     * For existing information to support the delivery of the requested services, use the
     * supportingInformnation.element - e.g. to share information with the lab about a patient's
     * age, gender, or current medications.
     */
    public var orderDetail: MutableList<OrderDetail.Builder> = mutableListOf()

    /**
     * An amount of service being requested.
     *
     * The amount of service being requested can be a quantity (e.g., $1,500 for home modification
     * request), a ratio (e.g., 20 for a request of home visits to occur each month), or a range
     * (e.g., 8-10 for physiotherapy sessions).
     */
    public var quantity: Quantity? = null

    /**
     * The actual focus of a service request when it is not the subject of record representing
     * something or someone associated with the subject such as a spouse, parent, fetus, or donor.
     * The focus of a service request could also be an existing condition, an intervention, the
     * subject's diet, another service request on the subject, or a body structure such as tumor or
     * implanted device.
     */
    public var focus: MutableList<Reference.Builder> = mutableListOf()

    /**
     * An encounter that provides additional information about the healthcare context in which this
     * request is made.
     */
    public var encounter: Reference.Builder? = null

    /** The date/time at which the requested service should occur. */
    public var occurrence: Occurrence? = null

    /**
     * Indicates that the service (e.g., procedure, lab test) should be performed when needed
     * (Boolean option).
     */
    public var asNeeded: Boolean.Builder? = null

    /**
     * Indicates specific criteria that need to be met to perform the service (e.g., lab results or
     * symptoms).
     */
    public var asNeededFor: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** When the request transitioned to being actionable. */
    public var authoredOn: DateTime.Builder? = null

    /**
     * The individual who initiated the request and has responsibility for its activation.
     *
     * This not the dispatcher, but rather who is the authorizer. This element is not intended to
     * handle delegation which would generally be managed through the Provenance resource. The
     * requestor is expected to receive the provided results (if any) of the ServiceRequest. If
     * other additional recipients of results are required, use a
     * [CommunicationRequest](./communicationrequest.html) resource based on the ServiceRequest and
     * with the appropriate code in the `CommunicationRequest.category` element. Group is only
     * allowed in the circumstance where the group represents a family or a household, and should
     * not represent groups of Practitioners. In those instances it is preferable to use more
     * specific resources such as Organization.
     */
    public var requester: Reference.Builder? = null

    /**
     * Desired type of performer for doing the requested service.
     *
     * This is a role, not a participation type. In other words, does not describe the task but
     * describes the capacity. For example, “compounding pharmacy”, “psychiatrist” or “internal
     * referral”.
     */
    public var performerType: CodeableConcept.Builder? = null

    /**
     * The desired performer for doing the requested service. For example, the surgeon,
     * dermatopathologist, endoscopist, etc.
     *
     * If multiple performers are present, it is interpreted as a list of *alternative* performers
     * without any preference regardless of order. If order of preference is needed use the
     * [Performer order](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-request-performerOrder.html).
     * Use CareTeam to represent a group of performers (for example, Practitioner A *and*
     * Practitioner B). Group is only allowed in the circumstance where the group represents a
     * family or a household, and should not represent groups of Practitioners. In those instances
     * it is preferable to use more specific resources such as Organization, CareTeam, or
     * HealthcareService instead.
     */
    public var performer: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The preferred location(s) where the procedure should actually happen in coded or free text
     * form. E.g. at home or nursing day care center.
     */
    public var location: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * The reason or the indication for requesting the service (e.g., procedure, lab test).
     *
     * This element represents why the request is being made and may be used to decide how the
     * service will be performed, or even if it will be performed at all. To be as specific as
     * possible, a reference to *Observation* or *Condition* should be used if available. Use
     * `reason.concept.text` element if the data is free (uncoded) text as shown in the
     * [CT Scan example](servicerequest-example-di.html).
     */
    public var reason: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Insurance plans, coverage extensions, pre-authorizations and/or pre-determinations that may
     * be needed for delivering the requested service.
     */
    public var insurance: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Additional clinical information about the patient or specimen that may influence the services
     * or their interpretations. This information includes diagnosis, clinical findings and other
     * observations. In laboratory ordering these are typically referred to as 'ask at order entry
     * questions (AOEs).' This includes observations explicitly requested by the producer (filler)
     * to provide context or supporting information needed to complete the order. For example,
     * reporting the amount of inspired oxygen for blood gas measurements.
     *
     * To represent information about how the services are to be delivered, use the orderDetail
     * element.
     */
    public var supportingInfo: MutableList<CodeableReference.Builder> = mutableListOf()

    /** Anatomic location where the procedure should be performed. This is the target site. */
    public var bodyStructure: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Any other notes and comments made about the service request. For example, internal billing
     * notes.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /** Instructions in terms that are understood by the patient or consumer. */
    public var patientInstruction: MutableList<PatientInstruction.Builder> = mutableListOf()

    /**
     * Key events in the history of the request.
     *
     * This might not include provenances for all versions of the request – only those deemed
     * “relevant” or important. This SHALL NOT include the Provenance associated with this current
     * version of the resource. (If that provenance is deemed to be a “relevant” change, it will
     * need to be added as part of a later update. Until then, it can be queried directly as the
     * Provenance that points to this version using _revinclude All Provenances should have some
     * historical version of this Request as their subject.
     */
    public var relevantHistory: MutableList<Reference.Builder> = mutableListOf()

    override fun build(): ServiceRequest =
      ServiceRequest(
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
        requisition = requisition?.build(),
        status = status,
        statusReason = statusReason.buildList(),
        intent = intent,
        category = category.buildList(),
        priority = priority,
        doNotPerform = doNotPerform?.build(),
        code = code?.build(),
        orderDetail = orderDetail.buildList(),
        quantity = quantity,
        subject = subject.build(),
        focus = focus.buildList(),
        encounter = encounter?.build(),
        occurrence = occurrence,
        asNeeded = asNeeded?.build(),
        asNeededFor = asNeededFor.buildList(),
        authoredOn = authoredOn?.build(),
        requester = requester?.build(),
        performerType = performerType?.build(),
        performer = performer.buildList(),
        location = location.buildList(),
        reason = reason.buildList(),
        insurance = insurance.buildList(),
        supportingInfo = supportingInfo.buildList(),
        bodyStructure = bodyStructure.buildList(),
        note = note.buildList(),
        patientInstruction = patientInstruction.buildList(),
        relevantHistory = relevantHistory.buildList(),
      )
  }
}
