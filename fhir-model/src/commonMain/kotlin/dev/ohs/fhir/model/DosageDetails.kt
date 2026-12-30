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

import dev.ohs.fhir.model.serializers.DosageDetailsSerializer
import dev.ohs.fhir.model.serializers.DosageDetailsStepSerializer
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * DosageDetails Type: Indicates how the medication is/was taken or should be taken by the patient.
 */
@Serializable(with = DosageDetailsSerializer::class)
public data class DosageDetails(
  /**
   * Unique id for the element within a resource (for internal references). This may be any string
   * value that does not contain spaces.
   */
  override val id: String? = null,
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
   * The full representation of the dose of the medication included in all dosage instructions. The
   * renderedInstructions element must always be present to ensure the full dosage intent is
   * communicated in every case.
   *
   * The content of the renderedInstructions SHALL contain the information found in the structured
   * dosage, and may contain additional information not found in the structured dosage content, if
   * applicable.
   */
  public val renderedInstruction: Markdown? = null,
  /** One step in a sequence of steps that comprise the dosage course. */
  public val step: List<Step> = listOf(),
  /** Safety Information about the combined dose course. */
  public val safety: DosageSafety? = null,
) : BackboneType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.renderedInstruction = renderedInstruction?.toBuilder()
    builder.step = step.toBuilderList()
    builder.safety = safety?.toBuilder()
    return builder
  }

  /** One step in a sequence of steps that comprise the dosage course. */
  @Serializable(with = DosageDetailsStepSerializer::class)
  public data class Step(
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
     * When the step starts. In the absence of a linked event, the step is assumed to start
     * immediately (or after the previous step).
     */
    public val start: RelativeTime? = null,
    /**
     * When the step ends. In the absence of a linked event, the step is assumed to end when the
     * internal timing schedule termnates.
     */
    public val end: RelativeTime? = null,
    /** How many times to do this step (if not 1). */
    public val count: Integer? = null,
    /** A dosage details that is part of this step. */
    public val component: List<Dosage>,
    /** Safety Information about this step of the dose course. */
    public val safety: DosageSafety? = null,
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(component.toBuilderList())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.start = start?.toBuilder()
      builder.end = end?.toBuilder()
      builder.count = count?.toBuilder()
      builder.safety = safety?.toBuilder()
      return builder
    }

    public class Builder(
      /** A dosage details that is part of this step. */
      public var component: MutableList<Dosage.Builder>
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
       * When the step starts. In the absence of a linked event, the step is assumed to start
       * immediately (or after the previous step).
       */
      public var start: RelativeTime.Builder? = null

      /**
       * When the step ends. In the absence of a linked event, the step is assumed to end when the
       * internal timing schedule termnates.
       */
      public var end: RelativeTime.Builder? = null

      /** How many times to do this step (if not 1). */
      public var count: Integer.Builder? = null

      /** Safety Information about this step of the dose course. */
      public var safety: DosageSafety.Builder? = null

      override fun build(): Step =
        Step(
          id = id,
          extension = extension.buildList(),
          start = start?.build(),
          end = end?.build(),
          count = count?.build(),
          component = component.buildList(),
          safety = safety?.build(),
        )
    }
  }

  public open class Builder() : FhirBuilder {
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    public open var id: String? = null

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
     * The full representation of the dose of the medication included in all dosage instructions.
     * The renderedInstructions element must always be present to ensure the full dosage intent is
     * communicated in every case.
     *
     * The content of the renderedInstructions SHALL contain the information found in the structured
     * dosage, and may contain additional information not found in the structured dosage content, if
     * applicable.
     */
    public open var renderedInstruction: Markdown.Builder? = null

    /** One step in a sequence of steps that comprise the dosage course. */
    public open var step: MutableList<Step.Builder> = mutableListOf()

    /** Safety Information about the combined dose course. */
    public open var safety: DosageSafety.Builder? = null

    open override fun build(): DosageDetails =
      DosageDetails(
        id = id,
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        renderedInstruction = renderedInstruction?.build(),
        step = step.buildList(),
        safety = safety?.build(),
      )
  }
}
