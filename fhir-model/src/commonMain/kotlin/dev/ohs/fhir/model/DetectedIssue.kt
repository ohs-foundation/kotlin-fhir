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

import dev.ohs.fhir.model.serializers.DetectedIssueEvidenceSerializer
import dev.ohs.fhir.model.serializers.DetectedIssueMitigationSerializer
import dev.ohs.fhir.model.serializers.DetectedIssueSerializer
import dev.ohs.fhir.model.terminologies.DetectedIssueStatus
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Indicates an actual or potential clinical issue with or between one or more active or proposed
 * clinical actions for a patient; e.g. Drug-drug interaction, Ineffective treatment frequency,
 * Procedure-condition conflict, gaps in care, etc.
 */
@Serializable(with = DetectedIssueSerializer::class)
@SerialName("DetectedIssue")
public data class DetectedIssue(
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
   * Business identifiers assigned to this detected issue by the performer and/or other systems.
   * These identifiers remain constant as the resource is updated and propagates from server to
   * server.
   *
   * Note: This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices may occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types. For example, multiple Patient and a Person resource instance might share the
   * same social insurance number.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The current state of the detected issue.
   *
   * A nominal state-transition diagram can be found in the (Event pattern documentation
   *
   * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
   * when the authoring system is not sure what the current status is. Processing error is used to
   * indicate that an error occurred attempting to evaluate a detected issue. For example, a
   * DetectedIssue with a code of drug-drug interaction could have a status of processing-error to
   * indicate that an error was encountered attempting to determine whether there was a drug-drug
   * interaction.
   */
  public val status: Enumeration<DetectedIssueStatus>,
  /**
   * Partitions the detected issue into one or more categories that can be used to filter searching,
   * to govern access control and/or to guide system behavior.
   *
   * Categorization might be done automatically (inferred by code) or manually by user assertion.
   * The absence of a category may limit the ability to determine when the element should be
   * handled, so strong consideration should be given to how systems will be able to determine
   * category values for legacy data and how data that cannot be categorized will be handled. As
   * well, some categories might not be mutually exclusive, so systems should prepare for multiple
   * declared categories - even within a single category 'axis'. In general, there should not be a
   * 'strong' binding ('required' or 'extensible') on the category element overall. Instead, the
   * element can be sliced and bindings can be asserted that apply to particular repetitions.
   */
  public val category: List<CodeableConcept> = listOf(),
  /** A code that identifies the specific type of issue detected. */
  public val code: CodeableConcept? = null,
  /**
   * Indicates the degree of importance associated with the identified issue based on the potential
   * impact on the patient.
   */
  public val severity: CodeableConcept? = null,
  /** Indicates the subject whose record the detected issue is associated with. */
  public val subject: Reference? = null,
  /**
   * The Encounter during which this detected issue was created or to which the creation of this
   * record is tightly associated.
   *
   * This will typically be the encounter the detected issue was created during, but some detected
   * issues may be initiated prior to or after the official completion of an encounter but still be
   * tied to the context of the encounter (e.g. pre-admission lab tests).
   */
  public val encounter: Reference? = null,
  /**
   * The date, period or timing when the detected issue did occur or is occurring.
   *
   * This indicates when the activity actually occurred or is occurring, not when it was
   * asked/requested/ordered to occur. For the latter, look at the occurence element of the Request
   * this {{event}} is "basedOn". The status code allows differentiation of whether the timing
   * reflects a historic event or an ongoing event. Ongoing events should not include an upper bound
   * in the Period or Timing.bounds. .
   */
  public val identified: Identified? = null,
  /**
   * Individual or device responsible for the issue being raised. For example, a decision support
   * application or a pharmacist conducting a medication review.
   */
  public val author: Reference? = null,
  /**
   * Indicates the resource representing the current activity or proposed activity that is
   * potentially problematic.
   *
   * There's an implicit constraint on the number of implicated resources based on
   * DetectedIssue.type; e.g. For drug-drug, there would be more than one. For timing, there would
   * typically only be one.
   */
  public val implicated: List<Reference> = listOf(),
  /**
   * Supporting evidence or manifestations that provide the basis for identifying the detected issue
   * such as a GuidanceResponse or MeasureReport.
   */
  public val evidence: List<Evidence> = listOf(),
  /**
   * A textual explanation of the detected issue.
   *
   * Should focus on information not covered elsewhere as discrete data - no need to duplicate the
   * narrative.
   */
  public val detail: Markdown? = null,
  /**
   * The literature, knowledge-base or similar reference that describes the propensity for the
   * detected issue identified.
   */
  public val reference: Uri? = null,
  /**
   * The quality of the evidence supporting identification of the detected issue. The code system
   * used specifies the quality scale used to grade this evidence source while the code specifies
   * the actual quality score (represented as a coded value) associated with the evidence.
   */
  public val qualityOfEvidence: CodeableConcept? = null,
  /**
   * The time frame in which the clinical effects of the detected issue may be expected to occur.
   * Rapid refers to an expected onset within 24 hours. Delayed refers to an expected onset in more
   * than 24 hours.
   */
  public val expectedOnsetType: CodeableConcept? = null,
  /**
   * Represents the medication class that is responsible for the detected issue.
   *
   * For example, for a duplicate therapy or an alergy alert, this class would represent the
   * medication class to which the medications belong.
   */
  public val medicationClass: List<CodeableConcept> = listOf(),
  /**
   * An indication of the importance or type of step that should or may be taken in order to address
   * the detected issue. This is different than mitigation in that it is not specifically providing
   * actions to be taken, rather general suggestions about approach.
   */
  public val managementCode: CodeableConcept? = null,
  /**
   * Indicates an action that has been taken or is committed to reduce or eliminate the likelihood
   * of the risk identified by the detected issue from manifesting. Can also reflect an observation
   * of known mitigating factors that may reduce/eliminate the need for any action.
   */
  public val mitigation: List<Mitigation> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder = Builder(status)
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.identifier = identifier.toBuilderList()
    builder.category = category.toBuilderList()
    builder.code = code?.toBuilder()
    builder.severity = severity?.toBuilder()
    builder.subject = subject?.toBuilder()
    builder.encounter = encounter?.toBuilder()
    builder.identified = identified
    builder.author = author?.toBuilder()
    builder.implicated = implicated.toBuilderList()
    builder.evidence = evidence.toBuilderList()
    builder.detail = detail?.toBuilder()
    builder.reference = reference?.toBuilder()
    builder.qualityOfEvidence = qualityOfEvidence?.toBuilder()
    builder.expectedOnsetType = expectedOnsetType?.toBuilder()
    builder.medicationClass = medicationClass.toBuilderList()
    builder.managementCode = managementCode?.toBuilder()
    builder.mitigation = mitigation.toBuilderList()
    return builder
  }

  /**
   * Supporting evidence or manifestations that provide the basis for identifying the detected issue
   * such as a GuidanceResponse or MeasureReport.
   */
  @Serializable(with = DetectedIssueEvidenceSerializer::class)
  public data class Evidence(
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
    /** A manifestation that led to the recording of this detected issue. */
    public val code: List<CodeableConcept> = listOf(),
    /**
     * Links to resources that constitute evidence for the detected issue such as a GuidanceResponse
     * or MeasureReport.
     */
    public val detail: List<Reference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.code = code.toBuilderList()
      builder.detail = detail.toBuilderList()
      return builder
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

      /** A manifestation that led to the recording of this detected issue. */
      public var code: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Links to resources that constitute evidence for the detected issue such as a
       * GuidanceResponse or MeasureReport.
       */
      public var detail: MutableList<Reference.Builder> = mutableListOf()

      override fun build(): Evidence =
        Evidence(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.buildList(),
          detail = detail.buildList(),
        )
    }
  }

  /**
   * Indicates an action that has been taken or is committed to reduce or eliminate the likelihood
   * of the risk identified by the detected issue from manifesting. Can also reflect an observation
   * of known mitigating factors that may reduce/eliminate the need for any action.
   */
  @Serializable(with = DetectedIssueMitigationSerializer::class)
  public data class Mitigation(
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
     * Describes the action that was taken or the observation that was made that reduces/eliminates
     * the risk associated with the identified issue.
     *
     * The "text" component can be used for detail or when no appropriate code exists.
     */
    public val action: CodeableConcept,
    /**
     * Indicates when the mitigating action was documented.
     *
     * This might not be the same as when the mitigating step was actually taken.
     */
    public val date: DateTime? = null,
    /**
     * Identifies the practitioner who determined the mitigation and takes responsibility for the
     * mitigation step occurring.
     */
    public val author: Reference? = null,
    /**
     * Clinicians may add additional notes or justifications about the mitigation action. For
     * example, patient can have this drug because they have had it before without any issues.
     * Multiple justifications may be provided.
     */
    public val note: List<Annotation> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(action.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.date = date?.toBuilder()
      builder.author = author?.toBuilder()
      builder.note = note.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * Describes the action that was taken or the observation that was made that
       * reduces/eliminates the risk associated with the identified issue.
       *
       * The "text" component can be used for detail or when no appropriate code exists.
       */
      public var action: CodeableConcept.Builder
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
       * Indicates when the mitigating action was documented.
       *
       * This might not be the same as when the mitigating step was actually taken.
       */
      public var date: DateTime.Builder? = null

      /**
       * Identifies the practitioner who determined the mitigation and takes responsibility for the
       * mitigation step occurring.
       */
      public var author: Reference.Builder? = null

      /**
       * Clinicians may add additional notes or justifications about the mitigation action. For
       * example, patient can have this drug because they have had it before without any issues.
       * Multiple justifications may be provided.
       */
      public var note: MutableList<Annotation.Builder> = mutableListOf()

      override fun build(): Mitigation =
        Mitigation(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          action = action.build(),
          date = date?.build(),
          author = author?.build(),
          note = note.buildList(),
        )
    }
  }

  public sealed interface Identified : FhirChoice {
    public fun asDateTime(): DateTime? = this as? DateTime

    public fun asPeriod(): Period? = this as? Period

    public fun asTiming(): Timing? = this as? Timing

    public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Identified

    public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Identified

    public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) : Identified

    public companion object {
      internal fun from(
        dateTimeValue: dev.ohs.fhir.model.DateTime?,
        periodValue: dev.ohs.fhir.model.Period?,
        timingValue: dev.ohs.fhir.model.Timing?,
      ): Identified? {
        if (dateTimeValue != null) return DateTime(dateTimeValue)
        if (periodValue != null) return Period(periodValue)
        if (timingValue != null) return Timing(timingValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * The current state of the detected issue.
     *
     * A nominal state-transition diagram can be found in the (Event pattern documentation
     *
     * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
     * when the authoring system is not sure what the current status is. Processing error is used to
     * indicate that an error occurred attempting to evaluate a detected issue. For example, a
     * DetectedIssue with a code of drug-drug interaction could have a status of processing-error to
     * indicate that an error was encountered attempting to determine whether there was a drug-drug
     * interaction.
     */
    public var status: Enumeration<DetectedIssueStatus>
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
     * Business identifiers assigned to this detected issue by the performer and/or other systems.
     * These identifiers remain constant as the resource is updated and propagates from server to
     * server.
     *
     * Note: This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices may occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types. For example, multiple Patient and a Person resource instance might
     * share the same social insurance number.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Partitions the detected issue into one or more categories that can be used to filter
     * searching, to govern access control and/or to guide system behavior.
     *
     * Categorization might be done automatically (inferred by code) or manually by user assertion.
     * The absence of a category may limit the ability to determine when the element should be
     * handled, so strong consideration should be given to how systems will be able to determine
     * category values for legacy data and how data that cannot be categorized will be handled. As
     * well, some categories might not be mutually exclusive, so systems should prepare for multiple
     * declared categories - even within a single category 'axis'. In general, there should not be a
     * 'strong' binding ('required' or 'extensible') on the category element overall. Instead, the
     * element can be sliced and bindings can be asserted that apply to particular repetitions.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** A code that identifies the specific type of issue detected. */
    public var code: CodeableConcept.Builder? = null

    /**
     * Indicates the degree of importance associated with the identified issue based on the
     * potential impact on the patient.
     */
    public var severity: CodeableConcept.Builder? = null

    /** Indicates the subject whose record the detected issue is associated with. */
    public var subject: Reference.Builder? = null

    /**
     * The Encounter during which this detected issue was created or to which the creation of this
     * record is tightly associated.
     *
     * This will typically be the encounter the detected issue was created during, but some detected
     * issues may be initiated prior to or after the official completion of an encounter but still
     * be tied to the context of the encounter (e.g. pre-admission lab tests).
     */
    public var encounter: Reference.Builder? = null

    /**
     * The date, period or timing when the detected issue did occur or is occurring.
     *
     * This indicates when the activity actually occurred or is occurring, not when it was
     * asked/requested/ordered to occur. For the latter, look at the occurence element of the
     * Request this {{event}} is "basedOn". The status code allows differentiation of whether the
     * timing reflects a historic event or an ongoing event. Ongoing events should not include an
     * upper bound in the Period or Timing.bounds. .
     */
    public var identified: Identified? = null

    /**
     * Individual or device responsible for the issue being raised. For example, a decision support
     * application or a pharmacist conducting a medication review.
     */
    public var author: Reference.Builder? = null

    /**
     * Indicates the resource representing the current activity or proposed activity that is
     * potentially problematic.
     *
     * There's an implicit constraint on the number of implicated resources based on
     * DetectedIssue.type; e.g. For drug-drug, there would be more than one. For timing, there would
     * typically only be one.
     */
    public var implicated: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Supporting evidence or manifestations that provide the basis for identifying the detected
     * issue such as a GuidanceResponse or MeasureReport.
     */
    public var evidence: MutableList<Evidence.Builder> = mutableListOf()

    /**
     * A textual explanation of the detected issue.
     *
     * Should focus on information not covered elsewhere as discrete data - no need to duplicate the
     * narrative.
     */
    public var detail: Markdown.Builder? = null

    /**
     * The literature, knowledge-base or similar reference that describes the propensity for the
     * detected issue identified.
     */
    public var reference: Uri.Builder? = null

    /**
     * The quality of the evidence supporting identification of the detected issue. The code system
     * used specifies the quality scale used to grade this evidence source while the code specifies
     * the actual quality score (represented as a coded value) associated with the evidence.
     */
    public var qualityOfEvidence: CodeableConcept.Builder? = null

    /**
     * The time frame in which the clinical effects of the detected issue may be expected to occur.
     * Rapid refers to an expected onset within 24 hours. Delayed refers to an expected onset in
     * more than 24 hours.
     */
    public var expectedOnsetType: CodeableConcept.Builder? = null

    /**
     * Represents the medication class that is responsible for the detected issue.
     *
     * For example, for a duplicate therapy or an alergy alert, this class would represent the
     * medication class to which the medications belong.
     */
    public var medicationClass: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * An indication of the importance or type of step that should or may be taken in order to
     * address the detected issue. This is different than mitigation in that it is not specifically
     * providing actions to be taken, rather general suggestions about approach.
     */
    public var managementCode: CodeableConcept.Builder? = null

    /**
     * Indicates an action that has been taken or is committed to reduce or eliminate the likelihood
     * of the risk identified by the detected issue from manifesting. Can also reflect an
     * observation of known mitigating factors that may reduce/eliminate the need for any action.
     */
    public var mitigation: MutableList<Mitigation.Builder> = mutableListOf()

    override fun build(): DetectedIssue =
      DetectedIssue(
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
        category = category.buildList(),
        code = code?.build(),
        severity = severity?.build(),
        subject = subject?.build(),
        encounter = encounter?.build(),
        identified = identified,
        author = author?.build(),
        implicated = implicated.buildList(),
        evidence = evidence.buildList(),
        detail = detail?.build(),
        reference = reference?.build(),
        qualityOfEvidence = qualityOfEvidence?.build(),
        expectedOnsetType = expectedOnsetType?.build(),
        medicationClass = medicationClass.buildList(),
        managementCode = managementCode?.build(),
        mitigation = mitigation.buildList(),
      )
  }
}
