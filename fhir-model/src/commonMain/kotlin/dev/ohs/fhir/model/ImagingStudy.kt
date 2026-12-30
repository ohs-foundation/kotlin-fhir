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

import dev.ohs.fhir.model.serializers.ImagingStudySerializer
import dev.ohs.fhir.model.serializers.ImagingStudySeriesInstanceSerializer
import dev.ohs.fhir.model.serializers.ImagingStudySeriesPerformerSerializer
import dev.ohs.fhir.model.serializers.ImagingStudySeriesSerializer
import dev.ohs.fhir.model.terminologies.ImagingStudyStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Representation of the content produced in a DICOM imaging study. A study comprises a set of
 * series, each of which includes a set of images or other data objects (called Service-Object Pair
 * Instances or SOP Instances) acquired or produced in a common context.
 */
@Serializable(with = ImagingStudySerializer::class)
@SerialName("ImagingStudy")
public data class ImagingStudy(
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
   * Business identifiers assigned to this imaging study by the performer and/or other systems.
   * These identifiers remain constant as the resource is updated and propagates from server to
   * server. Typically this will include the DICOM Study Instance UID.
   *
   * Note: This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices MAY occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types. See discussion under
   * [Imaging Study Implementation Notes](imagingstudy.html#dicom-uids) for encoding of DICOM Study
   * Instance UID.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The current state of the imaging study. This is distinct from the status of any service request
   * or task associated with the imaging study.
   *
   * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
   * when the authoring system is not sure what the current status is.
   */
  public val status: Enumeration<ImagingStudyStatus>,
  /**
   * All the distinct values of series.modality. This MAY be either an acquisition or a
   * non-acquisition modality.
   */
  public val modality: List<CodeableConcept> = listOf(),
  /**
   * The subject, typically a patient, of the imaging study.
   *
   * QA phantoms can be recorded with a Device; multiple subjects (such as mice) can be recorded
   * with a Group.
   */
  public val subject: Reference,
  /**
   * The healthcare event (e.g. a patient and healthcare provider interaction) during which the
   * imaging data represented by this imaging study was acquired.
   */
  public val encounter: Reference? = null,
  /** Date and time the study started. */
  public val started: DateTime? = null,
  /**
   * A plan or order that is fulfilled in whole or in part by this imaging study.
   *
   * One imaging study MAY be based on multiple ordered procedures, e.g. chest/abdomen/pelvis CT
   * orders being fulfilled by a single imaging study.
   */
  public val basedOn: List<Reference> = listOf(),
  /**
   * The performed procedure(s) during which the data associated with this imaging study was
   * created.
   *
   * To link an imaging study to an Encounter use `encounter`.
   */
  public val procedure: List<Reference> = listOf(),
  /** The referring physician. */
  public val referrer: Reference? = null,
  /**
   * The network service providing access (e.g., query, view, or retrieval) for the study. See
   * implementation notes for information about using DICOM endpoints. A study-level endpoint
   * applies to each series in the study, unless overridden by a series-level endpoint with the same
   * Endpoint.connectionType.
   *
   * Typical endpoint types include DICOM WADO-RS, which is used to retrieve DICOM instances in
   * native or rendered (e.g., JPG, PNG), formats using a RESTful API; DICOM WADO-URI, which can
   * similarly retrieve native or rendered instances, except using an HTTP query-based approach;
   * DICOM QIDO-RS, which allows RESTful query for DICOM metadata without retrieving the actual
   * instances. See [Imaging Study Implementation Notes on Endpoints](imagingstudy.html#endpoints).
   */
  public val endpoint: List<Reference> = listOf(),
  /** The principal physical location where the imaging study was performed. */
  public val location: Reference? = null,
  /**
   * Describes why the imaging study occurred in coded or textual form or indicates another resource
   * whose existence justifies this imaging study.
   *
   * This MAY correspond to the indications or reasons encoded in an associated service request.
   */
  public val reason: List<CodeableReference> = listOf(),
  /** Comments made about the imaging study by the performer, subject or other participants. */
  public val note: List<Annotation> = listOf(),
  /** Description or classification of the imaging study. */
  public val description: String? = null,
  /**
   * Number of known Series in the Study. This value might be present even if the
   * ImagingStudy.series element is empty or only partially populated.
   */
  public val numberOfSeries: UnsignedInt? = null,
  /**
   * Number of known SOP Instances in Study. This value might be present even if the
   * ImagingStudy.series.instance elements are empty or only partially populated.
   */
  public val numberOfInstances: UnsignedInt? = null,
  /**
   * The set of Series belonging to the study. Each Series contains a set of SOP Instances, which
   * could be images, waveforms, or other content.
   */
  public val series: List<Series> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        subject.toBuilder(),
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
    builder.modality = modality.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.started = started?.toBuilder()
    builder.basedOn = basedOn.toBuilderList()
    builder.procedure = procedure.toBuilderList()
    builder.referrer = referrer?.toBuilder()
    builder.endpoint = endpoint.toBuilderList()
    builder.location = location?.toBuilder()
    builder.reason = reason.toBuilderList()
    builder.note = note.toBuilderList()
    builder.description = description?.toBuilder()
    builder.numberOfSeries = numberOfSeries?.toBuilder()
    builder.numberOfInstances = numberOfInstances?.toBuilder()
    builder.series = series.toBuilderList()
    return builder
  }

  /**
   * The set of Series belonging to the study. Each Series contains a set of SOP Instances, which
   * could be images, waveforms, or other content.
   */
  @Serializable(with = ImagingStudySeriesSerializer::class)
  public data class Series(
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
     * The DICOM Series Instance UID of the series.
     *
     * See
     * [DICOM PS3.3 C.7.3](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.3.html).
     */
    public val uid: Id,
    /** The numeric identifier of this series in the study. */
    public val number: UnsignedInt? = null,
    /**
     * The distinct modality for this series. This MAY be either an acquisition modality (e.g., CT,
     * MR) or a non-acquisition modality (e.g., segmentation, presentation state).
     */
    public val modality: CodeableConcept,
    /** Description or classification of the series. */
    public val description: String? = null,
    /**
     * Number of SOP Instances in the Series. The value given MAY be larger than the number of
     * instance elements this series contains due to resource availability, security, or other
     * factors. This element SHOULD be present if any instance elements are present.
     */
    public val numberOfInstances: UnsignedInt? = null,
    /**
     * The network service providing access for the study. See implementation notes for information
     * about [using DICOM endpoints](imagingstudy.html#endpoints).
     */
    public val endpoint: List<Reference> = listOf(),
    /**
     * The anatomic structures examined. See
     * [DICOM Part 16 Annex L](http://dicom.nema.org/medical/dicom/current/output/chtml/part16/chapter_L.html)
     * for DICOM to SNOMED-CT mappings. The bodySite MAY include the laterality of body part imaged.
     */
    public val bodySite: List<CodeableReference> = listOf(),
    /** The specimen imaged, e.g., for whole slide imaging of a biopsy. */
    public val specimen: List<Reference> = listOf(),
    /** The date and time the series was started. */
    public val started: DateTime? = null,
    /**
     * Indicates who or what performed the series and how they were involved.
     *
     * If the person who performed the series is not known, their Organization MAY be recorded. A
     * patient, or related person, MAY be the performer, e.g. for patient-captured images.
     */
    public val performer: List<Performer> = listOf(),
    /** A single SOP instance within the series, e.g. an image, or presentation state. */
    public val instance: List<Instance> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(uid.toBuilder(), modality.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.number = number?.toBuilder()
      builder.description = description?.toBuilder()
      builder.numberOfInstances = numberOfInstances?.toBuilder()
      builder.endpoint = endpoint.toBuilderList()
      builder.bodySite = bodySite.toBuilderList()
      builder.specimen = specimen.toBuilderList()
      builder.started = started?.toBuilder()
      builder.performer = performer.toBuilderList()
      builder.instance = instance.toBuilderList()
      return builder
    }

    /** Indicates who or what performed the series and how they were involved. */
    @Serializable(with = ImagingStudySeriesPerformerSerializer::class)
    public data class Performer(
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
      /** Distinguishes the type of involvement of the performer in the imaging study.. */
      public val function: CodeableConcept? = null,
      /** Indicates who or what performed the imaging study. */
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
        /** Indicates who or what performed the imaging study. */
        public var actor: Reference.Builder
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

        /** Distinguishes the type of involvement of the performer in the imaging study.. */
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

    /** A single SOP instance within the series, e.g. an image, or presentation state. */
    @Serializable(with = ImagingStudySeriesInstanceSerializer::class)
    public data class Instance(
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
       * The DICOM SOP Instance UID for this image or other DICOM content.
       *
       * See
       * [DICOM PS3.3 C.12.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.12.html#sect_C.12.1).
       */
      public val uid: Id,
      /**
       * DICOM instance type.
       *
       * Typically a well-known DICOM SOP Class UID but MAY be the UID of a private SOP Class
       */
      public val sopClass: Oid,
      /**
       * The number of the instance assigned by the creator of the series. MAY or MAY NOT correspond
       * to intended display order.
       */
      public val number: UnsignedInt? = null,
      /** The number frames in a multiframe image. */
      public val numberOfFrames: UnsignedInt? = null,
      /**
       * The title of the instance.
       *
       * Particularly for post-acquisition analytic objects, such as SR, presentation states, value
       * mapping, etc.
       */
      public val title: String? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(uid.toBuilder(), sopClass.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.number = number?.toBuilder()
        builder.numberOfFrames = numberOfFrames?.toBuilder()
        builder.title = title?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * The DICOM SOP Instance UID for this image or other DICOM content.
         *
         * See
         * [DICOM PS3.3 C.12.1](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.12.html#sect_C.12.1).
         */
        public var uid: Id.Builder,
        /**
         * DICOM instance type.
         *
         * Typically a well-known DICOM SOP Class UID but MAY be the UID of a private SOP Class
         */
        public var sopClass: Oid.Builder,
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
         * The number of the instance assigned by the creator of the series. MAY or MAY NOT
         * correspond to intended display order.
         */
        public var number: UnsignedInt.Builder? = null

        /** The number frames in a multiframe image. */
        public var numberOfFrames: UnsignedInt.Builder? = null

        /**
         * The title of the instance.
         *
         * Particularly for post-acquisition analytic objects, such as SR, presentation states,
         * value mapping, etc.
         */
        public var title: String.Builder? = null

        override fun build(): Instance =
          Instance(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            uid = uid.build(),
            sopClass = sopClass.build(),
            number = number?.build(),
            numberOfFrames = numberOfFrames?.build(),
            title = title?.build(),
          )
      }
    }

    public class Builder(
      /**
       * The DICOM Series Instance UID of the series.
       *
       * See
       * [DICOM PS3.3 C.7.3](http://dicom.nema.org/medical/dicom/current/output/chtml/part03/sect_C.7.3.html).
       */
      public var uid: Id.Builder,
      /**
       * The distinct modality for this series. This MAY be either an acquisition modality (e.g.,
       * CT, MR) or a non-acquisition modality (e.g., segmentation, presentation state).
       */
      public var modality: CodeableConcept.Builder,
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

      /** The numeric identifier of this series in the study. */
      public var number: UnsignedInt.Builder? = null

      /** Description or classification of the series. */
      public var description: String.Builder? = null

      /**
       * Number of SOP Instances in the Series. The value given MAY be larger than the number of
       * instance elements this series contains due to resource availability, security, or other
       * factors. This element SHOULD be present if any instance elements are present.
       */
      public var numberOfInstances: UnsignedInt.Builder? = null

      /**
       * The network service providing access for the study. See implementation notes for
       * information about [using DICOM endpoints](imagingstudy.html#endpoints).
       */
      public var endpoint: MutableList<Reference.Builder> = mutableListOf()

      /**
       * The anatomic structures examined. See
       * [DICOM Part 16 Annex L](http://dicom.nema.org/medical/dicom/current/output/chtml/part16/chapter_L.html)
       * for DICOM to SNOMED-CT mappings. The bodySite MAY include the laterality of body part
       * imaged.
       */
      public var bodySite: MutableList<CodeableReference.Builder> = mutableListOf()

      /** The specimen imaged, e.g., for whole slide imaging of a biopsy. */
      public var specimen: MutableList<Reference.Builder> = mutableListOf()

      /** The date and time the series was started. */
      public var started: DateTime.Builder? = null

      /**
       * Indicates who or what performed the series and how they were involved.
       *
       * If the person who performed the series is not known, their Organization MAY be recorded. A
       * patient, or related person, MAY be the performer, e.g. for patient-captured images.
       */
      public var performer: MutableList<Performer.Builder> = mutableListOf()

      /** A single SOP instance within the series, e.g. an image, or presentation state. */
      public var instance: MutableList<Instance.Builder> = mutableListOf()

      override fun build(): Series =
        Series(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          uid = uid.build(),
          number = number?.build(),
          modality = modality.build(),
          description = description?.build(),
          numberOfInstances = numberOfInstances?.build(),
          endpoint = endpoint.buildList(),
          bodySite = bodySite.buildList(),
          specimen = specimen.buildList(),
          started = started?.build(),
          performer = performer.buildList(),
          instance = instance.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The current state of the imaging study. This is distinct from the status of any service
     * request or task associated with the imaging study.
     *
     * Unknown does not represent "other" - one of the defined statuses must apply. Unknown is used
     * when the authoring system is not sure what the current status is.
     */
    public var status: Enumeration<ImagingStudyStatus>,
    /**
     * The subject, typically a patient, of the imaging study.
     *
     * QA phantoms can be recorded with a Device; multiple subjects (such as mice) can be recorded
     * with a Group.
     */
    public var subject: Reference.Builder,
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
     * Business identifiers assigned to this imaging study by the performer and/or other systems.
     * These identifiers remain constant as the resource is updated and propagates from server to
     * server. Typically this will include the DICOM Study Instance UID.
     *
     * Note: This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices MAY occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types. See discussion under
     * [Imaging Study Implementation Notes](imagingstudy.html#dicom-uids) for encoding of DICOM
     * Study Instance UID.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * All the distinct values of series.modality. This MAY be either an acquisition or a
     * non-acquisition modality.
     */
    public var modality: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * The healthcare event (e.g. a patient and healthcare provider interaction) during which the
     * imaging data represented by this imaging study was acquired.
     */
    public var encounter: Reference.Builder? = null

    /** Date and time the study started. */
    public var started: DateTime.Builder? = null

    /**
     * A plan or order that is fulfilled in whole or in part by this imaging study.
     *
     * One imaging study MAY be based on multiple ordered procedures, e.g. chest/abdomen/pelvis CT
     * orders being fulfilled by a single imaging study.
     */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The performed procedure(s) during which the data associated with this imaging study was
     * created.
     *
     * To link an imaging study to an Encounter use `encounter`.
     */
    public var procedure: MutableList<Reference.Builder> = mutableListOf()

    /** The referring physician. */
    public var referrer: Reference.Builder? = null

    /**
     * The network service providing access (e.g., query, view, or retrieval) for the study. See
     * implementation notes for information about using DICOM endpoints. A study-level endpoint
     * applies to each series in the study, unless overridden by a series-level endpoint with the
     * same Endpoint.connectionType.
     *
     * Typical endpoint types include DICOM WADO-RS, which is used to retrieve DICOM instances in
     * native or rendered (e.g., JPG, PNG), formats using a RESTful API; DICOM WADO-URI, which can
     * similarly retrieve native or rendered instances, except using an HTTP query-based approach;
     * DICOM QIDO-RS, which allows RESTful query for DICOM metadata without retrieving the actual
     * instances. See
     * [Imaging Study Implementation Notes on Endpoints](imagingstudy.html#endpoints).
     */
    public var endpoint: MutableList<Reference.Builder> = mutableListOf()

    /** The principal physical location where the imaging study was performed. */
    public var location: Reference.Builder? = null

    /**
     * Describes why the imaging study occurred in coded or textual form or indicates another
     * resource whose existence justifies this imaging study.
     *
     * This MAY correspond to the indications or reasons encoded in an associated service request.
     */
    public var reason: MutableList<CodeableReference.Builder> = mutableListOf()

    /** Comments made about the imaging study by the performer, subject or other participants. */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /** Description or classification of the imaging study. */
    public var description: String.Builder? = null

    /**
     * Number of known Series in the Study. This value might be present even if the
     * ImagingStudy.series element is empty or only partially populated.
     */
    public var numberOfSeries: UnsignedInt.Builder? = null

    /**
     * Number of known SOP Instances in Study. This value might be present even if the
     * ImagingStudy.series.instance elements are empty or only partially populated.
     */
    public var numberOfInstances: UnsignedInt.Builder? = null

    /**
     * The set of Series belonging to the study. Each Series contains a set of SOP Instances, which
     * could be images, waveforms, or other content.
     */
    public var series: MutableList<Series.Builder> = mutableListOf()

    override fun build(): ImagingStudy =
      ImagingStudy(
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
        modality = modality.buildList(),
        subject = subject.build(),
        encounter = encounter?.build(),
        started = started?.build(),
        basedOn = basedOn.buildList(),
        procedure = procedure.buildList(),
        referrer = referrer?.build(),
        endpoint = endpoint.buildList(),
        location = location?.build(),
        reason = reason.buildList(),
        note = note.buildList(),
        description = description?.build(),
        numberOfSeries = numberOfSeries?.build(),
        numberOfInstances = numberOfInstances?.build(),
        series = series.buildList(),
      )
  }
}
