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

import dev.ohs.fhir.model.serializers.AvailabilityAvailableTimeSerializer
import dev.ohs.fhir.model.serializers.AvailabilityNotAvailableTimeSerializer
import dev.ohs.fhir.model.serializers.AvailabilitySerializer
import dev.ohs.fhir.model.terminologies.DaysOfWeek
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * Availability Type: Availability data for an {item}, declaring what days/times are available, and
 * any exceptions. The exceptions could be textual only, e.g. Public holidays, or could be time
 * period specific and indicate a specific years dates.
 */
@Serializable(with = AvailabilitySerializer::class)
public data class Availability(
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
   * The period of time when the availability is applicable. For example, you might use this
   * property to indicate the period during the holiday season when you close an hour early.
   *
   * The parent resource may have a period that applies to the overall lifecycle of the resource. In
   * those cases, the Availability.availableTime.period property may be considered a more specific
   * description of when that resource is available. Thus it would normally be expected that the
   * Availability.availableTime.period is within the period specified by the containing resource.
   */
  public val period: Period? = null,
  /** A collection of times that the {item} is available. */
  public val availableTime: List<AvailableTime> = listOf(),
  /** The {item} is not available during this period of time due to the provided reason. */
  public val notAvailableTime: List<NotAvailableTime> = listOf(),
) : DataType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.period = period?.toBuilder()
    builder.availableTime = availableTime.toBuilderList()
    builder.notAvailableTime = notAvailableTime.toBuilderList()
    return builder
  }

  /** A collection of times that the {item} is available. */
  @Serializable(with = AvailabilityAvailableTimeSerializer::class)
  public data class AvailableTime(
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
    /** Indicates which days of the week are available between the start and end Times. */
    public val daysOfWeek: List<Enumeration<DaysOfWeek>> = listOf(),
    /** Is this always available? (hence times are irrelevant) i.e. 24 hour service. */
    public val allDay: Boolean? = null,
    /**
     * The opening time of day. Note: If the AllDay flag is set, then this time is ignored.
     *
     * The timezone is expected to be specified or implied by the context this datatype is used.
     */
    public val availableStartTime: Time? = null,
    /**
     * The closing time of day. Note: If the AllDay flag is set, then this time is ignored.
     *
     * The timezone is expected to be specified or implied by the context this datatype is used.
     */
    public val availableEndTime: Time? = null,
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.daysOfWeek = daysOfWeek.toMutableList()
      builder.allDay = allDay?.toBuilder()
      builder.availableStartTime = availableStartTime?.toBuilder()
      builder.availableEndTime = availableEndTime?.toBuilder()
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

      /** Indicates which days of the week are available between the start and end Times. */
      public var daysOfWeek: MutableList<Enumeration<DaysOfWeek>> = mutableListOf()

      /** Is this always available? (hence times are irrelevant) i.e. 24 hour service. */
      public var allDay: Boolean.Builder? = null

      /**
       * The opening time of day. Note: If the AllDay flag is set, then this time is ignored.
       *
       * The timezone is expected to be specified or implied by the context this datatype is used.
       */
      public var availableStartTime: Time.Builder? = null

      /**
       * The closing time of day. Note: If the AllDay flag is set, then this time is ignored.
       *
       * The timezone is expected to be specified or implied by the context this datatype is used.
       */
      public var availableEndTime: Time.Builder? = null

      override fun build(): AvailableTime =
        AvailableTime(
          id = id,
          extension = extension.buildList(),
          daysOfWeek = daysOfWeek,
          allDay = allDay?.build(),
          availableStartTime = availableStartTime?.build(),
          availableEndTime = availableEndTime?.build(),
        )
    }
  }

  /** The {item} is not available during this period of time due to the provided reason. */
  @Serializable(with = AvailabilityNotAvailableTimeSerializer::class)
  public data class NotAvailableTime(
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
     * The reason that can be presented to the user as to why this time is not available.
     *
     * The reason will generally be provided to give the textual reason for displaying when the
     * {item} is not available, e.g. 'Closed public holidays' or 'Independence Day'. In cases such
     * as this, the `during` might not be included and local knowledge would be required in such
     * cases (as don't desire to keep updating when the holiday occurs each year).
     *
     * e.g.2: 'Closed for maintenance over the summer' for this example you would want to include
     * the `during` period, unless this was a university hospital and the "summer" period was well
     * known, but would recommend its inclusion anyway.
     */
    public val description: String? = null,
    /** The {item} is not available (seasonally or for a public holiday) during this period. */
    public val during: Period? = null,
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.description = description?.toBuilder()
      builder.during = during?.toBuilder()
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
       * The reason that can be presented to the user as to why this time is not available.
       *
       * The reason will generally be provided to give the textual reason for displaying when the
       * {item} is not available, e.g. 'Closed public holidays' or 'Independence Day'. In cases such
       * as this, the `during` might not be included and local knowledge would be required in such
       * cases (as don't desire to keep updating when the holiday occurs each year).
       *
       * e.g.2: 'Closed for maintenance over the summer' for this example you would want to include
       * the `during` period, unless this was a university hospital and the "summer" period was well
       * known, but would recommend its inclusion anyway.
       */
      public var description: String.Builder? = null

      /** The {item} is not available (seasonally or for a public holiday) during this period. */
      public var during: Period.Builder? = null

      override fun build(): NotAvailableTime =
        NotAvailableTime(
          id = id,
          extension = extension.buildList(),
          description = description?.build(),
          during = during?.build(),
        )
    }
  }

  public open class Builder() : FhirBuilder {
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
     * The period of time when the availability is applicable. For example, you might use this
     * property to indicate the period during the holiday season when you close an hour early.
     *
     * The parent resource may have a period that applies to the overall lifecycle of the resource.
     * In those cases, the Availability.availableTime.period property may be considered a more
     * specific description of when that resource is available. Thus it would normally be expected
     * that the Availability.availableTime.period is within the period specified by the containing
     * resource.
     */
    public open var period: Period.Builder? = null

    /** A collection of times that the {item} is available. */
    public open var availableTime: MutableList<AvailableTime.Builder> = mutableListOf()

    /** The {item} is not available during this period of time due to the provided reason. */
    public open var notAvailableTime: MutableList<NotAvailableTime.Builder> = mutableListOf()

    open override fun build(): Availability =
      Availability(
        id = id,
        extension = extension.buildList(),
        period = period?.build(),
        availableTime = availableTime.buildList(),
        notAvailableTime = notAvailableTime.buildList(),
      )
  }
}
