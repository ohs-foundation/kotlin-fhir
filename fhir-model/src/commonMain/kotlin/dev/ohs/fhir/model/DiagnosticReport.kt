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

import dev.ohs.fhir.model.serializers.DiagnosticReportMediaSerializer
import dev.ohs.fhir.model.serializers.DiagnosticReportSerializer
import dev.ohs.fhir.model.serializers.DiagnosticReportSupportingInfoSerializer
import dev.ohs.fhir.model.terminologies.DiagnosticReportStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The findings and interpretation of diagnostic tests performed on patients, groups of patients,
 * products, substances, devices, and locations, and/or specimens derived from these. The report
 * includes clinical context such as requesting provider information, and some mix of atomic
 * results, images, textual and coded interpretations, and formatted representation of diagnostic
 * reports. The report also includes non-clinical context such as batch analysis and stability
 * reporting of products and substances.
 */
@Serializable(with = DiagnosticReportSerializer::class)
@SerialName("DiagnosticReport")
public data class DiagnosticReport(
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
   * Identifiers assigned to this report by the performer or other systems.
   *
   * Usually assigned by the Information System of the diagnostic service provider (filler id).
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * Details concerning a service requested.
   *
   * Note: Usually there is one test request for each result, however in some circumstances multiple
   * test requests may be represented using a single test result resource. Note that there are also
   * cases where one request leads to multiple reports.
   */
  public val basedOn: List<Reference> = listOf(),
  /** The status of the diagnostic report. */
  public val status: Enumeration<DiagnosticReportStatus>,
  /**
   * Captures the reason for the current state of the DiagnosticReport.
   *
   * This is generally only used for "exception" statuses such as "not-done", "suspended" or
   * "cancelled".
   */
  public val statusReason: CodeableConcept? = null,
  /**
   * A code that classifies the clinical discipline, department or diagnostic service that created
   * the report (e.g. cardiology, biochemistry, hematology, MRI). This is used for searching,
   * sorting and display purposes.
   *
   * Multiple categories are allowed using various categorization schemes. The level of granularity
   * is defined by the category concepts in the value set. More fine-grained filtering can be
   * performed using the metadata and/or terminology hierarchy in DiagnosticReport.code.
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * A code or name that describes this diagnostic report.
   *
   * DiagnosticReport.code is primarily meant to characterize the nature of the entire report, not
   * to summarize the content in detail. In the case where multiple orderables are included in a
   * single report, then the single DiagnosticReport.code would represent the entire 'panel' that
   * the report is covering.
   */
  public val code: CodeableConcept,
  /**
   * The subject of the report. Usually, but not always, this is a patient. However, diagnostic
   * services also perform analyses on specimens collected from a variety of other sources.
   */
  public val subject: Reference? = null,
  /**
   * Other DiagnosticReports that the current DiagnosticReport replaces, amendens, extends, or
   * otherwise relates to.
   */
  public val relatesTo: List<RelatedArtifact> = listOf(),
  /**
   * The encounter (e.g. a patient and healthcare provider interaction) that is associated with the
   * DiagnosticReport.
   *
   * This will typically be the encounter, when it exists, during which the data or specimens (e.g.
   * imaging, blood draw, or assessment procedure) that are being reported by the DiagnosticReport
   * were obtained/acquired. When a DiagnosticReport is based on a ServiceRequest (order), the
   * ServiceRequest.encounter referenced in DiagnosticReport.basedOn may be used to associate the
   * two.
   */
  public val encounter: Reference? = null,
  /**
   * The time or time-period the observed values are related to. When the subject of the report is a
   * patient, this is usually either the time of the procedure or of specimen collection(s), but
   * very often the source of the date/time is not known, only the date/time itself.
   *
   * See the [notes](diagnosticreport.html#10.3.6.1) on Clinically Relevant Time in the
   * DiagnosticReport resource notes.
   */
  public val effective: Effective? = null,
  /**
   * The date and time that this version of the report was made available to providers, typically
   * after the report was reviewed and verified.
   *
   * May be different from the update time of the resource itself, because that is the status of the
   * record (potentially a secondary copy), not the actual release time of the report.
   */
  public val issued: DateTime? = null,
  /**
   * The performed procedure(s) that are reported on in the DiagnosticReport.
   *
   * This is a summary of the report, not a list of results.
   */
  public val procedure: List<Reference> = listOf(),
  /**
   * The diagnostic service that is responsible for issuing the report.
   *
   * This is not necessarily the source of the atomic data items or the entity that interpreted the
   * results. It is the entity that takes responsibility for the clinical report. In the regulated
   * context of diagnostic laboratory work on humans, it is extremely likely that regulation
   * requires a human performer. Point of care testing, veterinary testing, drug screens, and
   * environmental surveillance are common cases where the device is the performer with no
   * additional human interaction or direct oversight.
   */
  public val performer: List<Reference> = listOf(),
  /**
   * The practitioner or organization that is responsible for the report's conclusions and
   * interpretations.
   *
   * Might not be the same entity that takes responsibility for the clinical report.
   */
  public val resultsInterpreter: List<Reference> = listOf(),
  /**
   * Details about the specimens on which this diagnostic report is based.
   *
   * If the specimen is sufficiently specified with a code in the test result name, then this
   * additional data may be redundant. If there are multiple specimens, these may be represented per
   * observation or group.
   */
  public val specimen: List<Reference> = listOf(),
  /**
   * [Observations](observation.html) that are part of this diagnostic report.
   *
   * Observations can contain observations.
   */
  public val result: List<Reference> = listOf(),
  /**
   * Comments about the diagnostic report.
   *
   * May include general statements about the diagnostic report, or statements about significant,
   * unexpected or unreliable results values contained within the diagnostic report, or information
   * about its source when relevant to its interpretation.
   */
  public val note: List<Annotation> = listOf(),
  /**
   * One or more links to full details of any study performed during the diagnostic investigation.
   * An ImagingStudy might comprise a set of radiologic images obtained via a procedure that are
   * analyzed as a group. Typically, this is imaging performed by DICOM enabled modalities, but this
   * is not required. A fully enabled PACS viewer can use this information to provide views of the
   * source images.
   *
   * ImagingStudy and the media element are somewhat overlapping - typically, the list of image
   * references in the media element will also be found in one of the imaging study resources.
   * However, each caters to different types of displays for different types of purposes. Neither,
   * either, or both may be provided.
   */
  public val study: List<Reference> = listOf(),
  /**
   * This backbone element contains supporting information that was used in the creation of the
   * report not included in the results already included in the report.
   *
   * Supporting information should only be used for resources that are not referenced elsewhere
   * within the same DiagnosticReport, e.g., DiagnosticReport.comparison.
   */
  public val supportingInfo: List<SupportingInfo> = listOf(),
  /**
   * A list of key images or data associated with this report. The images or data are generally
   * created during the diagnostic process, and may be directly of the patient, or of treated
   * specimens (i.e. slides of interest).
   */
  public val media: List<Media> = listOf(),
  /**
   * Reference to a Composition resource instance that provides structure for organizing the
   * contents of the DiagnosticReport.
   *
   * The Composition provides structure to the content of the DiagnosticReport (and only contains
   * contents referenced in the DiagnosticReport) - e.g., to order the sections of an anatomic
   * pathology structured report.
   */
  public val composition: Reference? = null,
  /**
   * Concise and clinically contextualized summary conclusion (interpretation/impression) of the
   * diagnostic report.
   */
  public val conclusion: Markdown? = null,
  /**
   * One or more codes and/or references that represent the summary conclusion
   * (interpretation/impression) of the diagnostic report.
   */
  public val conclusionCode: List<CodeableReference> = listOf(),
  /**
   * Proposed follow-up actions based on the findings and interpretations of the diagnostic test for
   * which this report is the subject.
   *
   * The resources that should be referenced include CarePlan, ServiceRequest, CommunicationRequest,
   * etc. that allow for proposed actions and next steps.
   */
  public val recommendation: List<CodeableReference> = listOf(),
  /**
   * Rich text representation of the entire result as issued by the diagnostic service. Multiple
   * formats are allowed but they SHALL be semantically equivalent.
   *
   * "application/pdf" is recommended as the most reliable and interoperable in this context.
   */
  public val presentedForm: List<Attachment> = listOf(),
  /**
   * Communications initiated during the generation of the DiagnosticReport by members of the
   * organization fulfilling that order. e.g. direct communication of time critical results by the
   * radiologist to the referring physician.
   *
   * Note: This can document attempted communications as well as completed communications.
   * Communications that follow publication of the report (e.g. between the referring physician and
   * the patient or a subsequent specialist) are not referenced here.
   * DiagnosticReport.recommendation might also contain references to ServiceRequest or
   * CommunicationRequest instances for proposed subsequent communications.
   */
  public val communication: List<Reference> = listOf(),
  /**
   * Prior data and findings made available for comparison when determining the current
   * interpretation.
   *
   * The List.entry.item can be profiled down to indicate a ImagingStudy | DiagnosticReport |
   * Observation.
   */
  public val comparison: Reference? = null,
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
    builder.basedOn = basedOn.toBuilderList()
    builder.statusReason = statusReason?.toBuilder()
    builder.category = category.toBuilderList()
    builder.subject = subject?.toBuilder()
    builder.relatesTo = relatesTo.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.effective = effective
    builder.issued = issued?.toBuilder()
    builder.procedure = procedure.toBuilderList()
    builder.performer = performer.toBuilderList()
    builder.resultsInterpreter = resultsInterpreter.toBuilderList()
    builder.specimen = specimen.toBuilderList()
    builder.result = result.toBuilderList()
    builder.note = note.toBuilderList()
    builder.study = study.toBuilderList()
    builder.supportingInfo = supportingInfo.toBuilderList()
    builder.media = media.toBuilderList()
    builder.composition = composition?.toBuilder()
    builder.conclusion = conclusion?.toBuilder()
    builder.conclusionCode = conclusionCode.toBuilderList()
    builder.recommendation = recommendation.toBuilderList()
    builder.presentedForm = presentedForm.toBuilderList()
    builder.communication = communication.toBuilderList()
    builder.comparison = comparison?.toBuilder()
    return builder
  }

  /**
   * This backbone element contains supporting information that was used in the creation of the
   * report not included in the results already included in the report.
   */
  @Serializable(with = DiagnosticReportSupportingInfoSerializer::class)
  public data class SupportingInfo(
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
    /** The code value for the role of the supporting information in the diagnostic report. */
    public val type: CodeableConcept,
    /** The reference for the supporting information in the diagnostic report. */
    public val reference: Reference,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder(), reference.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public class Builder(
      /** The code value for the role of the supporting information in the diagnostic report. */
      public var type: CodeableConcept.Builder,
      /** The reference for the supporting information in the diagnostic report. */
      public var reference: Reference.Builder,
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

      override fun build(): SupportingInfo =
        SupportingInfo(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          reference = reference.build(),
        )
    }
  }

  /**
   * A list of key images or data associated with this report. The images or data are generally
   * created during the diagnostic process, and may be directly of the patient, or of treated
   * specimens (i.e. slides of interest).
   */
  @Serializable(with = DiagnosticReportMediaSerializer::class)
  public data class Media(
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
     * A comment about the image or data. Typically, this is used to provide an explanation for why
     * the image or data is included, or to draw the viewer's attention to important features.
     *
     * The comment should be displayed with the image or data. It would be common for the report to
     * include additional discussion of the image or data contents or in other sections such as the
     * conclusion.
     */
    public val comment: String? = null,
    /** Reference to the image or data source. */
    public val link: Reference,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(link.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.comment = comment?.toBuilder()
      return builder
    }

    public class Builder(
      /** Reference to the image or data source. */
      public var link: Reference.Builder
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
       * A comment about the image or data. Typically, this is used to provide an explanation for
       * why the image or data is included, or to draw the viewer's attention to important features.
       *
       * The comment should be displayed with the image or data. It would be common for the report
       * to include additional discussion of the image or data contents or in other sections such as
       * the conclusion.
       */
      public var comment: String.Builder? = null

      override fun build(): Media =
        Media(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          comment = comment?.build(),
          link = link.build(),
        )
    }
  }

  public sealed interface Effective : FhirChoice {
    public fun asDateTime(): DateTime? = this as? DateTime

    public fun asPeriod(): Period? = this as? Period

    public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Effective

    public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Effective

    public companion object {
      internal fun from(
        dateTimeValue: dev.ohs.fhir.model.DateTime?,
        periodValue: dev.ohs.fhir.model.Period?,
      ): Effective? {
        if (dateTimeValue != null) return DateTime(dateTimeValue)
        if (periodValue != null) return Period(periodValue)
        return null
      }
    }
  }

  public class Builder(
    /** The status of the diagnostic report. */
    public var status: Enumeration<DiagnosticReportStatus>,
    /**
     * A code or name that describes this diagnostic report.
     *
     * DiagnosticReport.code is primarily meant to characterize the nature of the entire report, not
     * to summarize the content in detail. In the case where multiple orderables are included in a
     * single report, then the single DiagnosticReport.code would represent the entire 'panel' that
     * the report is covering.
     */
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
     * Identifiers assigned to this report by the performer or other systems.
     *
     * Usually assigned by the Information System of the diagnostic service provider (filler id).
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Details concerning a service requested.
     *
     * Note: Usually there is one test request for each result, however in some circumstances
     * multiple test requests may be represented using a single test result resource. Note that
     * there are also cases where one request leads to multiple reports.
     */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Captures the reason for the current state of the DiagnosticReport.
     *
     * This is generally only used for "exception" statuses such as "not-done", "suspended" or
     * "cancelled".
     */
    public var statusReason: CodeableConcept.Builder? = null

    /**
     * A code that classifies the clinical discipline, department or diagnostic service that created
     * the report (e.g. cardiology, biochemistry, hematology, MRI). This is used for searching,
     * sorting and display purposes.
     *
     * Multiple categories are allowed using various categorization schemes. The level of
     * granularity is defined by the category concepts in the value set. More fine-grained filtering
     * can be performed using the metadata and/or terminology hierarchy in DiagnosticReport.code.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * The subject of the report. Usually, but not always, this is a patient. However, diagnostic
     * services also perform analyses on specimens collected from a variety of other sources.
     */
    public var subject: Reference.Builder? = null

    /**
     * Other DiagnosticReports that the current DiagnosticReport replaces, amendens, extends, or
     * otherwise relates to.
     */
    public var relatesTo: MutableList<RelatedArtifact.Builder> = mutableListOf()

    /**
     * The encounter (e.g. a patient and healthcare provider interaction) that is associated with
     * the DiagnosticReport.
     *
     * This will typically be the encounter, when it exists, during which the data or specimens
     * (e.g. imaging, blood draw, or assessment procedure) that are being reported by the
     * DiagnosticReport were obtained/acquired. When a DiagnosticReport is based on a ServiceRequest
     * (order), the ServiceRequest.encounter referenced in DiagnosticReport.basedOn may be used to
     * associate the two.
     */
    public var encounter: Reference.Builder? = null

    /**
     * The time or time-period the observed values are related to. When the subject of the report is
     * a patient, this is usually either the time of the procedure or of specimen collection(s), but
     * very often the source of the date/time is not known, only the date/time itself.
     *
     * See the [notes](diagnosticreport.html#10.3.6.1) on Clinically Relevant Time in the
     * DiagnosticReport resource notes.
     */
    public var effective: Effective? = null

    /**
     * The date and time that this version of the report was made available to providers, typically
     * after the report was reviewed and verified.
     *
     * May be different from the update time of the resource itself, because that is the status of
     * the record (potentially a secondary copy), not the actual release time of the report.
     */
    public var issued: DateTime.Builder? = null

    /**
     * The performed procedure(s) that are reported on in the DiagnosticReport.
     *
     * This is a summary of the report, not a list of results.
     */
    public var procedure: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The diagnostic service that is responsible for issuing the report.
     *
     * This is not necessarily the source of the atomic data items or the entity that interpreted
     * the results. It is the entity that takes responsibility for the clinical report. In the
     * regulated context of diagnostic laboratory work on humans, it is extremely likely that
     * regulation requires a human performer. Point of care testing, veterinary testing, drug
     * screens, and environmental surveillance are common cases where the device is the performer
     * with no additional human interaction or direct oversight.
     */
    public var performer: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The practitioner or organization that is responsible for the report's conclusions and
     * interpretations.
     *
     * Might not be the same entity that takes responsibility for the clinical report.
     */
    public var resultsInterpreter: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Details about the specimens on which this diagnostic report is based.
     *
     * If the specimen is sufficiently specified with a code in the test result name, then this
     * additional data may be redundant. If there are multiple specimens, these may be represented
     * per observation or group.
     */
    public var specimen: MutableList<Reference.Builder> = mutableListOf()

    /**
     * [Observations](observation.html) that are part of this diagnostic report.
     *
     * Observations can contain observations.
     */
    public var result: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Comments about the diagnostic report.
     *
     * May include general statements about the diagnostic report, or statements about significant,
     * unexpected or unreliable results values contained within the diagnostic report, or
     * information about its source when relevant to its interpretation.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * One or more links to full details of any study performed during the diagnostic investigation.
     * An ImagingStudy might comprise a set of radiologic images obtained via a procedure that are
     * analyzed as a group. Typically, this is imaging performed by DICOM enabled modalities, but
     * this is not required. A fully enabled PACS viewer can use this information to provide views
     * of the source images.
     *
     * ImagingStudy and the media element are somewhat overlapping - typically, the list of image
     * references in the media element will also be found in one of the imaging study resources.
     * However, each caters to different types of displays for different types of purposes. Neither,
     * either, or both may be provided.
     */
    public var study: MutableList<Reference.Builder> = mutableListOf()

    /**
     * This backbone element contains supporting information that was used in the creation of the
     * report not included in the results already included in the report.
     *
     * Supporting information should only be used for resources that are not referenced elsewhere
     * within the same DiagnosticReport, e.g., DiagnosticReport.comparison.
     */
    public var supportingInfo: MutableList<SupportingInfo.Builder> = mutableListOf()

    /**
     * A list of key images or data associated with this report. The images or data are generally
     * created during the diagnostic process, and may be directly of the patient, or of treated
     * specimens (i.e. slides of interest).
     */
    public var media: MutableList<Media.Builder> = mutableListOf()

    /**
     * Reference to a Composition resource instance that provides structure for organizing the
     * contents of the DiagnosticReport.
     *
     * The Composition provides structure to the content of the DiagnosticReport (and only contains
     * contents referenced in the DiagnosticReport) - e.g., to order the sections of an anatomic
     * pathology structured report.
     */
    public var composition: Reference.Builder? = null

    /**
     * Concise and clinically contextualized summary conclusion (interpretation/impression) of the
     * diagnostic report.
     */
    public var conclusion: Markdown.Builder? = null

    /**
     * One or more codes and/or references that represent the summary conclusion
     * (interpretation/impression) of the diagnostic report.
     */
    public var conclusionCode: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Proposed follow-up actions based on the findings and interpretations of the diagnostic test
     * for which this report is the subject.
     *
     * The resources that should be referenced include CarePlan, ServiceRequest,
     * CommunicationRequest, etc. that allow for proposed actions and next steps.
     */
    public var recommendation: MutableList<CodeableReference.Builder> = mutableListOf()

    /**
     * Rich text representation of the entire result as issued by the diagnostic service. Multiple
     * formats are allowed but they SHALL be semantically equivalent.
     *
     * "application/pdf" is recommended as the most reliable and interoperable in this context.
     */
    public var presentedForm: MutableList<Attachment.Builder> = mutableListOf()

    /**
     * Communications initiated during the generation of the DiagnosticReport by members of the
     * organization fulfilling that order. e.g. direct communication of time critical results by the
     * radiologist to the referring physician.
     *
     * Note: This can document attempted communications as well as completed communications.
     * Communications that follow publication of the report (e.g. between the referring physician
     * and the patient or a subsequent specialist) are not referenced here.
     * DiagnosticReport.recommendation might also contain references to ServiceRequest or
     * CommunicationRequest instances for proposed subsequent communications.
     */
    public var communication: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Prior data and findings made available for comparison when determining the current
     * interpretation.
     *
     * The List.entry.item can be profiled down to indicate a ImagingStudy | DiagnosticReport |
     * Observation.
     */
    public var comparison: Reference.Builder? = null

    override fun build(): DiagnosticReport =
      DiagnosticReport(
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
        status = status,
        statusReason = statusReason?.build(),
        category = category.buildList(),
        code = code.build(),
        subject = subject?.build(),
        relatesTo = relatesTo.buildList(),
        encounter = encounter?.build(),
        effective = effective,
        issued = issued?.build(),
        procedure = procedure.buildList(),
        performer = performer.buildList(),
        resultsInterpreter = resultsInterpreter.buildList(),
        specimen = specimen.buildList(),
        result = result.buildList(),
        note = note.buildList(),
        study = study.buildList(),
        supportingInfo = supportingInfo.buildList(),
        media = media.buildList(),
        composition = composition?.build(),
        conclusion = conclusion?.build(),
        conclusionCode = conclusionCode.buildList(),
        recommendation = recommendation.buildList(),
        presentedForm = presentedForm.buildList(),
        communication = communication.buildList(),
        comparison = comparison?.build(),
      )
  }
}
