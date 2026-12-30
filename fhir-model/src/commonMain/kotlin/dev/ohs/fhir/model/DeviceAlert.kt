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

import dev.ohs.fhir.model.serializers.DeviceAlertDerivedFromSerializer
import dev.ohs.fhir.model.serializers.DeviceAlertSerializer
import dev.ohs.fhir.model.serializers.DeviceAlertSignalSerializer
import dev.ohs.fhir.model.terminologies.DeviceAlertStatusCodes
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Describes a physiological or technical alert condition report originated by a device. The
 * DeviceAlert resource is derived from the ISO/IEEE 11073-10201 Domain Information Model standard,
 * but is more widely applicable.
 */
@Serializable(with = DeviceAlertSerializer::class)
@SerialName("DeviceAlert")
public data class DeviceAlert(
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
   * Business identifiers assigned to this alert, by the source device, gateway software,
   * manufacturers, or other systems or organizations. These identifiers remain constant as the
   * resource is updated and propagates from server to server.
   *
   * Note: This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices may occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types. For identifiers assigned to an alert by the device or gateway software, the
   * `system` element of the identifier might be set to an identifier of the device.
   */
  public val identifier: List<Identifier> = listOf(),
  /** The procedure (or procedures) during which the alert condition was raised. */
  public val procedure: List<Reference> = listOf(),
  /**
   * The current state of the device alert.
   *
   * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
   * when the authoring system is not sure what the current status is.
   */
  public val status: Enumeration<DeviceAlertStatusCodes>,
  /**
   * Partitions the device alert into one or more categories that can be used to filter searching,
   * to govern access control and/or to guide system behavior.
   *
   * Categorization might be done automatically (inferred by code) or manually by user assertion.
   * The absence of a category may limit the ability to determine when the element should be
   * handled, so strong consideration should be given to how systems will be able to determine
   * category values for legacy data and how data that cannot be categorized will be handled. As
   * well, some categories might not be mutually exclusive, so systems should prepare for multiple
   * declared categories - even within a single category 'axis'.
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * The particular kind of alert, such as whether it is related to the patient condition; to
   * irregular device state; or to workflow or regular device state, such as timers.
   */
  public val type: CodeableConcept? = null,
  /**
   * The urgency by which the condition ought to be addressed. The alert priority is usually
   * reported by the source device. The element MAY be omitted if the priority is unknown.
   */
  public val priority: CodeableConcept? = null,
  /** A code that indicates the specific condition that triggered the alert. */
  public val code: CodeableConcept,
  /** Who or what the alert is about. */
  public val subject: Reference,
  /** The Encounter during which the alert condition was raised. */
  public val encounter: Reference? = null,
  /**
   * This element is used to record the time period when the alert condition did occur or is
   * occurring.
   *
   * This element is used to record the time period during which the alert condition is or was
   * active. The absence of `occurrence.end` usually indicates that the alert condition was ongoing
   * at the last update. Coincident `occurrence.start` and `occurrence.end` values allow the
   * expression of instantaneous alert conditions. Implementers should remain aware that partially
   * specified `dateTime` values for `occurrence.start` or `occurrence.end` are ambiguous about what
   * point in time they represent. Corner cases, such representing an alert condition known to be
   * ongoing without knowledge of the start time, may require special handling such as use of
   * [extensions](extensibility.html)—consult relevant implementation guides.
   */
  public val occurrence: Period,
  /**
   * Indicates the device that detected the alert condition. The device could be a top-level Device
   * or component Device (such as an MDS, VMD, or Channel); or might identify the specific
   * DeviceMetric of a Device (e.g., a heart rate reading) that was in an alert condition.
   */
  public val device: Reference? = null,
  /** An indication of whether (true) or not (false) the alert condition has been acknowledged. */
  public val acknowledged: Boolean? = null,
  /** An indication of who or what acknowledged the alert condition. */
  public val acknowledgedBy: Reference? = null,
  /**
   * The principal physical location of the subject at the time the alert condition occurred. This
   * could be different from the location of the alerting device at that time, and from the current
   * location of either the subject or the alert condition detecting device.
   */
  public val location: Reference? = null,
  /** The value causing the alert condition. */
  public val derivedFrom: List<DerivedFrom> = listOf(),
  /**
   * The label might combine information from the alert code, priority, the measurement type,
   * measurement value, body sites and other sources, e.g., “HR > 180”.
   */
  public val label: String? = null,
  /** Annunciation or notification of the alert condition. */
  public val signal: List<Signal> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        code.toBuilder(),
        subject.toBuilder(),
        occurrence.toBuilder(),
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
    builder.procedure = procedure.toBuilderList()
    builder.category = category.toBuilderList()
    builder.type = type?.toBuilder()
    builder.priority = priority?.toBuilder()
    builder.encounter = encounter?.toBuilder()
    builder.device = device?.toBuilder()
    builder.acknowledged = acknowledged?.toBuilder()
    builder.acknowledgedBy = acknowledgedBy?.toBuilder()
    builder.location = location?.toBuilder()
    builder.derivedFrom = derivedFrom.toBuilderList()
    builder.label = label?.toBuilder()
    builder.signal = signal.toBuilderList()
    return builder
  }

  /** The value causing the alert condition. */
  @Serializable(with = DeviceAlertDerivedFromSerializer::class)
  public data class DerivedFrom(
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
     * Indicates the Observation whose value is causing the alert condition; or, if `component` is
     * present, the Observation with a component causing the alert condition.
     */
    public val observation: Reference,
    /**
     * If applicable, the code of the component (of the Observation identified in
     * `derivedFrom.observation`) having a value causing the alert condition. This might be used
     * when the alert is associated with a specific component of an Observation, rather than the
     * overall Observation; for example, a low diastolic blood pressure. Since the component is
     * identified by matching `Observation.component.code`, if more than one component have the same
     * code, the specific component is ambiguous. Repetitions of this element indicate additional
     * components contributing to the alert condition.
     */
    public val component: Coding? = null,
    /**
     * The limits beyond which a value was detected to cause the alert condition. The actual value
     * is the `Observation.value[x]` referenced by `derivedFrom.observation` or, if specified, the
     * `Observation.component.value[x]` of the component (with `Observation.component.code` matching
     * `derivedFrom.component`) of the reference Observation.
     */
    public val limit: Range? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(observation.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.component = component?.toBuilder()
      builder.limit = limit?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * Indicates the Observation whose value is causing the alert condition; or, if `component` is
       * present, the Observation with a component causing the alert condition.
       */
      public var observation: Reference.Builder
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
       * If applicable, the code of the component (of the Observation identified in
       * `derivedFrom.observation`) having a value causing the alert condition. This might be used
       * when the alert is associated with a specific component of an Observation, rather than the
       * overall Observation; for example, a low diastolic blood pressure. Since the component is
       * identified by matching `Observation.component.code`, if more than one component have the
       * same code, the specific component is ambiguous. Repetitions of this element indicate
       * additional components contributing to the alert condition.
       */
      public var component: Coding.Builder? = null

      /**
       * The limits beyond which a value was detected to cause the alert condition. The actual value
       * is the `Observation.value[x]` referenced by `derivedFrom.observation` or, if specified, the
       * `Observation.component.value[x]` of the component (with `Observation.component.code`
       * matching `derivedFrom.component`) of the reference Observation.
       */
      public var limit: Range.Builder? = null

      override fun build(): DerivedFrom =
        DerivedFrom(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          observation = observation.build(),
          component = component?.build(),
          limit = limit?.build(),
        )
    }
  }

  /** Annunciation or notification of the alert condition. */
  @Serializable(with = DeviceAlertSignalSerializer::class)
  public data class Signal(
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
     * Business identifier for the logical alert signal instance. The same identifier can be used
     * across multiple DeviceAlert.signal elements to represent state changes of the same signal
     * over time.
     */
    public val identifier: List<Identifier> = listOf(),
    /**
     * The activation state of the signal, e.g., whether it is activated, deactivated or temporarily
     * deactivated (i.e., paused). An activated signal is not necessarily present; a present signal
     * is always activated.
     */
    public val activationState: CodeableConcept,
    /**
     * Indicates whether signal annunciation is occurring, along with the underlying reason. An `on`
     * signal is currently being annunciated; a `latched` signal is currently being annunciated
     * although the alert condition has ended; an `off` signal is not currently being annunciated;
     * and an `acknowledged` signal is not currently being annunciated because the user has
     * acknowledged the signal.
     */
    public val presence: CodeableConcept? = null,
    /**
     * Signalling by the source device is local; signalling elsewhere is considered remote. A
     * reference to the "top level" signalling device could also be present.
     */
    public val annunciator: CodeableReference? = null,
    /** How the signal is being annunciated. */
    public val manifestation: CodeableConcept? = null,
    /**
     * Details of the signal manifestation, such as a 1 meter visual indicator or a 4 meter visual
     * indicator.
     */
    public val type: List<CodeableConcept> = listOf(),
    /**
     * The period during which the signal was in the indicated state. If no `period.end` is
     * indicated, the signalling state is presumed to be on-going at last update.
     */
    public val period: Period? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(activationState.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.identifier = identifier.toBuilderList()
      builder.presence = presence?.toBuilder()
      builder.annunciator = annunciator?.toBuilder()
      builder.manifestation = manifestation?.toBuilder()
      builder.type = type.toBuilderList()
      builder.period = period?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * The activation state of the signal, e.g., whether it is activated, deactivated or
       * temporarily deactivated (i.e., paused). An activated signal is not necessarily present; a
       * present signal is always activated.
       */
      public var activationState: CodeableConcept.Builder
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
       * Business identifier for the logical alert signal instance. The same identifier can be used
       * across multiple DeviceAlert.signal elements to represent state changes of the same signal
       * over time.
       */
      public var identifier: MutableList<Identifier.Builder> = mutableListOf()

      /**
       * Indicates whether signal annunciation is occurring, along with the underlying reason. An
       * `on` signal is currently being annunciated; a `latched` signal is currently being
       * annunciated although the alert condition has ended; an `off` signal is not currently being
       * annunciated; and an `acknowledged` signal is not currently being annunciated because the
       * user has acknowledged the signal.
       */
      public var presence: CodeableConcept.Builder? = null

      /**
       * Signalling by the source device is local; signalling elsewhere is considered remote. A
       * reference to the "top level" signalling device could also be present.
       */
      public var annunciator: CodeableReference.Builder? = null

      /** How the signal is being annunciated. */
      public var manifestation: CodeableConcept.Builder? = null

      /**
       * Details of the signal manifestation, such as a 1 meter visual indicator or a 4 meter visual
       * indicator.
       */
      public var type: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * The period during which the signal was in the indicated state. If no `period.end` is
       * indicated, the signalling state is presumed to be on-going at last update.
       */
      public var period: Period.Builder? = null

      override fun build(): Signal =
        Signal(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          identifier = identifier.buildList(),
          activationState = activationState.build(),
          presence = presence?.build(),
          annunciator = annunciator?.build(),
          manifestation = manifestation?.build(),
          type = type.buildList(),
          period = period?.build(),
        )
    }
  }

  public class Builder(
    /**
     * The current state of the device alert.
     *
     * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
     * when the authoring system is not sure what the current status is.
     */
    public var status: Enumeration<DeviceAlertStatusCodes>,
    /** A code that indicates the specific condition that triggered the alert. */
    public var code: CodeableConcept.Builder,
    /** Who or what the alert is about. */
    public var subject: Reference.Builder,
    /**
     * This element is used to record the time period when the alert condition did occur or is
     * occurring.
     *
     * This element is used to record the time period during which the alert condition is or was
     * active. The absence of `occurrence.end` usually indicates that the alert condition was
     * ongoing at the last update. Coincident `occurrence.start` and `occurrence.end` values allow
     * the expression of instantaneous alert conditions. Implementers should remain aware that
     * partially specified `dateTime` values for `occurrence.start` or `occurrence.end` are
     * ambiguous about what point in time they represent. Corner cases, such representing an alert
     * condition known to be ongoing without knowledge of the start time, may require special
     * handling such as use of [extensions](extensibility.html)—consult relevant implementation
     * guides.
     */
    public var occurrence: Period.Builder,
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
     * Business identifiers assigned to this alert, by the source device, gateway software,
     * manufacturers, or other systems or organizations. These identifiers remain constant as the
     * resource is updated and propagates from server to server.
     *
     * Note: This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices may occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types. For identifiers assigned to an alert by the device or gateway
     * software, the `system` element of the identifier might be set to an identifier of the device.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** The procedure (or procedures) during which the alert condition was raised. */
    public var procedure: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Partitions the device alert into one or more categories that can be used to filter searching,
     * to govern access control and/or to guide system behavior.
     *
     * Categorization might be done automatically (inferred by code) or manually by user assertion.
     * The absence of a category may limit the ability to determine when the element should be
     * handled, so strong consideration should be given to how systems will be able to determine
     * category values for legacy data and how data that cannot be categorized will be handled. As
     * well, some categories might not be mutually exclusive, so systems should prepare for multiple
     * declared categories - even within a single category 'axis'.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * The particular kind of alert, such as whether it is related to the patient condition; to
     * irregular device state; or to workflow or regular device state, such as timers.
     */
    public var type: CodeableConcept.Builder? = null

    /**
     * The urgency by which the condition ought to be addressed. The alert priority is usually
     * reported by the source device. The element MAY be omitted if the priority is unknown.
     */
    public var priority: CodeableConcept.Builder? = null

    /** The Encounter during which the alert condition was raised. */
    public var encounter: Reference.Builder? = null

    /**
     * Indicates the device that detected the alert condition. The device could be a top-level
     * Device or component Device (such as an MDS, VMD, or Channel); or might identify the specific
     * DeviceMetric of a Device (e.g., a heart rate reading) that was in an alert condition.
     */
    public var device: Reference.Builder? = null

    /** An indication of whether (true) or not (false) the alert condition has been acknowledged. */
    public var acknowledged: Boolean.Builder? = null

    /** An indication of who or what acknowledged the alert condition. */
    public var acknowledgedBy: Reference.Builder? = null

    /**
     * The principal physical location of the subject at the time the alert condition occurred. This
     * could be different from the location of the alerting device at that time, and from the
     * current location of either the subject or the alert condition detecting device.
     */
    public var location: Reference.Builder? = null

    /** The value causing the alert condition. */
    public var derivedFrom: MutableList<DerivedFrom.Builder> = mutableListOf()

    /**
     * The label might combine information from the alert code, priority, the measurement type,
     * measurement value, body sites and other sources, e.g., “HR > 180”.
     */
    public var label: String.Builder? = null

    /** Annunciation or notification of the alert condition. */
    public var signal: MutableList<Signal.Builder> = mutableListOf()

    override fun build(): DeviceAlert =
      DeviceAlert(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        procedure = procedure.buildList(),
        status = status,
        category = category.buildList(),
        type = type?.build(),
        priority = priority?.build(),
        code = code.build(),
        subject = subject.build(),
        encounter = encounter?.build(),
        occurrence = occurrence.build(),
        device = device?.build(),
        acknowledged = acknowledged?.build(),
        acknowledgedBy = acknowledgedBy?.build(),
        location = location?.build(),
        derivedFrom = derivedFrom.buildList(),
        label = label?.build(),
        signal = signal.buildList(),
      )
  }
}
