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

import dev.ohs.fhir.model.serializers.MedicationIngredientSerializer
import dev.ohs.fhir.model.serializers.MedicationInstanceSerializer
import dev.ohs.fhir.model.serializers.MedicationPackageSizeSerializer
import dev.ohs.fhir.model.serializers.MedicationSerializer
import dev.ohs.fhir.model.terminologies.MedicationStatusCodes
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * This resource is primarily used for the identification and definition of a medication, including
 * ingredients, for the purposes of prescribing, dispensing, and administering a medication as well
 * as for making statements about medication use.
 */
@Serializable(with = MedicationSerializer::class)
@SerialName("Medication")
public data class Medication(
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
   * Business identifier for this medication.
   *
   * The serial number could be included as an identifier.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * A code (or set of codes) that specify this medication, or a textual description. Usage note:
   * This could be a standard medication code such as a code from RxNorm, SNOMED CT, IDMP etc. It
   * could also be a national or local formulary code, optionally with translations to other code
   * systems. The name of the medication can be conveyed in the code.text even if it is different
   * from any of the coding displayName values.
   *
   * Depending on the context of use, the code that was actually selected by the user (prescriber,
   * dispenser, etc.) will have the coding.userSelected set to true. As described in the coding
   * datatype: "A coding may be marked as a "userSelected" if a user selected the particular coded
   * value in a user interface (e.g. the user selects an item in a pick-list). If a user selected
   * coding exists, it is the preferred choice for performing translations etc. Other codes can only
   * be literal translations to alternative code systems, or codes at a lower level of granularity
   * (e.g. a generic code for a vendor-specific primary one).
   */
  public val code: CodeableConcept? = null,
  /**
   * A code to indicate if the medication is in active use.
   *
   * This status is intended to identify if the medication in a local system is in active use within
   * a drug database or inventory. For example, a pharmacy system may create a new drug file record
   * for a compounded product "ABC Hospital Special Cream" with an active status. At some point in
   * the future, it may be determined that the drug record was created with an error and the status
   * is changed to "entered in error". This status is not intended to specify if a medication is
   * part of a particular formulary. It is possible that the drug record may be referenced by
   * multiple formularies or catalogues and each of those entries would have a separate status.
   */
  public val status: Enumeration<MedicationStatusCodes>? = null,
  /**
   * The company or other legal entity that has authorization, from the appropriate drug regulatory
   * authority, to market a medicine in one or more jurisdictions. Typically abbreviated MAH.Note:
   * The MAH may manufacture the product and may also contract the manufacturing of the product to
   * one or more companies (organizations).
   */
  public val marketingAuthorizationHolder: Reference? = null,
  /**
   * Describes the form of the item. Powder; tablets; capsule.
   *
   * When Medication is referenced from MedicationRequest, this is the ordered form. When Medication
   * is referenced within MedicationDispense, this is the dispensed form. When Medication is
   * referenced within MedicationAdministration, this is administered form.
   */
  public val doseForm: CodeableConcept? = null,
  /**
   * When the code does not specify the package size, this backbone element can be used to specify
   * the overall amount of medication in the package.
   *
   * To represent a medication that has 5 vials with 10ml in each vial and the medication code just
   * represents a vial, then the number of Items would be '5 vial' and the amountPerItem would be
   * '10ml/vial'. To represent a medication where there are 300 tablets and the code is for 100mg
   * tablets, the number of items would be '300 tablets'
   */
  public val packageSize: PackageSize? = null,
  /**
   * Identifies a particular constituent of interest in the product.
   *
   * The ingredients need not be a complete list. If an ingredient is not specified, this does not
   * indicate whether an ingredient is present or absent. If an ingredient is specified it does not
   * mean that all ingredients are specified. It is possible to specify both inactive and active
   * ingredients. If Medication.code represents a fully specified product (the product + the
   * strength + the dosage form) then including ingredients is duplicative. However, there may be
   * implementation considerations which dictate including ingredients when Medication.code is a
   * fully specified product. For compounded products, active and inactive ingredients should be
   * included. However, even with all ingredients specified, a Medication resource should not be
   * considered a "recipe" as the sequence and techniques for preparing the final product cannot be
   * included.
   */
  public val ingredient: List<Ingredient> = listOf(),
  /** Information that only applies to packages (not products). */
  public val instance: Instance? = null,
  /**
   * A reference to a definitional resource that provides more information about this medication.
   */
  public val definition: Reference? = null,
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder = Builder()
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.identifier = identifier.toBuilderList()
    builder.code = code?.toBuilder()
    builder.status = status
    builder.marketingAuthorizationHolder = marketingAuthorizationHolder?.toBuilder()
    builder.doseForm = doseForm?.toBuilder()
    builder.packageSize = packageSize?.toBuilder()
    builder.ingredient = ingredient.toBuilderList()
    builder.instance = instance?.toBuilder()
    builder.definition = definition?.toBuilder()
    return builder
  }

  /**
   * When the code does not specify the package size, this backbone element can be used to specify
   * the overall amount of medication in the package.
   */
  @Serializable(with = MedicationPackageSizeSerializer::class)
  public data class PackageSize(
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
     * The number of items in the package that are represented by the code, e.g. 5 vials or 100
     * tablets.
     */
    public val numberOfItems: Quantity? = null,
    /** The amount per each item, e.g. 10 ml / vial. */
    public val amountPerItem: Ratio? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.numberOfItems = numberOfItems?.toBuilder()
      builder.amountPerItem = amountPerItem?.toBuilder()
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
       * The number of items in the package that are represented by the code, e.g. 5 vials or 100
       * tablets.
       */
      public var numberOfItems: Quantity.Builder? = null

      /** The amount per each item, e.g. 10 ml / vial. */
      public var amountPerItem: Ratio.Builder? = null

      override fun build(): PackageSize =
        PackageSize(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          numberOfItems = numberOfItems?.build(),
          amountPerItem = amountPerItem?.build(),
        )
    }
  }

  /** Identifies a particular constituent of interest in the product. */
  @Serializable(with = MedicationIngredientSerializer::class)
  public data class Ingredient(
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
     * The ingredient (substance or medication) that the ingredient.strength relates to. This is
     * represented as a concept from a code system or described in another resource (Substance or
     * Medication).
     *
     * The ingredient may reference a medication substance (for example, amoxicillin) or another
     * medication (for example in the case of a compounded product, Glaxal Base). A referenced
     * medication may be fully specified (amoxicillin 250 mg capsule), partially specified
     * (amoxicillin 250mg), or may refer to an abstract ingredient (e.g., amoxicillin).
     */
    public val item: CodeableReference,
    /** Indication of whether this ingredient affects the therapeutic action of the drug. */
    public val isActive: Boolean? = null,
    /** Indication of whether this ingredient affects the therapeutic action of the drug. */
    public val role: CodeableConcept? = null,
    /**
     * Specifies how many (or how much) of the items there are in this Medication. For example, 250
     * mg per tablet. This is expressed as a ratio where the numerator is 250mg and the denominator
     * is 1 tablet but can also be expressed a quantity when the denominator is assumed to be 1
     * tablet.
     *
     * Medication.ingredient.strength.denominator can cause some confusion. For example, the
     * concentration of a pediatric acetaminophen suspension can be '32 mg / 1 ml' or '160 mg / 5
     * ml'. Both strengths are the same (32 mg * 5 = 160 mg). In clinical systems (drug databases)
     * strengths are usually to unit volumes (32 mg / 1 ml). While on a consumer product it's
     * preferred to say how much per 'typical' dose (160 mg / 5 ml, with 5 ml (1 tsp) being the
     * typical dose). Both representations are valid. Best practice is to select the denominator
     * most relevant to the situation and use that same denominator for all ingredients.
     * Ingredient.strength is problematic for multi-ingredient ingredients. For example, antacid
     * products often contain multiple ingredients, such as 'aluminum & magnesium hydroxide with
     * simethicone 400-400-40 mg/5ml'. Expressing a 'final concentration' in these cases is
     * intractable and the best option is to not include ingredient.strength.
     */
    public val strength: Strength? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(item.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.isActive = isActive?.toBuilder()
      builder.role = role?.toBuilder()
      builder.strength = strength
      return builder
    }

    public sealed interface Strength : FhirChoice {
      public fun asRatio(): Ratio? = this as? Ratio

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asQuantity(): Quantity? = this as? Quantity

      public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Strength

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Strength

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Strength

      public companion object {
        internal fun from(
          ratioValue: dev.ohs.fhir.model.Ratio?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
        ): Strength? {
          if (ratioValue != null) return Ratio(ratioValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (quantityValue != null) return Quantity(quantityValue)
          return null
        }
      }
    }

    public class Builder(
      /**
       * The ingredient (substance or medication) that the ingredient.strength relates to. This is
       * represented as a concept from a code system or described in another resource (Substance or
       * Medication).
       *
       * The ingredient may reference a medication substance (for example, amoxicillin) or another
       * medication (for example in the case of a compounded product, Glaxal Base). A referenced
       * medication may be fully specified (amoxicillin 250 mg capsule), partially specified
       * (amoxicillin 250mg), or may refer to an abstract ingredient (e.g., amoxicillin).
       */
      public var item: CodeableReference.Builder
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

      /** Indication of whether this ingredient affects the therapeutic action of the drug. */
      public var isActive: Boolean.Builder? = null

      /** Indication of whether this ingredient affects the therapeutic action of the drug. */
      public var role: CodeableConcept.Builder? = null

      /**
       * Specifies how many (or how much) of the items there are in this Medication. For example,
       * 250 mg per tablet. This is expressed as a ratio where the numerator is 250mg and the
       * denominator is 1 tablet but can also be expressed a quantity when the denominator is
       * assumed to be 1 tablet.
       *
       * Medication.ingredient.strength.denominator can cause some confusion. For example, the
       * concentration of a pediatric acetaminophen suspension can be '32 mg / 1 ml' or '160 mg / 5
       * ml'. Both strengths are the same (32 mg * 5 = 160 mg). In clinical systems (drug databases)
       * strengths are usually to unit volumes (32 mg / 1 ml). While on a consumer product it's
       * preferred to say how much per 'typical' dose (160 mg / 5 ml, with 5 ml (1 tsp) being the
       * typical dose). Both representations are valid. Best practice is to select the denominator
       * most relevant to the situation and use that same denominator for all ingredients.
       * Ingredient.strength is problematic for multi-ingredient ingredients. For example, antacid
       * products often contain multiple ingredients, such as 'aluminum & magnesium hydroxide with
       * simethicone 400-400-40 mg/5ml'. Expressing a 'final concentration' in these cases is
       * intractable and the best option is to not include ingredient.strength.
       */
      public var strength: Strength? = null

      override fun build(): Ingredient =
        Ingredient(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          item = item.build(),
          isActive = isActive?.build(),
          role = role?.build(),
          strength = strength,
        )
    }
  }

  /** Information that only applies to packages (not products). */
  @Serializable(with = MedicationInstanceSerializer::class)
  public data class Instance(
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
    /** Identifier for the physical instance, typically a serial number. */
    public val identifier: List<Identifier> = listOf(),
    /** The assigned lot number of a batch of the specified product. */
    public val lotNumber: String? = null,
    /** When this specific instance of product will expire. */
    public val expirationDate: DateTime? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.identifier = identifier.toBuilderList()
      builder.lotNumber = lotNumber?.toBuilder()
      builder.expirationDate = expirationDate?.toBuilder()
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

      /** Identifier for the physical instance, typically a serial number. */
      public var identifier: MutableList<Identifier.Builder> = mutableListOf()

      /** The assigned lot number of a batch of the specified product. */
      public var lotNumber: String.Builder? = null

      /** When this specific instance of product will expire. */
      public var expirationDate: DateTime.Builder? = null

      override fun build(): Instance =
        Instance(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          identifier = identifier.buildList(),
          lotNumber = lotNumber?.build(),
          expirationDate = expirationDate?.build(),
        )
    }
  }

  public class Builder() : DomainResource.Builder() {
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
     * Business identifier for this medication.
     *
     * The serial number could be included as an identifier.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * A code (or set of codes) that specify this medication, or a textual description. Usage note:
     * This could be a standard medication code such as a code from RxNorm, SNOMED CT, IDMP etc. It
     * could also be a national or local formulary code, optionally with translations to other code
     * systems. The name of the medication can be conveyed in the code.text even if it is different
     * from any of the coding displayName values.
     *
     * Depending on the context of use, the code that was actually selected by the user (prescriber,
     * dispenser, etc.) will have the coding.userSelected set to true. As described in the coding
     * datatype: "A coding may be marked as a "userSelected" if a user selected the particular coded
     * value in a user interface (e.g. the user selects an item in a pick-list). If a user selected
     * coding exists, it is the preferred choice for performing translations etc. Other codes can
     * only be literal translations to alternative code systems, or codes at a lower level of
     * granularity (e.g. a generic code for a vendor-specific primary one).
     */
    public var code: CodeableConcept.Builder? = null

    /**
     * A code to indicate if the medication is in active use.
     *
     * This status is intended to identify if the medication in a local system is in active use
     * within a drug database or inventory. For example, a pharmacy system may create a new drug
     * file record for a compounded product "ABC Hospital Special Cream" with an active status. At
     * some point in the future, it may be determined that the drug record was created with an error
     * and the status is changed to "entered in error". This status is not intended to specify if a
     * medication is part of a particular formulary. It is possible that the drug record may be
     * referenced by multiple formularies or catalogues and each of those entries would have a
     * separate status.
     */
    public var status: Enumeration<MedicationStatusCodes>? = null

    /**
     * The company or other legal entity that has authorization, from the appropriate drug
     * regulatory authority, to market a medicine in one or more jurisdictions. Typically
     * abbreviated MAH.Note: The MAH may manufacture the product and may also contract the
     * manufacturing of the product to one or more companies (organizations).
     */
    public var marketingAuthorizationHolder: Reference.Builder? = null

    /**
     * Describes the form of the item. Powder; tablets; capsule.
     *
     * When Medication is referenced from MedicationRequest, this is the ordered form. When
     * Medication is referenced within MedicationDispense, this is the dispensed form. When
     * Medication is referenced within MedicationAdministration, this is administered form.
     */
    public var doseForm: CodeableConcept.Builder? = null

    /**
     * When the code does not specify the package size, this backbone element can be used to specify
     * the overall amount of medication in the package.
     *
     * To represent a medication that has 5 vials with 10ml in each vial and the medication code
     * just represents a vial, then the number of Items would be '5 vial' and the amountPerItem
     * would be '10ml/vial'. To represent a medication where there are 300 tablets and the code is
     * for 100mg tablets, the number of items would be '300 tablets'
     */
    public var packageSize: PackageSize.Builder? = null

    /**
     * Identifies a particular constituent of interest in the product.
     *
     * The ingredients need not be a complete list. If an ingredient is not specified, this does not
     * indicate whether an ingredient is present or absent. If an ingredient is specified it does
     * not mean that all ingredients are specified. It is possible to specify both inactive and
     * active ingredients. If Medication.code represents a fully specified product (the product +
     * the strength + the dosage form) then including ingredients is duplicative. However, there may
     * be implementation considerations which dictate including ingredients when Medication.code is
     * a fully specified product. For compounded products, active and inactive ingredients should be
     * included. However, even with all ingredients specified, a Medication resource should not be
     * considered a "recipe" as the sequence and techniques for preparing the final product cannot
     * be included.
     */
    public var ingredient: MutableList<Ingredient.Builder> = mutableListOf()

    /** Information that only applies to packages (not products). */
    public var instance: Instance.Builder? = null

    /**
     * A reference to a definitional resource that provides more information about this medication.
     */
    public var definition: Reference.Builder? = null

    override fun build(): Medication =
      Medication(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        code = code?.build(),
        status = status,
        marketingAuthorizationHolder = marketingAuthorizationHolder?.build(),
        doseForm = doseForm?.build(),
        packageSize = packageSize?.build(),
        ingredient = ingredient.buildList(),
        instance = instance?.build(),
        definition = definition?.build(),
      )
  }
}
