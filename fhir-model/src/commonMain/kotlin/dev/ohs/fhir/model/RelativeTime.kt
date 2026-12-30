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

import dev.ohs.fhir.model.serializers.RelativeTimeSerializer
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * RelativeTime Type: RelativeTime expresses a time or time period as relative to the time of an
 * event defined in data types other than dateTime.
 */
@Serializable(with = RelativeTimeSerializer::class)
public data class RelativeTime(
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
   * May be used to represent additional information that is not part of the basic definition of the
   * element and that modifies the understanding of the element in which it is contained and/or the
   * understanding of the containing element's descendants. Usually modifier elements provide
   * negation or qualification. To make the use of extensions safe and managable, there is a strict
   * set of governance applied to the definition and use of extensions. Though any implementer can
   * define an extension, there is a set of requirements that SHALL be met as part of the definition
   * of the extension. Applications processing a resource are required to check for modifier
   * extensions.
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
   * The specific event occurrence or resource context used as a base point (reference point) in
   * time. This establishes the context in which the 'path' is evaluated.
   */
  public val contextReference: Reference? = null,
  /**
   * The type of event used as a base point. Instances of this definition will establish the context
   * for evaluating the path to determine the base time for the offset.
   */
  public val contextDefinition: Canonical? = null,
  /**
   * Path to the element defining the basis for the relative time. Any valid FHIRPath expression.
   */
  public val contextPath: String? = null,
  /** Coded representation of the event used as a base point (reference point) in time. */
  public val contextCode: CodeableConcept? = null,
  /**
   * An offset or offset range before (negative values) or after (positive values) the event. Range
   * is limited to time-valued quantities (Durations).
   */
  public val offset: Offset? = null,
  /** Free-text (human-readable) description. */
  public val text: String? = null,
) : BackboneType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.contextReference = contextReference?.toBuilder()
    builder.contextDefinition = contextDefinition?.toBuilder()
    builder.contextPath = contextPath?.toBuilder()
    builder.contextCode = contextCode?.toBuilder()
    builder.offset = offset
    builder.text = text?.toBuilder()
    return builder
  }

  public sealed interface Offset : FhirChoice {
    public fun asDuration(): Duration? = this as? Duration

    public fun asRange(): Range? = this as? Range

    public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : Offset

    public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Offset

    public companion object {
      internal fun from(
        durationValue: dev.ohs.fhir.model.Duration?,
        rangeValue: dev.ohs.fhir.model.Range?,
      ): Offset? {
        if (durationValue != null) return Duration(durationValue)
        if (rangeValue != null) return Range(rangeValue)
        return null
      }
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
    public open var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

    /**
     * The specific event occurrence or resource context used as a base point (reference point) in
     * time. This establishes the context in which the 'path' is evaluated.
     */
    public open var contextReference: Reference.Builder? = null

    /**
     * The type of event used as a base point. Instances of this definition will establish the
     * context for evaluating the path to determine the base time for the offset.
     */
    public open var contextDefinition: Canonical.Builder? = null

    /**
     * Path to the element defining the basis for the relative time. Any valid FHIRPath expression.
     */
    public open var contextPath: String.Builder? = null

    /** Coded representation of the event used as a base point (reference point) in time. */
    public open var contextCode: CodeableConcept.Builder? = null

    /**
     * An offset or offset range before (negative values) or after (positive values) the event.
     * Range is limited to time-valued quantities (Durations).
     */
    public open var offset: Offset? = null

    /** Free-text (human-readable) description. */
    public open var text: String.Builder? = null

    open override fun build(): RelativeTime =
      RelativeTime(
        id = id,
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        contextReference = contextReference?.build(),
        contextDefinition = contextDefinition?.build(),
        contextPath = contextPath?.build(),
        contextCode = contextCode?.build(),
        offset = offset,
        text = text?.build(),
      )
  }
}
