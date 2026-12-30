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

import dev.ohs.fhir.model.serializers.SampledDataSerializer
import dev.ohs.fhir.model.terminologies.UCUMCodes
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * SampledData Type: A series of measurements taken by a device, with upper and lower limits. There
 * may be more than one dimension in the data.
 */
@Serializable(with = SampledDataSerializer::class)
public data class SampledData(
  /**
   * Unique id for the element within a resource (for internal references). This may be any string
   * value that does not contain spaces.
   */
  override val id: kotlin.String? = null,
  /**
   * May be used to represent additional information that is not part of the basic definition of the
   * element. To make the use of extensions safe and managable, there is a strict set of governance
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
   * The base quantity that a measured value of zero represents. In addition, this provides the
   * units of the entire measurement series.
   */
  public val origin: Quantity,
  /**
   * Amount of intervalUnits between samples, e.g. milliseconds for time-based sampling. If offsets
   * does not provide a value for each sample, this value applies to all samples following the last
   * offset.
   *
   * This is usually a whole number.
   */
  public val interval: Decimal? = null,
  /** The measurement unit in which the sample interval is expressed. */
  public val intervalUnit: Enumeration<UCUMCodes>,
  /**
   * A correction factor that is applied to the sampled data points before they are added to the
   * origin.
   */
  public val factor: Decimal? = null,
  /**
   * The lower limit of detection of the measured points. This value, when present, is scaled in the
   * same manner as the data values. I.e. to find the true limit, multiply this value by the factor
   * and add the origin. This is needed if any of the data points have the value "L" (lower than
   * detection limit).
   */
  public val lowerLimit: Decimal? = null,
  /**
   * The upper limit of detection of the measured points. This value, when present, is scaled in the
   * same manner as the data values. I.e. to find the true limit, multiply this value by the factor
   * and add the origin. This is needed if any of the data points have the value "U" (higher than
   * detection limit).
   */
  public val upperLimit: Decimal? = null,
  /**
   * The number of sample points at each time point. If this value is greater than one, then the
   * dimensions will be interlaced - all the sample points for a point in time will be recorded at
   * once.
   *
   * If there is more than one dimension, the code for the type of data will define the meaning of
   * the dimensions (typically ECG data).
   */
  public val dimensions: PositiveInt,
  /**
   * Reference to ConceptMap that defines the codes used in the data.
   *
   * The ConceptMap cannot define meanings for the codes 'E', 'U', or 'L' (nor 'e', 'u', or 'l').
   */
  public val codeMap: Canonical? = null,
  /**
   * A series of increasing decimal values separated by a single space (character u20), which
   * represent the offset from the logical start point. Offset values may be negative. The units in
   * which the offsets are expressed are found in intervalUnit. If fewer offsets are provided than
   * data points, interval applies to samples after the final offset. The absolute point at which
   * the measurements begin SHALL be conveyed outside the scope of this datatype, e.g.
   * Observation.effectiveDateTime for a timing offset.
   *
   * If offsets is present without interval, the number of data points must be equal to the number
   * of offsets multiplied by the dimensions. If interval is present, additional data points may be
   * present beyond those offsets.
   */
  public val offsets: String? = null,
  /**
   * A series of data points which are decimal values or codes separated by a single space
   * (character u20). The special codes "E" (error), "L" (below detection limit) and "U" (above
   * detection limit) are also defined for used in place of decimal values.
   *
   * The data may be missing if it is omitted for summarization purposes. In general, data is
   * required for any actual use of a SampledData.
   */
  public val `data`: String? = null,
) : DataType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        origin.toBuilder(),
        intervalUnit,
        dimensions.toBuilder(),
      )
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.interval = interval?.toBuilder()
    builder.factor = factor?.toBuilder()
    builder.lowerLimit = lowerLimit?.toBuilder()
    builder.upperLimit = upperLimit?.toBuilder()
    builder.codeMap = codeMap?.toBuilder()
    builder.offsets = offsets?.toBuilder()
    builder.`data` = `data`?.toBuilder()
    return builder
  }

  public open class Builder(
    /**
     * The base quantity that a measured value of zero represents. In addition, this provides the
     * units of the entire measurement series.
     */
    public open var origin: Quantity.Builder,
    /** The measurement unit in which the sample interval is expressed. */
    public open var intervalUnit: Enumeration<UCUMCodes>,
    /**
     * The number of sample points at each time point. If this value is greater than one, then the
     * dimensions will be interlaced - all the sample points for a point in time will be recorded at
     * once.
     *
     * If there is more than one dimension, the code for the type of data will define the meaning of
     * the dimensions (typically ECG data).
     */
    public open var dimensions: PositiveInt.Builder,
  ) : FhirBuilder {
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    public open var id: kotlin.String? = null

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
    public open var extension: MutableList<Extension.Builder> = mutableListOf()

    /**
     * Amount of intervalUnits between samples, e.g. milliseconds for time-based sampling. If
     * offsets does not provide a value for each sample, this value applies to all samples following
     * the last offset.
     *
     * This is usually a whole number.
     */
    public open var interval: Decimal.Builder? = null

    /**
     * A correction factor that is applied to the sampled data points before they are added to the
     * origin.
     */
    public open var factor: Decimal.Builder? = null

    /**
     * The lower limit of detection of the measured points. This value, when present, is scaled in
     * the same manner as the data values. I.e. to find the true limit, multiply this value by the
     * factor and add the origin. This is needed if any of the data points have the value "L" (lower
     * than detection limit).
     */
    public open var lowerLimit: Decimal.Builder? = null

    /**
     * The upper limit of detection of the measured points. This value, when present, is scaled in
     * the same manner as the data values. I.e. to find the true limit, multiply this value by the
     * factor and add the origin. This is needed if any of the data points have the value "U"
     * (higher than detection limit).
     */
    public open var upperLimit: Decimal.Builder? = null

    /**
     * Reference to ConceptMap that defines the codes used in the data.
     *
     * The ConceptMap cannot define meanings for the codes 'E', 'U', or 'L' (nor 'e', 'u', or 'l').
     */
    public open var codeMap: Canonical.Builder? = null

    /**
     * A series of increasing decimal values separated by a single space (character u20), which
     * represent the offset from the logical start point. Offset values may be negative. The units
     * in which the offsets are expressed are found in intervalUnit. If fewer offsets are provided
     * than data points, interval applies to samples after the final offset. The absolute point at
     * which the measurements begin SHALL be conveyed outside the scope of this datatype, e.g.
     * Observation.effectiveDateTime for a timing offset.
     *
     * If offsets is present without interval, the number of data points must be equal to the number
     * of offsets multiplied by the dimensions. If interval is present, additional data points may
     * be present beyond those offsets.
     */
    public open var offsets: String.Builder? = null

    /**
     * A series of data points which are decimal values or codes separated by a single space
     * (character u20). The special codes "E" (error), "L" (below detection limit) and "U" (above
     * detection limit) are also defined for used in place of decimal values.
     *
     * The data may be missing if it is omitted for summarization purposes. In general, data is
     * required for any actual use of a SampledData.
     */
    public open var `data`: String.Builder? = null

    open override fun build(): SampledData =
      SampledData(
        id = id,
        extension = extension.buildList(),
        origin = origin.build(),
        interval = interval?.build(),
        intervalUnit = intervalUnit,
        factor = factor?.build(),
        lowerLimit = lowerLimit?.build(),
        upperLimit = upperLimit?.build(),
        dimensions = dimensions.build(),
        codeMap = codeMap?.build(),
        offsets = offsets?.build(),
        `data` = `data`?.build(),
      )
  }
}
