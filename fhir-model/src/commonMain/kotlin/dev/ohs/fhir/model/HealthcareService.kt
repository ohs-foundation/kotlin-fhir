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

import dev.ohs.fhir.model.serializers.HealthcareServiceEligibilitySerializer
import dev.ohs.fhir.model.serializers.HealthcareServiceSerializer
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The details of a healthcare service available at a location or in a catalog. In the case where
 * there is a hierarchy of services (for example, Lab -> Pathology -> Wound Cultures), this can be
 * represented using a set of linked HealthcareServices.
 */
@Serializable(with = HealthcareServiceSerializer::class)
@SerialName("HealthcareService")
public data class HealthcareService(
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
  /** External identifiers for this item. */
  public val identifier: List<Identifier> = listOf(),
  /**
   * This flag is used to mark the record to not be used. This is not used when a center is closed
   * for maintenance, or for holidays, the notAvailable period is to be used for this.
   *
   * This element is labeled as a modifier because it may be used to mark that the resource was
   * created in error.
   */
  public val active: Boolean? = null,
  /**
   * The organization that provides this healthcare service.
   *
   * This property is recommended to be the same as the Location's managingOrganization, and if not
   * provided should be interpreted as such. If the Location does not have a managing Organization,
   * then this property should be populated.
   */
  public val providedBy: Reference? = null,
  /**
   * When the HealthcareService is representing a specific, schedulable service, the availableIn
   * property can refer to a generic service.
   *
   * For example, if there is a generic Radiology service that offers CT Scans, MRIs, etc. You could
   * have HealthcareService resources for the CT Scans and MRIs, which have an offeredIn reference
   * to the Radiology HealthcareService.
   */
  public val offeredIn: List<Reference> = listOf(),
  /**
   * Identifies the broad category of service being performed or delivered.
   *
   * Selecting a Service Category then determines the list of relevant service types that can be
   * selected in the primary service type.
   */
  public val category: List<CodeableConcept> = listOf(),
  /** The specific type of service that may be delivered or performed. */
  public val type: List<CodeableConcept> = listOf(),
  /**
   * Collection of specialties handled by the Healthcare service. This is more of a medical term.
   */
  public val specialty: List<CodeableConcept> = listOf(),
  /** The location(s) where this healthcare service may be provided. */
  public val location: List<Reference> = listOf(),
  /** Further description of the service as it would be presented to a consumer while searching. */
  public val name: String? = null,
  /**
   * Any additional description of the service and/or any specific issues not covered by the other
   * attributes, which can be displayed as further detail under the serviceName.
   *
   * Would expect that a user would not see this information on a search results, and it would only
   * be available when viewing the complete details of the service.
   */
  public val comment: Markdown? = null,
  /** Extra details about the service that can't be placed in the other fields. */
  public val extraDetails: Markdown? = null,
  /**
   * If there is a photo/symbol associated with this HealthcareService, it may be included here to
   * facilitate quick identification of the service in a list.
   */
  public val photo: Attachment? = null,
  /**
   * The contact details of communication devices available relevant to the specific
   * HealthcareService. This can include addresses, phone numbers, fax numbers, mobile numbers,
   * email addresses and web sites.
   *
   * The address/telecom use code 'home' are not to be used. Note that these contacts are not the
   * contact details of people who provide the service (that would be through PractitionerRole),
   * these are official contacts for the HealthcareService itself for specific purposes. E.g.
   * Mailing Addresses, Billing Addresses, Contact numbers for Booking or Billing Enquiries, general
   * web address, web address for online bookings etc.
   *
   * If this is empty (or the type of interest is empty), refer to the location's contacts.
   */
  public val contact: List<ExtendedContactDetail> = listOf(),
  /**
   * The location(s) that this service is available to (not where the service is provided).
   *
   * The locations referenced by the coverage area can include both specific locations, including
   * areas, and also conceptual domains too (mode = kind), such as a physical area (tri-state area)
   * and some other attribute (covered by Example Care Organization). These types of Locations are
   * often not managed by any specific organization. This could also include generic locations such
   * as "in-home".
   */
  public val coverageArea: List<Reference> = listOf(),
  /**
   * The code(s) that detail the conditions under which the healthcare service is available/offered.
   *
   * The provision means being commissioned by, contractually obliged or financially sourced. Types
   * of costings that may apply to this healthcare service, such if the service may be available for
   * free, some discounts available, or fees apply.
   */
  public val serviceProvisionCode: List<CodeableConcept> = listOf(),
  /**
   * Does this service have specific eligibility requirements that need to be met in order to use
   * the service?
   */
  public val eligibility: List<Eligibility> = listOf(),
  /**
   * Programs that this service is applicable to.
   *
   * Programs are often defined externally to an Organization, commonly by governments; e.g. Home
   * and Community Care Programs, Homeless Program, ….
   */
  public val program: List<CodeableConcept> = listOf(),
  /**
   * Collection of characteristics (attributes).
   *
   * These could be such things as is wheelchair accessible.
   */
  public val characteristic: List<CodeableConcept> = listOf(),
  /**
   * Some services are specifically made available in multiple languages, this property permits a
   * directory to declare the languages this is offered in. Typically this is only provided where a
   * service operates in communities with mixed languages used.
   *
   * When using this property it indicates that the service is available with this language, it is
   * not derived from the practitioners, and not all are required to use this language, just that
   * this language is available while scheduling.
   */
  public val communication: List<CodeableConcept> = listOf(),
  /**
   * Ways that the service accepts referrals, if this is not provided then it is implied that no
   * referral is required.
   */
  public val referralMethod: List<CodeableConcept> = listOf(),
  /**
   * Indicates whether or not a prospective consumer will require a referral for a particular
   * service at a site to be provided by the Organization.
   *
   * If more than just a general referral is required then you can combine this with the eligibility
   * property to specify additional requirements, such as using the sample code
   * `specialist-referral-required` or other textual details provided in the eligibility comment.
   */
  public val referralRequired: Boolean? = null,
  /**
   * Indicates whether or not a prospective consumer will require an appointment for a particular
   * service at a site to be provided by the Organization.
   */
  public val appointmentRequired: Boolean? = null,
  /**
   * A collection of times that the healthcare service is available.
   *
   * More detailed availability information may be provided in associated Schedule/Slot resources.
   *
   * Systems may choose to render availability differently than it is exchanged on the interface.
   * For example, rather than "Mon, Tue, Wed, Thur, Fri from 9am-12am; Mon, Tue, Wed, Thur, Fri from
   * 1pm-5pm" as would be implied by two availableTime repetitions, an application could render this
   * information as "Mon-Fri 9-12am and 1-5pm".
   *
   * The NotAvailableTime(s) included indicate the general days/periods where the service is not
   * available (for things such as public holidays).
   */
  public val availability: Availability? = null,
  /**
   * Technical endpoints providing access to services operated for the specific healthcare services
   * defined at this resource.
   */
  public val endpoint: List<Reference> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.identifier = identifier.toBuilderList()
    builder.active = active?.toBuilder()
    builder.providedBy = providedBy?.toBuilder()
    builder.offeredIn = offeredIn.toBuilderList()
    builder.category = category.toBuilderList()
    builder.type = type.toBuilderList()
    builder.specialty = specialty.toBuilderList()
    builder.location = location.toBuilderList()
    builder.name = name?.toBuilder()
    builder.comment = comment?.toBuilder()
    builder.extraDetails = extraDetails?.toBuilder()
    builder.photo = photo?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.coverageArea = coverageArea.toBuilderList()
    builder.serviceProvisionCode = serviceProvisionCode.toBuilderList()
    builder.eligibility = eligibility.toBuilderList()
    builder.program = program.toBuilderList()
    builder.characteristic = characteristic.toBuilderList()
    builder.communication = communication.toBuilderList()
    builder.referralMethod = referralMethod.toBuilderList()
    builder.referralRequired = referralRequired?.toBuilder()
    builder.appointmentRequired = appointmentRequired?.toBuilder()
    builder.availability = availability?.toBuilder()
    builder.endpoint = endpoint.toBuilderList()
    return builder
  }

  /**
   * Does this service have specific eligibility requirements that need to be met in order to use
   * the service?
   */
  @Serializable(with = HealthcareServiceEligibilitySerializer::class)
  public data class Eligibility(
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
    /** Coded value for the eligibility. */
    public val code: CodeableConcept? = null,
    /**
     * Sometimes an eligibility code requires additional data to calculate the eligibility rules.
     *
     * The example binding could utilize the value where the eligibility code is not sufficient
     * alone.
     *
     * pediatric-patients (with value age range) existing-patients (bool value) new-patients (bool
     * value) low-income-patients (maybe codeableconcept for ranges) uninsured-patients (bool value)
     * renal-patients (e.g., for dialysis services) speciailist-referral-required (value
     * codeableconcept for type of referral) assessment-required (bool/codeableconcept value)
     */
    public val `value`: Value? = null,
    /**
     * Describes the eligibility conditions for the service.
     *
     * The description of service eligibility should, in general, not exceed one or two paragraphs.
     * It should be sufficient for a prospective consumer to determine if they are likely to be
     * eligible or not. Where eligibility requirements and conditions are complex, it may simply be
     * noted that an eligibility assessment is required. Where eligibility is determined by an
     * outside source, such as an Act of Parliament, this should be noted, preferably with a
     * reference to a commonly available copy of the source document such as a web page.
     */
    public val comment: Markdown? = null,
    /** The period that this eligibility rule is a requirement for this service. */
    public val period: Period? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.code = code?.toBuilder()
      builder.`value` = `value`
      builder.comment = comment?.toBuilder()
      builder.period = period?.toBuilder()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asReference(): Reference? = this as? Reference

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Value? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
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

      /** Coded value for the eligibility. */
      public var code: CodeableConcept.Builder? = null

      /**
       * Sometimes an eligibility code requires additional data to calculate the eligibility rules.
       *
       * The example binding could utilize the value where the eligibility code is not sufficient
       * alone.
       *
       * pediatric-patients (with value age range) existing-patients (bool value) new-patients (bool
       * value) low-income-patients (maybe codeableconcept for ranges) uninsured-patients (bool
       * value) renal-patients (e.g., for dialysis services) speciailist-referral-required (value
       * codeableconcept for type of referral) assessment-required (bool/codeableconcept value)
       */
      public var `value`: Value? = null

      /**
       * Describes the eligibility conditions for the service.
       *
       * The description of service eligibility should, in general, not exceed one or two
       * paragraphs. It should be sufficient for a prospective consumer to determine if they are
       * likely to be eligible or not. Where eligibility requirements and conditions are complex, it
       * may simply be noted that an eligibility assessment is required. Where eligibility is
       * determined by an outside source, such as an Act of Parliament, this should be noted,
       * preferably with a reference to a commonly available copy of the source document such as a
       * web page.
       */
      public var comment: Markdown.Builder? = null

      /** The period that this eligibility rule is a requirement for this service. */
      public var period: Period.Builder? = null

      override fun build(): Eligibility =
        Eligibility(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code?.build(),
          `value` = `value`,
          comment = comment?.build(),
          period = period?.build(),
        )
    }
  }

  public class Builder() : DomainResource.Builder() {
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

    /** External identifiers for this item. */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * This flag is used to mark the record to not be used. This is not used when a center is closed
     * for maintenance, or for holidays, the notAvailable period is to be used for this.
     *
     * This element is labeled as a modifier because it may be used to mark that the resource was
     * created in error.
     */
    public var active: Boolean.Builder? = null

    /**
     * The organization that provides this healthcare service.
     *
     * This property is recommended to be the same as the Location's managingOrganization, and if
     * not provided should be interpreted as such. If the Location does not have a managing
     * Organization, then this property should be populated.
     */
    public var providedBy: Reference.Builder? = null

    /**
     * When the HealthcareService is representing a specific, schedulable service, the availableIn
     * property can refer to a generic service.
     *
     * For example, if there is a generic Radiology service that offers CT Scans, MRIs, etc. You
     * could have HealthcareService resources for the CT Scans and MRIs, which have an offeredIn
     * reference to the Radiology HealthcareService.
     */
    public var offeredIn: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Identifies the broad category of service being performed or delivered.
     *
     * Selecting a Service Category then determines the list of relevant service types that can be
     * selected in the primary service type.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** The specific type of service that may be delivered or performed. */
    public var type: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Collection of specialties handled by the Healthcare service. This is more of a medical term.
     */
    public var specialty: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** The location(s) where this healthcare service may be provided. */
    public var location: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Further description of the service as it would be presented to a consumer while searching.
     */
    public var name: String.Builder? = null

    /**
     * Any additional description of the service and/or any specific issues not covered by the other
     * attributes, which can be displayed as further detail under the serviceName.
     *
     * Would expect that a user would not see this information on a search results, and it would
     * only be available when viewing the complete details of the service.
     */
    public var comment: Markdown.Builder? = null

    /** Extra details about the service that can't be placed in the other fields. */
    public var extraDetails: Markdown.Builder? = null

    /**
     * If there is a photo/symbol associated with this HealthcareService, it may be included here to
     * facilitate quick identification of the service in a list.
     */
    public var photo: Attachment.Builder? = null

    /**
     * The contact details of communication devices available relevant to the specific
     * HealthcareService. This can include addresses, phone numbers, fax numbers, mobile numbers,
     * email addresses and web sites.
     *
     * The address/telecom use code 'home' are not to be used. Note that these contacts are not the
     * contact details of people who provide the service (that would be through PractitionerRole),
     * these are official contacts for the HealthcareService itself for specific purposes. E.g.
     * Mailing Addresses, Billing Addresses, Contact numbers for Booking or Billing Enquiries,
     * general web address, web address for online bookings etc.
     *
     * If this is empty (or the type of interest is empty), refer to the location's contacts.
     */
    public var contact: MutableList<ExtendedContactDetail.Builder> = mutableListOf()

    /**
     * The location(s) that this service is available to (not where the service is provided).
     *
     * The locations referenced by the coverage area can include both specific locations, including
     * areas, and also conceptual domains too (mode = kind), such as a physical area (tri-state
     * area) and some other attribute (covered by Example Care Organization). These types of
     * Locations are often not managed by any specific organization. This could also include generic
     * locations such as "in-home".
     */
    public var coverageArea: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The code(s) that detail the conditions under which the healthcare service is
     * available/offered.
     *
     * The provision means being commissioned by, contractually obliged or financially sourced.
     * Types of costings that may apply to this healthcare service, such if the service may be
     * available for free, some discounts available, or fees apply.
     */
    public var serviceProvisionCode: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Does this service have specific eligibility requirements that need to be met in order to use
     * the service?
     */
    public var eligibility: MutableList<Eligibility.Builder> = mutableListOf()

    /**
     * Programs that this service is applicable to.
     *
     * Programs are often defined externally to an Organization, commonly by governments; e.g. Home
     * and Community Care Programs, Homeless Program, ….
     */
    public var program: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Collection of characteristics (attributes).
     *
     * These could be such things as is wheelchair accessible.
     */
    public var characteristic: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Some services are specifically made available in multiple languages, this property permits a
     * directory to declare the languages this is offered in. Typically this is only provided where
     * a service operates in communities with mixed languages used.
     *
     * When using this property it indicates that the service is available with this language, it is
     * not derived from the practitioners, and not all are required to use this language, just that
     * this language is available while scheduling.
     */
    public var communication: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Ways that the service accepts referrals, if this is not provided then it is implied that no
     * referral is required.
     */
    public var referralMethod: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Indicates whether or not a prospective consumer will require a referral for a particular
     * service at a site to be provided by the Organization.
     *
     * If more than just a general referral is required then you can combine this with the
     * eligibility property to specify additional requirements, such as using the sample code
     * `specialist-referral-required` or other textual details provided in the eligibility comment.
     */
    public var referralRequired: Boolean.Builder? = null

    /**
     * Indicates whether or not a prospective consumer will require an appointment for a particular
     * service at a site to be provided by the Organization.
     */
    public var appointmentRequired: Boolean.Builder? = null

    /**
     * A collection of times that the healthcare service is available.
     *
     * More detailed availability information may be provided in associated Schedule/Slot resources.
     *
     * Systems may choose to render availability differently than it is exchanged on the interface.
     * For example, rather than "Mon, Tue, Wed, Thur, Fri from 9am-12am; Mon, Tue, Wed, Thur, Fri
     * from 1pm-5pm" as would be implied by two availableTime repetitions, an application could
     * render this information as "Mon-Fri 9-12am and 1-5pm".
     *
     * The NotAvailableTime(s) included indicate the general days/periods where the service is not
     * available (for things such as public holidays).
     */
    public var availability: Availability.Builder? = null

    /**
     * Technical endpoints providing access to services operated for the specific healthcare
     * services defined at this resource.
     */
    public var endpoint: MutableList<Reference.Builder> = mutableListOf()

    override fun build(): HealthcareService =
      HealthcareService(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        active = active?.build(),
        providedBy = providedBy?.build(),
        offeredIn = offeredIn.buildList(),
        category = category.buildList(),
        type = type.buildList(),
        specialty = specialty.buildList(),
        location = location.buildList(),
        name = name?.build(),
        comment = comment?.build(),
        extraDetails = extraDetails?.build(),
        photo = photo?.build(),
        contact = contact.buildList(),
        coverageArea = coverageArea.buildList(),
        serviceProvisionCode = serviceProvisionCode.buildList(),
        eligibility = eligibility.buildList(),
        program = program.buildList(),
        characteristic = characteristic.buildList(),
        communication = communication.buildList(),
        referralMethod = referralMethod.buildList(),
        referralRequired = referralRequired?.build(),
        appointmentRequired = appointmentRequired?.build(),
        availability = availability?.build(),
        endpoint = endpoint.buildList(),
      )
  }
}
