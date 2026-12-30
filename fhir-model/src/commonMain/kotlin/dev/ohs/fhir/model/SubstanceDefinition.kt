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

import dev.ohs.fhir.model.serializers.SubstanceDefinitionCharacterizationSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionCodeSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionMoietySerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionMolecularWeightSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNameOfficialSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNameSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNucleicAcidGeneElementSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNucleicAcidGeneSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNucleicAcidSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNucleicAcidSubunitLinkageSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNucleicAcidSubunitSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionNucleicAcidSubunitSugarSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionPolymerMonomerSetSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionPolymerMonomerSetStartingMaterialSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionPolymerRepeatRepeatUnitDegreeOfPolymerisationSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionPolymerRepeatRepeatUnitSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionPolymerRepeatSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionPolymerSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionPropertySerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionProteinSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionProteinSubunitSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionRelationshipSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionSourceMaterialSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionStructureRepresentationSerializer
import dev.ohs.fhir.model.serializers.SubstanceDefinitionStructureSerializer
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The detailed description of a substance, typically at a level beyond what is used for
 * prescribing.
 */
@Serializable(with = SubstanceDefinitionSerializer::class)
@SerialName("SubstanceDefinition")
public data class SubstanceDefinition(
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
  override val language: dev.ohs.fhir.model.Code? = null,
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
  /** Identifier by which this substance is known. */
  public val identifier: List<Identifier> = listOf(),
  /** A business level edition or revision identifier. */
  public val version: String? = null,
  /** Status of substance within the catalogue e.g. active, retired. */
  public val status: CodeableConcept? = null,
  /**
   * A high level categorization, e.g. polymer or nucleic acid, or food, chemical, biological, or a
   * lower level such as the general types of polymer (linear or branch chain) or type of impurity
   * (process related or contaminant).
   */
  public val classification: List<CodeableConcept> = listOf(),
  /** The applicable usage of the substance, as an example human or veterinary. */
  public val domain: CodeableConcept? = null,
  /**
   * The quality standard, established benchmark, to which substance complies (e.g. USP/NF, Ph. Eur,
   * JP, BP, Company Standard).
   */
  public val grade: List<CodeableConcept> = listOf(),
  /**
   * A categorical pattern of glycosylation for the substance, typically derived from the production
   * cell line or source organism (e.g. human, mammalian, avian, yeast). Applicable to proteins and
   * to structurally diverse substances such as vaccines.
   */
  public val glycosylationType: CodeableConcept? = null,
  /** Textual description of the substance. */
  public val description: Markdown? = null,
  /** Textual comment about the substance's catalogue or registry record. */
  public val note: List<Annotation> = listOf(),
  /**
   * The entity that creates, makes, produces or fabricates the substance. This is a set of
   * potential manufacturers but is not necessarily comprehensive.
   */
  public val manufacturer: List<Reference> = listOf(),
  /**
   * An entity that is the source for the substance. It may be different from the manufacturer.
   * Supplier is synonymous to a distributor.
   */
  public val supplier: List<Reference> = listOf(),
  /** Moiety, for structural modifications. */
  public val moiety: List<Moiety> = listOf(),
  /** General specifications for this substance. */
  public val characterization: List<Characterization> = listOf(),
  /** General specifications for this substance. */
  public val `property`: List<Property> = listOf(),
  /**
   * The average mass of a molecule of a compound compared to 1/12 the mass of carbon 12 and
   * calculated as the sum of the atomic weights of the constituent atoms.
   */
  public val molecularWeight: List<MolecularWeight> = listOf(),
  /** Structural information. */
  public val structure: Structure? = null,
  /** Codes associated with the substance. */
  public val code: List<Code> = listOf(),
  /** Names applicable to this substance. */
  public val name: List<Name> = listOf(),
  /** A link between this substance and another, with details of the relationship. */
  public val relationship: List<Relationship> = listOf(),
  /** Material or taxonomic/anatomical source for the substance. */
  public val sourceMaterial: SourceMaterial? = null,
  /** Data items specific to nucleic acids. */
  public val nucleicAcid: NucleicAcid? = null,
  /** Data items specific to polymers. */
  public val polymer: Polymer? = null,
  /** Data items specific to proteins. */
  public val protein: Protein? = null,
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
    builder.version = version?.toBuilder()
    builder.status = status?.toBuilder()
    builder.classification = classification.toBuilderList()
    builder.domain = domain?.toBuilder()
    builder.grade = grade.toBuilderList()
    builder.glycosylationType = glycosylationType?.toBuilder()
    builder.description = description?.toBuilder()
    builder.note = note.toBuilderList()
    builder.manufacturer = manufacturer.toBuilderList()
    builder.supplier = supplier.toBuilderList()
    builder.moiety = moiety.toBuilderList()
    builder.characterization = characterization.toBuilderList()
    builder.`property` = `property`.toBuilderList()
    builder.molecularWeight = molecularWeight.toBuilderList()
    builder.structure = structure?.toBuilder()
    builder.code = code.toBuilderList()
    builder.name = name.toBuilderList()
    builder.relationship = relationship.toBuilderList()
    builder.sourceMaterial = sourceMaterial?.toBuilder()
    builder.nucleicAcid = nucleicAcid?.toBuilder()
    builder.polymer = polymer?.toBuilder()
    builder.protein = protein?.toBuilder()
    return builder
  }

  /** Moiety, for structural modifications. */
  @Serializable(with = SubstanceDefinitionMoietySerializer::class)
  public data class Moiety(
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
    /** Role that the moiety is playing. */
    public val role: CodeableConcept? = null,
    /** Identifier by which this moiety substance is known. */
    public val identifier: List<Identifier> = listOf(),
    /** Textual name for this moiety substance. */
    public val name: String? = null,
    /** Stereochemistry type. */
    public val stereochemistry: CodeableConcept? = null,
    /** Optical activity type. */
    public val opticalActivity: CodeableConcept? = null,
    /** Molecular formula for this moiety of this substance, typically using the Hill system. */
    public val molecularFormula: String? = null,
    /** Quantitative value for this moiety. */
    public val amount: Amount? = null,
    /**
     * The measurement type of the quantitative value. In capturing the actual relative amounts of
     * substances or molecular fragments it may be necessary to indicate whether the amount refers
     * to, for example, a mole ratio or weight ratio.
     */
    public val measurementType: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.role = role?.toBuilder()
      builder.identifier = identifier.toBuilderList()
      builder.name = name?.toBuilder()
      builder.stereochemistry = stereochemistry?.toBuilder()
      builder.opticalActivity = opticalActivity?.toBuilder()
      builder.molecularFormula = molecularFormula?.toBuilder()
      builder.amount = amount
      builder.measurementType = measurementType?.toBuilder()
      return builder
    }

    public sealed interface Amount : FhirChoice {
      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asString(): String? = this as? String

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Amount

      public data class String(override val `value`: dev.ohs.fhir.model.String) : Amount

      public companion object {
        internal fun from(
          quantityValue: dev.ohs.fhir.model.Quantity?,
          stringValue: dev.ohs.fhir.model.String?,
        ): Amount? {
          if (quantityValue != null) return Quantity(quantityValue)
          if (stringValue != null) return String(stringValue)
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

      /** Role that the moiety is playing. */
      public var role: CodeableConcept.Builder? = null

      /** Identifier by which this moiety substance is known. */
      public var identifier: MutableList<Identifier.Builder> = mutableListOf()

      /** Textual name for this moiety substance. */
      public var name: String.Builder? = null

      /** Stereochemistry type. */
      public var stereochemistry: CodeableConcept.Builder? = null

      /** Optical activity type. */
      public var opticalActivity: CodeableConcept.Builder? = null

      /** Molecular formula for this moiety of this substance, typically using the Hill system. */
      public var molecularFormula: String.Builder? = null

      /** Quantitative value for this moiety. */
      public var amount: Amount? = null

      /**
       * The measurement type of the quantitative value. In capturing the actual relative amounts of
       * substances or molecular fragments it may be necessary to indicate whether the amount refers
       * to, for example, a mole ratio or weight ratio.
       */
      public var measurementType: CodeableConcept.Builder? = null

      override fun build(): Moiety =
        Moiety(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          role = role?.build(),
          identifier = identifier.buildList(),
          name = name?.build(),
          stereochemistry = stereochemistry?.build(),
          opticalActivity = opticalActivity?.build(),
          molecularFormula = molecularFormula?.build(),
          amount = amount,
          measurementType = measurementType?.build(),
        )
    }
  }

  /** General specifications for this substance. */
  @Serializable(with = SubstanceDefinitionCharacterizationSerializer::class)
  public data class Characterization(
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
    /** The method used to elucidate the characterization of the drug substance. Example: HPLC. */
    public val technique: CodeableConcept? = null,
    /**
     * Describes the nature of the chemical entity and explains, for instance, whether this is a
     * base or a salt form.
     */
    public val form: CodeableConcept? = null,
    /** The description or justification in support of the interpretation of the data file. */
    public val description: Markdown? = null,
    /**
     * The data produced by the analytical instrument or a pictorial representation of that data.
     * Examples: a JCAMP, JDX, or ADX file, or a chromatogram or spectrum analysis.
     */
    public val `file`: List<Attachment> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.technique = technique?.toBuilder()
      builder.form = form?.toBuilder()
      builder.description = description?.toBuilder()
      builder.`file` = `file`.toBuilderList()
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

      /** The method used to elucidate the characterization of the drug substance. Example: HPLC. */
      public var technique: CodeableConcept.Builder? = null

      /**
       * Describes the nature of the chemical entity and explains, for instance, whether this is a
       * base or a salt form.
       */
      public var form: CodeableConcept.Builder? = null

      /** The description or justification in support of the interpretation of the data file. */
      public var description: Markdown.Builder? = null

      /**
       * The data produced by the analytical instrument or a pictorial representation of that data.
       * Examples: a JCAMP, JDX, or ADX file, or a chromatogram or spectrum analysis.
       */
      public var `file`: MutableList<Attachment.Builder> = mutableListOf()

      override fun build(): Characterization =
        Characterization(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          technique = technique?.build(),
          form = form?.build(),
          description = description?.build(),
          `file` = `file`.buildList(),
        )
    }
  }

  /** General specifications for this substance. */
  @Serializable(with = SubstanceDefinitionPropertySerializer::class)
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
    /** A code expressing the type of property. */
    public val type: CodeableConcept,
    /** A value for the property. */
    public val `value`: Value? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.`value` = `value`
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asDate(): Date? = this as? Date

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asAttachment(): Attachment? = this as? Attachment

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Date(override val `value`: dev.ohs.fhir.model.Date) : Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Attachment(override val `value`: dev.ohs.fhir.model.Attachment) : Value

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          dateValue: dev.ohs.fhir.model.Date?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          attachmentValue: dev.ohs.fhir.model.Attachment?,
        ): Value? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (dateValue != null) return Date(dateValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (attachmentValue != null) return Attachment(attachmentValue)
          return null
        }
      }
    }

    public class Builder(
      /** A code expressing the type of property. */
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

      /** A value for the property. */
      public var `value`: Value? = null

      override fun build(): Property =
        Property(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          `value` = `value`,
        )
    }
  }

  /**
   * The average mass of a molecule of a compound compared to 1/12 the mass of carbon 12 and
   * calculated as the sum of the atomic weights of the constituent atoms.
   */
  @Serializable(with = SubstanceDefinitionMolecularWeightSerializer::class)
  public data class MolecularWeight(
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
    /** The method by which the molecular weight was determined. */
    public val method: CodeableConcept? = null,
    /**
     * Type of molecular weight such as exact, average (also known as. number average), weight
     * average.
     */
    public val type: CodeableConcept? = null,
    /**
     * Used to capture quantitative values for a variety of elements. If only limits are given, the
     * arithmetic mean would be the average. If only a single definite value for a given element is
     * given, it would be captured in this field.
     */
    public val amount: Quantity,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(amount.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.method = method?.toBuilder()
      builder.type = type?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * Used to capture quantitative values for a variety of elements. If only limits are given,
       * the arithmetic mean would be the average. If only a single definite value for a given
       * element is given, it would be captured in this field.
       */
      public var amount: Quantity.Builder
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

      /** The method by which the molecular weight was determined. */
      public var method: CodeableConcept.Builder? = null

      /**
       * Type of molecular weight such as exact, average (also known as. number average), weight
       * average.
       */
      public var type: CodeableConcept.Builder? = null

      override fun build(): MolecularWeight =
        MolecularWeight(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          method = method?.build(),
          type = type?.build(),
          amount = amount.build(),
        )
    }
  }

  /** Structural information. */
  @Serializable(with = SubstanceDefinitionStructureSerializer::class)
  public data class Structure(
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
    /** Stereochemistry type. */
    public val stereochemistry: CodeableConcept? = null,
    /** Optical activity type. */
    public val opticalActivity: CodeableConcept? = null,
    /**
     * An expression which states the number and type of atoms present in a molecule of a substance.
     */
    public val molecularFormula: String? = null,
    /**
     * Specified per moiety according to the Hill system, i.e. first C, then H, then alphabetical,
     * each moiety separated by a dot.
     */
    public val molecularFormulaByMoiety: String? = null,
    /** The molecular weight or weight range (for proteins, polymers or nucleic acids). */
    public val molecularWeight: MolecularWeight? = null,
    /**
     * The method used to elucidate the structure of the drug substance. Examples: X-ray, NMR,
     * Peptide mapping, Ligand binding assay.
     */
    public val technique: List<CodeableConcept> = listOf(),
    /** The source of information about the structure. */
    public val sourceDocument: List<Reference> = listOf(),
    /** A depiction of the structure of the substance. */
    public val representation: List<Representation> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.stereochemistry = stereochemistry?.toBuilder()
      builder.opticalActivity = opticalActivity?.toBuilder()
      builder.molecularFormula = molecularFormula?.toBuilder()
      builder.molecularFormulaByMoiety = molecularFormulaByMoiety?.toBuilder()
      builder.molecularWeight = molecularWeight?.toBuilder()
      builder.technique = technique.toBuilderList()
      builder.sourceDocument = sourceDocument.toBuilderList()
      builder.representation = representation.toBuilderList()
      return builder
    }

    /** A depiction of the structure of the substance. */
    @Serializable(with = SubstanceDefinitionStructureRepresentationSerializer::class)
    public data class Representation(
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
      /** The kind of structural representation (e.g. full, partial). */
      public val type: CodeableConcept? = null,
      /** The structural representation as a text string in a standard format. */
      public val representation: String? = null,
      /**
       * The format of the representation e.g. InChI, SMILES, MOLFILE, CDX, SDF, PDB, mmCIF. The
       * logical content type rather than the physical file format of a document.
       */
      public val format: CodeableConcept? = null,
      /**
       * An attached file with the structural representation e.g. a molecular structure graphic of
       * the substance, a JCAMP or AnIML file.
       */
      public val document: Reference? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.type = type?.toBuilder()
        builder.representation = representation?.toBuilder()
        builder.format = format?.toBuilder()
        builder.document = document?.toBuilder()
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

        /** The kind of structural representation (e.g. full, partial). */
        public var type: CodeableConcept.Builder? = null

        /** The structural representation as a text string in a standard format. */
        public var representation: String.Builder? = null

        /**
         * The format of the representation e.g. InChI, SMILES, MOLFILE, CDX, SDF, PDB, mmCIF. The
         * logical content type rather than the physical file format of a document.
         */
        public var format: CodeableConcept.Builder? = null

        /**
         * An attached file with the structural representation e.g. a molecular structure graphic of
         * the substance, a JCAMP or AnIML file.
         */
        public var document: Reference.Builder? = null

        override fun build(): Representation =
          Representation(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            type = type?.build(),
            representation = representation?.build(),
            format = format?.build(),
            document = document?.build(),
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

      /** Stereochemistry type. */
      public var stereochemistry: CodeableConcept.Builder? = null

      /** Optical activity type. */
      public var opticalActivity: CodeableConcept.Builder? = null

      /**
       * An expression which states the number and type of atoms present in a molecule of a
       * substance.
       */
      public var molecularFormula: String.Builder? = null

      /**
       * Specified per moiety according to the Hill system, i.e. first C, then H, then alphabetical,
       * each moiety separated by a dot.
       */
      public var molecularFormulaByMoiety: String.Builder? = null

      /** The molecular weight or weight range (for proteins, polymers or nucleic acids). */
      public var molecularWeight: MolecularWeight.Builder? = null

      /**
       * The method used to elucidate the structure of the drug substance. Examples: X-ray, NMR,
       * Peptide mapping, Ligand binding assay.
       */
      public var technique: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The source of information about the structure. */
      public var sourceDocument: MutableList<Reference.Builder> = mutableListOf()

      /** A depiction of the structure of the substance. */
      public var representation: MutableList<Representation.Builder> = mutableListOf()

      override fun build(): Structure =
        Structure(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          stereochemistry = stereochemistry?.build(),
          opticalActivity = opticalActivity?.build(),
          molecularFormula = molecularFormula?.build(),
          molecularFormulaByMoiety = molecularFormulaByMoiety?.build(),
          molecularWeight = molecularWeight?.build(),
          technique = technique.buildList(),
          sourceDocument = sourceDocument.buildList(),
          representation = representation.buildList(),
        )
    }
  }

  /** Codes associated with the substance. */
  @Serializable(with = SubstanceDefinitionCodeSerializer::class)
  public data class Code(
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
    /** The specific code. */
    public val code: CodeableConcept? = null,
    /** Status of the code assignment, for example 'provisional', 'approved'. */
    public val status: CodeableConcept? = null,
    /** The date at which the code status was changed as part of the terminology maintenance. */
    public val statusDate: DateTime? = null,
    /** Any comment can be provided in this field, if necessary. */
    public val note: List<Annotation> = listOf(),
    /** Supporting literature. */
    public val source: List<Reference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.code = code?.toBuilder()
      builder.status = status?.toBuilder()
      builder.statusDate = statusDate?.toBuilder()
      builder.note = note.toBuilderList()
      builder.source = source.toBuilderList()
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

      /** The specific code. */
      public var code: CodeableConcept.Builder? = null

      /** Status of the code assignment, for example 'provisional', 'approved'. */
      public var status: CodeableConcept.Builder? = null

      /** The date at which the code status was changed as part of the terminology maintenance. */
      public var statusDate: DateTime.Builder? = null

      /** Any comment can be provided in this field, if necessary. */
      public var note: MutableList<Annotation.Builder> = mutableListOf()

      /** Supporting literature. */
      public var source: MutableList<Reference.Builder> = mutableListOf()

      override fun build(): Code =
        Code(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code?.build(),
          status = status?.build(),
          statusDate = statusDate?.build(),
          note = note.buildList(),
          source = source.buildList(),
        )
    }
  }

  /** Names applicable to this substance. */
  @Serializable(with = SubstanceDefinitionNameSerializer::class)
  public data class Name(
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
    /** The actual name. */
    public val name: String,
    /** Name type, for example 'systematic', 'scientific, 'brand'. */
    public val type: CodeableConcept? = null,
    /** The status of the name, for example 'current', 'proposed'. */
    public val status: CodeableConcept? = null,
    /** If this is the preferred name for this substance. */
    public val preferred: Boolean? = null,
    /** Human language that the name is written in. */
    public val language: List<CodeableConcept> = listOf(),
    /**
     * The use context of this name for example if there is a different name a drug active
     * ingredient as opposed to a food colour additive.
     */
    public val domain: List<CodeableConcept> = listOf(),
    /** The jurisdiction where this name applies. */
    public val jurisdiction: List<CodeableConcept> = listOf(),
    /** A synonym of this particular name, by which the substance is also known. */
    public val synonym: List<Name> = listOf(),
    /** A translation for this name into another human language. */
    public val translation: List<Name> = listOf(),
    /** Details of the official nature of this name. */
    public val official: List<Official> = listOf(),
    /** Supporting literature. */
    public val source: List<Reference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(name.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.status = status?.toBuilder()
      builder.preferred = preferred?.toBuilder()
      builder.language = language.toBuilderList()
      builder.domain = domain.toBuilderList()
      builder.jurisdiction = jurisdiction.toBuilderList()
      builder.synonym = synonym.toBuilderList()
      builder.translation = translation.toBuilderList()
      builder.official = official.toBuilderList()
      builder.source = source.toBuilderList()
      return builder
    }

    /** Details of the official nature of this name. */
    @Serializable(with = SubstanceDefinitionNameOfficialSerializer::class)
    public data class Official(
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
      /** Which authority uses this official name. */
      public val authority: CodeableConcept? = null,
      /** The status of the official name, for example 'draft', 'active', 'retired'. */
      public val status: CodeableConcept? = null,
      /** Date of the official name change. */
      public val date: DateTime? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.authority = authority?.toBuilder()
        builder.status = status?.toBuilder()
        builder.date = date?.toBuilder()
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

        /** Which authority uses this official name. */
        public var authority: CodeableConcept.Builder? = null

        /** The status of the official name, for example 'draft', 'active', 'retired'. */
        public var status: CodeableConcept.Builder? = null

        /** Date of the official name change. */
        public var date: DateTime.Builder? = null

        override fun build(): Official =
          Official(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            authority = authority?.build(),
            status = status?.build(),
            date = date?.build(),
          )
      }
    }

    public class Builder(
      /** The actual name. */
      public var name: String.Builder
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

      /** Name type, for example 'systematic', 'scientific, 'brand'. */
      public var type: CodeableConcept.Builder? = null

      /** The status of the name, for example 'current', 'proposed'. */
      public var status: CodeableConcept.Builder? = null

      /** If this is the preferred name for this substance. */
      public var preferred: Boolean.Builder? = null

      /** Human language that the name is written in. */
      public var language: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * The use context of this name for example if there is a different name a drug active
       * ingredient as opposed to a food colour additive.
       */
      public var domain: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The jurisdiction where this name applies. */
      public var jurisdiction: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** A synonym of this particular name, by which the substance is also known. */
      public var synonym: MutableList<Builder> = mutableListOf()

      /** A translation for this name into another human language. */
      public var translation: MutableList<Builder> = mutableListOf()

      /** Details of the official nature of this name. */
      public var official: MutableList<Official.Builder> = mutableListOf()

      /** Supporting literature. */
      public var source: MutableList<Reference.Builder> = mutableListOf()

      override fun build(): Name =
        Name(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          name = name.build(),
          type = type?.build(),
          status = status?.build(),
          preferred = preferred?.build(),
          language = language.buildList(),
          domain = domain.buildList(),
          jurisdiction = jurisdiction.buildList(),
          synonym = synonym.buildList(),
          translation = translation.buildList(),
          official = official.buildList(),
          source = source.buildList(),
        )
    }
  }

  /** A link between this substance and another, with details of the relationship. */
  @Serializable(with = SubstanceDefinitionRelationshipSerializer::class)
  public data class Relationship(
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
    /** A pointer to another substance, as a resource or just a representational code. */
    public val substanceDefinition: SubstanceDefinition? = null,
    /**
     * For example "salt to parent", "active moiety", "starting material", "polymorph", "impurity
     * of".
     */
    public val type: CodeableConcept,
    /**
     * For example where an enzyme strongly bonds with a particular substance, this is a defining
     * relationship for that enzyme, out of several possible substance relationships.
     */
    public val isDefining: Boolean? = null,
    /**
     * A numeric factor for the relationship, for instance to express that the salt of a substance
     * has some percentage of the active substance in relation to some other.
     */
    public val amount: Amount? = null,
    /** An operator for the amount, for example "average", "approximately", "less than". */
    public val comparator: CodeableConcept? = null,
    /**
     * The kind of measurement that the amount represents, e.g. an inhibitory concentration (IC50),
     * dissociation constant (Kd), inhibition constant (Ki), or a ratio expressed by mole or by
     * weight.
     */
    public val measurementType: CodeableConcept? = null,
    /** For target relationships, the kind of interaction between the substance and its target. */
    public val interaction: CodeableConcept? = null,
    /**
     * For anti-infective target relationships, the specific organism the substance is targeted
     * against (e.g. E. coli, S. aureus). For broad-spectrum agents, organismType may be specified
     * instead.
     */
    public val organism: CodeableConcept? = null,
    /**
     * For anti-infective target relationships, the high-level type of organism the substance is
     * targeted against (e.g. bacterial, viral, fungal). May be used independently of organism,
     * particularly for broad-spectrum agents.
     */
    public val organismType: CodeableConcept? = null,
    /** Supporting literature. */
    public val source: List<Reference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.substanceDefinition = substanceDefinition
      builder.isDefining = isDefining?.toBuilder()
      builder.amount = amount
      builder.comparator = comparator?.toBuilder()
      builder.measurementType = measurementType?.toBuilder()
      builder.interaction = interaction?.toBuilder()
      builder.organism = organism?.toBuilder()
      builder.organismType = organismType?.toBuilder()
      builder.source = source.toBuilderList()
      return builder
    }

    public sealed interface SubstanceDefinition : FhirChoice {
      public fun asReference(): Reference? = this as? Reference

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) :
        SubstanceDefinition

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        SubstanceDefinition

      public companion object {
        internal fun from(
          referenceValue: dev.ohs.fhir.model.Reference?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        ): SubstanceDefinition? {
          if (referenceValue != null) return Reference(referenceValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          return null
        }
      }
    }

    public sealed interface Amount : FhirChoice {
      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRatio(): Ratio? = this as? Ratio

      public fun asRatioRange(): RatioRange? = this as? RatioRange

      public fun asString(): String? = this as? String

      public fun asRange(): Range? = this as? Range

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Amount

      public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Amount

      public data class RatioRange(override val `value`: dev.ohs.fhir.model.RatioRange) : Amount

      public data class String(override val `value`: dev.ohs.fhir.model.String) : Amount

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Amount

      public companion object {
        internal fun from(
          quantityValue: dev.ohs.fhir.model.Quantity?,
          ratioValue: dev.ohs.fhir.model.Ratio?,
          ratioRangeValue: dev.ohs.fhir.model.RatioRange?,
          stringValue: dev.ohs.fhir.model.String?,
          rangeValue: dev.ohs.fhir.model.Range?,
        ): Amount? {
          if (quantityValue != null) return Quantity(quantityValue)
          if (ratioValue != null) return Ratio(ratioValue)
          if (ratioRangeValue != null) return RatioRange(ratioRangeValue)
          if (stringValue != null) return String(stringValue)
          if (rangeValue != null) return Range(rangeValue)
          return null
        }
      }
    }

    public class Builder(
      /**
       * For example "salt to parent", "active moiety", "starting material", "polymorph", "impurity
       * of".
       */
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

      /** A pointer to another substance, as a resource or just a representational code. */
      public var substanceDefinition: SubstanceDefinition? = null

      /**
       * For example where an enzyme strongly bonds with a particular substance, this is a defining
       * relationship for that enzyme, out of several possible substance relationships.
       */
      public var isDefining: Boolean.Builder? = null

      /**
       * A numeric factor for the relationship, for instance to express that the salt of a substance
       * has some percentage of the active substance in relation to some other.
       */
      public var amount: Amount? = null

      /** An operator for the amount, for example "average", "approximately", "less than". */
      public var comparator: CodeableConcept.Builder? = null

      /**
       * The kind of measurement that the amount represents, e.g. an inhibitory concentration
       * (IC50), dissociation constant (Kd), inhibition constant (Ki), or a ratio expressed by mole
       * or by weight.
       */
      public var measurementType: CodeableConcept.Builder? = null

      /** For target relationships, the kind of interaction between the substance and its target. */
      public var interaction: CodeableConcept.Builder? = null

      /**
       * For anti-infective target relationships, the specific organism the substance is targeted
       * against (e.g. E. coli, S. aureus). For broad-spectrum agents, organismType may be specified
       * instead.
       */
      public var organism: CodeableConcept.Builder? = null

      /**
       * For anti-infective target relationships, the high-level type of organism the substance is
       * targeted against (e.g. bacterial, viral, fungal). May be used independently of organism,
       * particularly for broad-spectrum agents.
       */
      public var organismType: CodeableConcept.Builder? = null

      /** Supporting literature. */
      public var source: MutableList<Reference.Builder> = mutableListOf()

      override fun build(): Relationship =
        Relationship(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          substanceDefinition = substanceDefinition,
          type = type.build(),
          isDefining = isDefining?.build(),
          amount = amount,
          comparator = comparator?.build(),
          measurementType = measurementType?.build(),
          interaction = interaction?.build(),
          organism = organism?.build(),
          organismType = organismType?.build(),
          source = source.buildList(),
        )
    }
  }

  /** Material or taxonomic/anatomical source for the substance. */
  @Serializable(with = SubstanceDefinitionSourceMaterialSerializer::class)
  public data class SourceMaterial(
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
     * A classification that provides the origin of the raw material. Example: cat hair would be an
     * Animal source type.
     */
    public val type: CodeableConcept? = null,
    /**
     * The genus of an organism, typically referring to the Latin epithet of the genus element of
     * the plant/animal scientific name.
     */
    public val genus: CodeableConcept? = null,
    /**
     * The species of an organism, typically referring to the Latin epithet of the species of the
     * plant/animal.
     */
    public val species: CodeableConcept? = null,
    /** An anatomical origin of the source material within an organism. */
    public val part: CodeableConcept? = null,
    /** The country or countries where the material is harvested. */
    public val countryOfOrigin: List<CodeableConcept> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.genus = genus?.toBuilder()
      builder.species = species?.toBuilder()
      builder.part = part?.toBuilder()
      builder.countryOfOrigin = countryOfOrigin.toBuilderList()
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
       * A classification that provides the origin of the raw material. Example: cat hair would be
       * an Animal source type.
       */
      public var type: CodeableConcept.Builder? = null

      /**
       * The genus of an organism, typically referring to the Latin epithet of the genus element of
       * the plant/animal scientific name.
       */
      public var genus: CodeableConcept.Builder? = null

      /**
       * The species of an organism, typically referring to the Latin epithet of the species of the
       * plant/animal.
       */
      public var species: CodeableConcept.Builder? = null

      /** An anatomical origin of the source material within an organism. */
      public var part: CodeableConcept.Builder? = null

      /** The country or countries where the material is harvested. */
      public var countryOfOrigin: MutableList<CodeableConcept.Builder> = mutableListOf()

      override fun build(): SourceMaterial =
        SourceMaterial(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          genus = genus?.build(),
          species = species?.build(),
          part = part?.build(),
          countryOfOrigin = countryOfOrigin.buildList(),
        )
    }
  }

  /** Data items specific to nucleic acids. */
  @Serializable(with = SubstanceDefinitionNucleicAcidSerializer::class)
  public data class NucleicAcid(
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
    /** The type of the sequence (e.g. DNA, RNA). */
    public val sequenceType: CodeableConcept? = null,
    /**
     * The number of subunits — strands of nucleic acid that are tightly associated typically
     * through Watson-Crick base pairing.
     */
    public val numberOfSubunits: Integer? = null,
    /**
     * The area of hybridisation, for double-stranded RNA or DNA. Expressed as the subunit number
     * followed by the residue number, in increasing order.
     */
    public val areaOfHybridisation: String? = null,
    /** The class of oligonucleotide, where relevant (e.g. antisense, siRNA, aptamer). */
    public val oligoNucleotideType: CodeableConcept? = null,
    /**
     * A subunit constituting the nucleic acid. Subunits are listed in decreasing length order; ties
     * are ordered by molecular weight; identical sequences are repeated.
     */
    public val subunit: List<Subunit> = listOf(),
    /**
     * The gene that codes for this substance (typically applies to proteins and nucleic acids).
     * Captures the gene's identity and the source organism or lineage of the gene sequence (e.g.
     * humanised mouse, chimeric mouse-human).
     */
    public val gene: List<Gene> = listOf(),
    /**
     * Information about the functional elements (promoter, enhancer, coding sequence, terminator,
     * etc.) that make up a nucleic acid construct used in gene therapy. Each element captures its
     * role and identity.
     */
    public val geneElement: List<GeneElement> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.sequenceType = sequenceType?.toBuilder()
      builder.numberOfSubunits = numberOfSubunits?.toBuilder()
      builder.areaOfHybridisation = areaOfHybridisation?.toBuilder()
      builder.oligoNucleotideType = oligoNucleotideType?.toBuilder()
      builder.subunit = subunit.toBuilderList()
      builder.gene = gene.toBuilderList()
      builder.geneElement = geneElement.toBuilderList()
      return builder
    }

    /**
     * A subunit constituting the nucleic acid. Subunits are listed in decreasing length order; ties
     * are ordered by molecular weight; identical sequences are repeated.
     */
    @Serializable(with = SubstanceDefinitionNucleicAcidSubunitSerializer::class)
    public data class Subunit(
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
       * Index of the subunit. Subunits are numbered in decreasing length order, with ties broken by
       * molecular weight.
       */
      public val subunit: Integer? = null,
      /**
       * The nucleotide sequence in 5’→3’ notation using standard single-letter codes. Sugar and
       * linkage type may be expressed alongside, via .sugar and .linkage.
       */
      public val sequence: String? = null,
      /** The length of the sequence. */
      public val length: Integer? = null,
      /** The sequence provided as an attached file (e.g. when too long for inline capture). */
      public val sequenceAttachment: Attachment? = null,
      /**
       * The nucleotide present at the 5’ terminus. Since the sequence is represented 5’→3’, this is
       * the first nucleotide in the sequence.
       */
      public val fivePrime: CodeableConcept? = null,
      /**
       * The nucleotide present at the 3’ terminus. Since the sequence is represented 5’→3’, this is
       * the last nucleotide in the sequence.
       */
      public val threePrime: CodeableConcept? = null,
      /** The linkages between sugar residues in the nucleotide sequence. */
      public val linkage: List<Linkage> = listOf(),
      /**
       * A sugar component of the nucleotide sequence, identifying the sugar substance and the
       * residue positions to which it applies.
       */
      public val sugar: List<Sugar> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.subunit = subunit?.toBuilder()
        builder.sequence = sequence?.toBuilder()
        builder.length = length?.toBuilder()
        builder.sequenceAttachment = sequenceAttachment?.toBuilder()
        builder.fivePrime = fivePrime?.toBuilder()
        builder.threePrime = threePrime?.toBuilder()
        builder.linkage = linkage.toBuilderList()
        builder.sugar = sugar.toBuilderList()
        return builder
      }

      /** The linkages between sugar residues in the nucleotide sequence. */
      @Serializable(with = SubstanceDefinitionNucleicAcidSubunitLinkageSerializer::class)
      public data class Linkage(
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
         * The chemistry of the linkage. For naturally occurring nucleic acids the linkage is
         * usually a phosphate group; synthetic oligonucleotides may use phosphorothioate or other
         * modified linkages. Linkage connectivity defaults to 3’-5’; 3’-3’ or 5’-5’ should be
         * stated explicitly.
         */
        public val connectivity: String? = null,
        /**
         * The substance representing the linkage, expressed as a code or a reference to its
         * SubstanceDefinition. Each linkage is registered as a fragment. Reference.identifier may
         * be used to carry an external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is
         * available.
         */
        public val substance: CodeableReference? = null,
        /**
         * The residue positions at which this linkage applies, listed in 5’→3’ direction consistent
         * with the base sequence.
         */
        public val residueSite: String? = null,
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.connectivity = connectivity?.toBuilder()
          builder.substance = substance?.toBuilder()
          builder.residueSite = residueSite?.toBuilder()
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
           * The chemistry of the linkage. For naturally occurring nucleic acids the linkage is
           * usually a phosphate group; synthetic oligonucleotides may use phosphorothioate or other
           * modified linkages. Linkage connectivity defaults to 3’-5’; 3’-3’ or 5’-5’ should be
           * stated explicitly.
           */
          public var connectivity: String.Builder? = null

          /**
           * The substance representing the linkage, expressed as a code or a reference to its
           * SubstanceDefinition. Each linkage is registered as a fragment. Reference.identifier may
           * be used to carry an external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is
           * available.
           */
          public var substance: CodeableReference.Builder? = null

          /**
           * The residue positions at which this linkage applies, listed in 5’→3’ direction
           * consistent with the base sequence.
           */
          public var residueSite: String.Builder? = null

          override fun build(): Linkage =
            Linkage(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              connectivity = connectivity?.build(),
              substance = substance?.build(),
              residueSite = residueSite?.build(),
            )
        }
      }

      /**
       * A sugar component of the nucleotide sequence, identifying the sugar substance and the
       * residue positions to which it applies.
       */
      @Serializable(with = SubstanceDefinitionNucleicAcidSubunitSugarSerializer::class)
      public data class Sugar(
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
         * The substance representing the sugar (or sugar-like component) of the nucleotide,
         * expressed as a code or a reference to its SubstanceDefinition. Reference.identifier may
         * be used to carry an external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is
         * available.
         */
        public val substance: CodeableReference? = null,
        /**
         * The residue positions at which this sugar applies, listed in 5’→3’ direction consistent
         * with the base sequence.
         */
        public val residueSite: String? = null,
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.substance = substance?.toBuilder()
          builder.residueSite = residueSite?.toBuilder()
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
           * The substance representing the sugar (or sugar-like component) of the nucleotide,
           * expressed as a code or a reference to its SubstanceDefinition. Reference.identifier may
           * be used to carry an external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is
           * available.
           */
          public var substance: CodeableReference.Builder? = null

          /**
           * The residue positions at which this sugar applies, listed in 5’→3’ direction consistent
           * with the base sequence.
           */
          public var residueSite: String.Builder? = null

          override fun build(): Sugar =
            Sugar(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              substance = substance?.build(),
              residueSite = residueSite?.build(),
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
         * Index of the subunit. Subunits are numbered in decreasing length order, with ties broken
         * by molecular weight.
         */
        public var subunit: Integer.Builder? = null

        /**
         * The nucleotide sequence in 5’→3’ notation using standard single-letter codes. Sugar and
         * linkage type may be expressed alongside, via .sugar and .linkage.
         */
        public var sequence: String.Builder? = null

        /** The length of the sequence. */
        public var length: Integer.Builder? = null

        /** The sequence provided as an attached file (e.g. when too long for inline capture). */
        public var sequenceAttachment: Attachment.Builder? = null

        /**
         * The nucleotide present at the 5’ terminus. Since the sequence is represented 5’→3’, this
         * is the first nucleotide in the sequence.
         */
        public var fivePrime: CodeableConcept.Builder? = null

        /**
         * The nucleotide present at the 3’ terminus. Since the sequence is represented 5’→3’, this
         * is the last nucleotide in the sequence.
         */
        public var threePrime: CodeableConcept.Builder? = null

        /** The linkages between sugar residues in the nucleotide sequence. */
        public var linkage: MutableList<Linkage.Builder> = mutableListOf()

        /**
         * A sugar component of the nucleotide sequence, identifying the sugar substance and the
         * residue positions to which it applies.
         */
        public var sugar: MutableList<Sugar.Builder> = mutableListOf()

        override fun build(): Subunit =
          Subunit(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            subunit = subunit?.build(),
            sequence = sequence?.build(),
            length = length?.build(),
            sequenceAttachment = sequenceAttachment?.build(),
            fivePrime = fivePrime?.build(),
            threePrime = threePrime?.build(),
            linkage = linkage.buildList(),
            sugar = sugar.buildList(),
          )
      }
    }

    /**
     * The gene that codes for this substance (typically applies to proteins and nucleic acids).
     * Captures the gene's identity and the source organism or lineage of the gene sequence (e.g.
     * humanised mouse, chimeric mouse-human).
     */
    @Serializable(with = SubstanceDefinitionNucleicAcidGeneSerializer::class)
    public data class Gene(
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
       * The species or lineage from which the gene sequence originated (e.g. human, humanised
       * mouse, chimeric mouse-human, bacterial). For recombinant biologics, this is distinct from
       * the production source organism.
       */
      public val sequenceOrigin: CodeableConcept? = null,
      /**
       * The gene itself, expressed as a code or as a reference to the SubstanceDefinition
       * describing the gene as a nucleic acid. Reference.identifier may be used to carry an
       * external ID (e.g. NCBI Gene, HGNC symbol) when no resolvable URL is available.
       */
      public val gene: CodeableReference? = null,
      /** Supporting literature for the gene information. */
      public val source: List<Reference> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.sequenceOrigin = sequenceOrigin?.toBuilder()
        builder.gene = gene?.toBuilder()
        builder.source = source.toBuilderList()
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
         * The species or lineage from which the gene sequence originated (e.g. human, humanised
         * mouse, chimeric mouse-human, bacterial). For recombinant biologics, this is distinct from
         * the production source organism.
         */
        public var sequenceOrigin: CodeableConcept.Builder? = null

        /**
         * The gene itself, expressed as a code or as a reference to the SubstanceDefinition
         * describing the gene as a nucleic acid. Reference.identifier may be used to carry an
         * external ID (e.g. NCBI Gene, HGNC symbol) when no resolvable URL is available.
         */
        public var gene: CodeableReference.Builder? = null

        /** Supporting literature for the gene information. */
        public var source: MutableList<Reference.Builder> = mutableListOf()

        override fun build(): Gene =
          Gene(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            sequenceOrigin = sequenceOrigin?.build(),
            gene = gene?.build(),
            source = source.buildList(),
          )
      }
    }

    /**
     * Information about the functional elements (promoter, enhancer, coding sequence, terminator,
     * etc.) that make up a nucleic acid construct used in gene therapy. Each element captures its
     * role and identity.
     */
    @Serializable(with = SubstanceDefinitionNucleicAcidGeneElementSerializer::class)
    public data class GeneElement(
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
       * The functional role of the element within the construct, for example promoter, enhancer,
       * silencer, terminator, or coding sequence.
       */
      public val type: CodeableConcept? = null,
      /**
       * The element itself, expressed as a code or as a reference to a SubstanceDefinition
       * describing the element as a nucleic acid substance. Reference.identifier may be used to
       * carry an external ID (e.g. addgene plasmid ID, NCBI accession) when no resolvable URL is
       * available.
       */
      public val element: CodeableReference? = null,
      /** Supporting literature for the gene element information. */
      public val source: List<Reference> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.type = type?.toBuilder()
        builder.element = element?.toBuilder()
        builder.source = source.toBuilderList()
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
         * The functional role of the element within the construct, for example promoter, enhancer,
         * silencer, terminator, or coding sequence.
         */
        public var type: CodeableConcept.Builder? = null

        /**
         * The element itself, expressed as a code or as a reference to a SubstanceDefinition
         * describing the element as a nucleic acid substance. Reference.identifier may be used to
         * carry an external ID (e.g. addgene plasmid ID, NCBI accession) when no resolvable URL is
         * available.
         */
        public var element: CodeableReference.Builder? = null

        /** Supporting literature for the gene element information. */
        public var source: MutableList<Reference.Builder> = mutableListOf()

        override fun build(): GeneElement =
          GeneElement(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            type = type?.build(),
            element = element?.build(),
            source = source.buildList(),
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

      /** The type of the sequence (e.g. DNA, RNA). */
      public var sequenceType: CodeableConcept.Builder? = null

      /**
       * The number of subunits — strands of nucleic acid that are tightly associated typically
       * through Watson-Crick base pairing.
       */
      public var numberOfSubunits: Integer.Builder? = null

      /**
       * The area of hybridisation, for double-stranded RNA or DNA. Expressed as the subunit number
       * followed by the residue number, in increasing order.
       */
      public var areaOfHybridisation: String.Builder? = null

      /** The class of oligonucleotide, where relevant (e.g. antisense, siRNA, aptamer). */
      public var oligoNucleotideType: CodeableConcept.Builder? = null

      /**
       * A subunit constituting the nucleic acid. Subunits are listed in decreasing length order;
       * ties are ordered by molecular weight; identical sequences are repeated.
       */
      public var subunit: MutableList<Subunit.Builder> = mutableListOf()

      /**
       * The gene that codes for this substance (typically applies to proteins and nucleic acids).
       * Captures the gene's identity and the source organism or lineage of the gene sequence (e.g.
       * humanised mouse, chimeric mouse-human).
       */
      public var gene: MutableList<Gene.Builder> = mutableListOf()

      /**
       * Information about the functional elements (promoter, enhancer, coding sequence, terminator,
       * etc.) that make up a nucleic acid construct used in gene therapy. Each element captures its
       * role and identity.
       */
      public var geneElement: MutableList<GeneElement.Builder> = mutableListOf()

      override fun build(): NucleicAcid =
        NucleicAcid(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          sequenceType = sequenceType?.build(),
          numberOfSubunits = numberOfSubunits?.build(),
          areaOfHybridisation = areaOfHybridisation?.build(),
          oligoNucleotideType = oligoNucleotideType?.build(),
          subunit = subunit.buildList(),
          gene = gene.buildList(),
          geneElement = geneElement.buildList(),
        )
    }
  }

  /** Data items specific to polymers. */
  @Serializable(with = SubstanceDefinitionPolymerSerializer::class)
  public data class Polymer(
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
    /** Overall type of the polymer. */
    public val `class`: CodeableConcept? = null,
    /** Polymer geometry, e.g. linear, branched, cross-linked, network or dendritic. */
    public val geometry: CodeableConcept? = null,
    /** Describes the copolymer sequence type (polymer connectivity). */
    public val copolymerConnectivity: List<CodeableConcept> = listOf(),
    /**
     * A modification applied to the polymer, e.g. a chemical reaction that alters the structure
     * post-polymerisation.
     */
    public val modification: String? = null,
    /** A set of monomers used to build the polymer, with their proportions and relationships. */
    public val monomerSet: List<MonomerSet> = listOf(),
    /** Specifies and quantifies the repeated units and their configuration. */
    public val repeat: List<Repeat> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.`class` = `class`?.toBuilder()
      builder.geometry = geometry?.toBuilder()
      builder.copolymerConnectivity = copolymerConnectivity.toBuilderList()
      builder.modification = modification?.toBuilder()
      builder.monomerSet = monomerSet.toBuilderList()
      builder.repeat = repeat.toBuilderList()
      return builder
    }

    /** A set of monomers used to build the polymer, with their proportions and relationships. */
    @Serializable(with = SubstanceDefinitionPolymerMonomerSetSerializer::class)
    public data class MonomerSet(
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
       * Captures the type of ratio to the entire polymer, e.g. Monomer/Polymer ratio, SRU/Polymer
       * Ratio.
       */
      public val ratioType: CodeableConcept? = null,
      /** The starting materials - monomer(s) used in the synthesis of the polymer. */
      public val startingMaterial: List<StartingMaterial> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.ratioType = ratioType?.toBuilder()
        builder.startingMaterial = startingMaterial.toBuilderList()
        return builder
      }

      /** The starting materials - monomer(s) used in the synthesis of the polymer. */
      @Serializable(with = SubstanceDefinitionPolymerMonomerSetStartingMaterialSerializer::class)
      public data class StartingMaterial(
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
         * The substance acting as starting material. This may be specified as a code or as a
         * reference to another SubstanceDefinition.
         */
        public val code: CodeableReference? = null,
        /** Substance high level category, e.g. chemical substance. */
        public val category: CodeableConcept? = null,
        /** Whether this starting material is part of what defines the polymer's unique identity. */
        public val isDefining: Boolean? = null,
        /** A percentage. */
        public val amount: Quantity? = null,
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.code = code?.toBuilder()
          builder.category = category?.toBuilder()
          builder.isDefining = isDefining?.toBuilder()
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
           * The substance acting as starting material. This may be specified as a code or as a
           * reference to another SubstanceDefinition.
           */
          public var code: CodeableReference.Builder? = null

          /** Substance high level category, e.g. chemical substance. */
          public var category: CodeableConcept.Builder? = null

          /**
           * Whether this starting material is part of what defines the polymer's unique identity.
           */
          public var isDefining: Boolean.Builder? = null

          /** A percentage. */
          public var amount: Quantity.Builder? = null

          override fun build(): StartingMaterial =
            StartingMaterial(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              code = code?.build(),
              category = category?.build(),
              isDefining = isDefining?.build(),
              amount = amount?.build(),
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
         * Captures the type of ratio to the entire polymer, e.g. Monomer/Polymer ratio, SRU/Polymer
         * Ratio.
         */
        public var ratioType: CodeableConcept.Builder? = null

        /** The starting materials - monomer(s) used in the synthesis of the polymer. */
        public var startingMaterial: MutableList<StartingMaterial.Builder> = mutableListOf()

        override fun build(): MonomerSet =
          MonomerSet(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            ratioType = ratioType?.build(),
            startingMaterial = startingMaterial.buildList(),
          )
      }
    }

    /** Specifies and quantifies the repeated units and their configuration. */
    @Serializable(with = SubstanceDefinitionPolymerRepeatSerializer::class)
    public data class Repeat(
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
      /** A representation of an (average) molecular formula from a polymer. */
      public val averageMolecularFormula: String? = null,
      /**
       * How the quantitative amount of Structural Repeat Units is captured (e.g. Exact, Numeric,
       * Average).
       */
      public val repeatUnitAmountType: CodeableConcept? = null,
      /** An SRU - Structural Repeat Unit. */
      public val repeatUnit: List<RepeatUnit> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.averageMolecularFormula = averageMolecularFormula?.toBuilder()
        builder.repeatUnitAmountType = repeatUnitAmountType?.toBuilder()
        builder.repeatUnit = repeatUnit.toBuilderList()
        return builder
      }

      /** An SRU - Structural Repeat Unit. */
      @Serializable(with = SubstanceDefinitionPolymerRepeatRepeatUnitSerializer::class)
      public data class RepeatUnit(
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
        /** Identification of the structural repeat unit (SRU). */
        public val unit: String? = null,
        /** The orientation of the polymerisation, e.g. head-tail, head-head, random. */
        public val orientation: CodeableConcept? = null,
        /** Number of repeats of this unit. */
        public val amount: Integer? = null,
        /**
         * Applies to homopolymer and block co-polymers where the degree of polymerisation within a
         * block can be described.
         */
        public val degreeOfPolymerisation: List<DegreeOfPolymerisation> = listOf(),
        /** A graphical structure for this SRU. */
        public val structuralRepresentation: List<Structure.Representation> = listOf(),
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.unit = unit?.toBuilder()
          builder.orientation = orientation?.toBuilder()
          builder.amount = amount?.toBuilder()
          builder.degreeOfPolymerisation = degreeOfPolymerisation.toBuilderList()
          builder.structuralRepresentation = structuralRepresentation.toBuilderList()
          return builder
        }

        /**
         * Applies to homopolymer and block co-polymers where the degree of polymerisation within a
         * block can be described.
         */
        @Serializable(
          with = SubstanceDefinitionPolymerRepeatRepeatUnitDegreeOfPolymerisationSerializer::class
        )
        public data class DegreeOfPolymerisation(
          /**
           * Unique id for the element within a resource (for internal references). This may be any
           * string value that does not contain spaces.
           */
          override val id: kotlin.String? = null,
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
          override val extension: List<Extension> = listOf(),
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
          override val modifierExtension: List<Extension> = listOf(),
          /** The type of degree of polymerisation, e.g. SRU/Polymer ratio. */
          public val type: CodeableConcept? = null,
          /** An average amount of polymerisation. */
          public val average: Integer? = null,
          /** A low expected limit of the amount. */
          public val low: Integer? = null,
          /** A high expected limit of the amount. */
          public val high: Integer? = null,
        ) : BackboneElement(), FhirBuildable {
          override fun toBuilder(): Builder {
            val builder = Builder()
            builder.id = id
            builder.extension = extension.toBuilderList()
            builder.modifierExtension = modifierExtension.toBuilderList()
            builder.type = type?.toBuilder()
            builder.average = average?.toBuilder()
            builder.low = low?.toBuilder()
            builder.high = high?.toBuilder()
            return builder
          }

          public class Builder() : FhirBuilder {
            /**
             * Unique id for the element within a resource (for internal references). This may be
             * any string value that does not contain spaces.
             */
            public var id: kotlin.String? = null

            /**
             * May be used to represent additional information that is not part of the basic
             * definition of the element. To make the use of extensions safe and managable, there is
             * a strict set of governance applied to the definition and use of extensions. Though
             * any implementer can define an extension, there is a set of requirements that SHALL be
             * met as part of the definition of the extension.
             *
             * There can be no stigma associated with the use of extensions by any application,
             * project, or standard - regardless of the institution or jurisdiction that uses or
             * defines the extensions. The use of extensions is what allows the FHIR specification
             * to retain a core level of simplicity for everyone.
             */
            public var extension: MutableList<Extension.Builder> = mutableListOf()

            /**
             * May be used to represent additional information that is not part of the basic
             * definition of the element and that modifies the understanding of the element in which
             * it is contained and/or the understanding of the containing element's descendants.
             * Usually modifier elements provide negation or qualification. To make the use of
             * extensions safe and managable, there is a strict set of governance applied to the
             * definition and use of extensions. Though any implementer can define an extension,
             * there is a set of requirements that SHALL be met as part of the definition of the
             * extension. Applications processing a resource are required to check for modifier
             * extensions.
             *
             * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
             * DomainResource (including cannot change the meaning of modifierExtension itself).
             *
             * There can be no stigma associated with the use of extensions by any application,
             * project, or standard - regardless of the institution or jurisdiction that uses or
             * defines the extensions. The use of extensions is what allows the FHIR specification
             * to retain a core level of simplicity for everyone.
             */
            public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

            /** The type of degree of polymerisation, e.g. SRU/Polymer ratio. */
            public var type: CodeableConcept.Builder? = null

            /** An average amount of polymerisation. */
            public var average: Integer.Builder? = null

            /** A low expected limit of the amount. */
            public var low: Integer.Builder? = null

            /** A high expected limit of the amount. */
            public var high: Integer.Builder? = null

            override fun build(): DegreeOfPolymerisation =
              DegreeOfPolymerisation(
                id = id,
                extension = extension.buildList(),
                modifierExtension = modifierExtension.buildList(),
                type = type?.build(),
                average = average?.build(),
                low = low?.build(),
                high = high?.build(),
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

          /** Identification of the structural repeat unit (SRU). */
          public var unit: String.Builder? = null

          /** The orientation of the polymerisation, e.g. head-tail, head-head, random. */
          public var orientation: CodeableConcept.Builder? = null

          /** Number of repeats of this unit. */
          public var amount: Integer.Builder? = null

          /**
           * Applies to homopolymer and block co-polymers where the degree of polymerisation within
           * a block can be described.
           */
          public var degreeOfPolymerisation: MutableList<DegreeOfPolymerisation.Builder> =
            mutableListOf()

          /** A graphical structure for this SRU. */
          public var structuralRepresentation: MutableList<Structure.Representation.Builder> =
            mutableListOf()

          override fun build(): RepeatUnit =
            RepeatUnit(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              unit = unit?.build(),
              orientation = orientation?.build(),
              amount = amount?.build(),
              degreeOfPolymerisation = degreeOfPolymerisation.buildList(),
              structuralRepresentation = structuralRepresentation.buildList(),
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

        /** A representation of an (average) molecular formula from a polymer. */
        public var averageMolecularFormula: String.Builder? = null

        /**
         * How the quantitative amount of Structural Repeat Units is captured (e.g. Exact, Numeric,
         * Average).
         */
        public var repeatUnitAmountType: CodeableConcept.Builder? = null

        /** An SRU - Structural Repeat Unit. */
        public var repeatUnit: MutableList<RepeatUnit.Builder> = mutableListOf()

        override fun build(): Repeat =
          Repeat(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            averageMolecularFormula = averageMolecularFormula?.build(),
            repeatUnitAmountType = repeatUnitAmountType?.build(),
            repeatUnit = repeatUnit.buildList(),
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

      /** Overall type of the polymer. */
      public var `class`: CodeableConcept.Builder? = null

      /** Polymer geometry, e.g. linear, branched, cross-linked, network or dendritic. */
      public var geometry: CodeableConcept.Builder? = null

      /** Describes the copolymer sequence type (polymer connectivity). */
      public var copolymerConnectivity: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * A modification applied to the polymer, e.g. a chemical reaction that alters the structure
       * post-polymerisation.
       */
      public var modification: String.Builder? = null

      /** A set of monomers used to build the polymer, with their proportions and relationships. */
      public var monomerSet: MutableList<MonomerSet.Builder> = mutableListOf()

      /** Specifies and quantifies the repeated units and their configuration. */
      public var repeat: MutableList<Repeat.Builder> = mutableListOf()

      override fun build(): Polymer =
        Polymer(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          `class` = `class`?.build(),
          geometry = geometry?.build(),
          copolymerConnectivity = copolymerConnectivity.buildList(),
          modification = modification?.build(),
          monomerSet = monomerSet.buildList(),
          repeat = repeat.buildList(),
        )
    }
  }

  /** Data items specific to proteins. */
  @Serializable(with = SubstanceDefinitionProteinSerializer::class)
  public data class Protein(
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
    /** Whether the sequence provided is complete or partial. */
    public val sequenceType: CodeableConcept? = null,
    /** Number of subunits — linear sequences of amino acids linked through peptide bonds. */
    public val numberOfSubunits: Integer? = null,
    /**
     * Disulphide bond(s) between cysteine residues on the same subunit or across two different
     * subunits. Positions are listed in increasing order of subunit number and intra-subunit
     * position, followed by the amino-acid abbreviations. The positions should contain Cysteine
     * residues.
     */
    public val disulfideLinkage: List<String> = listOf(),
    /**
     * Each subunit constituting the protein. A subunit is a linear sequence of amino acids linked
     * through peptide bonds. Used when the finished protein is a complex of multiple sequences (not
     * for domains within a single sequence). Subunits are listed in order of decreasing length;
     * ties resolved by decreasing molecular weight; identical sequences are repeated.
     */
    public val subunit: List<Subunit> = listOf(),
    /**
     * The gene that codes for this protein substance (typically the source gene). Captures the
     * gene's identity and the source organism or lineage of the gene sequence (e.g. humanised
     * mouse, chimeric mouse-human). Same structure as nucleicAcid.gene.
     */
    public val gene: List<NucleicAcid.Gene> = listOf(),
    /**
     * A high-level summary of the kind of modification of the protein (e.g. PEGylated, lipidated,
     * Fc-fused, drug-conjugated). Used for general classification of modified biologics; for
     * detailed structural modification chemistry see related elements/extensions.
     */
    public val modificationType: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.sequenceType = sequenceType?.toBuilder()
      builder.numberOfSubunits = numberOfSubunits?.toBuilder()
      builder.disulfideLinkage = disulfideLinkage.toBuilderList()
      builder.subunit = subunit.toBuilderList()
      builder.gene = gene.toBuilderList()
      builder.modificationType = modificationType?.toBuilder()
      return builder
    }

    /**
     * Each subunit constituting the protein. A subunit is a linear sequence of amino acids linked
     * through peptide bonds. Used when the finished protein is a complex of multiple sequences (not
     * for domains within a single sequence). Subunits are listed in order of decreasing length;
     * ties resolved by decreasing molecular weight; identical sequences are repeated.
     */
    @Serializable(with = SubstanceDefinitionProteinSubunitSerializer::class)
    public data class Subunit(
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
       * Index of primary sequences of amino acids linked through peptide bonds in order of
       * decreasing length. Sequences of the same length will be ordered by molecular weight.
       * Subunits that have identical sequences will be repeated and have sequential subscripts.
       */
      public val subunit: Integer? = null,
      /**
       * The amino-acid sequence, listed N- to C-terminal using standard single-letter amino-acid
       * codes. Uppercase denotes L-amino acids, lowercase denotes D-amino acids. Transcribed
       * proteins are described using the translated sequence; for synthetic peptides containing
       * amino acids without a single-letter code, X is used. Modified amino acids are identified by
       * their position in the sequence.
       */
      public val sequence: String? = null,
      /** Length of linear sequences of amino acids contained in the subunit. */
      public val length: Integer? = null,
      /**
       * The amino-acid sequence provided as an attached file (e.g. when too long for inline
       * capture, or only available in non-text form such as an image).
       */
      public val sequenceAttachment: Attachment? = null,
      /**
       * The molecular fragment modification at the N-terminal of the protein, expressed as a code
       * or a reference to its SubstanceDefinition. Reference.identifier may be used to carry an
       * external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is available.
       */
      public val nTerminalModification: CodeableReference? = null,
      /**
       * The molecular fragment modification at the C-terminal of the protein, expressed as a code
       * or a reference to its SubstanceDefinition. Reference.identifier may be used to carry an
       * external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is available.
       */
      public val cTerminalModification: CodeableReference? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.subunit = subunit?.toBuilder()
        builder.sequence = sequence?.toBuilder()
        builder.length = length?.toBuilder()
        builder.sequenceAttachment = sequenceAttachment?.toBuilder()
        builder.nTerminalModification = nTerminalModification?.toBuilder()
        builder.cTerminalModification = cTerminalModification?.toBuilder()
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
         * Index of primary sequences of amino acids linked through peptide bonds in order of
         * decreasing length. Sequences of the same length will be ordered by molecular weight.
         * Subunits that have identical sequences will be repeated and have sequential subscripts.
         */
        public var subunit: Integer.Builder? = null

        /**
         * The amino-acid sequence, listed N- to C-terminal using standard single-letter amino-acid
         * codes. Uppercase denotes L-amino acids, lowercase denotes D-amino acids. Transcribed
         * proteins are described using the translated sequence; for synthetic peptides containing
         * amino acids without a single-letter code, X is used. Modified amino acids are identified
         * by their position in the sequence.
         */
        public var sequence: String.Builder? = null

        /** Length of linear sequences of amino acids contained in the subunit. */
        public var length: Integer.Builder? = null

        /**
         * The amino-acid sequence provided as an attached file (e.g. when too long for inline
         * capture, or only available in non-text form such as an image).
         */
        public var sequenceAttachment: Attachment.Builder? = null

        /**
         * The molecular fragment modification at the N-terminal of the protein, expressed as a code
         * or a reference to its SubstanceDefinition. Reference.identifier may be used to carry an
         * external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is available.
         */
        public var nTerminalModification: CodeableReference.Builder? = null

        /**
         * The molecular fragment modification at the C-terminal of the protein, expressed as a code
         * or a reference to its SubstanceDefinition. Reference.identifier may be used to carry an
         * external ID (e.g. ISO 11238 Substance ID) when no resolvable URL is available.
         */
        public var cTerminalModification: CodeableReference.Builder? = null

        override fun build(): Subunit =
          Subunit(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            subunit = subunit?.build(),
            sequence = sequence?.build(),
            length = length?.build(),
            sequenceAttachment = sequenceAttachment?.build(),
            nTerminalModification = nTerminalModification?.build(),
            cTerminalModification = cTerminalModification?.build(),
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

      /** Whether the sequence provided is complete or partial. */
      public var sequenceType: CodeableConcept.Builder? = null

      /** Number of subunits — linear sequences of amino acids linked through peptide bonds. */
      public var numberOfSubunits: Integer.Builder? = null

      /**
       * Disulphide bond(s) between cysteine residues on the same subunit or across two different
       * subunits. Positions are listed in increasing order of subunit number and intra-subunit
       * position, followed by the amino-acid abbreviations. The positions should contain Cysteine
       * residues.
       */
      public var disulfideLinkage: MutableList<String.Builder> = mutableListOf()

      /**
       * Each subunit constituting the protein. A subunit is a linear sequence of amino acids linked
       * through peptide bonds. Used when the finished protein is a complex of multiple sequences
       * (not for domains within a single sequence). Subunits are listed in order of decreasing
       * length; ties resolved by decreasing molecular weight; identical sequences are repeated.
       */
      public var subunit: MutableList<Subunit.Builder> = mutableListOf()

      /**
       * The gene that codes for this protein substance (typically the source gene). Captures the
       * gene's identity and the source organism or lineage of the gene sequence (e.g. humanised
       * mouse, chimeric mouse-human). Same structure as nucleicAcid.gene.
       */
      public var gene: MutableList<NucleicAcid.Gene.Builder> = mutableListOf()

      /**
       * A high-level summary of the kind of modification of the protein (e.g. PEGylated, lipidated,
       * Fc-fused, drug-conjugated). Used for general classification of modified biologics; for
       * detailed structural modification chemistry see related elements/extensions.
       */
      public var modificationType: CodeableConcept.Builder? = null

      override fun build(): Protein =
        Protein(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          sequenceType = sequenceType?.build(),
          numberOfSubunits = numberOfSubunits?.build(),
          disulfideLinkage = disulfideLinkage.buildList(),
          subunit = subunit.buildList(),
          gene = gene.buildList(),
          modificationType = modificationType?.build(),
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
    public var language: dev.ohs.fhir.model.Code.Builder? = null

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

    /** Identifier by which this substance is known. */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** A business level edition or revision identifier. */
    public var version: String.Builder? = null

    /** Status of substance within the catalogue e.g. active, retired. */
    public var status: CodeableConcept.Builder? = null

    /**
     * A high level categorization, e.g. polymer or nucleic acid, or food, chemical, biological, or
     * a lower level such as the general types of polymer (linear or branch chain) or type of
     * impurity (process related or contaminant).
     */
    public var classification: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** The applicable usage of the substance, as an example human or veterinary. */
    public var domain: CodeableConcept.Builder? = null

    /**
     * The quality standard, established benchmark, to which substance complies (e.g. USP/NF, Ph.
     * Eur, JP, BP, Company Standard).
     */
    public var grade: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * A categorical pattern of glycosylation for the substance, typically derived from the
     * production cell line or source organism (e.g. human, mammalian, avian, yeast). Applicable to
     * proteins and to structurally diverse substances such as vaccines.
     */
    public var glycosylationType: CodeableConcept.Builder? = null

    /** Textual description of the substance. */
    public var description: Markdown.Builder? = null

    /** Textual comment about the substance's catalogue or registry record. */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * The entity that creates, makes, produces or fabricates the substance. This is a set of
     * potential manufacturers but is not necessarily comprehensive.
     */
    public var manufacturer: MutableList<Reference.Builder> = mutableListOf()

    /**
     * An entity that is the source for the substance. It may be different from the manufacturer.
     * Supplier is synonymous to a distributor.
     */
    public var supplier: MutableList<Reference.Builder> = mutableListOf()

    /** Moiety, for structural modifications. */
    public var moiety: MutableList<Moiety.Builder> = mutableListOf()

    /** General specifications for this substance. */
    public var characterization: MutableList<Characterization.Builder> = mutableListOf()

    /** General specifications for this substance. */
    public var `property`: MutableList<Property.Builder> = mutableListOf()

    /**
     * The average mass of a molecule of a compound compared to 1/12 the mass of carbon 12 and
     * calculated as the sum of the atomic weights of the constituent atoms.
     */
    public var molecularWeight: MutableList<MolecularWeight.Builder> = mutableListOf()

    /** Structural information. */
    public var structure: Structure.Builder? = null

    /** Codes associated with the substance. */
    public var code: MutableList<Code.Builder> = mutableListOf()

    /** Names applicable to this substance. */
    public var name: MutableList<Name.Builder> = mutableListOf()

    /** A link between this substance and another, with details of the relationship. */
    public var relationship: MutableList<Relationship.Builder> = mutableListOf()

    /** Material or taxonomic/anatomical source for the substance. */
    public var sourceMaterial: SourceMaterial.Builder? = null

    /** Data items specific to nucleic acids. */
    public var nucleicAcid: NucleicAcid.Builder? = null

    /** Data items specific to polymers. */
    public var polymer: Polymer.Builder? = null

    /** Data items specific to proteins. */
    public var protein: Protein.Builder? = null

    override fun build(): SubstanceDefinition =
      SubstanceDefinition(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        version = version?.build(),
        status = status?.build(),
        classification = classification.buildList(),
        domain = domain?.build(),
        grade = grade.buildList(),
        glycosylationType = glycosylationType?.build(),
        description = description?.build(),
        note = note.buildList(),
        manufacturer = manufacturer.buildList(),
        supplier = supplier.buildList(),
        moiety = moiety.buildList(),
        characterization = characterization.buildList(),
        `property` = `property`.buildList(),
        molecularWeight = molecularWeight.buildList(),
        structure = structure?.build(),
        code = code.buildList(),
        name = name.buildList(),
        relationship = relationship.buildList(),
        sourceMaterial = sourceMaterial?.build(),
        nucleicAcid = nucleicAcid?.build(),
        polymer = polymer?.build(),
        protein = protein?.build(),
      )
  }
}
