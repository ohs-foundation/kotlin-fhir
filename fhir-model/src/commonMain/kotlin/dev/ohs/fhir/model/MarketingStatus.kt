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

import dev.ohs.fhir.model.serializers.MarketingStatusSerializer
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.Serializable

/**
 * MarketingStatus Type: The marketing status describes the date when an item is actually put on the
 * market or the date as of which it is no longer available.
 */
@Serializable(with = MarketingStatusSerializer::class)
public data class MarketingStatus(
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
  /** The country in which the marketing status applies. */
  public val country: CodeableConcept? = null,
  /** The jurisdiction in which the marketing status applies. */
  public val jurisdiction: CodeableConcept? = null,
  /** This attribute provides information on the status of the marketing of the item. */
  public val status: CodeableConcept,
  /**
   * The dates that the item is made available on the market by the owner (or where applicable, the
   * manufacturer/distributor) in a country and/or jurisdiction. Note that “on the market” refers to
   * the release of the item into the distribution chain.
   */
  public val dateRange: Period? = null,
  /**
   * The date when the item is due to be placed back on the market by the owner, manufacturer or
   * distributor, after a suspension.
   */
  public val restoreDate: DateTime? = null,
) : BackboneType(), FhirBuildable {
  override fun toBuilder(): Builder {
    val builder = Builder(status.toBuilder())
    builder.id = id
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.country = country?.toBuilder()
    builder.jurisdiction = jurisdiction?.toBuilder()
    builder.dateRange = dateRange?.toBuilder()
    builder.restoreDate = restoreDate?.toBuilder()
    return builder
  }

  public open class Builder(
    /** This attribute provides information on the status of the marketing of the item. */
    public open var status: CodeableConcept.Builder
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

    /** The country in which the marketing status applies. */
    public open var country: CodeableConcept.Builder? = null

    /** The jurisdiction in which the marketing status applies. */
    public open var jurisdiction: CodeableConcept.Builder? = null

    /**
     * The dates that the item is made available on the market by the owner (or where applicable,
     * the manufacturer/distributor) in a country and/or jurisdiction. Note that “on the market”
     * refers to the release of the item into the distribution chain.
     */
    public open var dateRange: Period.Builder? = null

    /**
     * The date when the item is due to be placed back on the market by the owner, manufacturer or
     * distributor, after a suspension.
     */
    public open var restoreDate: DateTime.Builder? = null

    open override fun build(): MarketingStatus =
      MarketingStatus(
        id = id,
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        country = country?.build(),
        jurisdiction = jurisdiction?.build(),
        status = status.build(),
        dateRange = dateRange?.build(),
        restoreDate = restoreDate?.build(),
      )
  }
}
