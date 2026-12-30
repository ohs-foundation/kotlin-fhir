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

import dev.ohs.fhir.model.serializers.DeviceMetricCalibrationSerializer
import dev.ohs.fhir.model.serializers.DeviceMetricSerializer
import dev.ohs.fhir.model.terminologies.DeviceMetricOperationalStatus
import dev.ohs.fhir.model.terminologies.DeviceMetricStatus
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Describes a measurement, calculation or setting capability of a device. The DeviceMetric resource
 * is derived from the ISO/IEEE 11073-10201 Domain Information Model standard, but is more widely
 * applicable.
 */
@Serializable(with = DeviceMetricSerializer::class)
@SerialName("DeviceMetric")
public data class DeviceMetric(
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
   * Instance identifiers assigned to a device, by the device or gateway software, manufacturers,
   * other organizations or owners. For example, handle ID.
   *
   * For identifiers assigned to a device by the device or gateway software, the `system` element of
   * the identifier should be set to any identifier of the device.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * Indicates current state of the record.
   *
   * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
   * when the authoring system is not sure what the current status is.
   */
  public val status: Enumeration<DeviceMetricStatus>,
  /** Indicates current operational state of the device. For example: On, Off, Standby, etc. */
  public val operationalStatus: Enumeration<DeviceMetricOperationalStatus>? = null,
  /**
   * Indicates the category of the observation generation process. A DeviceMetric can be, for
   * example, a setting, measurement, or calculation.
   */
  public val category: CodeableConcept,
  /**
   * Describes the type of the metric. For example: Heart Rate, PEEP Setting, etc.
   *
   * `DeviceMetric.type` can be referred to either IEEE 11073-10101 or LOINC.
   */
  public val type: CodeableConcept,
  /**
   * The device to which this DeviceMetric applies. The referenced device could be a top-level
   * device or a component of a device.
   *
   * If the reference is not to a top-level device, the top-level device is reached through the
   * device's `parent` element (possibly recursively).
   */
  public val device: Reference,
  /**
   * Describes the unit that an observed value determined for this metric will have. For example:
   * Percent, Seconds, etc.
   *
   * `DeviceMetric.unit` can refer to either [UCUM](https://terminology.hl7.org/UCUM.html) or
   * preferably an [RTMMS](https://terminology.hl7.org/MDC.html) coding system.
   */
  public val unit: CodeableConcept? = null,
  /**
   * The preferred color associated with the metric (e.g., display color). This is often used to aid
   * clinicians to track and identify parameter types by color. In practice, consider a Patient
   * Monitor that has ECG/HR and Pleth; the metrics are displayed in different characteristic
   * colors, such as HR in blue, BP in green, and PR and SpO2 in magenta.
   */
  public val color: CodeableConcept? = null,
  /**
   * The frequency at which the metric is taken or recorded. Devices measure metrics at a wide range
   * of frequencies; for example, an ECG might sample measurements in the millisecond range, while
   * an NIBP might trigger only once an hour. Less often, the measurementFrequency is based on a
   * unit other than time, such as distance (e.g., for a measuring wheel). The update period could
   * be different than the measurement frequency, if the device does not update the published
   * observed value with the same frequency as it was measured.
   */
  public val measurementFrequency: Quantity? = null,
  /**
   * Indicates whether the metric is derived (measured) by a continuous means or by an intermittent
   * means.
   *
   * For example, a gauge on a pressurized vessel showing current pressure is a continuous
   * measurement, while a thermometer that produces readings on demand is an intermittent
   * measurement. Note that metric availability is typically a static characteristic and is distinct
   * from the operational status.
   */
  public val availability: CodeableConcept? = null,
  /** Describes the calibrations that have been performed or that are required to be performed. */
  public val calibration: List<Calibration> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        category.toBuilder(),
        type.toBuilder(),
        device.toBuilder(),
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
    builder.operationalStatus = operationalStatus
    builder.unit = unit?.toBuilder()
    builder.color = color?.toBuilder()
    builder.measurementFrequency = measurementFrequency?.toBuilder()
    builder.availability = availability?.toBuilder()
    builder.calibration = calibration.toBuilderList()
    return builder
  }

  /** Describes the calibrations that have been performed or that are required to be performed. */
  @Serializable(with = DeviceMetricCalibrationSerializer::class)
  public data class Calibration(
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
    /** Describes the type of the calibration method. */
    public val type: CodeableConcept? = null,
    /** Describes the state of the calibration. */
    public val state: CodeableConcept? = null,
    /** Describes the time last calibration has been performed. */
    public val time: Instant? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.state = state?.toBuilder()
      builder.time = time?.toBuilder()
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

      /** Describes the type of the calibration method. */
      public var type: CodeableConcept.Builder? = null

      /** Describes the state of the calibration. */
      public var state: CodeableConcept.Builder? = null

      /** Describes the time last calibration has been performed. */
      public var time: Instant.Builder? = null

      override fun build(): Calibration =
        Calibration(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          state = state?.build(),
          time = time?.build(),
        )
    }
  }

  public class Builder(
    /**
     * Indicates current state of the record.
     *
     * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
     * when the authoring system is not sure what the current status is.
     */
    public var status: Enumeration<DeviceMetricStatus>,
    /**
     * Indicates the category of the observation generation process. A DeviceMetric can be, for
     * example, a setting, measurement, or calculation.
     */
    public var category: CodeableConcept.Builder,
    /**
     * Describes the type of the metric. For example: Heart Rate, PEEP Setting, etc.
     *
     * `DeviceMetric.type` can be referred to either IEEE 11073-10101 or LOINC.
     */
    public var type: CodeableConcept.Builder,
    /**
     * The device to which this DeviceMetric applies. The referenced device could be a top-level
     * device or a component of a device.
     *
     * If the reference is not to a top-level device, the top-level device is reached through the
     * device's `parent` element (possibly recursively).
     */
    public var device: Reference.Builder,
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
     * Instance identifiers assigned to a device, by the device or gateway software, manufacturers,
     * other organizations or owners. For example, handle ID.
     *
     * For identifiers assigned to a device by the device or gateway software, the `system` element
     * of the identifier should be set to any identifier of the device.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** Indicates current operational state of the device. For example: On, Off, Standby, etc. */
    public var operationalStatus: Enumeration<DeviceMetricOperationalStatus>? = null

    /**
     * Describes the unit that an observed value determined for this metric will have. For example:
     * Percent, Seconds, etc.
     *
     * `DeviceMetric.unit` can refer to either [UCUM](https://terminology.hl7.org/UCUM.html) or
     * preferably an [RTMMS](https://terminology.hl7.org/MDC.html) coding system.
     */
    public var unit: CodeableConcept.Builder? = null

    /**
     * The preferred color associated with the metric (e.g., display color). This is often used to
     * aid clinicians to track and identify parameter types by color. In practice, consider a
     * Patient Monitor that has ECG/HR and Pleth; the metrics are displayed in different
     * characteristic colors, such as HR in blue, BP in green, and PR and SpO2 in magenta.
     */
    public var color: CodeableConcept.Builder? = null

    /**
     * The frequency at which the metric is taken or recorded. Devices measure metrics at a wide
     * range of frequencies; for example, an ECG might sample measurements in the millisecond range,
     * while an NIBP might trigger only once an hour. Less often, the measurementFrequency is based
     * on a unit other than time, such as distance (e.g., for a measuring wheel). The update period
     * could be different than the measurement frequency, if the device does not update the
     * published observed value with the same frequency as it was measured.
     */
    public var measurementFrequency: Quantity.Builder? = null

    /**
     * Indicates whether the metric is derived (measured) by a continuous means or by an
     * intermittent means.
     *
     * For example, a gauge on a pressurized vessel showing current pressure is a continuous
     * measurement, while a thermometer that produces readings on demand is an intermittent
     * measurement. Note that metric availability is typically a static characteristic and is
     * distinct from the operational status.
     */
    public var availability: CodeableConcept.Builder? = null

    /** Describes the calibrations that have been performed or that are required to be performed. */
    public var calibration: MutableList<Calibration.Builder> = mutableListOf()

    override fun build(): DeviceMetric =
      DeviceMetric(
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
        operationalStatus = operationalStatus,
        category = category.build(),
        type = type.build(),
        device = device.build(),
        unit = unit?.build(),
        color = color?.build(),
        measurementFrequency = measurementFrequency?.build(),
        availability = availability?.build(),
        calibration = calibration.buildList(),
      )
  }
}
