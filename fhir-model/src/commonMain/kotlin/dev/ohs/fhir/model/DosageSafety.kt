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

import dev.ohs.fhir.model.serializers.DosageSafetyDoseLimitSerializer
import dev.ohs.fhir.model.serializers.DosageSafetySerializer
import dev.ohs.fhir.model.terminologies.DoseLimitScopeVS
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/** DosageSafety Type: Safety Details about the usage of the medication. */
@Serializable(with = DosageSafetySerializer::class)
public data class DosageSafety(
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
  /** A dose limit for safe use of the medication. */
  public val doseLimit: List<DoseLimit> = listOf(),
  /** What to do if the instructions lead to exceeding the dose limits. */
  public val ifExceeded: String? = null,
) : BackboneType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.doseLimit = doseLimit.toBuilderList()
    builder.ifExceeded = ifExceeded?.toBuilder()
    return builder
  }

  /** A dose limit for safe use of the medication. */
  @Serializable(with = DosageSafetyDoseLimitSerializer::class)
  public data class DoseLimit(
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
    /** Quantity that is safe to use. */
    public val `value`: Value,
    /** dosage | period | administration | lifetime - The scope of the dose limitation. */
    public val scope: Enumeration<DoseLimitScopeVS>,
    /** The period over which the quantity is safe to use (if scope = period). */
    public val period: Duration? = null,
    /** Additional notes about the dose limit. */
    public val text: String? = null,
  ) : Element(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          `value`,
          scope,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.period = period?.toBuilder()
      builder.text = text?.toBuilder()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asInteger(): Integer? = this as? Integer

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asExpression(): Expression? = this as? Expression

      public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Expression(override val `value`: dev.ohs.fhir.model.Expression) : Value

      public companion object {
        internal fun from(
          integerValue: dev.ohs.fhir.model.Integer?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          expressionValue: dev.ohs.fhir.model.Expression?,
        ): Value? {
          if (integerValue != null) return Integer(integerValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (expressionValue != null) return Expression(expressionValue)
          return null
        }
      }
    }

    public class Builder(
      /** Quantity that is safe to use. */
      public var `value`: Value,
      /** dosage | period | administration | lifetime - The scope of the dose limitation. */
      public var scope: Enumeration<DoseLimitScopeVS>,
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

      /** The period over which the quantity is safe to use (if scope = period). */
      public var period: Duration.Builder? = null

      /** Additional notes about the dose limit. */
      public var text: String.Builder? = null

      override fun build(): DoseLimit =
        DoseLimit(
          id = id,
          extension = extension.buildList(),
          `value` = `value`,
          scope = scope,
          period = period?.build(),
          text = text?.build(),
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

    /** A dose limit for safe use of the medication. */
    public open var doseLimit: MutableList<DoseLimit.Builder> = mutableListOf()

    /** What to do if the instructions lead to exceeding the dose limits. */
    public open var ifExceeded: String.Builder? = null

    open override fun build(): DosageSafety =
      DosageSafety(
        id = id,
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        doseLimit = doseLimit.buildList(),
        ifExceeded = ifExceeded?.build(),
      )
  }
}
