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

import dev.ohs.fhir.model.serializers.BodyStructureIncludedStructureBodyLandmarkOrientationDistanceFromLandmarkSerializer
import dev.ohs.fhir.model.serializers.BodyStructureIncludedStructureBodyLandmarkOrientationSerializer
import dev.ohs.fhir.model.serializers.BodyStructureIncludedStructureSerializer
import dev.ohs.fhir.model.serializers.BodyStructureSerializer
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Record details about an anatomical structure. This resource may be used when a coded concept does
 * not provide the necessary detail needed for the use case.
 */
@Serializable(with = BodyStructureSerializer::class)
@SerialName("BodyStructure")
public data class BodyStructure(
  /**
   * The logical id of the resource, as used in the URL for the resource. Once assigned, this value
   * never changes.
   *
   * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
   * like the create and conditional update. Otherwise, the use of the resource id depends on the
   * given use case.
   */
  override val id: String? = null,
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
  /** Identifier for this instance of the anatomical structure. */
  public val identifier: List<Identifier> = listOf(),
  /**
   * Whether this body structure is in active use.
   *
   * This element is labeled as a modifier because it may be used to mark that the resource was
   * created in error.
   */
  public val active: Boolean? = null,
  /** The anatomical location(s) or region(s) of the specimen, lesion, or body structure. */
  public val includedStructure: List<IncludedStructure>,
  /**
   * The anatomical location(s) or region(s) not occupied or represented by the specimen, lesion, or
   * body structure.
   */
  public val excludedStructure: List<IncludedStructure> = listOf(),
  /**
   * A summary, characterization or explanation of the body structure.
   *
   * This description could include any visual markings used to orientate the viewer e.g. external
   * reference points, special sutures, ink markings.
   */
  public val description: Markdown? = null,
  /** Image(s) used to identify aspects of the overall structure. */
  public val image: List<Attachment> = listOf(),
  /** The person to which the body site belongs. */
  public val patient: Reference? = null,
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder = Builder(includedStructure.toBuilderList())
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.identifier = identifier.toBuilderList()
    builder.active = active?.toBuilder()
    builder.excludedStructure = excludedStructure.toBuilderList()
    builder.description = description?.toBuilder()
    builder.image = image.toBuilderList()
    builder.patient = patient?.toBuilder()
    return builder
  }

  /** The anatomical location(s) or region(s) of the specimen, lesion, or body structure. */
  @Serializable(with = BodyStructureIncludedStructureSerializer::class)
  public data class IncludedStructure(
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
    /** Code that represents the included structure. */
    public val structure: CodeableConcept,
    /** Code that represents the included structure laterality. */
    public val laterality: CodeableConcept? = null,
    /**
     * Body location in relation to a specific body landmark (e.g., a body structure such a navel,
     * scar, or implanted device).
     */
    public val bodyLandmarkOrientation: List<BodyLandmarkOrientation> = listOf(),
    /** XY or XYZ-coordinate orientation for structure. */
    public val spatialReference: List<Reference> = listOf(),
    /** Image(s) used to identify aspects of an included or excluded structure. */
    public val image: List<Attachment> = listOf(),
    /** Code that represents the included structure qualifier. */
    public val qualifier: List<CodeableConcept> = listOf(),
    /**
     * The kind of structure being represented by the body structure at `BodyStructure.location`.
     * This can define both normal and abnormal morphologies.
     *
     * The minimum cardinality of 0 supports the use case of specifying a location without defining
     * a morphology. When multiple morphologic characteristics apply to the same body structure, a
     * single pre-coordinated terminology concept or post-coordinated expression may be used when an
     * appropriate representation exists. Multiple repetitions of morphology can be used to
     * represent individual morphologic characteristics when no suitable single concept or
     * expression is available.
     */
    public val morphology: List<CodeableConcept> = listOf(),
    /**
     * The origin of the included body structure, such as autologous, allogeneic, synthetic, or
     * other source.
     */
    public val origin: List<CodeableConcept> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(structure.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.laterality = laterality?.toBuilder()
      builder.bodyLandmarkOrientation = bodyLandmarkOrientation.toBuilderList()
      builder.spatialReference = spatialReference.toBuilderList()
      builder.image = image.toBuilderList()
      builder.qualifier = qualifier.toBuilderList()
      builder.morphology = morphology.toBuilderList()
      builder.origin = origin.toBuilderList()
      return builder
    }

    /**
     * Body location in relation to a specific body landmark (e.g., a body structure such a navel,
     * scar, or implanted device).
     */
    @Serializable(with = BodyStructureIncludedStructureBodyLandmarkOrientationSerializer::class)
    public data class BodyLandmarkOrientation(
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      override val id: String? = null,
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
      /** Body landmark description used as a reference to locate something else. */
      public val landmarkDescription: List<CodeableConcept> = listOf(),
      /**
       * An description of the direction away from a landmark something is located based on a radial
       * clock dial.
       */
      public val clockFacePosition: List<CodeableConcept> = listOf(),
      /** The distance in centimeters a certain observation is made from a body landmark. */
      public val distanceFromLandmark: List<DistanceFromLandmark> = listOf(),
      /** The surface area a body location is in relation to a landmark. */
      public val surfaceOrientation: List<CodeableConcept> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.landmarkDescription = landmarkDescription.toBuilderList()
        builder.clockFacePosition = clockFacePosition.toBuilderList()
        builder.distanceFromLandmark = distanceFromLandmark.toBuilderList()
        builder.surfaceOrientation = surfaceOrientation.toBuilderList()
        return builder
      }

      /** The distance in centimeters a certain observation is made from a body landmark. */
      @Serializable(
        with =
          BodyStructureIncludedStructureBodyLandmarkOrientationDistanceFromLandmarkSerializer::class
      )
      public data class DistanceFromLandmark(
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        override val id: String? = null,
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
        /** An instrument, tool, analyzer, etc. used in the measurement. */
        public val device: List<CodeableReference> = listOf(),
        /** The measured distance (e.g., in cm) from a body landmark. */
        public val `value`: List<Quantity> = listOf(),
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.device = device.toBuilderList()
          builder.`value` = `value`.toBuilderList()
          return builder
        }

        public class Builder() : FhirBuilder {
          /**
           * Unique id for the element within a resource (for internal references). This may be any
           * string value that does not contain spaces.
           */
          public var id: String? = null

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

          /** An instrument, tool, analyzer, etc. used in the measurement. */
          public var device: MutableList<CodeableReference.Builder> = mutableListOf()

          /** The measured distance (e.g., in cm) from a body landmark. */
          public var `value`: MutableList<Quantity.Builder> = mutableListOf()

          override fun build(): DistanceFromLandmark =
            DistanceFromLandmark(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              device = device.buildList(),
              `value` = `value`.buildList(),
            )
        }
      }

      public class Builder() : FhirBuilder {
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        public var id: String? = null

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

        /** Body landmark description used as a reference to locate something else. */
        public var landmarkDescription: MutableList<CodeableConcept.Builder> = mutableListOf()

        /**
         * An description of the direction away from a landmark something is located based on a
         * radial clock dial.
         */
        public var clockFacePosition: MutableList<CodeableConcept.Builder> = mutableListOf()

        /** The distance in centimeters a certain observation is made from a body landmark. */
        public var distanceFromLandmark: MutableList<DistanceFromLandmark.Builder> = mutableListOf()

        /** The surface area a body location is in relation to a landmark. */
        public var surfaceOrientation: MutableList<CodeableConcept.Builder> = mutableListOf()

        override fun build(): BodyLandmarkOrientation =
          BodyLandmarkOrientation(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            landmarkDescription = landmarkDescription.buildList(),
            clockFacePosition = clockFacePosition.buildList(),
            distanceFromLandmark = distanceFromLandmark.buildList(),
            surfaceOrientation = surfaceOrientation.buildList(),
          )
      }
    }

    public class Builder(
      /** Code that represents the included structure. */
      public var structure: CodeableConcept.Builder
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

      /** Code that represents the included structure laterality. */
      public var laterality: CodeableConcept.Builder? = null

      /**
       * Body location in relation to a specific body landmark (e.g., a body structure such a navel,
       * scar, or implanted device).
       */
      public var bodyLandmarkOrientation: MutableList<BodyLandmarkOrientation.Builder> =
        mutableListOf()

      /** XY or XYZ-coordinate orientation for structure. */
      public var spatialReference: MutableList<Reference.Builder> = mutableListOf()

      /** Image(s) used to identify aspects of an included or excluded structure. */
      public var image: MutableList<Attachment.Builder> = mutableListOf()

      /** Code that represents the included structure qualifier. */
      public var qualifier: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * The kind of structure being represented by the body structure at `BodyStructure.location`.
       * This can define both normal and abnormal morphologies.
       *
       * The minimum cardinality of 0 supports the use case of specifying a location without
       * defining a morphology. When multiple morphologic characteristics apply to the same body
       * structure, a single pre-coordinated terminology concept or post-coordinated expression may
       * be used when an appropriate representation exists. Multiple repetitions of morphology can
       * be used to represent individual morphologic characteristics when no suitable single concept
       * or expression is available.
       */
      public var morphology: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * The origin of the included body structure, such as autologous, allogeneic, synthetic, or
       * other source.
       */
      public var origin: MutableList<CodeableConcept.Builder> = mutableListOf()

      override fun build(): IncludedStructure =
        IncludedStructure(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          structure = structure.build(),
          laterality = laterality?.build(),
          bodyLandmarkOrientation = bodyLandmarkOrientation.buildList(),
          spatialReference = spatialReference.buildList(),
          image = image.buildList(),
          qualifier = qualifier.buildList(),
          morphology = morphology.buildList(),
          origin = origin.buildList(),
        )
    }
  }

  public class Builder(
    /** The anatomical location(s) or region(s) of the specimen, lesion, or body structure. */
    public var includedStructure: MutableList<IncludedStructure.Builder>
  ) : DomainResource.Builder() {
    /**
     * The logical id of the resource, as used in the URL for the resource. Once assigned, this
     * value never changes.
     *
     * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
     * like the create and conditional update. Otherwise, the use of the resource id depends on the
     * given use case.
     */
    override var id: String? = null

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

    /** Identifier for this instance of the anatomical structure. */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Whether this body structure is in active use.
     *
     * This element is labeled as a modifier because it may be used to mark that the resource was
     * created in error.
     */
    public var active: Boolean.Builder? = null

    /**
     * The anatomical location(s) or region(s) not occupied or represented by the specimen, lesion,
     * or body structure.
     */
    public var excludedStructure: MutableList<IncludedStructure.Builder> = mutableListOf()

    /**
     * A summary, characterization or explanation of the body structure.
     *
     * This description could include any visual markings used to orientate the viewer e.g. external
     * reference points, special sutures, ink markings.
     */
    public var description: Markdown.Builder? = null

    /** Image(s) used to identify aspects of the overall structure. */
    public var image: MutableList<Attachment.Builder> = mutableListOf()

    /** The person to which the body site belongs. */
    public var patient: Reference.Builder? = null

    override fun build(): BodyStructure =
      BodyStructure(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        active = active?.build(),
        includedStructure = includedStructure.buildList(),
        excludedStructure = excludedStructure.buildList(),
        description = description?.build(),
        image = image.buildList(),
        patient = patient?.build(),
      )
  }
}
