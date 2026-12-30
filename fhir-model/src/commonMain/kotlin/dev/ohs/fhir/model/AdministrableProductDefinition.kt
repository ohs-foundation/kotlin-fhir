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

import dev.ohs.fhir.model.serializers.AdministrableProductDefinitionPropertySerializer
import dev.ohs.fhir.model.serializers.AdministrableProductDefinitionRouteOfAdministrationSerializer
import dev.ohs.fhir.model.serializers.AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesSerializer
import dev.ohs.fhir.model.serializers.AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodSerializer
import dev.ohs.fhir.model.serializers.AdministrableProductDefinitionSerializer
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A medicinal product in the final form which is suitable for administering to a patient (after any
 * mixing of multiple components, dissolution etc. has been performed).
 */
@Serializable(with = AdministrableProductDefinitionSerializer::class)
@SerialName("AdministrableProductDefinition")
public data class AdministrableProductDefinition(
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
  /** An identifier for the administrable product instance. */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The status of this administrable product. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of administrable products that are appropriate for use versus not.
   */
  public val status: Enumeration<PublicationStatus>,
  /**
   * References a product from which one or more of the constituent parts of that product can be
   * prepared and used as described by this administrable product. If this administrable product
   * describes the administration of a crushed tablet, the 'formOf' would be the product
   * representing a distribution containing tablets and possibly also a cream. This is distinct from
   * the 'producedFrom' which refers to the specific components of the product that are used in this
   * preparation, rather than the product as a whole.
   */
  public val formOf: List<Reference> = listOf(),
  /**
   * The dose form of the final product after necessary reconstitution or processing. Contrasts to
   * the manufactured dose form (see ManufacturedItemDefinition). If the manufactured form was
   * 'powder for solution for injection', the administrable dose form could be 'solution for
   * injection' (once mixed with another item having manufactured form 'solvent for solution for
   * injection').
   */
  public val administrableDoseForm: CodeableConcept? = null,
  /**
   * The presentation type in which this item is given to a patient. e.g. for a spray - 'puff' (as
   * in 'contains 100 mcg per puff'), or for a liquid - 'vial' (as in 'contains 5 ml per vial').
   */
  public val unitOfPresentation: CodeableConcept? = null,
  /**
   * Indicates the specific manufactured items that are part of the 'formOf' product that are used
   * in the preparation of this specific administrable form. In some cases, an administrable form
   * might use all of the items from the overall product (or there might only be one item), while in
   * other cases, an administrable form might use only a subset of the items available in the
   * overall product. For example, an administrable form might involve combining a liquid and a
   * powder available as part of an overall product, but not involve applying the also supplied
   * cream. For consistency, it is acceptable to refer to the manufactured item in all cases - from
   * complex many-to-many to simple one-to-one cases - even when there is no transformation or
   * combining involved between the manufactured form and the administrable form. For example an
   * oral solid tablet is usually administered without any transformation or combination, but the
   * administrable form can still be represented as 'producedFrom' the single manufactured tablet.
   */
  public val producedFrom: List<Reference> = listOf(),
  /**
   * The ingredients of this administrable medicinal product. This is only needed if the ingredients
   * are not specified either using ManufacturedItemDefinition (via
   * AdministrableProductDefinition.producedFrom) to state which component items are used to make
   * this, or using by incoming references from the Ingredient resource, to state in detail which
   * substances exist within this. This element allows a basic coded ingredient to be used.
   */
  public val ingredient: List<CodeableConcept> = listOf(),
  /**
   * A device that is integral to the medicinal product, in effect being considered as an
   * "ingredient" of the medicinal product. This is not intended for devices that are just
   * co-packaged.
   */
  public val device: Reference? = null,
  /**
   * A general description of the product, when in its final form, suitable for administration e.g.
   * effervescent blue liquid, to be swallowed. Intended to be used when the other structured
   * properties of this resource are insufficient or cannot be supported. It is not intended to
   * duplicate information already carried elsewhere.
   */
  public val description: Markdown? = null,
  /**
   * A code that this product is known by, within some formal terminology. May be a PhPID. PhPID is
   * really a code or a label, and not an identifier, because it applies to multiple products.
   */
  public val code: List<Coding> = listOf(),
  /** Characteristics e.g. a product's onset of action. */
  public val `property`: List<Property> = listOf(),
  /**
   * The path by which the product is taken into or makes contact with the body. In some regions
   * this is referred to as the licensed or approved route. RouteOfAdministration cannot be used
   * when the 'formOf' product already uses MedicinalProductDefinition.route (and vice versa).
   */
  public val routeOfAdministration: List<RouteOfAdministration>,
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        routeOfAdministration.toBuilderList(),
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
    builder.formOf = formOf.toBuilderList()
    builder.administrableDoseForm = administrableDoseForm?.toBuilder()
    builder.unitOfPresentation = unitOfPresentation?.toBuilder()
    builder.producedFrom = producedFrom.toBuilderList()
    builder.ingredient = ingredient.toBuilderList()
    builder.device = device?.toBuilder()
    builder.description = description?.toBuilder()
    builder.code = code.toBuilderList()
    builder.`property` = `property`.toBuilderList()
    return builder
  }

  /** Characteristics e.g. a product's onset of action. */
  @Serializable(with = AdministrableProductDefinitionPropertySerializer::class)
  public data class Property(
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
    /** A code expressing the type of characteristic. */
    public val type: CodeableConcept,
    /** A value for the characteristic. */
    public val `value`: Value? = null,
    /** The status of characteristic e.g. assigned or pending. */
    public val status: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.`value` = `value`
      builder.status = status?.toBuilder()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asDate(): Date? = this as? Date

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asMarkdown(): Markdown? = this as? Markdown

      public fun asAttachment(): Attachment? = this as? Attachment

      public fun asReference(): Reference? = this as? Reference

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Date(override val `value`: dev.ohs.fhir.model.Date) : Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Markdown(override val `value`: dev.ohs.fhir.model.Markdown) : Value

      public data class Attachment(override val `value`: dev.ohs.fhir.model.Attachment) : Value

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          dateValue: dev.ohs.fhir.model.Date?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          markdownValue: dev.ohs.fhir.model.Markdown?,
          attachmentValue: dev.ohs.fhir.model.Attachment?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Value? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (dateValue != null) return Date(dateValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (markdownValue != null) return Markdown(markdownValue)
          if (attachmentValue != null) return Attachment(attachmentValue)
          if (referenceValue != null) return Reference(referenceValue)
          return null
        }
      }
    }

    public class Builder(
      /** A code expressing the type of characteristic. */
      public var type: CodeableConcept.Builder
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

      /** A value for the characteristic. */
      public var `value`: Value? = null

      /** The status of characteristic e.g. assigned or pending. */
      public var status: CodeableConcept.Builder? = null

      override fun build(): Property =
        Property(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          `value` = `value`,
          status = status?.build(),
        )
    }
  }

  /**
   * The path by which the product is taken into or makes contact with the body. In some regions
   * this is referred to as the licensed or approved route. RouteOfAdministration cannot be used
   * when the 'formOf' product already uses MedicinalProductDefinition.route (and vice versa).
   */
  @Serializable(with = AdministrableProductDefinitionRouteOfAdministrationSerializer::class)
  public data class RouteOfAdministration(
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
    /** Coded expression for the route. */
    public val code: CodeableConcept,
    /**
     * The first dose (dose quantity) administered can be specified for the product, using a
     * numerical value and its unit of measurement.
     */
    public val firstDose: Quantity? = null,
    /**
     * The maximum single dose that can be administered, specified using a numerical value and its
     * unit of measurement.
     */
    public val maxSingleDose: Quantity? = null,
    /**
     * The maximum dose per day (maximum dose quantity to be administered in any one 24-h period)
     * that can be administered.
     */
    public val maxDosePerDay: Quantity? = null,
    /** The maximum dose per treatment period that can be administered. */
    public val maxDosePerTreatmentPeriod: Ratio? = null,
    /** The maximum treatment period during which the product can be administered. */
    public val maxTreatmentPeriod: Duration? = null,
    /** A species for which this route applies. */
    public val targetSpecies: List<TargetSpecies> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(code.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.firstDose = firstDose?.toBuilder()
      builder.maxSingleDose = maxSingleDose?.toBuilder()
      builder.maxDosePerDay = maxDosePerDay?.toBuilder()
      builder.maxDosePerTreatmentPeriod = maxDosePerTreatmentPeriod?.toBuilder()
      builder.maxTreatmentPeriod = maxTreatmentPeriod?.toBuilder()
      builder.targetSpecies = targetSpecies.toBuilderList()
      return builder
    }

    /** A species for which this route applies. */
    @Serializable(
      with = AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesSerializer::class
    )
    public data class TargetSpecies(
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      override val id: kotlin.String? = null,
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
      override val extension: List<Extension> = listOf(),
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
      override val modifierExtension: List<Extension> = listOf(),
      /** Coded expression for the species. */
      public val code: CodeableConcept,
      /** A species specific time during which consumption of animal product is not appropriate. */
      public val withdrawalPeriod: List<WithdrawalPeriod> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(code.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.withdrawalPeriod = withdrawalPeriod.toBuilderList()
        return builder
      }

      /** A species specific time during which consumption of animal product is not appropriate. */
      @Serializable(
        with =
          AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodSerializer::class
      )
      public data class WithdrawalPeriod(
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        override val id: kotlin.String? = null,
        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element. To make the use of extensions safe and managable, there is a strict set
         * of governance applied to the definition and use of extensions. Though any implementer can
         * define an extension, there is a set of requirements that SHALL be met as part of the
         * definition of the extension.
         *
         * There can be no stigma associated with the use of extensions by any application, project,
         * or standard - regardless of the institution or jurisdiction that uses or defines the
         * extensions. The use of extensions is what allows the FHIR specification to retain a core
         * level of simplicity for everyone.
         */
        override val extension: List<Extension> = listOf(),
        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element and that modifies the understanding of the element in which it is
         * contained and/or the understanding of the containing element's descendants. Usually
         * modifier elements provide negation or qualification. To make the use of extensions safe
         * and managable, there is a strict set of governance applied to the definition and use of
         * extensions. Though any implementer can define an extension, there is a set of
         * requirements that SHALL be met as part of the definition of the extension. Applications
         * processing a resource are required to check for modifier extensions.
         *
         * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
         * DomainResource (including cannot change the meaning of modifierExtension itself).
         *
         * There can be no stigma associated with the use of extensions by any application, project,
         * or standard - regardless of the institution or jurisdiction that uses or defines the
         * extensions. The use of extensions is what allows the FHIR specification to retain a core
         * level of simplicity for everyone.
         */
        override val modifierExtension: List<Extension> = listOf(),
        /**
         * Coded expression for the type of tissue for which the withdrawal period applies, e.g.
         * meat, milk.
         */
        public val tissue: CodeableConcept,
        /** A value for the time. */
        public val `value`: Quantity,
        /** Extra information about the withdrawal period. */
        public val supportingInformation: String? = null,
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder(tissue.toBuilder(), `value`.toBuilder())
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.supportingInformation = supportingInformation?.toBuilder()
          return builder
        }

        public class Builder(
          /**
           * Coded expression for the type of tissue for which the withdrawal period applies, e.g.
           * meat, milk.
           */
          public var tissue: CodeableConcept.Builder,
          /** A value for the time. */
          public var `value`: Quantity.Builder,
        ) : FhirBuilder {
          /**
           * Unique id for the element within a resource (for internal references). This may be any
           * string value that does not contain spaces.
           */
          public var id: kotlin.String? = null

          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element. To make the use of extensions safe and managable, there is a
           * strict set of governance applied to the definition and use of extensions. Though any
           * implementer can define an extension, there is a set of requirements that SHALL be met
           * as part of the definition of the extension.
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var extension: MutableList<Extension.Builder> = mutableListOf()

          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element and that modifies the understanding of the element in which
           * it is contained and/or the understanding of the containing element's descendants.
           * Usually modifier elements provide negation or qualification. To make the use of
           * extensions safe and managable, there is a strict set of governance applied to the
           * definition and use of extensions. Though any implementer can define an extension, there
           * is a set of requirements that SHALL be met as part of the definition of the extension.
           * Applications processing a resource are required to check for modifier extensions.
           *
           * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
           * DomainResource (including cannot change the meaning of modifierExtension itself).
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

          /** Extra information about the withdrawal period. */
          public var supportingInformation: String.Builder? = null

          override fun build(): WithdrawalPeriod =
            WithdrawalPeriod(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              tissue = tissue.build(),
              `value` = `value`.build(),
              supportingInformation = supportingInformation?.build(),
            )
        }
      }

      public class Builder(
        /** Coded expression for the species. */
        public var code: CodeableConcept.Builder
      ) : FhirBuilder {
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        public var id: kotlin.String? = null

        /**
         * May be used to represent additional information that is not part of the basic definition
         * of the element. To make the use of extensions safe and managable, there is a strict set
         * of governance applied to the definition and use of extensions. Though any implementer can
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
         * May be used to represent additional information that is not part of the basic definition
         * of the element and that modifies the understanding of the element in which it is
         * contained and/or the understanding of the containing element's descendants. Usually
         * modifier elements provide negation or qualification. To make the use of extensions safe
         * and managable, there is a strict set of governance applied to the definition and use of
         * extensions. Though any implementer can define an extension, there is a set of
         * requirements that SHALL be met as part of the definition of the extension. Applications
         * processing a resource are required to check for modifier extensions.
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
         * A species specific time during which consumption of animal product is not appropriate.
         */
        public var withdrawalPeriod: MutableList<WithdrawalPeriod.Builder> = mutableListOf()

        override fun build(): TargetSpecies =
          TargetSpecies(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            code = code.build(),
            withdrawalPeriod = withdrawalPeriod.buildList(),
          )
      }
    }

    public class Builder(
      /** Coded expression for the route. */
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
       * The first dose (dose quantity) administered can be specified for the product, using a
       * numerical value and its unit of measurement.
       */
      public var firstDose: Quantity.Builder? = null

      /**
       * The maximum single dose that can be administered, specified using a numerical value and its
       * unit of measurement.
       */
      public var maxSingleDose: Quantity.Builder? = null

      /**
       * The maximum dose per day (maximum dose quantity to be administered in any one 24-h period)
       * that can be administered.
       */
      public var maxDosePerDay: Quantity.Builder? = null

      /** The maximum dose per treatment period that can be administered. */
      public var maxDosePerTreatmentPeriod: Ratio.Builder? = null

      /** The maximum treatment period during which the product can be administered. */
      public var maxTreatmentPeriod: Duration.Builder? = null

      /** A species for which this route applies. */
      public var targetSpecies: MutableList<TargetSpecies.Builder> = mutableListOf()

      override fun build(): RouteOfAdministration =
        RouteOfAdministration(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.build(),
          firstDose = firstDose?.build(),
          maxSingleDose = maxSingleDose?.build(),
          maxDosePerDay = maxDosePerDay?.build(),
          maxDosePerTreatmentPeriod = maxDosePerTreatmentPeriod?.build(),
          maxTreatmentPeriod = maxTreatmentPeriod?.build(),
          targetSpecies = targetSpecies.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The status of this administrable product. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of administrable products that are appropriate for use versus not.
     */
    public var status: Enumeration<PublicationStatus>,
    /**
     * The path by which the product is taken into or makes contact with the body. In some regions
     * this is referred to as the licensed or approved route. RouteOfAdministration cannot be used
     * when the 'formOf' product already uses MedicinalProductDefinition.route (and vice versa).
     */
    public var routeOfAdministration: MutableList<RouteOfAdministration.Builder>,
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

    /** An identifier for the administrable product instance. */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * References a product from which one or more of the constituent parts of that product can be
     * prepared and used as described by this administrable product. If this administrable product
     * describes the administration of a crushed tablet, the 'formOf' would be the product
     * representing a distribution containing tablets and possibly also a cream. This is distinct
     * from the 'producedFrom' which refers to the specific components of the product that are used
     * in this preparation, rather than the product as a whole.
     */
    public var formOf: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The dose form of the final product after necessary reconstitution or processing. Contrasts to
     * the manufactured dose form (see ManufacturedItemDefinition). If the manufactured form was
     * 'powder for solution for injection', the administrable dose form could be 'solution for
     * injection' (once mixed with another item having manufactured form 'solvent for solution for
     * injection').
     */
    public var administrableDoseForm: CodeableConcept.Builder? = null

    /**
     * The presentation type in which this item is given to a patient. e.g. for a spray - 'puff' (as
     * in 'contains 100 mcg per puff'), or for a liquid - 'vial' (as in 'contains 5 ml per vial').
     */
    public var unitOfPresentation: CodeableConcept.Builder? = null

    /**
     * Indicates the specific manufactured items that are part of the 'formOf' product that are used
     * in the preparation of this specific administrable form. In some cases, an administrable form
     * might use all of the items from the overall product (or there might only be one item), while
     * in other cases, an administrable form might use only a subset of the items available in the
     * overall product. For example, an administrable form might involve combining a liquid and a
     * powder available as part of an overall product, but not involve applying the also supplied
     * cream. For consistency, it is acceptable to refer to the manufactured item in all cases -
     * from complex many-to-many to simple one-to-one cases - even when there is no transformation
     * or combining involved between the manufactured form and the administrable form. For example
     * an oral solid tablet is usually administered without any transformation or combination, but
     * the administrable form can still be represented as 'producedFrom' the single manufactured
     * tablet.
     */
    public var producedFrom: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The ingredients of this administrable medicinal product. This is only needed if the
     * ingredients are not specified either using ManufacturedItemDefinition (via
     * AdministrableProductDefinition.producedFrom) to state which component items are used to make
     * this, or using by incoming references from the Ingredient resource, to state in detail which
     * substances exist within this. This element allows a basic coded ingredient to be used.
     */
    public var ingredient: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * A device that is integral to the medicinal product, in effect being considered as an
     * "ingredient" of the medicinal product. This is not intended for devices that are just
     * co-packaged.
     */
    public var device: Reference.Builder? = null

    /**
     * A general description of the product, when in its final form, suitable for administration
     * e.g. effervescent blue liquid, to be swallowed. Intended to be used when the other structured
     * properties of this resource are insufficient or cannot be supported. It is not intended to
     * duplicate information already carried elsewhere.
     */
    public var description: Markdown.Builder? = null

    /**
     * A code that this product is known by, within some formal terminology. May be a PhPID. PhPID
     * is really a code or a label, and not an identifier, because it applies to multiple products.
     */
    public var code: MutableList<Coding.Builder> = mutableListOf()

    /** Characteristics e.g. a product's onset of action. */
    public var `property`: MutableList<Property.Builder> = mutableListOf()

    override fun build(): AdministrableProductDefinition =
      AdministrableProductDefinition(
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
        formOf = formOf.buildList(),
        administrableDoseForm = administrableDoseForm?.build(),
        unitOfPresentation = unitOfPresentation?.build(),
        producedFrom = producedFrom.buildList(),
        ingredient = ingredient.buildList(),
        device = device?.build(),
        description = description?.build(),
        code = code.buildList(),
        `property` = `property`.buildList(),
        routeOfAdministration = routeOfAdministration.buildList(),
      )
  }
}
