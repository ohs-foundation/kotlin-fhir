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

import dev.ohs.fhir.model.serializers.GoalAcceptanceSerializer
import dev.ohs.fhir.model.serializers.GoalSerializer
import dev.ohs.fhir.model.serializers.GoalTargetSerializer
import dev.ohs.fhir.model.terminologies.GoalAcceptStatus
import dev.ohs.fhir.model.terminologies.GoalLifecycleStatus
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Describes the intended objective(s) for a patient, group, or organizational care. Examples
 * include a patient's weight loss, restoration of an activity of daily living for a patient,
 * obtaining herd immunity via immunization for a group, meeting a process improvement objective for
 * an organization, etc.
 */
@Serializable(with = GoalSerializer::class)
@SerialName("Goal")
public data class Goal(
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
   * Business identifiers assigned to this goal by the performer or other systems which remain
   * constant as the resource is updated and propagates from server to server.
   *
   * This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices may occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types. For example, multiple Patient and a Person resource instance might share the
   * same social insurance number.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The state of the goal throughout its lifecycle.
   *
   * This element is labeled as a modifier because the lifecycleStatus contains codes that mark the
   * resource as not currently valid. It would be unusual for a recorder of a goal to not know this
   * value; it is included to support legacy data and is strongly discouraged.
   */
  public val lifecycleStatus: Enumeration<GoalLifecycleStatus>,
  /**
   * Captures the reason for the current lifecycle status.
   *
   * This will typically be captured for statuses such as rejected, on-hold or cancelled, but could
   * be present for others.
   */
  public val lifecycleStatusReason: List<CodeableConcept> = listOf(),
  /** Describes the progression, or lack thereof, towards the goal against the target. */
  public val achievementStatus: CodeableConcept? = null,
  /**
   * Identifies when the current achievement status took effect. I.e. When achieved, when improving,
   * etc.
   *
   * To see the date for past statuses, query history.
   */
  public val achievementStatusDate: Date? = null,
  /** Indicates a category the goal falls within. */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * After meeting the goal, ongoing activity is needed to sustain the goal objective.
   *
   * For example, getting a yellow fever vaccination for a planned trip is a goal that is designed
   * to be completed (continuous = false). A goal to sustain HbA1c levels would not be a one-time
   * goal (continuous = true).
   */
  public val continuous: Boolean? = null,
  /**
   * Identifies the mutually agreed level of importance associated with reaching/sustaining the
   * goal.
   *
   * Extensions are available to track priorities as established by each participant (i.e. Priority
   * from the patient's perspective, different practitioners' perspectives, family member's
   * perspectives)
   *
   * The ordinal extension on Coding can be used to convey a numerically comparable ranking to
   * priority. (Keep in mind that different coding systems may use a "low value=important".
   */
  public val priority: CodeableConcept? = null,
  /**
   * Human-readable and/or coded description of a specific desired objective of care, such as
   * "control blood pressure" or "negotiate an obstacle course" or "dance with child at wedding".
   *
   * If no code is available, use CodeableConcept.text.
   */
  public val description: CodeableConcept,
  /** Identifies the patient, group or organization for whom the goal is being established. */
  public val subject: Reference,
  /** The date or event after which the goal should begin being pursued. */
  public val start: Start? = null,
  /**
   * Information about the acceptance and relative priority assigned to the goal by the patient,
   * practitioners and other stakeholders.
   */
  public val acceptance: List<Acceptance> = listOf(),
  /**
   * Indicates what should be done by when.
   *
   * When multiple targets are present for a single goal instance, all targets must be met for the
   * overall goal to be met.
   */
  public val target: List<Target> = listOf(),
  /**
   * Individual who recorded the record and takes responsibility for its content.
   *
   * Because the recorder takes responsibility for accurately recording information in the record,
   * the recorder is the most recent author. The recorder might or might not be the source who
   * established the goal. Using Group is only allowed when the group represents a family or a
   * household and should not represent groups of Practitioners.
   */
  public val recorder: Reference? = null,
  /**
   * Indicates whose goal this is - patient goal, practitioner goal, etc.
   *
   * This is the individual or team responsible for establishing the goal, not necessarily who
   * recorded it. Using Group is only allowed when the group represents a family or a household and
   * should not represent groups of Practitioners.
   */
  public val source: Reference? = null,
  /**
   * The identified conditions and other resources that provide the context for why the goal exists.
   */
  public val addresses: List<Reference> = listOf(),
  /**
   * Any comments related to the goal.
   *
   * May be used for progress notes, concerns or other related information that doesn't actually
   * describe the goal itself.
   */
  public val note: List<Annotation> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        lifecycleStatus,
        description.toBuilder(),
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
    builder.lifecycleStatusReason = lifecycleStatusReason.toBuilderList()
    builder.achievementStatus = achievementStatus?.toBuilder()
    builder.achievementStatusDate = achievementStatusDate?.toBuilder()
    builder.category = category.toBuilderList()
    builder.continuous = continuous?.toBuilder()
    builder.priority = priority?.toBuilder()
    builder.start = start
    builder.acceptance = acceptance.toBuilderList()
    builder.target = target.toBuilderList()
    builder.recorder = recorder?.toBuilder()
    builder.source = source?.toBuilder()
    builder.addresses = addresses.toBuilderList()
    builder.note = note.toBuilderList()
    return builder
  }

  /**
   * Information about the acceptance and relative priority assigned to the goal by the patient,
   * practitioners and other stakeholders.
   */
  @Serializable(with = GoalAcceptanceSerializer::class)
  public data class Acceptance(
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
     * The person ororganization whose acceptance/priority is being reflected.
     *
     * Using Group is only allowed when the group represents a family or a household and should not
     * represent groups of Practitioners.
     */
    public val participant: Reference,
    /** Indicates whether the specified individual has accepted the goal or not. */
    public val status: Enumeration<GoalAcceptStatus>? = null,
    /** Indicates the relative priority assigned to the goal by the stakeholder. */
    public val priority: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(participant.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.status = status
      builder.priority = priority?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * The person ororganization whose acceptance/priority is being reflected.
       *
       * Using Group is only allowed when the group represents a family or a household and should
       * not represent groups of Practitioners.
       */
      public var participant: Reference.Builder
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

      /** Indicates whether the specified individual has accepted the goal or not. */
      public var status: Enumeration<GoalAcceptStatus>? = null

      /** Indicates the relative priority assigned to the goal by the stakeholder. */
      public var priority: CodeableConcept.Builder? = null

      override fun build(): Acceptance =
        Acceptance(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          participant = participant.build(),
          status = status,
          priority = priority?.build(),
        )
    }
  }

  /** Indicates what should be done by when. */
  @Serializable(with = GoalTargetSerializer::class)
  public data class Target(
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
     * The parameter whose value is being tracked, e.g. body weight, blood pressure, or hemoglobin
     * A1c level.
     */
    public val measure: CodeableConcept? = null,
    /**
     * The target value of the focus to be achieved to signify the fulfillment of the goal, e.g. 150
     * pounds, 7.0%. Either the high or low or both values of the range can be specified. When a low
     * value is missing, it indicates that the goal is achieved at any focus value at or below the
     * high value. Similarly, if the high value is missing, it indicates that the goal is achieved
     * at any focus value at or above the low value. A CodeableConcept target value could be
     * Positive, Negative, Abnormal, Normal, Present, Absent, Yes, No.
     *
     * A CodeableConcept with just a text would be used instead of a string if the field was usually
     * coded, or if the type associated with the Goal.target.measure defines a coded value.
     */
    public val detail: Detail? = null,
    /** Indicates either the date or the duration after start by which the goal should be met. */
    public val due: Due? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.measure = measure?.toBuilder()
      builder.detail = detail
      builder.due = due
      return builder
    }

    public sealed interface Detail : FhirChoice {
      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asString(): String? = this as? String

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asInteger(): Integer? = this as? Integer

      public fun asRatio(): Ratio? = this as? Ratio

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Detail

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Detail

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Detail

      public data class String(override val `value`: dev.ohs.fhir.model.String) : Detail

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Detail

      public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Detail

      public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Detail

      public companion object {
        internal fun from(
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          stringValue: dev.ohs.fhir.model.String?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          integerValue: dev.ohs.fhir.model.Integer?,
          ratioValue: dev.ohs.fhir.model.Ratio?,
        ): Detail? {
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (stringValue != null) return String(stringValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (integerValue != null) return Integer(integerValue)
          if (ratioValue != null) return Ratio(ratioValue)
          return null
        }
      }
    }

    public sealed interface Due : FhirChoice {
      public fun asDate(): Date? = this as? Date

      public fun asDuration(): Duration? = this as? Duration

      public data class Date(override val `value`: dev.ohs.fhir.model.Date) : Due

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : Due

      public companion object {
        internal fun from(
          dateValue: dev.ohs.fhir.model.Date?,
          durationValue: dev.ohs.fhir.model.Duration?,
        ): Due? {
          if (dateValue != null) return Date(dateValue)
          if (durationValue != null) return Duration(durationValue)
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

      /**
       * The parameter whose value is being tracked, e.g. body weight, blood pressure, or hemoglobin
       * A1c level.
       */
      public var measure: CodeableConcept.Builder? = null

      /**
       * The target value of the focus to be achieved to signify the fulfillment of the goal, e.g.
       * 150 pounds, 7.0%. Either the high or low or both values of the range can be specified. When
       * a low value is missing, it indicates that the goal is achieved at any focus value at or
       * below the high value. Similarly, if the high value is missing, it indicates that the goal
       * is achieved at any focus value at or above the low value. A CodeableConcept target value
       * could be Positive, Negative, Abnormal, Normal, Present, Absent, Yes, No.
       *
       * A CodeableConcept with just a text would be used instead of a string if the field was
       * usually coded, or if the type associated with the Goal.target.measure defines a coded
       * value.
       */
      public var detail: Detail? = null

      /** Indicates either the date or the duration after start by which the goal should be met. */
      public var due: Due? = null

      override fun build(): Target =
        Target(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          measure = measure?.build(),
          detail = detail,
          due = due,
        )
    }
  }

  public sealed interface Start : FhirChoice {
    public fun asDate(): Date? = this as? Date

    public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

    public data class Date(override val `value`: dev.ohs.fhir.model.Date) : Start

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      Start

    public companion object {
      internal fun from(
        dateValue: dev.ohs.fhir.model.Date?,
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
      ): Start? {
        if (dateValue != null) return Date(dateValue)
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * The state of the goal throughout its lifecycle.
     *
     * This element is labeled as a modifier because the lifecycleStatus contains codes that mark
     * the resource as not currently valid. It would be unusual for a recorder of a goal to not know
     * this value; it is included to support legacy data and is strongly discouraged.
     */
    public var lifecycleStatus: Enumeration<GoalLifecycleStatus>,
    /**
     * Human-readable and/or coded description of a specific desired objective of care, such as
     * "control blood pressure" or "negotiate an obstacle course" or "dance with child at wedding".
     *
     * If no code is available, use CodeableConcept.text.
     */
    public var description: CodeableConcept.Builder,
    /** Identifies the patient, group or organization for whom the goal is being established. */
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
     * Business identifiers assigned to this goal by the performer or other systems which remain
     * constant as the resource is updated and propagates from server to server.
     *
     * This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices may occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types. For example, multiple Patient and a Person resource instance might
     * share the same social insurance number.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Captures the reason for the current lifecycle status.
     *
     * This will typically be captured for statuses such as rejected, on-hold or cancelled, but
     * could be present for others.
     */
    public var lifecycleStatusReason: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** Describes the progression, or lack thereof, towards the goal against the target. */
    public var achievementStatus: CodeableConcept.Builder? = null

    /**
     * Identifies when the current achievement status took effect. I.e. When achieved, when
     * improving, etc.
     *
     * To see the date for past statuses, query history.
     */
    public var achievementStatusDate: Date.Builder? = null

    /** Indicates a category the goal falls within. */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * After meeting the goal, ongoing activity is needed to sustain the goal objective.
     *
     * For example, getting a yellow fever vaccination for a planned trip is a goal that is designed
     * to be completed (continuous = false). A goal to sustain HbA1c levels would not be a one-time
     * goal (continuous = true).
     */
    public var continuous: Boolean.Builder? = null

    /**
     * Identifies the mutually agreed level of importance associated with reaching/sustaining the
     * goal.
     *
     * Extensions are available to track priorities as established by each participant (i.e.
     * Priority from the patient's perspective, different practitioners' perspectives, family
     * member's perspectives)
     *
     * The ordinal extension on Coding can be used to convey a numerically comparable ranking to
     * priority. (Keep in mind that different coding systems may use a "low value=important".
     */
    public var priority: CodeableConcept.Builder? = null

    /** The date or event after which the goal should begin being pursued. */
    public var start: Start? = null

    /**
     * Information about the acceptance and relative priority assigned to the goal by the patient,
     * practitioners and other stakeholders.
     */
    public var acceptance: MutableList<Acceptance.Builder> = mutableListOf()

    /**
     * Indicates what should be done by when.
     *
     * When multiple targets are present for a single goal instance, all targets must be met for the
     * overall goal to be met.
     */
    public var target: MutableList<Target.Builder> = mutableListOf()

    /**
     * Individual who recorded the record and takes responsibility for its content.
     *
     * Because the recorder takes responsibility for accurately recording information in the record,
     * the recorder is the most recent author. The recorder might or might not be the source who
     * established the goal. Using Group is only allowed when the group represents a family or a
     * household and should not represent groups of Practitioners.
     */
    public var recorder: Reference.Builder? = null

    /**
     * Indicates whose goal this is - patient goal, practitioner goal, etc.
     *
     * This is the individual or team responsible for establishing the goal, not necessarily who
     * recorded it. Using Group is only allowed when the group represents a family or a household
     * and should not represent groups of Practitioners.
     */
    public var source: Reference.Builder? = null

    /**
     * The identified conditions and other resources that provide the context for why the goal
     * exists.
     */
    public var addresses: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Any comments related to the goal.
     *
     * May be used for progress notes, concerns or other related information that doesn't actually
     * describe the goal itself.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    override fun build(): Goal =
      Goal(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        lifecycleStatus = lifecycleStatus,
        lifecycleStatusReason = lifecycleStatusReason.buildList(),
        achievementStatus = achievementStatus?.build(),
        achievementStatusDate = achievementStatusDate?.build(),
        category = category.buildList(),
        continuous = continuous?.build(),
        priority = priority?.build(),
        description = description.build(),
        subject = subject.build(),
        start = start,
        acceptance = acceptance.buildList(),
        target = target.buildList(),
        recorder = recorder?.build(),
        source = source?.build(),
        addresses = addresses.buildList(),
        note = note.buildList(),
      )
  }
}
