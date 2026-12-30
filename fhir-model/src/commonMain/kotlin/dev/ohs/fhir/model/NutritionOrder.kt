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

import dev.ohs.fhir.model.serializers.NutritionOrderAdditiveSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderEnteralFormulaAdministrationScheduleSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderEnteralFormulaAdministrationSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderEnteralFormulaSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderOralDietNutrientSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderOralDietScheduleSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderOralDietSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderOralDietTextureSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderSupplementScheduleSerializer
import dev.ohs.fhir.model.serializers.NutritionOrderSupplementSerializer
import dev.ohs.fhir.model.terminologies.RequestIntent
import dev.ohs.fhir.model.terminologies.RequestPriority
import dev.ohs.fhir.model.terminologies.RequestStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A request to supply a diet, formula feeding (enteral) or oral nutritional supplement to an
 * individual or group.
 */
@Serializable(with = NutritionOrderSerializer::class)
@SerialName("NutritionOrder")
public data class NutritionOrder(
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
   * Identifiers assigned to this order by the order sender or by the order receiver.
   *
   * The Identifier.type element can be to indicate filler vs. placer if needed. This is explained
   * in further detail [here](servicerequest.html#notes).
   */
  public val identifier: List<Identifier> = listOf(),
  /** A plan or request that is fulfilled in whole or in part by this nutrition order. */
  public val basedOn: List<Reference> = listOf(),
  /**
   * A shared identifier common to all nutrition orders that were authorized more or less
   * simultaneously by a single author, representing the composite or group identifier.
   */
  public val groupIdentifier: Identifier? = null,
  /**
   * The workflow status of the nutrition order/request.
   *
   * Typically the system placing the order sets the status to "requested". Thereafter, the order is
   * maintained by the receiver that updates the status as the request is handled. This element is
   * labeled as a modifier because the status contains codes that mark the resource as not currently
   * valid.
   */
  public val status: Enumeration<RequestStatus>,
  /**
   * Indicates the level of authority/intentionality associated with the NutrionOrder and where the
   * request fits into the workflow chain.
   *
   * When resources map to this element, they are free to define as many codes as necessary to cover
   * their space and will map to "proposal, plan or order". Can have multiple codes that map to one
   * of these. E.g. "original order", "encoded order", "reflex order" would all map to "order".
   * Expectation is that the set of codes is mutually exclusive or a strict all-encompassing
   * hierarchy.
   */
  public val intent: Enumeration<RequestIntent>,
  /**
   * Indicates how quickly the Nutrition Order should be addressed with respect to other requests.
   */
  public val priority: Enumeration<RequestPriority>? = null,
  /**
   * The person or set of individuals who needs the nutrition order for an oral diet, nutritional
   * supplement and/or enteral or formula feeding.
   */
  public val subject: Reference,
  /**
   * An encounter that provides additional information about the healthcare context in which this
   * request is made.
   */
  public val encounter: Reference? = null,
  /**
   * Information to support fulfilling (i.e. dispensing or administering) of the nutrition, for
   * example, patient height and weight).
   */
  public val supportingInformation: List<Reference> = listOf(),
  /** The date and time that this nutrition order was requested. */
  public val dateTime: DateTime,
  /**
   * The practitioner that holds legal responsibility for ordering the diet, nutritional supplement,
   * or formula feedings.
   */
  public val requester: Reference? = null,
  /** The specified desired performer of the nutrition order. */
  public val performer: List<CodeableReference> = listOf(),
  /**
   * A link to a record of allergies or intolerances which should be included in the nutrition
   * order.
   *
   * Information on a patient's food allergies and intolerances to inform healthcare personnel about
   * the type of foods that the patient shouldn't receive or consume.
   */
  public val allergyIntolerance: List<Reference> = listOf(),
  /**
   * This modifier is used to convey order-specific modifiers about the type of food (i.e. solid
   * and/or liquid) that should be given. These can be derived from patient allergies, intolerances,
   * or preferences such as Halal, Vegan or Kosher. This modifier applies to the entire nutrition
   * order inclusive of the oral diet, nutritional supplements and enteral formula feedings.
   *
   * Information on a patient's preferences that informs the healthcare personnel about what the
   * patient should receive or consume.
   */
  public val foodPreferenceModifier: List<CodeableConcept> = listOf(),
  /**
   * This modifier is used to convey Order-specific modifiers that should not be given. These can be
   * derived from patient allergies, intolerances, or preferences such as No Red Meat, No Soy or No
   * Wheat or Gluten-Free. While it should not be necessary to repeat allergy or intolerance
   * information captured in the referenced AllergyIntolerance resource in the excludeFoodModifier,
   * this element may be used to convey additional specificity related to what should be eliminated
   * from the patient’s diet for any reason. This modifier applies to the entire nutrition order
   * inclusive of the oral diet, nutritional supplements and enteral formula feedings.
   *
   * Specific types of oral food (solid/liquid) to avoid.
   */
  public val excludeFoodModifier: List<CodeableConcept> = listOf(),
  /**
   * This modifier is used to convey whether a food item, brought in by the patient, family, and/or
   * caregiver, can be consumed by the patient. If set to true, indicates that the receiving system
   * does not need to supply the food item.
   */
  public val outsideFoodAllowed: Boolean? = null,
  /**
   * Diet given orally that may include texture modification, such as International Dysphagia Diet
   * Standardisation Initiative Framework - Slightly Thick Level 1 drinks and Minced and
   * International Dysphagia Diet Standardisation Initiative Framework - Minced and Moist Level 5
   * food as well as, for example, Decreased potassium diet (ie, nutrient modification), Halal diet
   * (ie, cultural modification), and/or Low microbial diet (eg, other modification).
   */
  public val oralDiet: OralDiet? = null,
  /**
   * Oral nutritional products given in order to add further nutritional value to the patient's
   * diet.
   */
  public val supplement: List<Supplement> = listOf(),
  /**
   * Feeding provided through the gastrointestinal tract via a tube, catheter, or stoma that
   * delivers nutrition distal to the oral cavity.
   */
  public val enteralFormula: EnteralFormula? = null,
  /**
   * Indicates modular components to be provided in addition or mixed with the oral diet,
   * supplement, and/or enteral feeding.
   */
  public val additive: List<Additive> = listOf(),
  /**
   * Comments made about the nutrition order by the requester, performer, subject or other
   * participants.
   *
   * This element SHALL NOT be used to supply free text instructions for the diet which are
   * represented in the `.oralDiet.instruction`, `supplement.instruction`, or
   * `enteralFormula.administrationInstruction` elements.
   */
  public val note: List<Annotation> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        intent,
        subject.toBuilder(),
        dateTime.toBuilder(),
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
    builder.basedOn = basedOn.toBuilderList()
    builder.groupIdentifier = groupIdentifier?.toBuilder()
    builder.priority = priority
    builder.encounter = encounter?.toBuilder()
    builder.supportingInformation = supportingInformation.toBuilderList()
    builder.requester = requester?.toBuilder()
    builder.performer = performer.toBuilderList()
    builder.allergyIntolerance = allergyIntolerance.toBuilderList()
    builder.foodPreferenceModifier = foodPreferenceModifier.toBuilderList()
    builder.excludeFoodModifier = excludeFoodModifier.toBuilderList()
    builder.outsideFoodAllowed = outsideFoodAllowed?.toBuilder()
    builder.oralDiet = oralDiet?.toBuilder()
    builder.supplement = supplement.toBuilderList()
    builder.enteralFormula = enteralFormula?.toBuilder()
    builder.additive = additive.toBuilderList()
    builder.note = note.toBuilderList()
    return builder
  }

  /**
   * Diet given orally that may include texture modification, such as International Dysphagia Diet
   * Standardisation Initiative Framework - Slightly Thick Level 1 drinks and Minced and
   * International Dysphagia Diet Standardisation Initiative Framework - Minced and Moist Level 5
   * food as well as, for example, Decreased potassium diet (ie, nutrient modification), Halal diet
   * (ie, cultural modification), and/or Low microbial diet (eg, other modification).
   */
  @Serializable(with = NutritionOrderOralDietSerializer::class)
  public data class OralDiet(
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
     * The kind of diet or dietary restriction such as fiber restricted diet or diet for diabetes.
     */
    public val type: List<CodeableConcept> = listOf(),
    /** Schedule information for an oral diet. */
    public val schedule: Schedule? = null,
    /**
     * Defines the quantity and the nutrient modified (for example carbohydrate, fiber or sodium) in
     * the oral diet.
     */
    public val nutrient: List<Nutrient> = listOf(),
    /**
     * Class that describes any texture modifications in addition to the oral diet type required for
     * the patient to safely consume various types of foods (i.e. solid and/or liquid).
     */
    public val texture: List<Texture> = listOf(),
    /**
     * Free text or additional instructions or information pertaining to the oral diet.
     *
     * Free text diet instructions can be used for cases where the instructions are too complex to
     * code.
     */
    public val instruction: String? = null,
    /**
     * The amount of energy (calories or kilojoules) that the oral diet should provide. For example,
     * an infant formula feeding of 30 ounces of 20 kcal/ounce (67 kcal/100 mL) formula per day.
     */
    public val caloricDensity: Quantity? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type.toBuilderList()
      builder.schedule = schedule?.toBuilder()
      builder.nutrient = nutrient.toBuilderList()
      builder.texture = texture.toBuilderList()
      builder.instruction = instruction?.toBuilder()
      builder.caloricDensity = caloricDensity?.toBuilder()
      return builder
    }

    /** Schedule information for an oral diet. */
    @Serializable(with = NutritionOrderOralDietScheduleSerializer::class)
    public data class Schedule(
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
      /**
       * The time period and frequency at which the diet should be given. The diet should be given
       * for the combination of all schedules if more than one schedule is present.
       */
      public val timing: List<Timing> = listOf(),
      /**
       * Indicates whether the diet is only taken when needed within a specific administration
       * schedule.
       */
      public val asNeeded: Boolean? = null,
      /** Indicates whether the diet is only taken based on a precondition for taking the diet. */
      public val asNeededFor: CodeableConcept? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.timing = timing.toBuilderList()
        builder.asNeeded = asNeeded?.toBuilder()
        builder.asNeededFor = asNeededFor?.toBuilder()
        return builder
      }

      public class Builder() : FhirBuilder {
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
         * The time period and frequency at which the diet should be given. The diet should be given
         * for the combination of all schedules if more than one schedule is present.
         */
        public var timing: MutableList<Timing.Builder> = mutableListOf()

        /**
         * Indicates whether the diet is only taken when needed within a specific administration
         * schedule.
         */
        public var asNeeded: Boolean.Builder? = null

        /** Indicates whether the diet is only taken based on a precondition for taking the diet. */
        public var asNeededFor: CodeableConcept.Builder? = null

        override fun build(): Schedule =
          Schedule(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            timing = timing.buildList(),
            asNeeded = asNeeded?.build(),
            asNeededFor = asNeededFor?.build(),
          )
      }
    }

    /**
     * Defines the quantity and the nutrient modified (for example carbohydrate, fiber or sodium) in
     * the oral diet.
     */
    @Serializable(with = NutritionOrderOralDietNutrientSerializer::class)
    public data class Nutrient(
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
      /** The nutrient that is being modified such as carbohydrate or sodium. */
      public val modifier: CodeableConcept? = null,
      /** The quantity of the specified nutrient to include in diet. */
      public val amount: Quantity? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.modifier = modifier?.toBuilder()
        builder.amount = amount?.toBuilder()
        return builder
      }

      public class Builder() : FhirBuilder {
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

        /** The nutrient that is being modified such as carbohydrate or sodium. */
        public var modifier: CodeableConcept.Builder? = null

        /** The quantity of the specified nutrient to include in diet. */
        public var amount: Quantity.Builder? = null

        override fun build(): Nutrient =
          Nutrient(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            modifier = modifier?.build(),
            amount = amount?.build(),
          )
      }
    }

    /**
     * Class that describes any texture modifications in addition to the oral diet type required for
     * the patient to safely consume various types of foods (i.e. solid and/or liquid).
     */
    @Serializable(with = NutritionOrderOralDietTextureSerializer::class)
    public data class Texture(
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
      /**
       * Texture modifications in the addition to the oral diet type that should be made, e.g. easy
       * to chew, chopped, ground, and pureed.
       *
       * Coupled with the foodType (Meat).
       */
      public val modifier: CodeableConcept? = null,
      /**
       * The food (i.e. solid and/or liquid) type(s) (e.g. meats, all foods) that the texture
       * modification applies to.
       */
      public val type: CodeableConcept? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.modifier = modifier?.toBuilder()
        builder.type = type?.toBuilder()
        return builder
      }

      public class Builder() : FhirBuilder {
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
         * Texture modifications in the addition to the oral diet type that should be made, e.g.
         * easy to chew, chopped, ground, and pureed.
         *
         * Coupled with the foodType (Meat).
         */
        public var modifier: CodeableConcept.Builder? = null

        /**
         * The food (i.e. solid and/or liquid) type(s) (e.g. meats, all foods) that the texture
         * modification applies to.
         */
        public var type: CodeableConcept.Builder? = null

        override fun build(): Texture =
          Texture(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            modifier = modifier?.build(),
            type = type?.build(),
          )
      }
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
       * The kind of diet or dietary restriction such as fiber restricted diet or diet for diabetes.
       */
      public var type: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** Schedule information for an oral diet. */
      public var schedule: Schedule.Builder? = null

      /**
       * Defines the quantity and the nutrient modified (for example carbohydrate, fiber or sodium)
       * in the oral diet.
       */
      public var nutrient: MutableList<Nutrient.Builder> = mutableListOf()

      /**
       * Class that describes any texture modifications in addition to the oral diet type required
       * for the patient to safely consume various types of foods (i.e. solid and/or liquid).
       */
      public var texture: MutableList<Texture.Builder> = mutableListOf()

      /**
       * Free text or additional instructions or information pertaining to the oral diet.
       *
       * Free text diet instructions can be used for cases where the instructions are too complex to
       * code.
       */
      public var instruction: String.Builder? = null

      /**
       * The amount of energy (calories or kilojoules) that the oral diet should provide. For
       * example, an infant formula feeding of 30 ounces of 20 kcal/ounce (67 kcal/100 mL) formula
       * per day.
       */
      public var caloricDensity: Quantity.Builder? = null

      override fun build(): OralDiet =
        OralDiet(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.buildList(),
          schedule = schedule?.build(),
          nutrient = nutrient.buildList(),
          texture = texture.buildList(),
          instruction = instruction?.build(),
          caloricDensity = caloricDensity?.build(),
        )
    }
  }

  /**
   * Oral nutritional products given in order to add further nutritional value to the patient's
   * diet.
   */
  @Serializable(with = NutritionOrderSupplementSerializer::class)
  public data class Supplement(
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
     * The kind of nutritional supplement product required such as a high protein or pediatric clear
     * liquid supplement.
     */
    public val type: CodeableReference? = null,
    /** The product or brand name of the nutritional supplement such as "Acme Protein Shake". */
    public val productName: String? = null,
    /** Schedule information for a supplement. */
    public val schedule: Schedule? = null,
    /** The amount of the nutritional supplement to be given. */
    public val quantity: Quantity? = null,
    /**
     * Free text or additional instructions or information pertaining to the oral supplement.
     *
     * Free text dosage instructions can be used for cases where the instructions are too complex to
     * code.
     */
    public val instruction: String? = null,
    /**
     * The amount of energy (calories or kilojoules) that the supplement should provide per
     * specified volume, typically per ml or fluid oz. For example, a patient may required a
     * supplement that provides 24 calories per fluid ounce.
     */
    public val caloricDensity: Quantity? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.productName = productName?.toBuilder()
      builder.schedule = schedule?.toBuilder()
      builder.quantity = quantity?.toBuilder()
      builder.instruction = instruction?.toBuilder()
      builder.caloricDensity = caloricDensity?.toBuilder()
      return builder
    }

    /** Schedule information for a supplement. */
    @Serializable(with = NutritionOrderSupplementScheduleSerializer::class)
    public data class Schedule(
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
      /**
       * The time period and frequency at which the supplement should be given. The supplement
       * should be given for the combination of all schedules if more than one schedule is present.
       */
      public val timing: List<Timing> = listOf(),
      /**
       * Indicates whether the supplement is only taken when needed within a specific dosing
       * schedule.
       */
      public val asNeeded: Boolean? = null,
      /**
       * Indicates whether the supplement is only taken based on a precondition for taking the
       * supplement.
       */
      public val asNeededFor: CodeableConcept? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.timing = timing.toBuilderList()
        builder.asNeeded = asNeeded?.toBuilder()
        builder.asNeededFor = asNeededFor?.toBuilder()
        return builder
      }

      public class Builder() : FhirBuilder {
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
         * The time period and frequency at which the supplement should be given. The supplement
         * should be given for the combination of all schedules if more than one schedule is
         * present.
         */
        public var timing: MutableList<Timing.Builder> = mutableListOf()

        /**
         * Indicates whether the supplement is only taken when needed within a specific dosing
         * schedule.
         */
        public var asNeeded: Boolean.Builder? = null

        /**
         * Indicates whether the supplement is only taken based on a precondition for taking the
         * supplement.
         */
        public var asNeededFor: CodeableConcept.Builder? = null

        override fun build(): Schedule =
          Schedule(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            timing = timing.buildList(),
            asNeeded = asNeeded?.build(),
            asNeededFor = asNeededFor?.build(),
          )
      }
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
       * The kind of nutritional supplement product required such as a high protein or pediatric
       * clear liquid supplement.
       */
      public var type: CodeableReference.Builder? = null

      /** The product or brand name of the nutritional supplement such as "Acme Protein Shake". */
      public var productName: String.Builder? = null

      /** Schedule information for a supplement. */
      public var schedule: Schedule.Builder? = null

      /** The amount of the nutritional supplement to be given. */
      public var quantity: Quantity.Builder? = null

      /**
       * Free text or additional instructions or information pertaining to the oral supplement.
       *
       * Free text dosage instructions can be used for cases where the instructions are too complex
       * to code.
       */
      public var instruction: String.Builder? = null

      /**
       * The amount of energy (calories or kilojoules) that the supplement should provide per
       * specified volume, typically per ml or fluid oz. For example, a patient may required a
       * supplement that provides 24 calories per fluid ounce.
       */
      public var caloricDensity: Quantity.Builder? = null

      override fun build(): Supplement =
        Supplement(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          productName = productName?.build(),
          schedule = schedule?.build(),
          quantity = quantity?.build(),
          instruction = instruction?.build(),
          caloricDensity = caloricDensity?.build(),
        )
    }
  }

  /**
   * Feeding provided through the gastrointestinal tract via a tube, catheter, or stoma that
   * delivers nutrition distal to the oral cavity.
   */
  @Serializable(with = NutritionOrderEnteralFormulaSerializer::class)
  public data class EnteralFormula(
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
     * The type of adult or pediatric enteral feeding such as an adult standard formula with fiber
     * or a soy-based infant feeding.
     */
    public val type: List<CodeableReference> = listOf(),
    /**
     * The product or brand name of the enteral feeding product such as "ACME Adult Standard
     * Formula".
     */
    public val productName: String? = null,
    /**
     * The intended type of device that is to be used for the administration of the enteral formula.
     */
    public val deliveryDevice: DeliveryDevice? = null,
    /**
     * The amount of energy (calories or kilojoules) that the feeding should provide per specified
     * volume, typically per mL or fluid oz. For example, an infant may require a formula that
     * provides 24 calories per fluid ounce or an adult may require an enteral formula that provides
     * 1.5 calorie/mL.
     */
    public val caloricDensity: Quantity? = null,
    /**
     * The administration into the patient's gastrointestinal tract for purposes of providing the
     * formula feeding, e.g. nasogastric tube, oral.
     */
    public val routeOfAdministration: List<CodeableConcept> = listOf(),
    /**
     * Formula feeding administration instructions as structured data. This repeating structure
     * allows for changing the administration rate or volume over time for both bolus and continuous
     * feeding. An example of this would be an instruction to increase the rate of continuous
     * feeding every 2 hours.
     *
     * See implementation notes below for further discussion on how to order continuous vs bolus
     * enteral feeding using this resource.
     */
    public val administration: List<Administration> = listOf(),
    /**
     * The maximum total quantity of formula feeding that may be administered to a subject over the
     * period of time, e.g. 1440 mL over 24 hours.
     */
    public val maxVolumeToAdminister: Quantity? = null,
    /**
     * Free text formula administration, feeding instructions or additional instructions or
     * information.
     *
     * Free text dosage instructions can be used for cases where the instructions are too complex to
     * code.
     */
    public val administrationInstruction: Markdown? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type.toBuilderList()
      builder.productName = productName?.toBuilder()
      builder.deliveryDevice = deliveryDevice
      builder.caloricDensity = caloricDensity?.toBuilder()
      builder.routeOfAdministration = routeOfAdministration.toBuilderList()
      builder.administration = administration.toBuilderList()
      builder.maxVolumeToAdminister = maxVolumeToAdminister?.toBuilder()
      builder.administrationInstruction = administrationInstruction?.toBuilder()
      return builder
    }

    /**
     * Formula feeding administration instructions as structured data. This repeating structure
     * allows for changing the administration rate or volume over time for both bolus and continuous
     * feeding. An example of this would be an instruction to increase the rate of continuous
     * feeding every 2 hours.
     */
    @Serializable(with = NutritionOrderEnteralFormulaAdministrationSerializer::class)
    public data class Administration(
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
      /** Schedule information for an enteral feeding. */
      public val schedule: Schedule? = null,
      /**
       * The volume of formula feeding to provide to the patient per the specified administration
       * schedule.
       */
      public val quantity: Quantity? = null,
      /**
       * The rate of administration of formula feeding via a feeding pump, e.g. 60 mL per hour,
       * according to the specified schedule.
       *
       * Ratio is used when the quantity value in the denominator is not "1", otherwise use
       * Quantity. For example, the Ratio datatype is used for "200 mL/4 hrs" versus the Quantity
       * datatype for "50 mL/hr".
       */
      public val rate: Rate? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.schedule = schedule?.toBuilder()
        builder.quantity = quantity?.toBuilder()
        builder.rate = rate
        return builder
      }

      /** Schedule information for an enteral feeding. */
      @Serializable(with = NutritionOrderEnteralFormulaAdministrationScheduleSerializer::class)
      public data class Schedule(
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
         * The time period and frequency at which the enteral feeding should be given. The enteral
         * feeding should be given for the combination of all schedules if more than one schedule is
         * present.
         */
        public val timing: List<Timing> = listOf(),
        /**
         * Indicates whether the enteral feeding is only taken when needed within a specific dosing
         * schedule.
         */
        public val asNeeded: Boolean? = null,
        /**
         * Indicates whether the enteral feeding is only taken based on a precondition for taking
         * the enteral feeding.
         */
        public val asNeededFor: CodeableConcept? = null,
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.timing = timing.toBuilderList()
          builder.asNeeded = asNeeded?.toBuilder()
          builder.asNeededFor = asNeededFor?.toBuilder()
          return builder
        }

        public class Builder() : FhirBuilder {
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

          /**
           * The time period and frequency at which the enteral feeding should be given. The enteral
           * feeding should be given for the combination of all schedules if more than one schedule
           * is present.
           */
          public var timing: MutableList<Timing.Builder> = mutableListOf()

          /**
           * Indicates whether the enteral feeding is only taken when needed within a specific
           * dosing schedule.
           */
          public var asNeeded: Boolean.Builder? = null

          /**
           * Indicates whether the enteral feeding is only taken based on a precondition for taking
           * the enteral feeding.
           */
          public var asNeededFor: CodeableConcept.Builder? = null

          override fun build(): Schedule =
            Schedule(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              timing = timing.buildList(),
              asNeeded = asNeeded?.build(),
              asNeededFor = asNeededFor?.build(),
            )
        }
      }

      public sealed interface Rate : FhirChoice {
        public fun asQuantity(): Quantity? = this as? Quantity

        public fun asRatio(): Ratio? = this as? Ratio

        public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Rate

        public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Rate

        public companion object {
          internal fun from(
            quantityValue: dev.ohs.fhir.model.Quantity?,
            ratioValue: dev.ohs.fhir.model.Ratio?,
          ): Rate? {
            if (quantityValue != null) return Quantity(quantityValue)
            if (ratioValue != null) return Ratio(ratioValue)
            return null
          }
        }
      }

      public class Builder() : FhirBuilder {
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

        /** Schedule information for an enteral feeding. */
        public var schedule: Schedule.Builder? = null

        /**
         * The volume of formula feeding to provide to the patient per the specified administration
         * schedule.
         */
        public var quantity: Quantity.Builder? = null

        /**
         * The rate of administration of formula feeding via a feeding pump, e.g. 60 mL per hour,
         * according to the specified schedule.
         *
         * Ratio is used when the quantity value in the denominator is not "1", otherwise use
         * Quantity. For example, the Ratio datatype is used for "200 mL/4 hrs" versus the Quantity
         * datatype for "50 mL/hr".
         */
        public var rate: Rate? = null

        override fun build(): Administration =
          Administration(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            schedule = schedule?.build(),
            quantity = quantity?.build(),
            rate = rate,
          )
      }
    }

    public sealed interface DeliveryDevice : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asCanonical(): Canonical? = this as? Canonical

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        DeliveryDevice

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) :
        DeliveryDevice

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          canonicalValue: dev.ohs.fhir.model.Canonical?,
        ): DeliveryDevice? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (canonicalValue != null) return Canonical(canonicalValue)
          return null
        }
      }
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
       * The type of adult or pediatric enteral feeding such as an adult standard formula with fiber
       * or a soy-based infant feeding.
       */
      public var type: MutableList<CodeableReference.Builder> = mutableListOf()

      /**
       * The product or brand name of the enteral feeding product such as "ACME Adult Standard
       * Formula".
       */
      public var productName: String.Builder? = null

      /**
       * The intended type of device that is to be used for the administration of the enteral
       * formula.
       */
      public var deliveryDevice: DeliveryDevice? = null

      /**
       * The amount of energy (calories or kilojoules) that the feeding should provide per specified
       * volume, typically per mL or fluid oz. For example, an infant may require a formula that
       * provides 24 calories per fluid ounce or an adult may require an enteral formula that
       * provides 1.5 calorie/mL.
       */
      public var caloricDensity: Quantity.Builder? = null

      /**
       * The administration into the patient's gastrointestinal tract for purposes of providing the
       * formula feeding, e.g. nasogastric tube, oral.
       */
      public var routeOfAdministration: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Formula feeding administration instructions as structured data. This repeating structure
       * allows for changing the administration rate or volume over time for both bolus and
       * continuous feeding. An example of this would be an instruction to increase the rate of
       * continuous feeding every 2 hours.
       *
       * See implementation notes below for further discussion on how to order continuous vs bolus
       * enteral feeding using this resource.
       */
      public var administration: MutableList<Administration.Builder> = mutableListOf()

      /**
       * The maximum total quantity of formula feeding that may be administered to a subject over
       * the period of time, e.g. 1440 mL over 24 hours.
       */
      public var maxVolumeToAdminister: Quantity.Builder? = null

      /**
       * Free text formula administration, feeding instructions or additional instructions or
       * information.
       *
       * Free text dosage instructions can be used for cases where the instructions are too complex
       * to code.
       */
      public var administrationInstruction: Markdown.Builder? = null

      override fun build(): EnteralFormula =
        EnteralFormula(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.buildList(),
          productName = productName?.build(),
          deliveryDevice = deliveryDevice,
          caloricDensity = caloricDensity?.build(),
          routeOfAdministration = routeOfAdministration.buildList(),
          administration = administration.buildList(),
          maxVolumeToAdminister = maxVolumeToAdminister?.build(),
          administrationInstruction = administrationInstruction?.build(),
        )
    }
  }

  /**
   * Indicates modular components to be provided in addition or mixed with the oral diet,
   * supplement, and/or enteral feeding.
   */
  @Serializable(with = NutritionOrderAdditiveSerializer::class)
  public data class Additive(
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
     * Indicates the type of modular component such as protein, carbohydrate, fat or fiber to be
     * provided in addition to or mixed with the oral diet, supplement, and/or enteral feeding.
     */
    public val modularType: CodeableReference? = null,
    /**
     * The product or brand name of the type of modular additive to be added to the oral diet,
     * supplement, and/or enteral feeding.
     */
    public val productName: String? = null,
    /**
     * The amount of additive to be given in addition or to be mixed in with the oral diet,
     * supplement, and/or enteral feeding.
     */
    public val quantity: Quantity? = null,
    /**
     * The administration into the patient's gastrointestinal tract for purposes of providing the
     * additive, e.g. nasogastric tube, oral.
     */
    public val routeOfAdministration: List<CodeableConcept> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.modularType = modularType?.toBuilder()
      builder.productName = productName?.toBuilder()
      builder.quantity = quantity?.toBuilder()
      builder.routeOfAdministration = routeOfAdministration.toBuilderList()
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
       * Indicates the type of modular component such as protein, carbohydrate, fat or fiber to be
       * provided in addition to or mixed with the oral diet, supplement, and/or enteral feeding.
       */
      public var modularType: CodeableReference.Builder? = null

      /**
       * The product or brand name of the type of modular additive to be added to the oral diet,
       * supplement, and/or enteral feeding.
       */
      public var productName: String.Builder? = null

      /**
       * The amount of additive to be given in addition or to be mixed in with the oral diet,
       * supplement, and/or enteral feeding.
       */
      public var quantity: Quantity.Builder? = null

      /**
       * The administration into the patient's gastrointestinal tract for purposes of providing the
       * additive, e.g. nasogastric tube, oral.
       */
      public var routeOfAdministration: MutableList<CodeableConcept.Builder> = mutableListOf()

      override fun build(): Additive =
        Additive(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          modularType = modularType?.build(),
          productName = productName?.build(),
          quantity = quantity?.build(),
          routeOfAdministration = routeOfAdministration.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The workflow status of the nutrition order/request.
     *
     * Typically the system placing the order sets the status to "requested". Thereafter, the order
     * is maintained by the receiver that updates the status as the request is handled. This element
     * is labeled as a modifier because the status contains codes that mark the resource as not
     * currently valid.
     */
    public var status: Enumeration<RequestStatus>,
    /**
     * Indicates the level of authority/intentionality associated with the NutrionOrder and where
     * the request fits into the workflow chain.
     *
     * When resources map to this element, they are free to define as many codes as necessary to
     * cover their space and will map to "proposal, plan or order". Can have multiple codes that map
     * to one of these. E.g. "original order", "encoded order", "reflex order" would all map to
     * "order". Expectation is that the set of codes is mutually exclusive or a strict
     * all-encompassing hierarchy.
     */
    public var intent: Enumeration<RequestIntent>,
    /**
     * The person or set of individuals who needs the nutrition order for an oral diet, nutritional
     * supplement and/or enteral or formula feeding.
     */
    public var subject: Reference.Builder,
    /** The date and time that this nutrition order was requested. */
    public var dateTime: DateTime.Builder,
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

    /**
     * Identifiers assigned to this order by the order sender or by the order receiver.
     *
     * The Identifier.type element can be to indicate filler vs. placer if needed. This is explained
     * in further detail [here](servicerequest.html#notes).
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** A plan or request that is fulfilled in whole or in part by this nutrition order. */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /**
     * A shared identifier common to all nutrition orders that were authorized more or less
     * simultaneously by a single author, representing the composite or group identifier.
     */
    public var groupIdentifier: Identifier.Builder? = null

    /**
     * Indicates how quickly the Nutrition Order should be addressed with respect to other requests.
     */
    public var priority: Enumeration<RequestPriority>? = null

    /**
     * An encounter that provides additional information about the healthcare context in which this
     * request is made.
     */
    public var encounter: Reference.Builder? = null

    /**
     * Information to support fulfilling (i.e. dispensing or administering) of the nutrition, for
     * example, patient height and weight).
     */
    public var supportingInformation: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The practitioner that holds legal responsibility for ordering the diet, nutritional
     * supplement, or formula feedings.
     */
    public var requester: Reference.Builder? = null

    /** The specified desired performer of the nutrition order. */
    public var performer: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * A link to a record of allergies or intolerances which should be included in the nutrition
     * order.
     *
     * Information on a patient's food allergies and intolerances to inform healthcare personnel
     * about the type of foods that the patient shouldn't receive or consume.
     */
    public var allergyIntolerance: MutableList<Reference.Builder> = mutableListOf()

    /**
     * This modifier is used to convey order-specific modifiers about the type of food (i.e. solid
     * and/or liquid) that should be given. These can be derived from patient allergies,
     * intolerances, or preferences such as Halal, Vegan or Kosher. This modifier applies to the
     * entire nutrition order inclusive of the oral diet, nutritional supplements and enteral
     * formula feedings.
     *
     * Information on a patient's preferences that informs the healthcare personnel about what the
     * patient should receive or consume.
     */
    public var foodPreferenceModifier: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * This modifier is used to convey Order-specific modifiers that should not be given. These can
     * be derived from patient allergies, intolerances, or preferences such as No Red Meat, No Soy
     * or No Wheat or Gluten-Free. While it should not be necessary to repeat allergy or intolerance
     * information captured in the referenced AllergyIntolerance resource in the
     * excludeFoodModifier, this element may be used to convey additional specificity related to
     * what should be eliminated from the patient’s diet for any reason. This modifier applies to
     * the entire nutrition order inclusive of the oral diet, nutritional supplements and enteral
     * formula feedings.
     *
     * Specific types of oral food (solid/liquid) to avoid.
     */
    public var excludeFoodModifier: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * This modifier is used to convey whether a food item, brought in by the patient, family,
     * and/or caregiver, can be consumed by the patient. If set to true, indicates that the
     * receiving system does not need to supply the food item.
     */
    public var outsideFoodAllowed: Boolean.Builder? = null

    /**
     * Diet given orally that may include texture modification, such as International Dysphagia Diet
     * Standardisation Initiative Framework - Slightly Thick Level 1 drinks and Minced and
     * International Dysphagia Diet Standardisation Initiative Framework - Minced and Moist Level 5
     * food as well as, for example, Decreased potassium diet (ie, nutrient modification), Halal
     * diet (ie, cultural modification), and/or Low microbial diet (eg, other modification).
     */
    public var oralDiet: OralDiet.Builder? = null

    /**
     * Oral nutritional products given in order to add further nutritional value to the patient's
     * diet.
     */
    public var supplement: MutableList<Supplement.Builder> = mutableListOf()

    /**
     * Feeding provided through the gastrointestinal tract via a tube, catheter, or stoma that
     * delivers nutrition distal to the oral cavity.
     */
    public var enteralFormula: EnteralFormula.Builder? = null

    /**
     * Indicates modular components to be provided in addition or mixed with the oral diet,
     * supplement, and/or enteral feeding.
     */
    public var additive: MutableList<Additive.Builder> = mutableListOf()

    /**
     * Comments made about the nutrition order by the requester, performer, subject or other
     * participants.
     *
     * This element SHALL NOT be used to supply free text instructions for the diet which are
     * represented in the `.oralDiet.instruction`, `supplement.instruction`, or
     * `enteralFormula.administrationInstruction` elements.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    override fun build(): NutritionOrder =
      NutritionOrder(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        basedOn = basedOn.buildList(),
        groupIdentifier = groupIdentifier?.build(),
        status = status,
        intent = intent,
        priority = priority,
        subject = subject.build(),
        encounter = encounter?.build(),
        supportingInformation = supportingInformation.buildList(),
        dateTime = dateTime.build(),
        requester = requester?.build(),
        performer = performer.buildList(),
        allergyIntolerance = allergyIntolerance.buildList(),
        foodPreferenceModifier = foodPreferenceModifier.buildList(),
        excludeFoodModifier = excludeFoodModifier.buildList(),
        outsideFoodAllowed = outsideFoodAllowed?.build(),
        oralDiet = oralDiet?.build(),
        supplement = supplement.buildList(),
        enteralFormula = enteralFormula?.build(),
        additive = additive.buildList(),
        note = note.buildList(),
      )
  }
}
