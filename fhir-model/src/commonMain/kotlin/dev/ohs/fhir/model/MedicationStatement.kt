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

import dev.ohs.fhir.model.serializers.MedicationStatementAdherenceSerializer
import dev.ohs.fhir.model.serializers.MedicationStatementSerializer
import dev.ohs.fhir.model.terminologies.MedicationStatementStatusCodes
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A record of a medication consumed by a patient. A MedicationStatement may indicate that the
 * patient may be taking the medication now or has taken the medication in the past or will be
 * taking the medication in the future. The source of this information can be the patient, patient
 * representative (e.g., spouse, significant other, family member, caregiver), or a clinician. A
 * common scenario where this information is captured is during the history taking process during a
 * patient encounter or stay. The medication information may come from sources such as the patient's
 * memory, from a prescription bottle, or from a list of medications the patient, clinician or other
 * party maintains. The primary difference between a MedicationStatement and a
 * MedicationAdministration is that the medication administration has complete administration
 * information and is based on actual administration information from the person who administered
 * the medication. A MedicationStatement is often, if not always, less specific. There is no
 * required date/time when the medication was administered, in fact we only know that a source has
 * reported the patient is taking this medication, where details such as time, quantity, or rate or
 * even medication product may be incomplete or missing or less precise. As stated earlier, the
 * MedicationStatement information may come from the patient's memory, from a prescription bottle or
 * from a list of medications the patient, clinician or other party. MedicationAdministration is
 * more formal and is not missing detailed information.
 */
