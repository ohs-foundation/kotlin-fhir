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

import dev.ohs.fhir.model.serializers.ObservationComponentSerializer
import dev.ohs.fhir.model.serializers.ObservationReferenceRangeSerializer
import dev.ohs.fhir.model.serializers.ObservationSerializer
import dev.ohs.fhir.model.serializers.ObservationTriggeredBySerializer
import dev.ohs.fhir.model.terminologies.ObservationStatus
import dev.ohs.fhir.model.terminologies.TriggeredBytype
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Measurements and simple assertions made about a patient, device or other subject. */
@Serializable(with = ObservationSerializer::class)
@SerialName("Observation")
public data class Observation(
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
  /** A unique identifier assigned to this observation. */
  public val identifier: List<Identifier> = listOf(),
  /**
   * A plan, proposal or order that is fulfilled in whole or in part by this event. For example, a
   * MedicationRequest may require a patient to have laboratory test performed before it is
   * dispensed.
   */
  public val basedOn: List<Reference> = listOf(),
  /** Identifies the observation(s) that triggered the performance of this observation. */
  public val triggeredBy: List<TriggeredBy> = listOf(),
  /**
   * A larger event of which this particular Observation is a component or step. For example, an
   * observation as part of a procedure.
   *
   * To link an Observation to an Encounter use `encounter`. See the
   * [Notes](observation.html#obsgrouping) below for guidance on referencing another Observation.
   */
  public val partOf: List<Reference> = listOf(),
  /**
   * The status of the result value.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid.
   */
  public val status: Enumeration<ObservationStatus>,
  /**
   * Captures the reason for the current state of the Observation.
   *
   * This is generally only used for "exception" statuses such as "not-done", "suspended" or
   * "cancelled".
   */
  public val statusReason: CodeableConcept? = null,
  /**
   * A code that classifies the general type of observation being made.
   *
   * In addition to the required category valueset, this element allows various categorization
   * schemes based on the owner’s definition of the category and effectively multiple categories can
   * be used at once. The level of granularity is defined by the category concepts in the value set.
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * Describes what was observed. Sometimes this is called the observation "name".
   *
   * *All* code-value and, if present, component.code-component.value pairs need to be taken into
   * account to correctly understand the meaning of the observation. All codings in Observation.code
   * are expected to be sufficiently precise to allow a user with the code and value to be able to
   * understand the value - though not all codes will necessarily convey the same level of detail.
   * Codings in Observation.category SHOULD be concepts that are too broad to be able to understand
   * the meaning of the Observation.value without also having an Observation.code.
   *
   * See [Interoperability Issues using code value pairs in FHIR](observation.html#code-interop) for
   * additional information.
   */
  public val code: CodeableConcept,
  /**
   * The patient, or group of patients, location, device, organization, procedure or practitioner
   * this observation is about and into whose or what record the observation is placed. If the
   * actual focus of the observation is different from the subject (or a sample of, part, or region
   * of the subject), the `focus` element or the `code` itself specifies the actual focus of the
   * observation.
   *
   * One would expect this element to be a cardinality of 1..1. The only circumstance in which the
   * subject can be missing is when the observation is made by a device that does not know the
   * patient. In this case, the observation SHALL be matched to a patient through some
   * context/channel matching technique, and at this point, the observation should be updated. The
   * subject of an Observation may in some cases be a procedure. This supports the regulatory
   * inspection use case where observations are captured during inspections of a procedure that is
   * being performed (independent of any particular patient or whether patient related at all).
   */
  public val subject: Reference? = null,
  /**
   * The actual focus of an observation when it is not the subject of record representing something
   * or someone associated with the patient such as a spouse, parent, fetus, or donor. For example,
   * fetus observations in a mother's record. The focus of an observation could also be an existing
   * condition, an intervention, the subject's diet, another observation of the subject, or a body
   * structure such as tumor or implanted device. An example use case would be using the Observation
   * resource to capture whether the mother is trained to change her child's tracheostomy tube. In
   * this example, the child is the patient of record and the mother is the focus. As another use
   * case,
   *
   * a caregiver (RelatedPerson) has back strain and is unable to provide ADL support to a patient
   * (Subject).
   *
   * Examples demonstrating the use of subject and focus in an Observation:
   *
   * - A parent is trained to change their child's tracheostomy tube. The child is the subject, and
   *   the parent is the focus.
   *
   * - A fetal heart rate recorded in a mother's record. The mother is the subject, and the fetus is
   *   the focus.
   *
   * - Features of a body structure, such as a tumor. The patient is the subject, and the specific
   *   body structure is the focus.
   *
   * - Metrics captured from a medical device. The patient-attached device is the subject, the
   *   specific device metric is the focus, and the observing device itself is referenced in
   *   .device.
   */
  public val focus: List<Reference> = listOf(),
  /**
   * This observation serves as an organizer or grouper for a set of (one or more) sub-observations.
   *
   * An observation that is an organizer/grouper does not have a value (or dataAbsentReason) of its
   * own - all values are included in the sub-observations. The sub-observations are linked using
   * hasMember element references (in some instances there may be no hasMember references, as it is
   * possible that the organizer/grouper observation may be created first, and the sub-observations
   * are not created until a later time). An organizer/grouper observation also does not contain any
   * components.
   */
  public val organizer: Boolean? = null,
  /**
   * The healthcare event (e.g. a patient and healthcare provider interaction) during which this
   * observation is made.
   *
   * This will typically be the encounter the event occurred within, but some events may be
   * initiated prior to or after the official completion of an encounter but still be tied to the
   * context of the encounter (e.g. pre-admission laboratory tests).
   */
  public val encounter: Reference? = null,
  /**
   * The time or time-period the observed value is asserted as being true. For biological subjects -
   * e.g. human patients - this is usually called the "physiologically relevant time". This is
   * usually either the time of the procedure or of specimen collection, but very often the source
   * of the date/time is not known, only the date/time itself.
   *
   * At least a date should be present unless this observation is a historical report. For recording
   * imprecise or "fuzzy" times (For example, a blood glucose measurement taken "after breakfast")
   * use the [Timing](datatypes.html#timing) datatype which allow the measurement to be tied to
   * regular life events.
   */
  public val effective: Effective? = null,
  /**
   * The date and time this version of the observation was made available to providers, typically
   * after the results have been reviewed and verified.
   *
   * For Observations that don't require review and verification, it may be the same as the
   * [`lastUpdated` ](resource-definitions.html#Meta.lastUpdated) time of the resource itself. For
   * Observations that do require review and verification for certain updates, it might not be the
   * same as the `lastUpdated` time of the resource itself due to a non-clinically significant
   * update that doesn't require the new version to be reviewed and verified again.
   */
  public val issued: Instant? = null,
  /**
   * Who was responsible for asserting the observed value as "true".
   *
   * Group is only allowed in the circumstance where the group represents a family or a household,
   * and should not represent groups of Practitioners where other more specific resources can be
   * used instead.
   */
  public val performer: List<Reference> = listOf(),
  /**
   * The information determined as a result of making the observation, if the information has a
   * simple value.
   *
   * - An observation may have:
   *     1. a single value here
   *     1. both a value and a set of related or component values
   *     1. only a set of related or component values.
   * - If a value is present, the datatype for this element should be determined by the `code`.
   * - *CodeableConcept* with just a text would be used instead of a string if the field was usually
   *   coded, or if the type associated with the `code` defines a coded value.
   * - *Attachment* is used if the observation result value is a binary file such as an image. If
   *   the observation result value is derived from the binary file (for example 'X' detected and
   *   here is the proof in this image), the binary file may be directly represented using
   *   *DocumentReference* and referenced by `derivedFrom`.
   * - For additional guidance, see the [Notes section](observation.html#notes) below.
   * - See [Interoperability Issues using code value pairs in FHIR](observation.html#code-interop)
   *   for additional information.
   */
  public val `value`: Value? = null,
  /**
   * Provides a reason why the expected value in the element Observation.value[x] is missing.
   *
   * Null or exceptional values can be represented two ways in FHIR Observations. One way is to
   * simply include them in the value set and represent the exceptions in the value. For example,
   * measurement values for a serology test could be "detected", "not detected", "inconclusive", or
   * "specimen unsatisfactory".
   *
   * The alternate way is to use the value element for actual observations and use the explicit
   * dataAbsentReason element to record exceptional values. For example, the dataAbsentReason code
   * "error" could be used when the measurement was not completed.
   */
  public val dataAbsentReason: CodeableConcept? = null,
  /**
   * A categorical assessment of an observation value. For example, high, low, normal.
   *
   * Historically used for laboratory results (known as 'abnormal flag' ), its use extends to other
   * use cases where coded interpretations are relevant. Often reported as one or more simple
   * compact codes this element is often placed adjacent to the result value in reports and flow
   * sheets to signal the meaning/normalcy status of the result.
   */
  public val interpretation: List<CodeableConcept> = listOf(),
  /**
   * Contextual information that is relevant to understanding the observation value or
   * interpretation. The referenced information may be concurrent or precede the observation.
   *
   * This element provides essential contextual information that affects how the observation should
   * be interpreted. For example, knowing that a patient is diabetic, fasting, or paraplegic may be
   * critical to properly understanding lab results or other observations. Similarly, information
   * about the timing, view, or imaging mode may be relevant to understanding an imaging
   * measurement. This element is intended for interpretive context and not for conveying order,
   * request, or fulfillment workflow information.
   */
  public val context: List<CodeableReference> = listOf(),
  /**
   * Comments about the observation or the results.
   *
   * May include general statements about the observation, or statements about significant,
   * unexpected or unreliable results values, or information about its source when relevant to its
   * interpretation.
   */
  public val note: List<Annotation> = listOf(),
  /**
   * DEPRECATED: This element is deprecated. Use bodyStructure instead. Indicates the site on the
   * subject's body where the observation was made (i.e. the target site).
   *
   * DEPRECATED: Use bodyStructure instead. Only used if not implicit in code found in
   * Observation.code. In many systems, this may be represented as a related observation instead of
   * an inline component.
   */
  public val bodySite: CodeableConcept? = null,
  /**
   * Indicates the body structure on the subject's body where the observation was made (i.e. the
   * target site).
   *
   * Only used if not implicit in code found in Observation.code. In many systems, this may be
   * represented as a related observation instead of an inline component. Use this element instead
   * of the deprecated bodySite element.
   */
  public val bodyStructure: List<CodeableReference> = listOf(),
  /**
   * Indicates the mechanism used to perform the observation.
   *
   * Only used if not implicit in code for Observation.code.
   */
  public val method: CodeableConcept? = null,
  /**
   * The specimen that was used when this observation was made.
   *
   * SHOULD be used when the observation is performed on a specimen. The type of specimen SHOULD be
   * consistent with anything implied in the `Observation.code` value.
   */
  public val specimen: Reference? = null,
  /**
   * A reference to the device that generates the measurements or the device settings for the
   * device.
   *
   * Note that this is not meant to represent a device involved in the transmission of the result,
   * e.g., a gateway. Such devices may be documented using the Provenance resource where relevant.
   */
  public val device: Reference? = null,
  /**
   * A reference to additional devices, kits, or reagents (e.g., Test Kit, Calibration Kit, QC
   * materials) used to support the generation of the measurement.
   */
  public val supportingDevice: List<CodeableReference> = listOf(),
  /**
   * Guidance on how to interpret the value by comparison to a normal or recommended range. Multiple
   * reference ranges are interpreted as an "OR". In other words, to represent two distinct target
   * populations, two `referenceRange` elements would be used.
   *
   * Most observations only have one generic reference range. Systems MAY choose to restrict to only
   * supplying the relevant reference range based on knowledge about the patient (e.g., specific to
   * the patient's age, gender, weight and other factors), but this might not be possible or
   * appropriate. Whenever more than one reference range is supplied, the differences between them
   * SHOULD be provided in the reference range and/or age properties.
   */
  public val referenceRange: List<ReferenceRange> = listOf(),
  /**
   * This observation is a group observation (e.g. a battery, a panel of tests, a set of vital sign
   * measurements) that includes the target as a member of the group.
   *
   * When using this element, an observation will typically have either a value or a set of related
   * resources, although both may be present in some cases. For a discussion on the ways
   * Observations can assembled in groups together, see [Notes](observation.html#obsgrouping) below.
   * Note that a system may calculate results from
   * [QuestionnaireResponse](questionnaireresponse.html) into a final score and represent the score
   * as an Observation.
   */
  public val hasMember: List<Reference> = listOf(),
  /**
   * The target resource that represents a measurement from which this observation value is derived.
   * For example, a calculated anion gap or a fetal measurement based on an ultrasound image.
   *
   * All the reference choices that are listed in this element can represent clinical observations
   * and other measurements that may be the source for a derived value. The most common reference
   * will be another Observation. For a discussion on the ways Observations can assembled in groups
   * together, see [Notes](observation.html#obsgrouping) below.
   */
  public val derivedFrom: List<Reference> = listOf(),
  /**
   * Some observations have multiple component observations. These component observations are
   * expressed as separate code value pairs that share the same attributes. Examples include
   * systolic and diastolic component observations for blood pressure measurement and multiple
   * component observations for genetics observations.
   *
   * For a discussion on the ways Observations can be assembled in groups together see
   * [Notes](observation.html#notes) below.
   */
  public val component: List<Component> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        code.toBuilder(),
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
    builder.triggeredBy = triggeredBy.toBuilderList()
    builder.partOf = partOf.toBuilderList()
    builder.statusReason = statusReason?.toBuilder()
    builder.category = category.toBuilderList()
    builder.subject = subject?.toBuilder()
    builder.focus = focus.toBuilderList()
    builder.organizer = organizer?.toBuilder()
    builder.encounter = encounter?.toBuilder()
    builder.effective = effective
    builder.issued = issued?.toBuilder()
    builder.performer = performer.toBuilderList()
    builder.`value` = `value`
    builder.dataAbsentReason = dataAbsentReason?.toBuilder()
    builder.interpretation = interpretation.toBuilderList()
    builder.context = context.toBuilderList()
    builder.note = note.toBuilderList()
    builder.bodySite = bodySite?.toBuilder()
    builder.bodyStructure = bodyStructure.toBuilderList()
    builder.method = method?.toBuilder()
    builder.specimen = specimen?.toBuilder()
    builder.device = device?.toBuilder()
    builder.supportingDevice = supportingDevice.toBuilderList()
    builder.referenceRange = referenceRange.toBuilderList()
    builder.hasMember = hasMember.toBuilderList()
    builder.derivedFrom = derivedFrom.toBuilderList()
    builder.component = component.toBuilderList()
    return builder
  }

  /** Identifies the observation(s) that triggered the performance of this observation. */
  @Serializable(with = ObservationTriggeredBySerializer::class)
  public data class TriggeredBy(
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
    /** Reference to the triggering observation. */
    public val observation: Reference,
    /** The type of trigger. Reflex | Repeat | Re-run. */
    public val type: Enumeration<TriggeredBytype>,
    /**
     * Provides the reason why this observation was performed as a result of the observation(s)
     * referenced.
     */
    public val reason: String? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          observation.toBuilder(),
          type,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.reason = reason?.toBuilder()
      return builder
    }

    public class Builder(
      /** Reference to the triggering observation. */
      public var observation: Reference.Builder,
      /** The type of trigger. Reflex | Repeat | Re-run. */
      public var type: Enumeration<TriggeredBytype>,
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
       * Provides the reason why this observation was performed as a result of the observation(s)
       * referenced.
       */
      public var reason: String.Builder? = null

      override fun build(): TriggeredBy =
        TriggeredBy(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          observation = observation.build(),
          type = type,
          reason = reason?.build(),
        )
    }
  }

  /**
   * Guidance on how to interpret the value by comparison to a normal or recommended range. Multiple
   * reference ranges are interpreted as an "OR". In other words, to represent two distinct target
   * populations, two `referenceRange` elements would be used.
   */
  @Serializable(with = ObservationReferenceRangeSerializer::class)
  public data class ReferenceRange(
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
     * The value of the low bound of the reference range.
     *
     * When low.comparator is not populated (the low.comparator element was not available prior to
     * FHIR R6), the low bound of the reference range endpoint is inclusive of the value (e.g.,
     * reference range is '>=5' - '<=9'). Alternatively, this can be specified explicitly by
     * populating low.comparator = '>='. When the low bound of the reference range endpoint is
     * intended to be exclusive of the value (e.g., reference range is '>5' - '<9'), this is
     * specified with low.comparator = '>'. If the low bound is omitted, it is assumed to be
     * meaningless (e.g., reference range is '<=2.3').
     */
    public val low: Quantity? = null,
    /**
     * The value of the high bound of the reference range.
     *
     * When high.comparator is not populated (the high.comparator element was not available prior to
     * FHIR R6), the high bound of the reference range endpoint is inclusive of the value (e.g.,
     * reference range is '>=5' - '<=9'). Alternatively, this can be specified explicitly by
     * populating high.comparator = '<='. When the high bound of the reference range endpoint is
     * intended to be exclusive of the value (e.g., reference range is '>5' - '<9'), this is
     * specified with high.comparator = '<'. If the high bound is omitted, it is assumed to be
     * meaningless (e.g., reference range is '>=2.3').
     */
    public val high: Quantity? = null,
    /** The value of the normal value of the reference range. */
    public val normalValue: CodeableConcept? = null,
    /**
     * Codes to indicate what part of the targeted reference population it applies to. For example,
     * the normal or therapeutic range.
     *
     * This SHOULD be populated if there is more than one range. If this element is not present then
     * the normal range is assumed.
     */
    public val type: CodeableConcept? = null,
    /**
     * Codes to indicate the target population this reference range applies to. For example, a
     * reference range may be based on the normal population or a particular sex or race. Multiple
     * `appliesTo` are interpreted as an "AND" of the target populations. For example, to represent
     * a target population of African American females, both a code of female and a code for African
     * American would be used.
     *
     * This SHOULD be populated if there is more than one range. If this element is not present then
     * the normal population is assumed.
     */
    public val appliesTo: List<CodeableConcept> = listOf(),
    /**
     * The age at which this reference range is applicable. This is a neonatal age (e.g. number of
     * weeks at term) if the meaning says so.
     */
    public val age: Range? = null,
    /**
     * Text based reference range in an observation which may be used when a quantitative range is
     * not appropriate for an observation. An example would be a reference value of "Negative" or a
     * list or table of "normals".
     */
    public val text: Markdown? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.low = low?.toBuilder()
      builder.high = high?.toBuilder()
      builder.normalValue = normalValue?.toBuilder()
      builder.type = type?.toBuilder()
      builder.appliesTo = appliesTo.toBuilderList()
      builder.age = age?.toBuilder()
      builder.text = text?.toBuilder()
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

      /**
       * The value of the low bound of the reference range.
       *
       * When low.comparator is not populated (the low.comparator element was not available prior to
       * FHIR R6), the low bound of the reference range endpoint is inclusive of the value (e.g.,
       * reference range is '>=5' - '<=9'). Alternatively, this can be specified explicitly by
       * populating low.comparator = '>='. When the low bound of the reference range endpoint is
       * intended to be exclusive of the value (e.g., reference range is '>5' - '<9'), this is
       * specified with low.comparator = '>'. If the low bound is omitted, it is assumed to be
       * meaningless (e.g., reference range is '<=2.3').
       */
      public var low: Quantity.Builder? = null

      /**
       * The value of the high bound of the reference range.
       *
       * When high.comparator is not populated (the high.comparator element was not available prior
       * to FHIR R6), the high bound of the reference range endpoint is inclusive of the value
       * (e.g., reference range is '>=5' - '<=9'). Alternatively, this can be specified explicitly
       * by populating high.comparator = '<='. When the high bound of the reference range endpoint
       * is intended to be exclusive of the value (e.g., reference range is '>5' - '<9'), this is
       * specified with high.comparator = '<'. If the high bound is omitted, it is assumed to be
       * meaningless (e.g., reference range is '>=2.3').
       */
      public var high: Quantity.Builder? = null

      /** The value of the normal value of the reference range. */
      public var normalValue: CodeableConcept.Builder? = null

      /**
       * Codes to indicate what part of the targeted reference population it applies to. For
       * example, the normal or therapeutic range.
       *
       * This SHOULD be populated if there is more than one range. If this element is not present
       * then the normal range is assumed.
       */
      public var type: CodeableConcept.Builder? = null

      /**
       * Codes to indicate the target population this reference range applies to. For example, a
       * reference range may be based on the normal population or a particular sex or race. Multiple
       * `appliesTo` are interpreted as an "AND" of the target populations. For example, to
       * represent a target population of African American females, both a code of female and a code
       * for African American would be used.
       *
       * This SHOULD be populated if there is more than one range. If this element is not present
       * then the normal population is assumed.
       */
      public var appliesTo: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * The age at which this reference range is applicable. This is a neonatal age (e.g. number of
       * weeks at term) if the meaning says so.
       */
      public var age: Range.Builder? = null

      /**
       * Text based reference range in an observation which may be used when a quantitative range is
       * not appropriate for an observation. An example would be a reference value of "Negative" or
       * a list or table of "normals".
       */
      public var text: Markdown.Builder? = null

      override fun build(): ReferenceRange =
        ReferenceRange(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          low = low?.build(),
          high = high?.build(),
          normalValue = normalValue?.build(),
          type = type?.build(),
          appliesTo = appliesTo.buildList(),
          age = age?.build(),
          text = text?.build(),
        )
    }
  }

  /**
   * Some observations have multiple component observations. These component observations are
   * expressed as separate code value pairs that share the same attributes. Examples include
   * systolic and diastolic component observations for blood pressure measurement and multiple
   * component observations for genetics observations.
   */
  @Serializable(with = ObservationComponentSerializer::class)
  public data class Component(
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
     * Describes what was observed. Sometimes this is called the observation "code".
     *
     * *All* code-value and component.code-component.value pairs need to be taken into account to
     * correctly understand the meaning of the observation.
     */
    public val code: CodeableConcept,
    /**
     * The information determined as a result of making the observation, if the information has a
     * simple value.
     *
     * Used when observation has a set of component observations:
     * - An observation may have both a value (e.g. an Apgar score) and component observations (the
     *   observations from which the Apgar score was derived).
     * - If a value is present, the datatype for this element should be determined by the `code`.
     * - *CodeableConcept* with just a text would be used instead of a string if the field was
     *   usually coded, or if the type associated with the `code` defines a coded value.
     * - *Attachment* is used if the observation result value is a binary file such as an image. If
     *   the observation result value is derived from the binary file (for example 'X' detected and
     *   here is the proof in this image), the binary file may be directly represented using
     *   *DocumentReference* and referenced by `derivedFrom`.
     * - If a value is present, the datatype for this element should be determined by the `code`.
     * - *CodeableConcept* with just a text would be used instead of a string if the field was
     *   usually coded, or if the type associated with the `code` defines a coded value.
     * - *Attachment* is used if the observation result value is a binary file such as an image. If
     *   the observation result value is derived from the binary file (for example 'X' detected and
     *   here is the proof in this image), the binary file may be directly represented using
     *   *DocumentReference* and referenced by `derivedFrom`.
     * - For additional guidance, see the [Notes section](observation.html#notes) below.
     */
    public val `value`: Value? = null,
    /**
     * Provides a reason why the expected value in the element Observation.component.value[x] is
     * missing.
     *
     * "Null" or exceptional values can be represented two ways in FHIR Observations. One way is to
     * simply include them in the value set and represent the exceptions in the value. For example,
     * measurement values for a serology test could be "detected", "not detected", "inconclusive",
     * or "test not done".
     *
     * The alternate way is to use the value element for actual observations and use the explicit
     * dataAbsentReason element to record exceptional values. For example, the dataAbsentReason code
     * "error" could be used when the measurement was not completed. Because of these options,
     * use-case agreements are required to interpret general observations for exceptional values.
     */
    public val dataAbsentReason: CodeableConcept? = null,
    /**
     * A categorical assessment of an observation value. For example, high, low, normal.
     *
     * Historically used for laboratory results (known as 'abnormal flag' ), its use extends to
     * other use cases where coded interpretations are relevant. Often reported as one or more
     * simple compact codes this element is often placed adjacent to the result value in reports and
     * flow sheets to signal the meaning/normalcy status of the result.
     */
    public val interpretation: List<CodeableConcept> = listOf(),
    /**
     * Guidance on how to interpret the value by comparison to a normal or recommended range.
     *
     * Most observations only have one generic reference range. Systems MAY choose to restrict to
     * only supplying the relevant reference range based on knowledge about the patient (e.g.,
     * specific to the patient's age, gender, weight and other factors), but this might not be
     * possible or appropriate. Whenever more than one reference range is supplied, the differences
     * between them SHOULD be provided in the reference range and/or age properties.
     */
    public val referenceRange: List<ReferenceRange> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(code.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.`value` = `value`
      builder.dataAbsentReason = dataAbsentReason?.toBuilder()
      builder.interpretation = interpretation.toBuilderList()
      builder.referenceRange = referenceRange.toBuilderList()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asString(): String? = this as? String

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asInteger(): Integer? = this as? Integer

      public fun asRange(): Range? = this as? Range

      public fun asRatio(): Ratio? = this as? Ratio

      public fun asSampledData(): SampledData? = this as? SampledData

      public fun asTime(): Time? = this as? Time

      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asPeriod(): Period? = this as? Period

      public fun asAttachment(): Attachment? = this as? Attachment

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Value

      public data class SampledData(override val `value`: dev.ohs.fhir.model.SampledData) : Value

      public data class Time(override val `value`: dev.ohs.fhir.model.Time) : Value

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Value

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

      public data class Attachment(override val `value`: dev.ohs.fhir.model.Attachment) : Value

      public companion object {
        internal fun from(
          quantityValue: dev.ohs.fhir.model.Quantity?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          stringValue: dev.ohs.fhir.model.String?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          integerValue: dev.ohs.fhir.model.Integer?,
          rangeValue: dev.ohs.fhir.model.Range?,
          ratioValue: dev.ohs.fhir.model.Ratio?,
          sampledDataValue: dev.ohs.fhir.model.SampledData?,
          timeValue: dev.ohs.fhir.model.Time?,
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          periodValue: dev.ohs.fhir.model.Period?,
          attachmentValue: dev.ohs.fhir.model.Attachment?,
        ): Value? {
          if (quantityValue != null) return Quantity(quantityValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (stringValue != null) return String(stringValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (integerValue != null) return Integer(integerValue)
          if (rangeValue != null) return Range(rangeValue)
          if (ratioValue != null) return Ratio(ratioValue)
          if (sampledDataValue != null) return SampledData(sampledDataValue)
          if (timeValue != null) return Time(timeValue)
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (periodValue != null) return Period(periodValue)
          if (attachmentValue != null) return Attachment(attachmentValue)
          return null
        }
      }
    }

    public class Builder(
      /**
       * Describes what was observed. Sometimes this is called the observation "code".
       *
       * *All* code-value and component.code-component.value pairs need to be taken into account to
       * correctly understand the meaning of the observation.
       */
      public var code: CodeableConcept.Builder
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
       * The information determined as a result of making the observation, if the information has a
       * simple value.
       *
       * Used when observation has a set of component observations:
       * - An observation may have both a value (e.g. an Apgar score) and component observations
       *   (the observations from which the Apgar score was derived).
       * - If a value is present, the datatype for this element should be determined by the `code`.
       * - *CodeableConcept* with just a text would be used instead of a string if the field was
       *   usually coded, or if the type associated with the `code` defines a coded value.
       * - *Attachment* is used if the observation result value is a binary file such as an image.
       *   If the observation result value is derived from the binary file (for example 'X' detected
       *   and here is the proof in this image), the binary file may be directly represented using
       *   *DocumentReference* and referenced by `derivedFrom`.
       * - If a value is present, the datatype for this element should be determined by the `code`.
       * - *CodeableConcept* with just a text would be used instead of a string if the field was
       *   usually coded, or if the type associated with the `code` defines a coded value.
       * - *Attachment* is used if the observation result value is a binary file such as an image.
       *   If the observation result value is derived from the binary file (for example 'X' detected
       *   and here is the proof in this image), the binary file may be directly represented using
       *   *DocumentReference* and referenced by `derivedFrom`.
       * - For additional guidance, see the [Notes section](observation.html#notes) below.
       */
      public var `value`: Value? = null

      /**
       * Provides a reason why the expected value in the element Observation.component.value[x] is
       * missing.
       *
       * "Null" or exceptional values can be represented two ways in FHIR Observations. One way is
       * to simply include them in the value set and represent the exceptions in the value. For
       * example, measurement values for a serology test could be "detected", "not detected",
       * "inconclusive", or "test not done".
       *
       * The alternate way is to use the value element for actual observations and use the explicit
       * dataAbsentReason element to record exceptional values. For example, the dataAbsentReason
       * code "error" could be used when the measurement was not completed. Because of these
       * options, use-case agreements are required to interpret general observations for exceptional
       * values.
       */
      public var dataAbsentReason: CodeableConcept.Builder? = null

      /**
       * A categorical assessment of an observation value. For example, high, low, normal.
       *
       * Historically used for laboratory results (known as 'abnormal flag' ), its use extends to
       * other use cases where coded interpretations are relevant. Often reported as one or more
       * simple compact codes this element is often placed adjacent to the result value in reports
       * and flow sheets to signal the meaning/normalcy status of the result.
       */
      public var interpretation: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Guidance on how to interpret the value by comparison to a normal or recommended range.
       *
       * Most observations only have one generic reference range. Systems MAY choose to restrict to
       * only supplying the relevant reference range based on knowledge about the patient (e.g.,
       * specific to the patient's age, gender, weight and other factors), but this might not be
       * possible or appropriate. Whenever more than one reference range is supplied, the
       * differences between them SHOULD be provided in the reference range and/or age properties.
       */
      public var referenceRange: MutableList<ReferenceRange.Builder> = mutableListOf()

      override fun build(): Component =
        Component(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.build(),
          `value` = `value`,
          dataAbsentReason = dataAbsentReason?.build(),
          interpretation = interpretation.buildList(),
          referenceRange = referenceRange.buildList(),
        )
    }
  }

  public sealed interface Effective : FhirChoice {
    public fun asDateTime(): DateTime? = this as? DateTime

    public fun asPeriod(): Period? = this as? Period

    public fun asTiming(): Timing? = this as? Timing

    public fun asInstant(): Instant? = this as? Instant

    public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Effective

    public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Effective

    public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) : Effective

    public data class Instant(override val `value`: dev.ohs.fhir.model.Instant) : Effective

    public companion object {
      internal fun from(
        dateTimeValue: dev.ohs.fhir.model.DateTime?,
        periodValue: dev.ohs.fhir.model.Period?,
        timingValue: dev.ohs.fhir.model.Timing?,
        instantValue: dev.ohs.fhir.model.Instant?,
      ): Effective? {
        if (dateTimeValue != null) return DateTime(dateTimeValue)
        if (periodValue != null) return Period(periodValue)
        if (timingValue != null) return Timing(timingValue)
        if (instantValue != null) return Instant(instantValue)
        return null
      }
    }
  }

  public sealed interface Value : FhirChoice {
    public fun asQuantity(): Quantity? = this as? Quantity

    public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

    public fun asString(): String? = this as? String

    public fun asBoolean(): Boolean? = this as? Boolean

    public fun asInteger(): Integer? = this as? Integer

    public fun asRange(): Range? = this as? Range

    public fun asRatio(): Ratio? = this as? Ratio

    public fun asSampledData(): SampledData? = this as? SampledData

    public fun asTime(): Time? = this as? Time

    public fun asDateTime(): DateTime? = this as? DateTime

    public fun asPeriod(): Period? = this as? Period

    public fun asAttachment(): Attachment? = this as? Attachment

    public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      Value

    public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

    public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

    public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Value

    public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

    public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Value

    public data class SampledData(override val `value`: dev.ohs.fhir.model.SampledData) : Value

    public data class Time(override val `value`: dev.ohs.fhir.model.Time) : Value

    public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Value

    public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

    public data class Attachment(override val `value`: dev.ohs.fhir.model.Attachment) : Value

    public companion object {
      internal fun from(
        quantityValue: dev.ohs.fhir.model.Quantity?,
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        stringValue: dev.ohs.fhir.model.String?,
        booleanValue: dev.ohs.fhir.model.Boolean?,
        integerValue: dev.ohs.fhir.model.Integer?,
        rangeValue: dev.ohs.fhir.model.Range?,
        ratioValue: dev.ohs.fhir.model.Ratio?,
        sampledDataValue: dev.ohs.fhir.model.SampledData?,
        timeValue: dev.ohs.fhir.model.Time?,
        dateTimeValue: dev.ohs.fhir.model.DateTime?,
        periodValue: dev.ohs.fhir.model.Period?,
        attachmentValue: dev.ohs.fhir.model.Attachment?,
      ): Value? {
        if (quantityValue != null) return Quantity(quantityValue)
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        if (stringValue != null) return String(stringValue)
        if (booleanValue != null) return Boolean(booleanValue)
        if (integerValue != null) return Integer(integerValue)
        if (rangeValue != null) return Range(rangeValue)
        if (ratioValue != null) return Ratio(ratioValue)
        if (sampledDataValue != null) return SampledData(sampledDataValue)
        if (timeValue != null) return Time(timeValue)
        if (dateTimeValue != null) return DateTime(dateTimeValue)
        if (periodValue != null) return Period(periodValue)
        if (attachmentValue != null) return Attachment(attachmentValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * The status of the result value.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid.
     */
    public var status: Enumeration<ObservationStatus>,
    /**
     * Describes what was observed. Sometimes this is called the observation "name".
     *
     * *All* code-value and, if present, component.code-component.value pairs need to be taken into
     * account to correctly understand the meaning of the observation. All codings in
     * Observation.code are expected to be sufficiently precise to allow a user with the code and
     * value to be able to understand the value - though not all codes will necessarily convey the
     * same level of detail. Codings in Observation.category SHOULD be concepts that are too broad
     * to be able to understand the meaning of the Observation.value without also having an
     * Observation.code.
     *
     * See [Interoperability Issues using code value pairs in FHIR](observation.html#code-interop)
     * for additional information.
     */
    public var code: CodeableConcept.Builder,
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

    /** A unique identifier assigned to this observation. */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * A plan, proposal or order that is fulfilled in whole or in part by this event. For example, a
     * MedicationRequest may require a patient to have laboratory test performed before it is
     * dispensed.
     */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /** Identifies the observation(s) that triggered the performance of this observation. */
    public var triggeredBy: MutableList<TriggeredBy.Builder> = mutableListOf()

    /**
     * A larger event of which this particular Observation is a component or step. For example, an
     * observation as part of a procedure.
     *
     * To link an Observation to an Encounter use `encounter`. See the
     * [Notes](observation.html#obsgrouping) below for guidance on referencing another Observation.
     */
    public var partOf: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Captures the reason for the current state of the Observation.
     *
     * This is generally only used for "exception" statuses such as "not-done", "suspended" or
     * "cancelled".
     */
    public var statusReason: CodeableConcept.Builder? = null

    /**
     * A code that classifies the general type of observation being made.
     *
     * In addition to the required category valueset, this element allows various categorization
     * schemes based on the owner’s definition of the category and effectively multiple categories
     * can be used at once. The level of granularity is defined by the category concepts in the
     * value set.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * The patient, or group of patients, location, device, organization, procedure or practitioner
     * this observation is about and into whose or what record the observation is placed. If the
     * actual focus of the observation is different from the subject (or a sample of, part, or
     * region of the subject), the `focus` element or the `code` itself specifies the actual focus
     * of the observation.
     *
     * One would expect this element to be a cardinality of 1..1. The only circumstance in which the
     * subject can be missing is when the observation is made by a device that does not know the
     * patient. In this case, the observation SHALL be matched to a patient through some
     * context/channel matching technique, and at this point, the observation should be updated. The
     * subject of an Observation may in some cases be a procedure. This supports the regulatory
     * inspection use case where observations are captured during inspections of a procedure that is
     * being performed (independent of any particular patient or whether patient related at all).
     */
    public var subject: Reference.Builder? = null

    /**
     * The actual focus of an observation when it is not the subject of record representing
     * something or someone associated with the patient such as a spouse, parent, fetus, or donor.
     * For example, fetus observations in a mother's record. The focus of an observation could also
     * be an existing condition, an intervention, the subject's diet, another observation of the
     * subject, or a body structure such as tumor or implanted device. An example use case would be
     * using the Observation resource to capture whether the mother is trained to change her child's
     * tracheostomy tube. In this example, the child is the patient of record and the mother is the
     * focus. As another use case,
     *
     * a caregiver (RelatedPerson) has back strain and is unable to provide ADL support to a patient
     * (Subject).
     *
     * Examples demonstrating the use of subject and focus in an Observation:
     *
     * - A parent is trained to change their child's tracheostomy tube. The child is the subject,
     *   and the parent is the focus.
     *
     * - A fetal heart rate recorded in a mother's record. The mother is the subject, and the fetus
     *   is the focus.
     *
     * - Features of a body structure, such as a tumor. The patient is the subject, and the specific
     *   body structure is the focus.
     *
     * - Metrics captured from a medical device. The patient-attached device is the subject, the
     *   specific device metric is the focus, and the observing device itself is referenced in
     *   .device.
     */
    public var focus: MutableList<Reference.Builder> = mutableListOf()

    /**
     * This observation serves as an organizer or grouper for a set of (one or more)
     * sub-observations.
     *
     * An observation that is an organizer/grouper does not have a value (or dataAbsentReason) of
     * its own - all values are included in the sub-observations. The sub-observations are linked
     * using hasMember element references (in some instances there may be no hasMember references,
     * as it is possible that the organizer/grouper observation may be created first, and the
     * sub-observations are not created until a later time). An organizer/grouper observation also
     * does not contain any components.
     */
    public var organizer: Boolean.Builder? = null

    /**
     * The healthcare event (e.g. a patient and healthcare provider interaction) during which this
     * observation is made.
     *
     * This will typically be the encounter the event occurred within, but some events may be
     * initiated prior to or after the official completion of an encounter but still be tied to the
     * context of the encounter (e.g. pre-admission laboratory tests).
     */
    public var encounter: Reference.Builder? = null

    /**
     * The time or time-period the observed value is asserted as being true. For biological
     * subjects - e.g. human patients - this is usually called the "physiologically relevant time".
     * This is usually either the time of the procedure or of specimen collection, but very often
     * the source of the date/time is not known, only the date/time itself.
     *
     * At least a date should be present unless this observation is a historical report. For
     * recording imprecise or "fuzzy" times (For example, a blood glucose measurement taken "after
     * breakfast") use the [Timing](datatypes.html#timing) datatype which allow the measurement to
     * be tied to regular life events.
     */
    public var effective: Effective? = null

    /**
     * The date and time this version of the observation was made available to providers, typically
     * after the results have been reviewed and verified.
     *
     * For Observations that don't require review and verification, it may be the same as the
     * [`lastUpdated` ](resource-definitions.html#Meta.lastUpdated) time of the resource itself. For
     * Observations that do require review and verification for certain updates, it might not be the
     * same as the `lastUpdated` time of the resource itself due to a non-clinically significant
     * update that doesn't require the new version to be reviewed and verified again.
     */
    public var issued: Instant.Builder? = null

    /**
     * Who was responsible for asserting the observed value as "true".
     *
     * Group is only allowed in the circumstance where the group represents a family or a household,
     * and should not represent groups of Practitioners where other more specific resources can be
     * used instead.
     */
    public var performer: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The information determined as a result of making the observation, if the information has a
     * simple value.
     *
     * - An observation may have:
     *     1. a single value here
     *     1. both a value and a set of related or component values
     *     1. only a set of related or component values.
     * - If a value is present, the datatype for this element should be determined by the `code`.
     * - *CodeableConcept* with just a text would be used instead of a string if the field was
     *   usually coded, or if the type associated with the `code` defines a coded value.
     * - *Attachment* is used if the observation result value is a binary file such as an image. If
     *   the observation result value is derived from the binary file (for example 'X' detected and
     *   here is the proof in this image), the binary file may be directly represented using
     *   *DocumentReference* and referenced by `derivedFrom`.
     * - For additional guidance, see the [Notes section](observation.html#notes) below.
     * - See [Interoperability Issues using code value pairs in FHIR](observation.html#code-interop)
     *   for additional information.
     */
    public var `value`: Value? = null

    /**
     * Provides a reason why the expected value in the element Observation.value[x] is missing.
     *
     * Null or exceptional values can be represented two ways in FHIR Observations. One way is to
     * simply include them in the value set and represent the exceptions in the value. For example,
     * measurement values for a serology test could be "detected", "not detected", "inconclusive",
     * or "specimen unsatisfactory".
     *
     * The alternate way is to use the value element for actual observations and use the explicit
     * dataAbsentReason element to record exceptional values. For example, the dataAbsentReason code
     * "error" could be used when the measurement was not completed.
     */
    public var dataAbsentReason: CodeableConcept.Builder? = null

    /**
     * A categorical assessment of an observation value. For example, high, low, normal.
     *
     * Historically used for laboratory results (known as 'abnormal flag' ), its use extends to
     * other use cases where coded interpretations are relevant. Often reported as one or more
     * simple compact codes this element is often placed adjacent to the result value in reports and
     * flow sheets to signal the meaning/normalcy status of the result.
     */
    public var interpretation: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Contextual information that is relevant to understanding the observation value or
     * interpretation. The referenced information may be concurrent or precede the observation.
     *
     * This element provides essential contextual information that affects how the observation
     * should be interpreted. For example, knowing that a patient is diabetic, fasting, or
     * paraplegic may be critical to properly understanding lab results or other observations.
     * Similarly, information about the timing, view, or imaging mode may be relevant to
     * understanding an imaging measurement. This element is intended for interpretive context and
     * not for conveying order, request, or fulfillment workflow information.
     */
    public var context: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Comments about the observation or the results.
     *
     * May include general statements about the observation, or statements about significant,
     * unexpected or unreliable results values, or information about its source when relevant to its
     * interpretation.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * DEPRECATED: This element is deprecated. Use bodyStructure instead. Indicates the site on the
     * subject's body where the observation was made (i.e. the target site).
     *
     * DEPRECATED: Use bodyStructure instead. Only used if not implicit in code found in
     * Observation.code. In many systems, this may be represented as a related observation instead
     * of an inline component.
     */
    public var bodySite: CodeableConcept.Builder? = null

    /**
     * Indicates the body structure on the subject's body where the observation was made (i.e. the
     * target site).
     *
     * Only used if not implicit in code found in Observation.code. In many systems, this may be
     * represented as a related observation instead of an inline component. Use this element instead
     * of the deprecated bodySite element.
     */
    public var bodyStructure: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Indicates the mechanism used to perform the observation.
     *
     * Only used if not implicit in code for Observation.code.
     */
    public var method: CodeableConcept.Builder? = null

    /**
     * The specimen that was used when this observation was made.
     *
     * SHOULD be used when the observation is performed on a specimen. The type of specimen SHOULD
     * be consistent with anything implied in the `Observation.code` value.
     */
    public var specimen: Reference.Builder? = null

    /**
     * A reference to the device that generates the measurements or the device settings for the
     * device.
     *
     * Note that this is not meant to represent a device involved in the transmission of the result,
     * e.g., a gateway. Such devices may be documented using the Provenance resource where relevant.
     */
    public var device: Reference.Builder? = null

    /**
     * A reference to additional devices, kits, or reagents (e.g., Test Kit, Calibration Kit, QC
     * materials) used to support the generation of the measurement.
     */
    public var supportingDevice: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Guidance on how to interpret the value by comparison to a normal or recommended range.
     * Multiple reference ranges are interpreted as an "OR". In other words, to represent two
     * distinct target populations, two `referenceRange` elements would be used.
     *
     * Most observations only have one generic reference range. Systems MAY choose to restrict to
     * only supplying the relevant reference range based on knowledge about the patient (e.g.,
     * specific to the patient's age, gender, weight and other factors), but this might not be
     * possible or appropriate. Whenever more than one reference range is supplied, the differences
     * between them SHOULD be provided in the reference range and/or age properties.
     */
    public var referenceRange: MutableList<ReferenceRange.Builder> = mutableListOf()

    /**
     * This observation is a group observation (e.g. a battery, a panel of tests, a set of vital
     * sign measurements) that includes the target as a member of the group.
     *
     * When using this element, an observation will typically have either a value or a set of
     * related resources, although both may be present in some cases. For a discussion on the ways
     * Observations can assembled in groups together, see [Notes](observation.html#obsgrouping)
     * below. Note that a system may calculate results from
     * [QuestionnaireResponse](questionnaireresponse.html) into a final score and represent the
     * score as an Observation.
     */
    public var hasMember: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The target resource that represents a measurement from which this observation value is
     * derived. For example, a calculated anion gap or a fetal measurement based on an ultrasound
     * image.
     *
     * All the reference choices that are listed in this element can represent clinical observations
     * and other measurements that may be the source for a derived value. The most common reference
     * will be another Observation. For a discussion on the ways Observations can assembled in
     * groups together, see [Notes](observation.html#obsgrouping) below.
     */
    public var derivedFrom: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Some observations have multiple component observations. These component observations are
     * expressed as separate code value pairs that share the same attributes. Examples include
     * systolic and diastolic component observations for blood pressure measurement and multiple
     * component observations for genetics observations.
     *
     * For a discussion on the ways Observations can be assembled in groups together see
     * [Notes](observation.html#notes) below.
     */
    public var component: MutableList<Component.Builder> = mutableListOf()

    override fun build(): Observation =
      Observation(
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
        triggeredBy = triggeredBy.buildList(),
        partOf = partOf.buildList(),
        status = status,
        statusReason = statusReason?.build(),
        category = category.buildList(),
        code = code.build(),
        subject = subject?.build(),
        focus = focus.buildList(),
        organizer = organizer?.build(),
        encounter = encounter?.build(),
        effective = effective,
        issued = issued?.build(),
        performer = performer.buildList(),
        `value` = `value`,
        dataAbsentReason = dataAbsentReason?.build(),
        interpretation = interpretation.buildList(),
        context = context.buildList(),
        note = note.buildList(),
        bodySite = bodySite?.build(),
        bodyStructure = bodyStructure.buildList(),
        method = method?.build(),
        specimen = specimen?.build(),
        device = device?.build(),
        supportingDevice = supportingDevice.buildList(),
        referenceRange = referenceRange.buildList(),
        hasMember = hasMember.buildList(),
        derivedFrom = derivedFrom.buildList(),
        component = component.buildList(),
      )
  }
}
