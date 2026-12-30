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

import dev.ohs.fhir.model.serializers.ImagingSelectionImageRegion3DSerializer
import dev.ohs.fhir.model.serializers.ImagingSelectionInstanceImageRegion2DSerializer
import dev.ohs.fhir.model.serializers.ImagingSelectionInstanceSerializer
import dev.ohs.fhir.model.serializers.ImagingSelectionPerformerSerializer
import dev.ohs.fhir.model.serializers.ImagingSelectionSerializer
import dev.ohs.fhir.model.terminologies.ImagingSelection2DGraphicType
import dev.ohs.fhir.model.terminologies.ImagingSelection3DGraphicType
import dev.ohs.fhir.model.terminologies.ImagingSelectionStatus
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A selection of DICOM SOP instances within a single DICOM Study and Series. This might include
 * additional specifics such as a set of frames or an image region, allowing linkage to an
 * Observation Resource.
 */
@Serializable(with = ImagingSelectionSerializer::class)
@SerialName("ImagingSelection")
public data class ImagingSelection(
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
  /**
   * Business identifiers assigned to this imaging selection by the performer and/or other systems.
   * These identifiers remain constant as the resource is updated and propagates from server to
   * server.
   *
   * Note: This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices MAY occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types. For example, multiple Patient and a Person resource instance might share the
   * same social insurance number.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The current state of the imaging selection. This is distinct from the status of any imaging
   * study, service request, or task associated with the imaging selection.
   *
   * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
   * when the authoring system is not sure what the current status is.
   */
  public val status: Enumeration<ImagingSelectionStatus>,
  /** Classifies the general purpose of the imaging selection. */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * The distinct modality for this selected series. This MAY be either an acquisition modality
   * (e.g. CT, MR) or a non-acquisition modality (e.g. segmentation, presentation state).
   */
  public val modality: CodeableConcept? = null,
  /** Identifies the type of imaging selection. */
  public val code: CodeableConcept,
  /** The subject, typically a patient, of the imaging selection. */
  public val subject: Reference? = null,
  /** Date and time the imaging selection was created. */
  public val issued: Instant? = null,
  /** Indicates who or what performed the imaging selection and how they were involved. */
  public val performer: List<Performer> = listOf(),
  /** A plan or order that is fulfilled in whole or in part by this imaging selection. */
  public val basedOn: List<Reference> = listOf(),
  /** The imaging study from which the imaging selection is made. */
  public val derivedFrom: Reference? = null,
  /**
   * The Study Instance UID for the DICOM Study from which the images were selected.
   *
   * See
   * [DICOM PS3.3 C.7.2](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.2.html).
   */
  public val studyUid: Id? = null,
  /**
   * The DICOM Series Instance UID of the selected series.
   *
   * See
   * [DICOM PS3.3 C.7.3](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.3.html).
   */
  public val seriesUid: Id? = null,
  /**
   * The numeric identifier of the selected series in the study.
   *
   * See
   * [DICOM PS3.3 C.7.3](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.3.html).
   */
  public val seriesNumber: UnsignedInt? = null,
  /**
   * Identifier used to group composite instances that have the same coordinate system that conveys
   * spatial and/or temporal information.
   *
   * See
   * [DICOM PS3.3 C.7.4.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.4.html).
   */
  public val frameOfReferenceUid: Id? = null,
  /**
   * The anatomic structures selected. See
   * [DICOM Part 16 Annex L](http://dicom.nema.org/medical/dicom/current/output/chtml/part16/chapter_L.html)
   * for DICOM to SNOMED-CT mappings. The bodySite MAY include the laterality of body part imaged.
   */
  public val bodySite: List<CodeableReference> = listOf(),
  /**
   * The actual focus of an imaging selection when it is another imaging selection resource and not
   * the patient of record.
   *
   * An imaging selection MAY reference a DICOM resource that itself references other DICOM
   * resources. e.g. a presentation state references a set of source images or frames.
   */
  public val focus: List<Reference> = listOf(),
  /**
   * The network services providing access to the selected images, frames, etc. See implementation
   * notes for information about using DICOM endpoints.
   */
  public val endpoint: List<Reference> = listOf(),
  /** Each imaging selection includes one or more selected DICOM SOP instances. */
  public val instance: List<Instance> = listOf(),
  /** Specifies a 3D image region, defined by a region type and a set of 3D coordinates. */
  public val imageRegion3D: List<ImageRegion3D> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        code.toBuilder(),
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
    builder.category = category.toBuilderList()
    builder.modality = modality?.toBuilder()
    builder.subject = subject?.toBuilder()
    builder.issued = issued?.toBuilder()
    builder.performer = performer.toBuilderList()
    builder.basedOn = basedOn.toBuilderList()
    builder.derivedFrom = derivedFrom?.toBuilder()
    builder.studyUid = studyUid?.toBuilder()
    builder.seriesUid = seriesUid?.toBuilder()
    builder.seriesNumber = seriesNumber?.toBuilder()
    builder.frameOfReferenceUid = frameOfReferenceUid?.toBuilder()
    builder.bodySite = bodySite.toBuilderList()
    builder.focus = focus.toBuilderList()
    builder.endpoint = endpoint.toBuilderList()
    builder.instance = instance.toBuilderList()
    builder.imageRegion3D = imageRegion3D.toBuilderList()
    return builder
  }

  /** Indicates who or what performed the imaging selection and how they were involved. */
  @Serializable(with = ImagingSelectionPerformerSerializer::class)
  public data class Performer(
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
    /** Distinguishes the type of involvement of the performer in the imaging selection. */
    public val function: CodeableConcept? = null,
    /** Indicates who or what performed the imaging selection. */
    public val actor: Reference,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(actor.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.function = function?.toBuilder()
      return builder
    }

    public class Builder(
      /** Indicates who or what performed the imaging selection. */
      public var actor: Reference.Builder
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

      /** Distinguishes the type of involvement of the performer in the imaging selection. */
      public var function: CodeableConcept.Builder? = null

      override fun build(): Performer =
        Performer(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          function = function?.build(),
          actor = actor.build(),
        )
    }
  }

  /** Each imaging selection includes one or more selected DICOM SOP instances. */
  @Serializable(with = ImagingSelectionInstanceSerializer::class)
  public data class Instance(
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
    /**
     * The SOP Instance UID for the selected DICOM this image or other DICOM content.
     *
     * See
     * [DICOM PS3.3 C.12.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.12.html).
     */
    public val uid: Id,
    /**
     * The number of the instance assigned by the creator of the series. MAY or MAY NOT correspond
     * to intended display order.
     *
     * See
     * [DICOM PS3.3 C.7.6.1](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.6.html#sect_C.7.6.1).
     * Note: A multiframe instance has a single instance number with each frame identified by a
     * frame number.
     */
    public val number: UnsignedInt? = null,
    /**
     * DICOM instance type.
     *
     * See
     * [DICOM PS3.3 C.12.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.12.html).
     */
    public val sopClass: Oid? = null,
    /**
     * A list of frame numbers selected from a multiframe SOP Instance (See
     * [DICOM PS3.3 Table 10.3](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_10.3.html#table_10-3)).
     */
    public val frameNumber: List<PositiveInt> = listOf(),
    /**
     * A list of Referenced Content Item Identifier values selected from a DICOM SR or other
     * structured document SOP Instance (See
     * [DICOM PS3.3 C.17.3.2.5](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.17.3.2.5.html)).
     */
    public val referencedContentItemIdentifier: List<PositiveInt> = listOf(),
    /**
     * A list of segment numbers selected from a segmentation SOP Instance (See
     * [DICOM PS3.3 Table C.8.20-4](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.8.20.4.html#table_C.8.20-4)).
     */
    public val segmentNumber: List<PositiveInt> = listOf(),
    /**
     * A list of Region of Interest (ROI) numbers selected from a radiotherapy structure set SOP
     * Instance (See
     * [DICOM PS3.3 C.8.8.5](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.8.8.5.html)).
     */
    public val regionOfInterest: List<PositiveInt> = listOf(),
    /**
     * A list of channels in a Waveform selected from an instance of a waveform SOP Class. Each
     * channel is specified as a pair of values where the first value is the Multiplex Group Number,
     * and the second value is the Channel Number within the multiplex group (See
     * [DICOM PS3.3 C.18.5.1.1](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.5.html#sect_C.18.5.1.1)).
     */
    public val waveFormChannel: List<PositiveInt> = listOf(),
    /**
     * Specifies an image region, defined by a region type and a set of 2D coordinates in pixel
     * space.
     */
    public val imageRegion2D: List<ImageRegion2D> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(uid.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.number = number?.toBuilder()
      builder.sopClass = sopClass?.toBuilder()
      builder.frameNumber = frameNumber.toBuilderList()
      builder.referencedContentItemIdentifier = referencedContentItemIdentifier.toBuilderList()
      builder.segmentNumber = segmentNumber.toBuilderList()
      builder.regionOfInterest = regionOfInterest.toBuilderList()
      builder.waveFormChannel = waveFormChannel.toBuilderList()
      builder.imageRegion2D = imageRegion2D.toBuilderList()
      return builder
    }

    /**
     * Specifies an image region, defined by a region type and a set of 2D coordinates in pixel
     * space.
     */
    @Serializable(with = ImagingSelectionInstanceImageRegion2DSerializer::class)
    public data class ImageRegion2D(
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
      /**
       * The type of image region.
       *
       * See
       * [DICOM PS3.3 C.10.5.1.2](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.10.5.html#sect_C.10.5.1.2).
       */
      public val regionType: Enumeration<ImagingSelection2DGraphicType>,
      /**
       * The coordinates defining the image region. Encoded as a set of (column, row) pairs that
       * denote positions in the selected image / frames specified with sub-pixel resolution. The
       * origin at the TLHC of the TLHC pixel is 0.0\0.0, the BRHC of the TLHC pixel is 1.0\1.0, and
       * the BRHC of the BRHC pixel is the number of columns\rows in the image / frames. The values
       * SHALL be within the range 0\0 to the number of columns\rows in the image / frames.
       *
       * For a description of how 2D coordinates are encoded, see
       * [DICOM PS3.3 C.18.6](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.6.html).
       */
      public val coordinate: List<Decimal>,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder =
          Builder(
            regionType,
            coordinate.toBuilderList(),
          )
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        return builder
      }

      public class Builder(
        /**
         * The type of image region.
         *
         * See
         * [DICOM PS3.3 C.10.5.1.2](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.10.5.html#sect_C.10.5.1.2).
         */
        public var regionType: Enumeration<ImagingSelection2DGraphicType>,
        /**
         * The coordinates defining the image region. Encoded as a set of (column, row) pairs that
         * denote positions in the selected image / frames specified with sub-pixel resolution. The
         * origin at the TLHC of the TLHC pixel is 0.0\0.0, the BRHC of the TLHC pixel is 1.0\1.0,
         * and the BRHC of the BRHC pixel is the number of columns\rows in the image / frames. The
         * values SHALL be within the range 0\0 to the number of columns\rows in the image / frames.
         *
         * For a description of how 2D coordinates are encoded, see
         * [DICOM PS3.3 C.18.6](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.6.html).
         */
        public var coordinate: MutableList<Decimal.Builder>,
      ) : FhirBuilder {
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

        override fun build(): ImageRegion2D =
          ImageRegion2D(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            regionType = regionType,
            coordinate = coordinate.buildList(),
          )
      }
    }

    public class Builder(
      /**
       * The SOP Instance UID for the selected DICOM this image or other DICOM content.
       *
       * See
       * [DICOM PS3.3 C.12.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.12.html).
       */
      public var uid: Id.Builder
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

      /**
       * The number of the instance assigned by the creator of the series. MAY or MAY NOT correspond
       * to intended display order.
       *
       * See
       * [DICOM PS3.3 C.7.6.1](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.6.html#sect_C.7.6.1).
       * Note: A multiframe instance has a single instance number with each frame identified by a
       * frame number.
       */
      public var number: UnsignedInt.Builder? = null

      /**
       * DICOM instance type.
       *
       * See
       * [DICOM PS3.3 C.12.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.12.html).
       */
      public var sopClass: Oid.Builder? = null

      /**
       * A list of frame numbers selected from a multiframe SOP Instance (See
       * [DICOM PS3.3 Table 10.3](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_10.3.html#table_10-3)).
       */
      public var frameNumber: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * A list of Referenced Content Item Identifier values selected from a DICOM SR or other
       * structured document SOP Instance (See
       * [DICOM PS3.3 C.17.3.2.5](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.17.3.2.5.html)).
       */
      public var referencedContentItemIdentifier: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * A list of segment numbers selected from a segmentation SOP Instance (See
       * [DICOM PS3.3 Table C.8.20-4](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.8.20.4.html#table_C.8.20-4)).
       */
      public var segmentNumber: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * A list of Region of Interest (ROI) numbers selected from a radiotherapy structure set SOP
       * Instance (See
       * [DICOM PS3.3 C.8.8.5](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.8.8.5.html)).
       */
      public var regionOfInterest: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * A list of channels in a Waveform selected from an instance of a waveform SOP Class. Each
       * channel is specified as a pair of values where the first value is the Multiplex Group
       * Number, and the second value is the Channel Number within the multiplex group (See
       * [DICOM PS3.3 C.18.5.1.1](https://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.5.html#sect_C.18.5.1.1)).
       */
      public var waveFormChannel: MutableList<PositiveInt.Builder> = mutableListOf()

      /**
       * Specifies an image region, defined by a region type and a set of 2D coordinates in pixel
       * space.
       */
      public var imageRegion2D: MutableList<ImageRegion2D.Builder> = mutableListOf()

      override fun build(): Instance =
        Instance(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          uid = uid.build(),
          number = number?.build(),
          sopClass = sopClass?.build(),
          frameNumber = frameNumber.buildList(),
          referencedContentItemIdentifier = referencedContentItemIdentifier.buildList(),
          segmentNumber = segmentNumber.buildList(),
          regionOfInterest = regionOfInterest.buildList(),
          waveFormChannel = waveFormChannel.buildList(),
          imageRegion2D = imageRegion2D.buildList(),
        )
    }
  }

  /** Specifies a 3D image region, defined by a region type and a set of 3D coordinates. */
  @Serializable(with = ImagingSelectionImageRegion3DSerializer::class)
  public data class ImageRegion3D(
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
    /**
     * Specifies the type of image region.
     *
     * See
     * [DICOM PS3.3 C.18.9.1.2](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.9.html#sect_C.18.9.1.2).
     */
    public val regionType: Enumeration<ImagingSelection3DGraphicType>,
    /**
     * The coordinates defining the image region. Encoded as an ordered set of (x,y,z) triplets (in
     * mm and MAY be negative) that define a region of interest in the patient-relative Reference
     * Coordinate System defined by ImagingSelection.frameOfReferenceUid element.
     *
     * For a description of how 3D coordinates are encoded, see
     * [DICOM PS3.3 C.18.9](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.9.html).
     */
    public val coordinate: List<Decimal>,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          regionType,
          coordinate.toBuilderList(),
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * Specifies the type of image region.
       *
       * See
       * [DICOM PS3.3 C.18.9.1.2](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.9.html#sect_C.18.9.1.2).
       */
      public var regionType: Enumeration<ImagingSelection3DGraphicType>,
      /**
       * The coordinates defining the image region. Encoded as an ordered set of (x,y,z) triplets
       * (in mm and MAY be negative) that define a region of interest in the patient-relative
       * Reference Coordinate System defined by ImagingSelection.frameOfReferenceUid element.
       *
       * For a description of how 3D coordinates are encoded, see
       * [DICOM PS3.3 C.18.9](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.18.9.html).
       */
      public var coordinate: MutableList<Decimal.Builder>,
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

      override fun build(): ImageRegion3D =
        ImageRegion3D(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          regionType = regionType,
          coordinate = coordinate.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The current state of the imaging selection. This is distinct from the status of any imaging
     * study, service request, or task associated with the imaging selection.
     *
     * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
     * when the authoring system is not sure what the current status is.
     */
    public var status: Enumeration<ImagingSelectionStatus>,
    /** Identifies the type of imaging selection. */
    public var code: CodeableConcept.Builder,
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

    /**
     * Business identifiers assigned to this imaging selection by the performer and/or other
     * systems. These identifiers remain constant as the resource is updated and propagates from
     * server to server.
     *
     * Note: This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices MAY occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types. For example, multiple Patient and a Person resource instance might
     * share the same social insurance number.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** Classifies the general purpose of the imaging selection. */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * The distinct modality for this selected series. This MAY be either an acquisition modality
     * (e.g. CT, MR) or a non-acquisition modality (e.g. segmentation, presentation state).
     */
    public var modality: CodeableConcept.Builder? = null

    /** The subject, typically a patient, of the imaging selection. */
    public var subject: Reference.Builder? = null

    /** Date and time the imaging selection was created. */
    public var issued: Instant.Builder? = null

    /** Indicates who or what performed the imaging selection and how they were involved. */
    public var performer: MutableList<Performer.Builder> = mutableListOf()

    /** A plan or order that is fulfilled in whole or in part by this imaging selection. */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /** The imaging study from which the imaging selection is made. */
    public var derivedFrom: Reference.Builder? = null

    /**
     * The Study Instance UID for the DICOM Study from which the images were selected.
     *
     * See
     * [DICOM PS3.3 C.7.2](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.2.html).
     */
    public var studyUid: Id.Builder? = null

    /**
     * The DICOM Series Instance UID of the selected series.
     *
     * See
     * [DICOM PS3.3 C.7.3](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.3.html).
     */
    public var seriesUid: Id.Builder? = null

    /**
     * The numeric identifier of the selected series in the study.
     *
     * See
     * [DICOM PS3.3 C.7.3](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.3.html).
     */
    public var seriesNumber: UnsignedInt.Builder? = null

    /**
     * Identifier used to group composite instances that have the same coordinate system that
     * conveys spatial and/or temporal information.
     *
     * See
     * [DICOM PS3.3 C.7.4.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.4.html).
     */
    public var frameOfReferenceUid: Id.Builder? = null

    /**
     * The anatomic structures selected. See
     * [DICOM Part 16 Annex L](http://dicom.nema.org/medical/dicom/current/output/chtml/part16/chapter_L.html)
     * for DICOM to SNOMED-CT mappings. The bodySite MAY include the laterality of body part imaged.
     */
    public var bodySite: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * The actual focus of an imaging selection when it is another imaging selection resource and
     * not the patient of record.
     *
     * An imaging selection MAY reference a DICOM resource that itself references other DICOM
     * resources. e.g. a presentation state references a set of source images or frames.
     */
    public var focus: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The network services providing access to the selected images, frames, etc. See implementation
     * notes for information about using DICOM endpoints.
     */
    public var endpoint: MutableList<Reference.Builder> = mutableListOf()

    /** Each imaging selection includes one or more selected DICOM SOP instances. */
    public var instance: MutableList<Instance.Builder> = mutableListOf()

    /** Specifies a 3D image region, defined by a region type and a set of 3D coordinates. */
    public var imageRegion3D: MutableList<ImageRegion3D.Builder> = mutableListOf()

    override fun build(): ImagingSelection =
      ImagingSelection(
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
        category = category.buildList(),
        modality = modality?.build(),
        code = code.build(),
        subject = subject?.build(),
        issued = issued?.build(),
        performer = performer.buildList(),
        basedOn = basedOn.buildList(),
        derivedFrom = derivedFrom?.build(),
        studyUid = studyUid?.build(),
        seriesUid = seriesUid?.build(),
        seriesNumber = seriesNumber?.build(),
        frameOfReferenceUid = frameOfReferenceUid?.build(),
        bodySite = bodySite.buildList(),
        focus = focus.buildList(),
        endpoint = endpoint.buildList(),
        instance = instance.buildList(),
        imageRegion3D = imageRegion3D.buildList(),
      )
  }
}