@Serializable(with = MedicationStatementSerializer::class)
@SerialName("MedicationStatement")
public data class MedicationStatement(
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
   * Identifiers associated with this Medication Statement that are defined by business processes
   * and/or used to refer to it when a direct URL reference to the resource itself is not
   * appropriate. They are business identifiers assigned to this resource by the performer or other
   * systems and remain constant as the resource is updated and propagates from server to server.
   *
   * This is a business identifier, not a resource identifier.
   */
  public val identifier: List<Identifier> = listOf(),
  /** A larger event of which this particular MedicationStatement is a component or step. */
  public val partOf: List<Reference> = listOf(),
  /**
   * A code representing the status of recording the medication statement.
   *
   * This status concerns just the recording of the medication statement.
   * MedicationStatement.adherence should be used for indicating a patient's adherence to the
   * information in this resource. Note, the statuses are different than in previous releases for
   * MedicationStatement or MedicationStatement.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid.
   */
  public val status: Enumeration<MedicationStatementStatusCodes>,
  /**
   * Type of medication statement.
   *
   * The committee will revisit these codes, expecting to use a codesystem from
   * [terminology.hl7.org](http://terminology.hl7.org).
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * Identifies the medication taken (or not taken). This is either a link to a resource
   * representing the details of the medication or a simple attribute carrying a code that
   * identifies the medication from a known list of medications.
   *
   * If only a code is specified, then it should be a code for a product. If more information is
   * required, then the use of the medication resource is recommended. For example, if dose form or
   * lot number are required, this is done using a reference to a Medication resource. In cases
   * where the statement is for 'no known medications', this element can contain a code indicating
   * that situation.
   */
  public val medication: CodeableReference,
  /** The person, animal or group who is/was taking the medication. */
  public val subject: Reference,
  /** The encounter that establishes the context for this MedicationStatement. */
  public val encounter: Reference? = null,
  /**
   * The interval of time during which it is being asserted that the patient is/was/will be taking
   * the medication (or was not taking, when the MedicationStatement.adherence element is Not
   * Taking).
   *
   * This attribute reflects the period over which the patient consumed the medication and is
   * expected to be populated on the majority of Medication Statements. If the medication is still
   * being taken and is expected to continue indefinitely at the time the usage is recorded, the
   * "end" date will be omitted. If the end date is known, then it is included as the "end date".
   * The date/time attribute supports a variety of dates - year, year/month and exact date. If
   * something more than this is required, this should be conveyed as text.
   */
  public val effective: Effective? = null,
  /** The date when the Medication Statement was asserted by the information source. */
  public val dateAsserted: DateTime? = null,
  /**
   * The individual, organization, or device that created the statement and has responsibility for
   * its content.
   */
  public val author: Reference? = null,
  /**
   * The person or organization that provided the information about the taking of this medication.
   * Note: Use derivedFrom when a MedicationStatement is derived from other resources, e.g. Claim or
   * MedicationRequest.
   */
  public val informationSource: List<Reference> = listOf(),
  /**
   * Allows linking the MedicationStatement to the underlying MedicationRequest, or to other
   * information that supports or is used to derive the MedicationStatement.
   *
   * Likely references would be to MedicationRequest, MedicationDispense, Claim, Observation or
   * QuestionnaireAnswers. The most common use cases for deriving a MedicationStatement comes from
   * creating a MedicationStatement from a MedicationRequest or from a lab observation or a claim.
   * it should be noted that the amount of information that is available varies from the type
   * resource that you derive the MedicationStatement from.
   */
  public val derivedFrom: List<Reference> = listOf(),
  /**
   * The concept(s), Condition(s) or observation(s) that lead to the medication being taken (or not
   * taken).
   *
   * This could be a diagnosis code. If a full condition record exists or additional detail is
   * needed, use reasonForUseReference.
   */
  public val reason: List<CodeableReference> = listOf(),
  /**
   * Provides extra information about the Medication Statement that is not conveyed by the other
   * attributes.
   */
  public val note: List<Annotation> = listOf(),
  /**
   * Link to information that is relevant to a medication statement, for example, illicit drug use,
   * gestational age, etc. This is normally not the actual indication for the medication being
   * used - that indication would be represented with .reason.
   */
  public val relatedClinicalInformation: List<Reference> = listOf(),
  /**
   * Indicates how the medication is/was or should be taken by the patient.
   *
   * The dates included in the dosage on a Medication Statement reflect the dates for a given dose.
   * For example, "from November 1, 2016 to November 3, 2016, take one tablet daily and from
   * November 4, 2016 to November 7, 2016, take two tablets daily." It is expected that this
   * specificity may only be populated where the patient brings in their labeled container or where
   * the Medication Statement is derived from a MedicationRequest.
   */
  public val dosage: DosageDetails? = null,
  /**
   * Indicates whether the medication is or is not being consumed or administered.
   *
   * This element can be used to indicate whether a patient is following a course of treatment as
   * instructed/prescribed or whether they are taking medications of their own volition. It can also
   * be used to indicate that a patient is not taking a medication, either because they were told
   * not to or because they decided on their own.
   */
  public val adherence: Adherence? = null,
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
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
    builder.partOf = partOf.toBuilderList()
    builder.category = category.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.effective = effective
    builder.dateAsserted = dateAsserted?.toBuilder()
    builder.author = author?.toBuilder()
    builder.informationSource = informationSource.toBuilderList()
    builder.derivedFrom = derivedFrom.toBuilderList()
    builder.reason = reason.toBuilderList()
    builder.note = note.toBuilderList()
    builder.relatedClinicalInformation = relatedClinicalInformation.toBuilderList()
    builder.dosage = dosage?.toBuilder()
    builder.adherence = adherence?.toBuilder()
    return builder
  }

  /** Indicates whether the medication is or is not being consumed or administered. */
  @Serializable(with = MedicationStatementAdherenceSerializer::class)
  public data class Adherence(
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
    /** Type of the adherence for the medication. */
    public val code: CodeableConcept,
    /**
     * Captures the reason for the current use or adherence of a medication.
     *
     * This is generally only used for "exception" statuses such as "entered-in-error". The reason
     * for performing the event at all is captured in reasonCode, not here.
     */
    public val reason: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(code.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.reason = reason?.toBuilder()
      return builder
    }

    public class Builder(
      /** Type of the adherence for the medication. */
      public var code: CodeableConcept.Builder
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
       * Captures the reason for the current use or adherence of a medication.
       *
       * This is generally only used for "exception" statuses such as "entered-in-error". The reason
       * for performing the event at all is captured in reasonCode, not here.
       */
      public var reason: CodeableConcept.Builder? = null

      override fun build(): Adherence =
        Adherence(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.build(),
          reason = reason?.build(),
        )
    }
  }

  public sealed interface Effective : FhirChoice {
    public fun asDateTime(): DateTime? = this as? DateTime

    public fun asPeriod(): Period? = this as? Period

    public fun asTiming(): Timing? = this as? Timing

    public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Effective

    public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Effective

    public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) : Effective

    public companion object {
      internal fun from(
        dateTimeValue: dev.ohs.fhir.model.DateTime?,
        periodValue: dev.ohs.fhir.model.Period?,
        timingValue: dev.ohs.fhir.model.Timing?,
      ): Effective? {
        if (dateTimeValue != null) return DateTime(dateTimeValue)
        if (periodValue != null) return Period(periodValue)
        if (timingValue != null) return Timing(timingValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * A code representing the status of recording the medication statement.
     *
     * This status concerns just the recording of the medication statement.
     * MedicationStatement.adherence should be used for indicating a patient's adherence to the
     * information in this resource. Note, the statuses are different than in previous releases for
     * MedicationStatement or MedicationStatement.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid.
     */
    public var status: Enumeration<MedicationStatementStatusCodes>,
    /**
     * Identifies the medication taken (or not taken). This is either a link to a resource
     * representing the details of the medication or a simple attribute carrying a code that
     * identifies the medication from a known list of medications.
     *
     * If only a code is specified, then it should be a code for a product. If more information is
     * required, then the use of the medication resource is recommended. For example, if dose form
     * or lot number are required, this is done using a reference to a Medication resource. In cases
     * where the statement is for 'no known medications', this element can contain a code indicating
     * that situation.
     */
    public var medication: CodeableReference.Builder,
    /** The person, animal or group who is/was taking the medication. */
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
     * Identifiers associated with this Medication Statement that are defined by business processes
     * and/or used to refer to it when a direct URL reference to the resource itself is not
     * appropriate. They are business identifiers assigned to this resource by the performer or
     * other systems and remain constant as the resource is updated and propagates from server to
     * server.
     *
     * This is a business identifier, not a resource identifier.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** A larger event of which this particular MedicationStatement is a component or step. */
    public var partOf: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Type of medication statement.
     *
     * The committee will revisit these codes, expecting to use a codesystem from
     * [terminology.hl7.org](http://terminology.hl7.org).
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** The encounter that establishes the context for this MedicationStatement. */
    public var encounter: Reference.Builder? = null

    /**
     * The interval of time during which it is being asserted that the patient is/was/will be taking
     * the medication (or was not taking, when the MedicationStatement.adherence element is Not
     * Taking).
     *
     * This attribute reflects the period over which the patient consumed the medication and is
     * expected to be populated on the majority of Medication Statements. If the medication is still
     * being taken and is expected to continue indefinitely at the time the usage is recorded, the
     * "end" date will be omitted. If the end date is known, then it is included as the "end date".
     * The date/time attribute supports a variety of dates - year, year/month and exact date. If
     * something more than this is required, this should be conveyed as text.
     */
    public var effective: Effective? = null

    /** The date when the Medication Statement was asserted by the information source. */
    public var dateAsserted: DateTime.Builder? = null

    /**
     * The individual, organization, or device that created the statement and has responsibility for
     * its content.
     */
    public var author: Reference.Builder? = null

    /**
     * The person or organization that provided the information about the taking of this medication.
     * Note: Use derivedFrom when a MedicationStatement is derived from other resources, e.g. Claim
     * or MedicationRequest.
     */
    public var informationSource: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Allows linking the MedicationStatement to the underlying MedicationRequest, or to other
     * information that supports or is used to derive the MedicationStatement.
     *
     * Likely references would be to MedicationRequest, MedicationDispense, Claim, Observation or
     * QuestionnaireAnswers. The most common use cases for deriving a MedicationStatement comes from
     * creating a MedicationStatement from a MedicationRequest or from a lab observation or a claim.
     * it should be noted that the amount of information that is available varies from the type
     * resource that you derive the MedicationStatement from.
     */
    public var derivedFrom: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The concept(s), Condition(s) or observation(s) that lead to the medication being taken (or
     * not taken).
     *
     * This could be a diagnosis code. If a full condition record exists or additional detail is
     * needed, use reasonForUseReference.
     */
    public var reason: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Provides extra information about the Medication Statement that is not conveyed by the other
     * attributes.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * Link to information that is relevant to a medication statement, for example, illicit drug
     * use, gestational age, etc. This is normally not the actual indication for the medication
     * being used - that indication would be represented with .reason.
     */
    public var relatedClinicalInformation: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Indicates how the medication is/was or should be taken by the patient.
     *
     * The dates included in the dosage on a Medication Statement reflect the dates for a given
     * dose. For example, "from November 1, 2016 to November 3, 2016, take one tablet daily and from
     * November 4, 2016 to November 7, 2016, take two tablets daily." It is expected that this
     * specificity may only be populated where the patient brings in their labeled container or
     * where the Medication Statement is derived from a MedicationRequest.
     */
    public var dosage: DosageDetails.Builder? = null

    /**
     * Indicates whether the medication is or is not being consumed or administered.
     *
     * This element can be used to indicate whether a patient is following a course of treatment as
     * instructed/prescribed or whether they are taking medications of their own volition. It can
     * also be used to indicate that a patient is not taking a medication, either because they were
     * told not to or because they decided on their own.
     */
    public var adherence: Adherence.Builder? = null

    override fun build(): MedicationStatement =
      MedicationStatement(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        partOf = partOf.buildList(),
        status = status,
        category = category.buildList(),
        medication = medication.build(),
        subject = subject.build(),
        encounter = encounter?.build(),
        effective = effective,
        dateAsserted = dateAsserted?.build(),
        author = author?.build(),
        informationSource = informationSource.buildList(),
        derivedFrom = derivedFrom.buildList(),
        reason = reason.buildList(),
        note = note.buildList(),
        relatedClinicalInformation = relatedClinicalInformation.buildList(),
        dosage = dosage?.build(),
        adherence = adherence?.build(),
      )
  }
}
