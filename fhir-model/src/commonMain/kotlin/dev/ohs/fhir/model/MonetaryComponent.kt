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

import dev.ohs.fhir.model.serializers.MonetaryComponentSerializer
import dev.ohs.fhir.model.terminologies.PriceComponentType
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * MonetaryComponent Type: Financial line items use this datatype to commonly categorize the value,
 * and other factors that may effect how the value should be interpreted.
 */
@Serializable(with = MonetaryComponentSerializer::class)
public data class MonetaryComponent(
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
   * The type of monetary component, what the value is to be used for and how that should be applied
   * in its context. e.g. A surchange would increase the cost, a deduction would reduce the cost.
   */
  public val type: Enumeration<PriceComponentType>,
  /**
   * A codable breakdown of the type of monetary component. e.g. State Tax, Federal Tax,
   * VIP-Discount.
   */
  public val code: CodeableConcept? = null,
  /**
   * The factor that has been applied to the base price (in another monetary component value) when
   * performing calculations.
   */
  public val factor: Decimal? = null,
  /** The explicit value amount of the component (based on type/code). */
  public val amount: Money? = null,
) : DataType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder(type)
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.code = code?.toBuilder()
    builder.factor = factor?.toBuilder()
    builder.amount = amount?.toBuilder()
    return builder
  }

  public open class Builder(
    /**
     * The type of monetary component, what the value is to be used for and how that should be
     * applied in its context. e.g. A surchange would increase the cost, a deduction would reduce
     * the cost.
     */
    public open var type: Enumeration<PriceComponentType>
  ) : FhirBuilder {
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
     * A codable breakdown of the type of monetary component. e.g. State Tax, Federal Tax,
     * VIP-Discount.
     */
    public open var code: CodeableConcept.Builder? = null

    /**
     * The factor that has been applied to the base price (in another monetary component value) when
     * performing calculations.
     */
    public open var factor: Decimal.Builder? = null

    /** The explicit value amount of the component (based on type/code). */
    public open var amount: Money.Builder? = null

    open override fun build(): MonetaryComponent =
      MonetaryComponent(
        id = id,
        extension = extension.buildList(),
        type = type,
        code = code?.build(),
        factor = factor?.build(),
        amount = amount?.build(),
      )
  }
}
