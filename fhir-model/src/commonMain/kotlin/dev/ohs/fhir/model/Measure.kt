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

import dev.ohs.fhir.model.serializers.MeasureGroupComponentSerializer
import dev.ohs.fhir.model.serializers.MeasureGroupPopulationSerializer
import dev.ohs.fhir.model.serializers.MeasureGroupSerializer
import dev.ohs.fhir.model.serializers.MeasureGroupStratifierComponentSerializer
import dev.ohs.fhir.model.serializers.MeasureGroupStratifierSerializer
import dev.ohs.fhir.model.serializers.MeasureSerializer
import dev.ohs.fhir.model.serializers.MeasureSupplementalDataSerializer
import dev.ohs.fhir.model.serializers.MeasureTermSerializer
import dev.ohs.fhir.model.terminologies.FHIRTypes
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** The Measure resource provides the definition of a quality measure. */
@Serializable(with = MeasureSerializer::class)
@SerialName("Measure")
public data class Measure(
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
   * An absolute URI that is used to identify this measure when it is referenced in a specification,
   * model, design or an instance; also called its canonical identifier. This SHOULD be globally
   * unique and SHOULD be a literal address at which an authoritative instance of this measure is
   * (or will be) published. This URL can be the target of a canonical reference. It SHALL remain
   * the same when the measure is stored on different servers.
   *
   * Can be a urn:uuid: or a urn:oid: but real http: addresses are preferred. Multiple instances may
   * share the same URL if they have a distinct version.
   *
   * The determination of when to create a new version of a resource (same url, new version) vs.
   * defining a new artifact is up to the author. Considerations for making this decision are found
   * in [Technical and Business Versions](resource.html#versions).
   *
   * In some cases, the resource can no longer be found at the stated url, but the url itself cannot
   * change. Implementations can use the [meta.source](resource.html#meta) element to indicate where
   * the current master source of the resource can be found.
   */
  public val url: Uri? = null,
  /**
   * A formal identifier that is used to identify this measure when it is represented in other
   * formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the measure when it is referenced in a
   * specification, model, design or instance. This is an arbitrary value managed by the measure
   * author and is not expected to be globally unique. For example, it might be a timestamp (e.g.
   * yyyymmdd) if a managed version is not available. There is also no expectation that versions can
   * be placed in a lexicographical sequence. For more information on versioning knowledge
   * artifacts, refer to the Canonical Resource Management Infrastructure (CRMI) implementation
   * guide artifact versioning discussion
   * (http://hl7.org/fhir/uv/crmi/artifact-lifecycle.html#artifact-versioning).
   *
   * There may be different measure instances that have the same identifier but different versions.
   * The version can be appended to the url in a reference to allow a reference to a particular
   * business version of the measure with the format [url]|[version]. The version SHOULD NOT contain
   * a '#' - see [Business Version](resource.html#bv-format).
   */
  public val version: String? = null,
  /**
   * Indicates the mechanism used to compare versions to determine which is more current.
   *
   * If set as a string, this is a FHIRPath expression that has two additional context variables
   * passed in - %version1 and %version2 and will return a negative number if version1 is newer, a
   * positive number if version2 and a 0 if the version ordering can't be successfully be
   * determined.
   */
  public val versionAlgorithm: VersionAlgorithm? = null,
  /**
   * A natural language name identifying the measure. This name should be usable as an identifier
   * for the module by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * name to ensure that it is machine-processing friendly.
   */
  public val name: String? = null,
  /**
   * A short, descriptive, user-friendly title for the measure.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * An explanatory or alternate title for the measure giving additional information about its
   * content.
   */
  public val subtitle: String? = null,
  /**
   * The status of this measure. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of measures that are appropriate for use versus not.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val status: Enumeration<PublicationStatus>,
  /**
   * A Boolean value to indicate that this measure is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of measures that are appropriate for use versus not. Experimental resources
   * might include example instances in implementation guides, instances created solely for testing
   * purposes, etc. If experimental is 'true' for any version of a resource, it should be true for
   * all versions of the resource. (If experimental changes, then it is being misused or a resource
   * that was never intended for real-world use has unexpectedly changed its purpose.).
   *
   * Experimental resources are not expected to be stable and may well have breaking changes without
   * a corresponding change to the 'version' element.
   */
  public val experimental: Boolean? = null,
  /**
   * The intended subjects for the measure. If this element is not provided, a Patient subject is
   * assumed, but the subject of the measure can be anything.
   *
   * The subject of the measure is critical in interpreting the criteria definitions, as the logic
   * in the measures is evaluated with respect to a particular subject. This corresponds roughly to
   * the notion of a Compartment in that it limits what content is available based on its
   * relationship to the subject. In CQL, this corresponds to the context declaration. If the
   * subject is specified as a reference to a Group, it must be a definitional group.
   */
  public val subject: Subject? = null,
  /**
   * The date (and optionally time) when the measure was last significantly changed. The date must
   * change when the business version changes and it must change if the status code changes. In
   * addition, it should change when the substantive content of the measure changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the measure. Additional specific dates may be added as
   * extensions or be found by consulting Provenances associated with past versions of the resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the measure.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the measure is
   * the organization or individual primarily responsible for the maintenance and upkeep of the
   * measure. This is not necessarily the same individual or organization that developed and
   * initially authored the content. The publisher is the primary point of contact for questions or
   * issues with the measure. This item SHOULD be populated unless the information is available from
   * context.
   */
  public val publisher: String? = null,
  /**
   * Contact details to assist a user in finding and communicating with the publisher.
   *
   * May be a web site, an email address, a telephone number, etc.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val contact: List<ContactDetail> = listOf(),
  /**
   * A free text natural language description of the measure from a consumer's perspective.
   *
   * This description can be used to capture details such as comments about misuse, instructions for
   * clinical use and interpretation, literature references, examples from the paper world, etc. It
   * is not a rendering of the measure as conveyed in the 'text' field of the resource itself. This
   * item SHOULD be populated unless the information is available from context (e.g. the language of
   * the measure is presumed to be the predominant language in the place the measure was created).
   */
  public val description: Markdown? = null,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate measure instances.
   *
   * When multiple useContexts are specified, there is no expectation that all or any of the
   * contexts apply.
   */
  public val useContext: List<UsageContext> = listOf(),
  /**
   * A legal or geographic region in which the authority that maintains the resource is operating.
   * In general, the jurisdiction is also found in the useContext. The useContext may reference
   * additional jurisdictions because the defining jurisdiction does not necessarily limit the
   * jurisdictions of use.
   *
   * It may be possible for the measure to be used in jurisdictions other than those for which it
   * was originally designed or intended.
   */
  public val jurisdiction: List<CodeableConcept> = listOf(),
  /**
   * Explanation of why this measure is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the measure. Instead, it provides traceability of
   * ''why'' the resource is either needed or ''why'' it is defined as it is. This may be used to
   * point to source materials or specifications that drove the structure of this measure.
   */
  public val purpose: Markdown? = null,
  /**
   * A detailed description, from a clinical perspective, of how the measure is used.
   *
   * This metadata element was typically referred to as Guidance in HQMF
   */
  public val usage: Markdown? = null,
  /**
   * A copyright statement relating to the measure and/or its contents. Copyright statements are
   * notices of intellectual property ownership and can include restrictions on the use and
   * publishing of the measure.
   *
   * The short copyright declaration (e.g. (c) '2015+ xyz organization') should be sent in the
   * copyrightLabel element without the copyright prefix (i.e., do not include '(c)' or the symbol).
   */
  public val copyright: Markdown? = null,
  /**
   * A short string (<50 characters), suitable for inclusion in a page footer that identifies the
   * copyright holder, effective period, and optionally whether rights are restricted. (e.g. 'All
   * rights reserved', 'Some rights reserved').
   *
   * The copyright symbol and the '(c)' textual representation SHOULD NOT be included in this
   * string. It will be added by software when rendering the notation. Full details about licensing,
   * restrictions, warrantees, etc. goes in the more general 'copyright' element.
   */
  public val copyrightLabel: String? = null,
  /**
   * The date on which the resource content was approved by the publisher. Approval happens once
   * when the content is officially approved for usage.
   *
   * The 'date' element may be more recent than the approval date because of minor changes or
   * editorial corrections.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val approvalDate: Date? = null,
  /**
   * The date on which the resource content was last reviewed. Review happens periodically after
   * approval but does not change the original approval date.
   *
   * If specified, this date follows the original approval date.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val lastReviewDate: Date? = null,
  /**
   * The period during which the measure content was or is planned to be in active use.
   *
   * The effective period for a measure determines when the content is applicable for usage and is
   * independent of publication and review dates. For example, a measure intended to be used for the
   * year 2016 might be published in 2015.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val effectivePeriod: Period? = null,
  /**
   * The frequency that this measure should be reported, usually specified by the program it is
   * being submitted to.
   *
   * Note that reporting frequency is often specified by the expectations of a quality program or
   * initiative that is making use of the measure, rather than on the measure directly.
   */
  public val reportingFrequency: Quantity? = null,
  /**
   * Descriptive topics related to the content of the measure. Topics provide a high-level
   * categorization grouping types of measures that can be useful for filtering and searching.
   */
  public val topic: List<CodeableConcept> = listOf(),
  /**
   * An individual or organization primarily involved in the creation and maintenance of the
   * content.
   */
  public val author: List<ContactDetail> = listOf(),
  /** An individual or organization primarily responsible for internal coherence of the content. */
  public val editor: List<ContactDetail> = listOf(),
  /**
   * An individual or organization asserted by the publisher to be primarily responsible for review
   * of some aspect of the content.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val reviewer: List<ContactDetail> = listOf(),
  /**
   * An individual or organization asserted by the publisher to be responsible for officially
   * endorsing the content for use in some setting.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val endorser: List<ContactDetail> = listOf(),
  /**
   * Related artifacts such as additional documentation, justification, or bibliographic references.
   *
   * Each related artifact is either an attachment, or a reference to another resource, but not
   * both. In addition, the successor or predecessor of a Measure SHOULD be a Measure, and
   * dependencies and components of a Measure SHOULD reference a resource.
   */
  public val relatedArtifact: List<RelatedArtifact> = listOf(),
  /** A reference to a Library resource containing the formal logic used by the measure. */
  public val library: List<Canonical> = listOf(),
  /**
   * Notices and disclaimers regarding the use of the measure or related to intellectual property
   * (such as code systems) referenced by the measure.
   */
  public val disclaimer: Markdown? = null,
  /**
   * A description of the risk adjustment factors that may impact the resulting score for the
   * measure and how they may be accounted for when computing and reporting measure results.
   *
   * Describes the method of adjusting for clinical severity and conditions present at the start of
   * care that can influence patient outcomes for making valid comparisons of outcome measures
   * across providers. Indicates whether a measure is subject to the statistical process for
   * reducing, removing, or clarifying the influences of confounding factors to allow for more
   * useful comparisons.
   */
  public val riskAdjustment: Markdown? = null,
  /**
   * Describes how to combine the information calculated, based on logic in each of several
   * populations, into one summarized result.
   *
   * The measure rate for an organization or clinician is based upon the entities’ aggregate data
   * and summarizes the performance of the entity over a given time period (e.g., monthly,
   * quarterly, yearly). The aggregated data are derived from the results of a specific measure
   * algorithm and, if appropriate, the application of specific risk adjustment models. Can also be
   * used to describe how to risk adjust the data based on supplemental data elements described in
   * the eMeasure (e.g., pneumonia hospital measures antibiotic selection in the ICU versus non-ICU
   * and then the roll-up of the two). This could be applied to aggregated cohort measure
   * definitions (e.g., CDC's aggregate reporting for TB at the state level).
   */
  public val rateAggregation: Markdown? = null,
  /**
   * Provides a detailed justification of the need for the measure including statements pertaining
   * to importance criterion: impact, gap in care, and evidence.
   */
  public val rationale: Markdown? = null,
  /**
   * Provides a summary of relevant clinical guidelines or other clinical recommendations supporting
   * the measure.
   */
  public val clinicalRecommendationStatement: Markdown? = null,
  /** Provides a description of an individual term used within the measure. */
  public val term: List<Term> = listOf(),
  /** A group of population criteria for the measure. */
  public val group: List<Group> = listOf(),
  /**
   * The supplemental data criteria for the measure report, specified as either the name of a valid
   * CQL expression within a referenced library, or a valid FHIR Resource Path.
   *
   * Note that supplemental data are reported as resources for each patient and referenced in the
   * supplementalData element of the MeasureReport. If the supplementalData expression results in a
   * value other than a resource, it is reported using an Observation resource, typically contained
   * in the resulting MeasureReport. See the MeasureReport resource and the Quality Reporting topic
   * for more information.
   */
  public val supplementalData: List<SupplementalData> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder = Builder(status)
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.url = url?.toBuilder()
    builder.identifier = identifier.toBuilderList()
    builder.version = version?.toBuilder()
    builder.versionAlgorithm = versionAlgorithm
    builder.name = name?.toBuilder()
    builder.title = title?.toBuilder()
    builder.subtitle = subtitle?.toBuilder()
    builder.experimental = experimental?.toBuilder()
    builder.subject = subject
    builder.date = date?.toBuilder()
    builder.publisher = publisher?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.description = description?.toBuilder()
    builder.useContext = useContext.toBuilderList()
    builder.jurisdiction = jurisdiction.toBuilderList()
    builder.purpose = purpose?.toBuilder()
    builder.usage = usage?.toBuilder()
    builder.copyright = copyright?.toBuilder()
    builder.copyrightLabel = copyrightLabel?.toBuilder()
    builder.approvalDate = approvalDate?.toBuilder()
    builder.lastReviewDate = lastReviewDate?.toBuilder()
    builder.effectivePeriod = effectivePeriod?.toBuilder()
    builder.reportingFrequency = reportingFrequency?.toBuilder()
    builder.topic = topic.toBuilderList()
    builder.author = author.toBuilderList()
    builder.editor = editor.toBuilderList()
    builder.reviewer = reviewer.toBuilderList()
    builder.endorser = endorser.toBuilderList()
    builder.relatedArtifact = relatedArtifact.toBuilderList()
    builder.library = library.toBuilderList()
    builder.disclaimer = disclaimer?.toBuilder()
    builder.riskAdjustment = riskAdjustment?.toBuilder()
    builder.rateAggregation = rateAggregation?.toBuilder()
    builder.rationale = rationale?.toBuilder()
    builder.clinicalRecommendationStatement = clinicalRecommendationStatement?.toBuilder()
    builder.term = term.toBuilderList()
    builder.group = group.toBuilderList()
    builder.supplementalData = supplementalData.toBuilderList()
    return builder
  }

  /** Provides a description of an individual term used within the measure. */
  @Serializable(with = MeasureTermSerializer::class)
  public data class Term(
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
    /** A codeable representation of the defined term. */
    public val code: CodeableConcept? = null,
    /** Provides a definition for the term as used within the measure. */
    public val definition: Markdown? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.code = code?.toBuilder()
      builder.definition = definition?.toBuilder()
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

      /** A codeable representation of the defined term. */
      public var code: CodeableConcept.Builder? = null

      /** Provides a definition for the term as used within the measure. */
      public var definition: Markdown.Builder? = null

      override fun build(): Term =
        Term(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code?.build(),
          definition = definition?.build(),
        )
    }
  }

  /** A group of population criteria for the measure. */
  @Serializable(with = MeasureGroupSerializer::class)
  public data class Group(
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
     * An identifier that is unique within the Measure allowing linkage to the equivalent item in a
     * MeasureReport resource.
     *
     * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have any
     * meaning. GUIDs or sequential numbers are appropriate here.
     *
     * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds being
     * valid XHTML element IDs, and should not directly embed them as such
     */
    public val linkId: String? = null,
    /** Indicates the title for the group. */
    public val title: String? = null,
    /**
     * Indicates a meaning for the group. This can be as simple as a unique identifier, or it can
     * establish meaning in a broader context by drawing from a terminology, allowing groups to be
     * correlated across measures.
     */
    public val code: CodeableConcept? = null,
    /** The human readable description of this population group. */
    public val description: Markdown? = null,
    /**
     * Indicates whether the measure is used to examine a process, an outcome over time, a
     * patient-reported outcome, or a structure measure such as utilization.
     */
    public val type: List<CodeableConcept> = listOf(),
    /**
     * The intended subjects for the measure. If this element is not provided, there is no subject
     * context (i.e. population criteria are evaluated from the perspective of the entire system,
     * rather than from the perspective of a particular subject).
     *
     * The subject of the measure is critical in interpreting the criteria definitions, as the logic
     * in the measures is evaluated with respect to a particular subject. This corresponds roughly
     * to the notion of a Compartment in that it limits what content is available based on its
     * relationship to the subject. In CQL, this corresponds to the context declaration. If the
     * subject is specified as a reference to a Group, it must be a definitional group.
     */
    public val subject: Subject? = null,
    /**
     * The population basis specifies the type of elements in the population. For a subject-based
     * measure, this is boolean (because the subject and the population basis are the same, and the
     * population criteria define yes/no values for each individual in the population). For measures
     * that have a population basis that is different than the subject, this element specifies the
     * type of the population basis. For example, an encounter-based measure has a subject of
     * Patient and a population basis of Encounter, and the population criteria all return lists of
     * Encounters.
     */
    public val basis: Enumeration<FHIRTypes>? = null,
    /**
     * Specifies population basis requirements (i.e. what constitutes a case, or what is being
     * counted) as a DataRequirement. If multiple basisRequirements are specified, criteria
     * expressions may return data that satisfies ANY basisRequirement. A data element satisfies a
     * basisRequirement if the instance `is` of the type, conforms to ALL the specified profiles,
     * and matches ALL the codeFilters. basisRequirements SHALL specify type, MAY specify profile
     * and codeFilter, and SHALL NOT specify dateFilter, valueFilter, limit, or sort. If basis is
     * specified, any basisRequirement SHALL be consistent with the specified basis (i.e. the type
     * of each basisRequirement SHALL be the same type as, or a subtype of the basis type).
     */
    public val basisRequirement: List<DataRequirement> = listOf(),
    /**
     * Indicates how the calculation is performed for the measure, including proportion, ratio,
     * continuous-variable, and cohort. The value set is extensible, allowing additional measure
     * scoring types to be represented.
     */
    public val scoring: CodeableConcept? = null,
    /**
     * Defines the expected units of measure for the measure score. This element SHOULD be specified
     * as a UCUM unit.
     *
     * When this element is specified, implementations are expected to report measure scores in the
     * specified units. Note that this may involve unit conversion if the expected units are
     * different than the units of the resulting score calculation. In this case, unit conversions
     * SHALL be performed according to the unit conversion semantics specified by UCUM.
     */
    public val scoringUnit: CodeableConcept? = null,
    /**
     * When the score is a decimal value this should be used to specify the expected minimum number
     * of digits after the decimal point to use for the precision of the value. When a scoringUnit
     * is also specified, this value is the expected minimum number of digits after the decimal
     * point when the score is expressed in the units specified.
     */
    public val scoringPrecision: PositiveInt? = null,
    /**
     * If this is a composite measure, the scoring method used to combine the component measures to
     * determine the composite score.
     */
    public val compositeScoring: CodeableConcept? = null,
    /** If this is a composite measure, a component of the composite. */
    public val component: List<Component> = listOf(),
    /**
     * Describes how to combine the information calculated, based on logic in each of several
     * populations, into one summarized result.
     *
     * The measure rate for an organization or clinician is based upon the entities' aggregate data
     * and summarizes the performance of the entity over a given time period (e.g., monthly,
     * quarterly, yearly). The aggregated data are derived from the results of a specific measure
     * algorithm and, if appropriate, the application of specific risk adjustment models. Can also
     * be used to describe how to risk adjust the data based on supplemental data elements described
     * in the eMeasure (e.g., pneumonia hospital measures antibiotic selection in the ICU versus
     * non-ICU and then the roll-up of the two). This could be applied to aggregated cohort measure
     * definitions (e.g., CDC's aggregate reporting for TB at the state level).
     */
    public val rateAggregation: Markdown? = null,
    /**
     * Information on whether an increase or decrease in score is the preferred result (e.g., a
     * higher score indicates better quality OR a lower score indicates better quality OR quality is
     * within a range). Exercise caution when using any values besides increase or decrease for
     * improvementNotation.
     */
    public val improvementNotation: CodeableConcept? = null,
    /**
     * Narrative text to explain the improvement notation and how to interpret it.
     *
     * This element allows explanation to the improvementNotation be provided. In some cases,
     * additional guidance is required to clearly communicate measure intent around improvement
     * notation. For example, a measure looking at Ceasarean-section births may have an improvement
     * notation of “decrease”, but it is critical to be able to communicate that a measure score of
     * 0 is not the intent.
     */
    public val improvementNotationGuidance: Markdown? = null,
    /** A reference to a Library resource containing the formal logic used by the measure group. */
    public val library: List<Canonical> = listOf(),
    /** A population criteria for the measure. */
    public val population: List<Population> = listOf(),
    /**
     * A stratifier for the measure, specified as either a criteria expression, or a set of
     * components that define value-based stratifier expressions.
     */
    public val stratifier: List<Stratifier> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.linkId = linkId?.toBuilder()
      builder.title = title?.toBuilder()
      builder.code = code?.toBuilder()
      builder.description = description?.toBuilder()
      builder.type = type.toBuilderList()
      builder.subject = subject
      builder.basis = basis
      builder.basisRequirement = basisRequirement.toBuilderList()
      builder.scoring = scoring?.toBuilder()
      builder.scoringUnit = scoringUnit?.toBuilder()
      builder.scoringPrecision = scoringPrecision?.toBuilder()
      builder.compositeScoring = compositeScoring?.toBuilder()
      builder.component = component.toBuilderList()
      builder.rateAggregation = rateAggregation?.toBuilder()
      builder.improvementNotation = improvementNotation?.toBuilder()
      builder.improvementNotationGuidance = improvementNotationGuidance?.toBuilder()
      builder.library = library.toBuilderList()
      builder.population = population.toBuilderList()
      builder.stratifier = stratifier.toBuilderList()
      return builder
    }

    /** If this is a composite measure, a component of the composite. */
    @Serializable(with = MeasureGroupComponentSerializer::class)
    public data class Component(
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
      /** The measure that contains the definition of the component calculation. */
      public val measure: Canonical? = null,
      /**
       * Specifies the id of a particular group within the measure referenced by the related
       * artifact resource.
       *
       * When referencing a component of a composite measure, if the referenced measure contains
       * multiple rates, this element specifies which particular rate is to be used as the
       * component.
       */
      public val groupId: String? = null,
      /**
       * What is the weight of the contribution of this measure to the overall score.
       *
       * When computing weighted composite measures, the weight of each contribution must be
       * specified.
       */
      public val weight: Decimal? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.measure = measure?.toBuilder()
        builder.groupId = groupId?.toBuilder()
        builder.weight = weight?.toBuilder()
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

        /** The measure that contains the definition of the component calculation. */
        public var measure: Canonical.Builder? = null

        /**
         * Specifies the id of a particular group within the measure referenced by the related
         * artifact resource.
         *
         * When referencing a component of a composite measure, if the referenced measure contains
         * multiple rates, this element specifies which particular rate is to be used as the
         * component.
         */
        public var groupId: String.Builder? = null

        /**
         * What is the weight of the contribution of this measure to the overall score.
         *
         * When computing weighted composite measures, the weight of each contribution must be
         * specified.
         */
        public var weight: Decimal.Builder? = null

        override fun build(): Component =
          Component(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            measure = measure?.build(),
            groupId = groupId?.build(),
            weight = weight?.build(),
          )
      }
    }

    /** A population criteria for the measure. */
    @Serializable(with = MeasureGroupPopulationSerializer::class)
    public data class Population(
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
       * An identifier that is unique within the Measure allowing linkage to the equivalent
       * population in a MeasureReport resource.
       *
       * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have any
       * meaning. GUIDs or sequential numbers are appropriate here.
       *
       * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
       * being valid XHTML element IDs, and should not directly embed them as such
       */
      public val linkId: String? = null,
      /** Indicates the title for the group's population. */
      public val title: String? = null,
      /** The type of population criteria. */
      public val code: CodeableConcept? = null,
      /** The human readable description of this population criteria. */
      public val description: Markdown? = null,
      /**
       * An expression that specifies the criteria for the population, typically the name of an
       * expression in a library.
       *
       * In the case of a continuous-variable or ratio measure, this may be the name of a function
       * that calculates the value of the individual observation for each patient or event in the
       * population. For these types of measures, individual observations are reported as
       * observation resources included in the evaluatedResources bundle for each patient. See the
       * MeasureReport resource or the Quality Reporting topic for more information. As with any
       * expression-valued element, the cqf-alternativeExpression extension may be used to provide
       * an expression in an alternate language.
       */
      public val criteria: Expression? = null,
      /**
       * A Group resource that defines this population as a set of characteristics.
       *
       * Note that this approach can only be used for measures where the basis is of the same type
       * as the populations (e.g. a Patient-based measure, rather than an Encounter-based measure).
       * In addition, the referenced Group resource SHALL be a definitional (as opposed to an
       * actual) group.
       */
      public val groupDefinition: Reference? = null,
      /**
       * The id of a population element in this measure that provides the input for this population
       * criteria. In most cases, the scoring structure of the measure implies specific
       * relationships (e.g. the Numerator uses the Denominator as the source in a proportion
       * scoring). In some cases, however, multiple possible choices exist and must be resolved
       * explicitly. For example in a ratio measure with multiple initial populations, the
       * denominator must specify which population should be used as the starting point.
       */
      public val inputPopulationId: String? = null,
      /**
       * Specifies which method should be used to aggregate measure observation values. For most
       * scoring types, this is implied by scoring (e.g. a proportion measure counts members of the
       * populations). For continuous variables, however, this information must be specified to
       * ensure correct calculation.
       */
      public val aggregateMethod: CodeableConcept? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.linkId = linkId?.toBuilder()
        builder.title = title?.toBuilder()
        builder.code = code?.toBuilder()
        builder.description = description?.toBuilder()
        builder.criteria = criteria?.toBuilder()
        builder.groupDefinition = groupDefinition?.toBuilder()
        builder.inputPopulationId = inputPopulationId?.toBuilder()
        builder.aggregateMethod = aggregateMethod?.toBuilder()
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
         * An identifier that is unique within the Measure allowing linkage to the equivalent
         * population in a MeasureReport resource.
         *
         * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have
         * any meaning. GUIDs or sequential numbers are appropriate here.
         *
         * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
         * being valid XHTML element IDs, and should not directly embed them as such
         */
        public var linkId: String.Builder? = null

        /** Indicates the title for the group's population. */
        public var title: String.Builder? = null

        /** The type of population criteria. */
        public var code: CodeableConcept.Builder? = null

        /** The human readable description of this population criteria. */
        public var description: Markdown.Builder? = null

        /**
         * An expression that specifies the criteria for the population, typically the name of an
         * expression in a library.
         *
         * In the case of a continuous-variable or ratio measure, this may be the name of a function
         * that calculates the value of the individual observation for each patient or event in the
         * population. For these types of measures, individual observations are reported as
         * observation resources included in the evaluatedResources bundle for each patient. See the
         * MeasureReport resource or the Quality Reporting topic for more information. As with any
         * expression-valued element, the cqf-alternativeExpression extension may be used to provide
         * an expression in an alternate language.
         */
        public var criteria: Expression.Builder? = null

        /**
         * A Group resource that defines this population as a set of characteristics.
         *
         * Note that this approach can only be used for measures where the basis is of the same type
         * as the populations (e.g. a Patient-based measure, rather than an Encounter-based
         * measure). In addition, the referenced Group resource SHALL be a definitional (as opposed
         * to an actual) group.
         */
        public var groupDefinition: Reference.Builder? = null

        /**
         * The id of a population element in this measure that provides the input for this
         * population criteria. In most cases, the scoring structure of the measure implies specific
         * relationships (e.g. the Numerator uses the Denominator as the source in a proportion
         * scoring). In some cases, however, multiple possible choices exist and must be resolved
         * explicitly. For example in a ratio measure with multiple initial populations, the
         * denominator must specify which population should be used as the starting point.
         */
        public var inputPopulationId: String.Builder? = null

        /**
         * Specifies which method should be used to aggregate measure observation values. For most
         * scoring types, this is implied by scoring (e.g. a proportion measure counts members of
         * the populations). For continuous variables, however, this information must be specified
         * to ensure correct calculation.
         */
        public var aggregateMethod: CodeableConcept.Builder? = null

        override fun build(): Population =
          Population(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            linkId = linkId?.build(),
            title = title?.build(),
            code = code?.build(),
            description = description?.build(),
            criteria = criteria?.build(),
            groupDefinition = groupDefinition?.build(),
            inputPopulationId = inputPopulationId?.build(),
            aggregateMethod = aggregateMethod?.build(),
          )
      }
    }

    /**
     * A stratifier for the measure, specified as either a criteria expression, or a set of
     * components that define value-based stratifier expressions.
     */
    @Serializable(with = MeasureGroupStratifierSerializer::class)
    public data class Stratifier(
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
       * An identifier that is unique within the Measure allowing linkage to the equivalent item in
       * a MeasureReport resource.
       *
       * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have any
       * meaning. GUIDs or sequential numbers are appropriate here.
       *
       * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
       * being valid XHTML element IDs, and should not directly embed them as such
       */
      public val linkId: String? = null,
      /** Indicates the title for the stratifier of the group. */
      public val title: String? = null,
      /**
       * Indicates a meaning for the stratifier. This can be as simple as a unique identifier, or it
       * can establish meaning in a broader context by drawing from a terminology, allowing
       * stratifiers to be correlated across measures.
       */
      public val code: CodeableConcept? = null,
      /** The human readable description of this stratifier criteria. */
      public val description: Markdown? = null,
      /**
       * An expression that specifies a criteria-based stratifier for the measure. This is typically
       * the name of an expression defined within a referenced library, and SHALL use the same basis
       * as other population criteria for the population group.
       *
       * As with any expression-valued element, the cqf-alternativeExpression extension may be used
       * to provide an expression in an alternate language.
       */
      public val criteria: Expression? = null,
      /**
       * A Group resource that defines this population as a set of characteristics.
       *
       * Note that this approach can only be used for measures where the basis is of the same type
       * as the populations (e.g. a Patient-based measure, rather than an Encounter-based measure).
       * In addition, the referenced Group SHALL be a definitional (as opposed to an actual) group.
       * As with any expression-valued element, the cqf-alternativeExpression extension may be used
       * to provide an expression in an alternate language.
       */
      public val groupDefinition: Reference? = null,
      /**
       * A component of a value-based stratifier for the measure report, specified as either the
       * name of a valid CQL expression defined within a referenced library or a valid FHIR Resource
       * Path.
       *
       * Stratifiers are defined either as a single criteria, or as a set of component criteria.
       */
      public val component: List<Component> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.linkId = linkId?.toBuilder()
        builder.title = title?.toBuilder()
        builder.code = code?.toBuilder()
        builder.description = description?.toBuilder()
        builder.criteria = criteria?.toBuilder()
        builder.groupDefinition = groupDefinition?.toBuilder()
        builder.component = component.toBuilderList()
        return builder
      }

      /**
       * A component of a value-based stratifier for the measure report, specified as either the
       * name of a valid CQL expression defined within a referenced library or a valid FHIR Resource
       * Path.
       */
      @Serializable(with = MeasureGroupStratifierComponentSerializer::class)
      public data class Component(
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
         * An identifier that is unique within the Measure allowing linkage to the equivalent item
         * in a MeasureReport resource.
         *
         * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have
         * any meaning. GUIDs or sequential numbers are appropriate here.
         *
         * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
         * being valid XHTML element IDs, and should not directly embed them as such
         */
        public val linkId: String? = null,
        /**
         * Indicates a meaning for the stratifier component. This can be as simple as a unique
         * identifier, or it can establish meaning in a broader context by drawing from a
         * terminology, allowing stratifiers to be correlated across measures.
         */
        public val code: CodeableConcept? = null,
        /** The human readable description of this stratifier criteria component. */
        public val description: Markdown? = null,
        /**
         * An expression that returns the value of this component of the stratifier for a member of
         * the population. This is typically the name of an expression defined within a referenced
         * library, but it may also be a path to a stratifier element, evaluated from the
         * perspective of the measure subject. If this is a non-subject-based measure, the
         * expression may be a reference to a function that takes an argument of the type of the
         * measure basis, allowing the stratifier value to be determined for each member of the
         * population. Criteria-based stratifiers allow for inclusion in multiple strata (i.e.
         * strata are not mutually exclusive). When a value-based criterium returns multiple values,
         * each value separately indicates inclusion in a stratrum and does NOT indicate a new
         * stratum that is a combination of the values.
         *
         * As with any expression-valued element, the cqf-alternativeExpression extension may be
         * used to provide an expression in an alternate language.
         */
        public val criteria: Expression? = null,
        /**
         * A Group resource that defines this population as a set of characteristics.
         *
         * Note that this approach can only be used for measures where the basis is of the same type
         * as the populations (e.g. a Patient-based measure, rather than an Encounter-based
         * measure). In addition, the referenced Group SHALL be a definitional (as opposed to an
         * actual) group. As with any expression-valued element, the cqf-alternativeExpression
         * extension may be used to provide an expression in an alternate language.
         */
        public val groupDefinition: Reference? = null,
        /**
         * A value set defining the set of possible values for stratum in this stratifier. If
         * criteria and valueSet are both present, they SHALL be consistent (i.e. criteria
         * expressions SHALL produce stratum values that are codes in the value set referenced by
         * this element). Note that this MAY be strictly at the code level (e.g. an Age Range code
         * that is just the string value `01Y--05Y` with the system ignored).
         *
         * This element may be used to define a stratifier rather than requiring the stratifier be
         * defined with logic. For example, a measure may reference a value set defining possible
         * age ranges, rather than (and potentially in addition to) embedding the calculation of the
         * age ranges into measure logic. See the MeasureStratifierAgeRangeExample value set for an
         * example.
         */
        public val valueSet: Canonical? = null,
        /**
         * Indicates what units, if any, stratifier values are expected to be expressed in. This
         * element SHOULD be specified in UCUM units or calendar units.
         *
         * This element may be used to define the expected units of stratum values, when that
         * information cannot be inferred from the calculation logic directly.
         */
        public val unit: String? = null,
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.linkId = linkId?.toBuilder()
          builder.code = code?.toBuilder()
          builder.description = description?.toBuilder()
          builder.criteria = criteria?.toBuilder()
          builder.groupDefinition = groupDefinition?.toBuilder()
          builder.valueSet = valueSet?.toBuilder()
          builder.unit = unit?.toBuilder()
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
           * An identifier that is unique within the Measure allowing linkage to the equivalent item
           * in a MeasureReport resource.
           *
           * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have
           * any meaning. GUIDs or sequential numbers are appropriate here.
           *
           * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
           * being valid XHTML element IDs, and should not directly embed them as such
           */
          public var linkId: String.Builder? = null

          /**
           * Indicates a meaning for the stratifier component. This can be as simple as a unique
           * identifier, or it can establish meaning in a broader context by drawing from a
           * terminology, allowing stratifiers to be correlated across measures.
           */
          public var code: CodeableConcept.Builder? = null

          /** The human readable description of this stratifier criteria component. */
          public var description: Markdown.Builder? = null

          /**
           * An expression that returns the value of this component of the stratifier for a member
           * of the population. This is typically the name of an expression defined within a
           * referenced library, but it may also be a path to a stratifier element, evaluated from
           * the perspective of the measure subject. If this is a non-subject-based measure, the
           * expression may be a reference to a function that takes an argument of the type of the
           * measure basis, allowing the stratifier value to be determined for each member of the
           * population. Criteria-based stratifiers allow for inclusion in multiple strata (i.e.
           * strata are not mutually exclusive). When a value-based criterium returns multiple
           * values, each value separately indicates inclusion in a stratrum and does NOT indicate a
           * new stratum that is a combination of the values.
           *
           * As with any expression-valued element, the cqf-alternativeExpression extension may be
           * used to provide an expression in an alternate language.
           */
          public var criteria: Expression.Builder? = null

          /**
           * A Group resource that defines this population as a set of characteristics.
           *
           * Note that this approach can only be used for measures where the basis is of the same
           * type as the populations (e.g. a Patient-based measure, rather than an Encounter-based
           * measure). In addition, the referenced Group SHALL be a definitional (as opposed to an
           * actual) group. As with any expression-valued element, the cqf-alternativeExpression
           * extension may be used to provide an expression in an alternate language.
           */
          public var groupDefinition: Reference.Builder? = null

          /**
           * A value set defining the set of possible values for stratum in this stratifier. If
           * criteria and valueSet are both present, they SHALL be consistent (i.e. criteria
           * expressions SHALL produce stratum values that are codes in the value set referenced by
           * this element). Note that this MAY be strictly at the code level (e.g. an Age Range code
           * that is just the string value `01Y--05Y` with the system ignored).
           *
           * This element may be used to define a stratifier rather than requiring the stratifier be
           * defined with logic. For example, a measure may reference a value set defining possible
           * age ranges, rather than (and potentially in addition to) embedding the calculation of
           * the age ranges into measure logic. See the MeasureStratifierAgeRangeExample value set
           * for an example.
           */
          public var valueSet: Canonical.Builder? = null

          /**
           * Indicates what units, if any, stratifier values are expected to be expressed in. This
           * element SHOULD be specified in UCUM units or calendar units.
           *
           * This element may be used to define the expected units of stratum values, when that
           * information cannot be inferred from the calculation logic directly.
           */
          public var unit: String.Builder? = null

          override fun build(): Component =
            Component(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              linkId = linkId?.build(),
              code = code?.build(),
              description = description?.build(),
              criteria = criteria?.build(),
              groupDefinition = groupDefinition?.build(),
              valueSet = valueSet?.build(),
              unit = unit?.build(),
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
         * An identifier that is unique within the Measure allowing linkage to the equivalent item
         * in a MeasureReport resource.
         *
         * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have
         * any meaning. GUIDs or sequential numbers are appropriate here.
         *
         * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
         * being valid XHTML element IDs, and should not directly embed them as such
         */
        public var linkId: String.Builder? = null

        /** Indicates the title for the stratifier of the group. */
        public var title: String.Builder? = null

        /**
         * Indicates a meaning for the stratifier. This can be as simple as a unique identifier, or
         * it can establish meaning in a broader context by drawing from a terminology, allowing
         * stratifiers to be correlated across measures.
         */
        public var code: CodeableConcept.Builder? = null

        /** The human readable description of this stratifier criteria. */
        public var description: Markdown.Builder? = null

        /**
         * An expression that specifies a criteria-based stratifier for the measure. This is
         * typically the name of an expression defined within a referenced library, and SHALL use
         * the same basis as other population criteria for the population group.
         *
         * As with any expression-valued element, the cqf-alternativeExpression extension may be
         * used to provide an expression in an alternate language.
         */
        public var criteria: Expression.Builder? = null

        /**
         * A Group resource that defines this population as a set of characteristics.
         *
         * Note that this approach can only be used for measures where the basis is of the same type
         * as the populations (e.g. a Patient-based measure, rather than an Encounter-based
         * measure). In addition, the referenced Group SHALL be a definitional (as opposed to an
         * actual) group. As with any expression-valued element, the cqf-alternativeExpression
         * extension may be used to provide an expression in an alternate language.
         */
        public var groupDefinition: Reference.Builder? = null

        /**
         * A component of a value-based stratifier for the measure report, specified as either the
         * name of a valid CQL expression defined within a referenced library or a valid FHIR
         * Resource Path.
         *
         * Stratifiers are defined either as a single criteria, or as a set of component criteria.
         */
        public var component: MutableList<Component.Builder> = mutableListOf()

        override fun build(): Stratifier =
          Stratifier(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            linkId = linkId?.build(),
            title = title?.build(),
            code = code?.build(),
            description = description?.build(),
            criteria = criteria?.build(),
            groupDefinition = groupDefinition?.build(),
            component = component.buildList(),
          )
      }
    }

    public sealed interface Subject : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asReference(): Reference? = this as? Reference

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Subject

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Subject

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Subject? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (referenceValue != null) return Reference(referenceValue)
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
       * An identifier that is unique within the Measure allowing linkage to the equivalent item in
       * a MeasureReport resource.
       *
       * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have any
       * meaning. GUIDs or sequential numbers are appropriate here.
       *
       * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
       * being valid XHTML element IDs, and should not directly embed them as such
       */
      public var linkId: String.Builder? = null

      /** Indicates the title for the group. */
      public var title: String.Builder? = null

      /**
       * Indicates a meaning for the group. This can be as simple as a unique identifier, or it can
       * establish meaning in a broader context by drawing from a terminology, allowing groups to be
       * correlated across measures.
       */
      public var code: CodeableConcept.Builder? = null

      /** The human readable description of this population group. */
      public var description: Markdown.Builder? = null

      /**
       * Indicates whether the measure is used to examine a process, an outcome over time, a
       * patient-reported outcome, or a structure measure such as utilization.
       */
      public var type: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * The intended subjects for the measure. If this element is not provided, there is no subject
       * context (i.e. population criteria are evaluated from the perspective of the entire system,
       * rather than from the perspective of a particular subject).
       *
       * The subject of the measure is critical in interpreting the criteria definitions, as the
       * logic in the measures is evaluated with respect to a particular subject. This corresponds
       * roughly to the notion of a Compartment in that it limits what content is available based on
       * its relationship to the subject. In CQL, this corresponds to the context declaration. If
       * the subject is specified as a reference to a Group, it must be a definitional group.
       */
      public var subject: Subject? = null

      /**
       * The population basis specifies the type of elements in the population. For a subject-based
       * measure, this is boolean (because the subject and the population basis are the same, and
       * the population criteria define yes/no values for each individual in the population). For
       * measures that have a population basis that is different than the subject, this element
       * specifies the type of the population basis. For example, an encounter-based measure has a
       * subject of Patient and a population basis of Encounter, and the population criteria all
       * return lists of Encounters.
       */
      public var basis: Enumeration<FHIRTypes>? = null

      /**
       * Specifies population basis requirements (i.e. what constitutes a case, or what is being
       * counted) as a DataRequirement. If multiple basisRequirements are specified, criteria
       * expressions may return data that satisfies ANY basisRequirement. A data element satisfies a
       * basisRequirement if the instance `is` of the type, conforms to ALL the specified profiles,
       * and matches ALL the codeFilters. basisRequirements SHALL specify type, MAY specify profile
       * and codeFilter, and SHALL NOT specify dateFilter, valueFilter, limit, or sort. If basis is
       * specified, any basisRequirement SHALL be consistent with the specified basis (i.e. the type
       * of each basisRequirement SHALL be the same type as, or a subtype of the basis type).
       */
      public var basisRequirement: MutableList<DataRequirement.Builder> = mutableListOf()

      /**
       * Indicates how the calculation is performed for the measure, including proportion, ratio,
       * continuous-variable, and cohort. The value set is extensible, allowing additional measure
       * scoring types to be represented.
       */
      public var scoring: CodeableConcept.Builder? = null

      /**
       * Defines the expected units of measure for the measure score. This element SHOULD be
       * specified as a UCUM unit.
       *
       * When this element is specified, implementations are expected to report measure scores in
       * the specified units. Note that this may involve unit conversion if the expected units are
       * different than the units of the resulting score calculation. In this case, unit conversions
       * SHALL be performed according to the unit conversion semantics specified by UCUM.
       */
      public var scoringUnit: CodeableConcept.Builder? = null

      /**
       * When the score is a decimal value this should be used to specify the expected minimum
       * number of digits after the decimal point to use for the precision of the value. When a
       * scoringUnit is also specified, this value is the expected minimum number of digits after
       * the decimal point when the score is expressed in the units specified.
       */
      public var scoringPrecision: PositiveInt.Builder? = null

      /**
       * If this is a composite measure, the scoring method used to combine the component measures
       * to determine the composite score.
       */
      public var compositeScoring: CodeableConcept.Builder? = null

      /** If this is a composite measure, a component of the composite. */
      public var component: MutableList<Component.Builder> = mutableListOf()

      /**
       * Describes how to combine the information calculated, based on logic in each of several
       * populations, into one summarized result.
       *
       * The measure rate for an organization or clinician is based upon the entities' aggregate
       * data and summarizes the performance of the entity over a given time period (e.g., monthly,
       * quarterly, yearly). The aggregated data are derived from the results of a specific measure
       * algorithm and, if appropriate, the application of specific risk adjustment models. Can also
       * be used to describe how to risk adjust the data based on supplemental data elements
       * described in the eMeasure (e.g., pneumonia hospital measures antibiotic selection in the
       * ICU versus non-ICU and then the roll-up of the two). This could be applied to aggregated
       * cohort measure definitions (e.g., CDC's aggregate reporting for TB at the state level).
       */
      public var rateAggregation: Markdown.Builder? = null

      /**
       * Information on whether an increase or decrease in score is the preferred result (e.g., a
       * higher score indicates better quality OR a lower score indicates better quality OR quality
       * is within a range). Exercise caution when using any values besides increase or decrease for
       * improvementNotation.
       */
      public var improvementNotation: CodeableConcept.Builder? = null

      /**
       * Narrative text to explain the improvement notation and how to interpret it.
       *
       * This element allows explanation to the improvementNotation be provided. In some cases,
       * additional guidance is required to clearly communicate measure intent around improvement
       * notation. For example, a measure looking at Ceasarean-section births may have an
       * improvement notation of “decrease”, but it is critical to be able to communicate that a
       * measure score of 0 is not the intent.
       */
      public var improvementNotationGuidance: Markdown.Builder? = null

      /**
       * A reference to a Library resource containing the formal logic used by the measure group.
       */
      public var library: MutableList<Canonical.Builder> = mutableListOf()

      /** A population criteria for the measure. */
      public var population: MutableList<Population.Builder> = mutableListOf()

      /**
       * A stratifier for the measure, specified as either a criteria expression, or a set of
       * components that define value-based stratifier expressions.
       */
      public var stratifier: MutableList<Stratifier.Builder> = mutableListOf()

      override fun build(): Group =
        Group(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          linkId = linkId?.build(),
          title = title?.build(),
          code = code?.build(),
          description = description?.build(),
          type = type.buildList(),
          subject = subject,
          basis = basis,
          basisRequirement = basisRequirement.buildList(),
          scoring = scoring?.build(),
          scoringUnit = scoringUnit?.build(),
          scoringPrecision = scoringPrecision?.build(),
          compositeScoring = compositeScoring?.build(),
          component = component.buildList(),
          rateAggregation = rateAggregation?.build(),
          improvementNotation = improvementNotation?.build(),
          improvementNotationGuidance = improvementNotationGuidance?.build(),
          library = library.buildList(),
          population = population.buildList(),
          stratifier = stratifier.buildList(),
        )
    }
  }

  /**
   * The supplemental data criteria for the measure report, specified as either the name of a valid
   * CQL expression within a referenced library, or a valid FHIR Resource Path.
   */
  @Serializable(with = MeasureSupplementalDataSerializer::class)
  public data class SupplementalData(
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
     * An identifier that is unique within the Measure allowing linkage to the equivalent item in a
     * MeasureReport resource.
     *
     * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have any
     * meaning. GUIDs or sequential numbers are appropriate here.
     *
     * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds being
     * valid XHTML element IDs, and should not directly embed them as such
     */
    public val linkId: String? = null,
    /**
     * Indicates a meaning for the supplemental data. This can be as simple as a unique identifier,
     * or it can establish meaning in a broader context by drawing from a terminology, allowing
     * supplemental data to be correlated across measures.
     */
    public val code: CodeableConcept? = null,
    /**
     * An indicator of the intended usage for the supplemental data element. Supplemental data
     * indicates the data is additional information requested to augment the measure information.
     * Risk adjustment factor indicates the data is additional information used to calculate risk
     * adjustment factors when applying a risk model to the measure calculation.
     */
    public val usage: List<CodeableConcept> = listOf(),
    /** The human readable description of this supplemental data. */
    public val description: Markdown? = null,
    /**
     * The criteria for the supplemental data. This is typically the name of a valid expression
     * defined within a referenced library, but it may also be a path to a specific data element.
     * The criteria defines the data to be returned for this element.
     *
     * As with any expression-valued element, the cqf-alternativeExpression extension may be used to
     * provide an expression in an alternate language.
     */
    public val criteria: Expression,
    /**
     * A value set defining the set of possible values for supplemental data in this element. If
     * criteria and valueSet are both present, they SHALL be consistent (i.e. criteria expressions
     * SHALL produce supplemental data values that are codes in the value set referenced by this
     * element). Note that this MAY be strictly at the code level (e.g. an Age Range code that is
     * just the string value `01Y--05Y` with the system ignored).
     *
     * This element may be used to define a supplemental data element rather than requiring the
     * element to be defined with logic. For example, a measure may reference a value set defining
     * possible age ranges, rather than (and potentially in addition to) embedding the calculation
     * of the age ranges into measure logic. See the MeasureStratifierAgeRangeExample value set for
     * an example.
     */
    public val valueSet: Canonical? = null,
    /**
     * Indicates what units, if any, supplemental data values are expected to be expressed in. This
     * element SHOULD be specified in UCUM units or calendar units.
     *
     * This element may be used to define the expected units of supplemental data values, when that
     * information cannot be inferred from the calculation logic directly.
     */
    public val unit: String? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(criteria.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.linkId = linkId?.toBuilder()
      builder.code = code?.toBuilder()
      builder.usage = usage.toBuilderList()
      builder.description = description?.toBuilder()
      builder.valueSet = valueSet?.toBuilder()
      builder.unit = unit?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * The criteria for the supplemental data. This is typically the name of a valid expression
       * defined within a referenced library, but it may also be a path to a specific data element.
       * The criteria defines the data to be returned for this element.
       *
       * As with any expression-valued element, the cqf-alternativeExpression extension may be used
       * to provide an expression in an alternate language.
       */
      public var criteria: Expression.Builder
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
       * An identifier that is unique within the Measure allowing linkage to the equivalent item in
       * a MeasureReport resource.
       *
       * This ''can'' be a meaningful identifier (e.g. a LOINC code) but is not intended to have any
       * meaning. GUIDs or sequential numbers are appropriate here.
       *
       * LinkIds can have whitespaces and slashes by design. Tooling should not rely on linkIds
       * being valid XHTML element IDs, and should not directly embed them as such
       */
      public var linkId: String.Builder? = null

      /**
       * Indicates a meaning for the supplemental data. This can be as simple as a unique
       * identifier, or it can establish meaning in a broader context by drawing from a terminology,
       * allowing supplemental data to be correlated across measures.
       */
      public var code: CodeableConcept.Builder? = null

      /**
       * An indicator of the intended usage for the supplemental data element. Supplemental data
       * indicates the data is additional information requested to augment the measure information.
       * Risk adjustment factor indicates the data is additional information used to calculate risk
       * adjustment factors when applying a risk model to the measure calculation.
       */
      public var usage: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The human readable description of this supplemental data. */
      public var description: Markdown.Builder? = null

      /**
       * A value set defining the set of possible values for supplemental data in this element. If
       * criteria and valueSet are both present, they SHALL be consistent (i.e. criteria expressions
       * SHALL produce supplemental data values that are codes in the value set referenced by this
       * element). Note that this MAY be strictly at the code level (e.g. an Age Range code that is
       * just the string value `01Y--05Y` with the system ignored).
       *
       * This element may be used to define a supplemental data element rather than requiring the
       * element to be defined with logic. For example, a measure may reference a value set defining
       * possible age ranges, rather than (and potentially in addition to) embedding the calculation
       * of the age ranges into measure logic. See the MeasureStratifierAgeRangeExample value set
       * for an example.
       */
      public var valueSet: Canonical.Builder? = null

      /**
       * Indicates what units, if any, supplemental data values are expected to be expressed in.
       * This element SHOULD be specified in UCUM units or calendar units.
       *
       * This element may be used to define the expected units of supplemental data values, when
       * that information cannot be inferred from the calculation logic directly.
       */
      public var unit: String.Builder? = null

      override fun build(): SupplementalData =
        SupplementalData(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          linkId = linkId?.build(),
          code = code?.build(),
          usage = usage.buildList(),
          description = description?.build(),
          criteria = criteria.build(),
          valueSet = valueSet?.build(),
          unit = unit?.build(),
        )
    }
  }

  public sealed interface VersionAlgorithm : FhirChoice {
    public fun asString(): String? = this as? String

    public fun asCoding(): Coding? = this as? Coding

    public data class String(override val `value`: dev.ohs.fhir.model.String) : VersionAlgorithm

    public data class Coding(override val `value`: dev.ohs.fhir.model.Coding) : VersionAlgorithm

    public companion object {
      internal fun from(
        stringValue: dev.ohs.fhir.model.String?,
        codingValue: dev.ohs.fhir.model.Coding?,
      ): VersionAlgorithm? {
        if (stringValue != null) return String(stringValue)
        if (codingValue != null) return Coding(codingValue)
        return null
      }
    }
  }

  public sealed interface Subject : FhirChoice {
    public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

    public fun asReference(): Reference? = this as? Reference

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      Subject

    public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Subject

    public companion object {
      internal fun from(
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        referenceValue: dev.ohs.fhir.model.Reference?,
      ): Subject? {
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        if (referenceValue != null) return Reference(referenceValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * The status of this measure. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of measures that are appropriate for use versus not.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var status: Enumeration<PublicationStatus>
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
     * An absolute URI that is used to identify this measure when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this measure is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the measure is stored on different servers.
     *
     * Can be a urn:uuid: or a urn:oid: but real http: addresses are preferred. Multiple instances
     * may share the same URL if they have a distinct version.
     *
     * The determination of when to create a new version of a resource (same url, new version) vs.
     * defining a new artifact is up to the author. Considerations for making this decision are
     * found in [Technical and Business Versions](resource.html#versions).
     *
     * In some cases, the resource can no longer be found at the stated url, but the url itself
     * cannot change. Implementations can use the [meta.source](resource.html#meta) element to
     * indicate where the current master source of the resource can be found.
     */
    public var url: Uri.Builder? = null

    /**
     * A formal identifier that is used to identify this measure when it is represented in other
     * formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the measure when it is referenced in
     * a specification, model, design or instance. This is an arbitrary value managed by the measure
     * author and is not expected to be globally unique. For example, it might be a timestamp (e.g.
     * yyyymmdd) if a managed version is not available. There is also no expectation that versions
     * can be placed in a lexicographical sequence. For more information on versioning knowledge
     * artifacts, refer to the Canonical Resource Management Infrastructure (CRMI) implementation
     * guide artifact versioning discussion
     * (http://hl7.org/fhir/uv/crmi/artifact-lifecycle.html#artifact-versioning).
     *
     * There may be different measure instances that have the same identifier but different
     * versions. The version can be appended to the url in a reference to allow a reference to a
     * particular business version of the measure with the format [url]|[version]. The version
     * SHOULD NOT contain a '#' - see [Business Version](resource.html#bv-format).
     */
    public var version: String.Builder? = null

    /**
     * Indicates the mechanism used to compare versions to determine which is more current.
     *
     * If set as a string, this is a FHIRPath expression that has two additional context variables
     * passed in - %version1 and %version2 and will return a negative number if version1 is newer, a
     * positive number if version2 and a 0 if the version ordering can't be successfully be
     * determined.
     */
    public var versionAlgorithm: VersionAlgorithm? = null

    /**
     * A natural language name identifying the measure. This name should be usable as an identifier
     * for the module by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder? = null

    /**
     * A short, descriptive, user-friendly title for the measure.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * An explanatory or alternate title for the measure giving additional information about its
     * content.
     */
    public var subtitle: String.Builder? = null

    /**
     * A Boolean value to indicate that this measure is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of measures that are appropriate for use versus not. Experimental resources
     * might include example instances in implementation guides, instances created solely for
     * testing purposes, etc. If experimental is 'true' for any version of a resource, it should be
     * true for all versions of the resource. (If experimental changes, then it is being misused or
     * a resource that was never intended for real-world use has unexpectedly changed its purpose.).
     *
     * Experimental resources are not expected to be stable and may well have breaking changes
     * without a corresponding change to the 'version' element.
     */
    public var experimental: Boolean.Builder? = null

    /**
     * The intended subjects for the measure. If this element is not provided, a Patient subject is
     * assumed, but the subject of the measure can be anything.
     *
     * The subject of the measure is critical in interpreting the criteria definitions, as the logic
     * in the measures is evaluated with respect to a particular subject. This corresponds roughly
     * to the notion of a Compartment in that it limits what content is available based on its
     * relationship to the subject. In CQL, this corresponds to the context declaration. If the
     * subject is specified as a reference to a Group, it must be a definitional group.
     */
    public var subject: Subject? = null

    /**
     * The date (and optionally time) when the measure was last significantly changed. The date must
     * change when the business version changes and it must change if the status code changes. In
     * addition, it should change when the substantive content of the measure changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the measure. Additional specific dates may be
     * added as extensions or be found by consulting Provenances associated with past versions of
     * the resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the measure.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the measure
     * is the organization or individual primarily responsible for the maintenance and upkeep of the
     * measure. This is not necessarily the same individual or organization that developed and
     * initially authored the content. The publisher is the primary point of contact for questions
     * or issues with the measure. This item SHOULD be populated unless the information is available
     * from context.
     */
    public var publisher: String.Builder? = null

    /**
     * Contact details to assist a user in finding and communicating with the publisher.
     *
     * May be a web site, an email address, a telephone number, etc.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var contact: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * A free text natural language description of the measure from a consumer's perspective.
     *
     * This description can be used to capture details such as comments about misuse, instructions
     * for clinical use and interpretation, literature references, examples from the paper world,
     * etc. It is not a rendering of the measure as conveyed in the 'text' field of the resource
     * itself. This item SHOULD be populated unless the information is available from context (e.g.
     * the language of the measure is presumed to be the predominant language in the place the
     * measure was created).
     */
    public var description: Markdown.Builder? = null

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate measure instances.
     *
     * When multiple useContexts are specified, there is no expectation that all or any of the
     * contexts apply.
     */
    public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

    /**
     * A legal or geographic region in which the authority that maintains the resource is operating.
     * In general, the jurisdiction is also found in the useContext. The useContext may reference
     * additional jurisdictions because the defining jurisdiction does not necessarily limit the
     * jurisdictions of use.
     *
     * It may be possible for the measure to be used in jurisdictions other than those for which it
     * was originally designed or intended.
     */
    public var jurisdiction: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Explanation of why this measure is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the measure. Instead, it provides traceability of
     * ''why'' the resource is either needed or ''why'' it is defined as it is. This may be used to
     * point to source materials or specifications that drove the structure of this measure.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A detailed description, from a clinical perspective, of how the measure is used.
     *
     * This metadata element was typically referred to as Guidance in HQMF
     */
    public var usage: Markdown.Builder? = null

    /**
     * A copyright statement relating to the measure and/or its contents. Copyright statements are
     * notices of intellectual property ownership and can include restrictions on the use and
     * publishing of the measure.
     *
     * The short copyright declaration (e.g. (c) '2015+ xyz organization') should be sent in the
     * copyrightLabel element without the copyright prefix (i.e., do not include '(c)' or the
     * symbol).
     */
    public var copyright: Markdown.Builder? = null

    /**
     * A short string (<50 characters), suitable for inclusion in a page footer that identifies the
     * copyright holder, effective period, and optionally whether rights are restricted. (e.g. 'All
     * rights reserved', 'Some rights reserved').
     *
     * The copyright symbol and the '(c)' textual representation SHOULD NOT be included in this
     * string. It will be added by software when rendering the notation. Full details about
     * licensing, restrictions, warrantees, etc. goes in the more general 'copyright' element.
     */
    public var copyrightLabel: String.Builder? = null

    /**
     * The date on which the resource content was approved by the publisher. Approval happens once
     * when the content is officially approved for usage.
     *
     * The 'date' element may be more recent than the approval date because of minor changes or
     * editorial corrections.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var approvalDate: Date.Builder? = null

    /**
     * The date on which the resource content was last reviewed. Review happens periodically after
     * approval but does not change the original approval date.
     *
     * If specified, this date follows the original approval date.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var lastReviewDate: Date.Builder? = null

    /**
     * The period during which the measure content was or is planned to be in active use.
     *
     * The effective period for a measure determines when the content is applicable for usage and is
     * independent of publication and review dates. For example, a measure intended to be used for
     * the year 2016 might be published in 2015.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var effectivePeriod: Period.Builder? = null

    /**
     * The frequency that this measure should be reported, usually specified by the program it is
     * being submitted to.
     *
     * Note that reporting frequency is often specified by the expectations of a quality program or
     * initiative that is making use of the measure, rather than on the measure directly.
     */
    public var reportingFrequency: Quantity.Builder? = null

    /**
     * Descriptive topics related to the content of the measure. Topics provide a high-level
     * categorization grouping types of measures that can be useful for filtering and searching.
     */
    public var topic: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * An individual or organization primarily involved in the creation and maintenance of the
     * content.
     */
    public var author: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization primarily responsible for internal coherence of the content.
     */
    public var editor: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization asserted by the publisher to be primarily responsible for
     * review of some aspect of the content.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var reviewer: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization asserted by the publisher to be responsible for officially
     * endorsing the content for use in some setting.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var endorser: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * Related artifacts such as additional documentation, justification, or bibliographic
     * references.
     *
     * Each related artifact is either an attachment, or a reference to another resource, but not
     * both. In addition, the successor or predecessor of a Measure SHOULD be a Measure, and
     * dependencies and components of a Measure SHOULD reference a resource.
     */
    public var relatedArtifact: MutableList<RelatedArtifact.Builder> = mutableListOf()

    /** A reference to a Library resource containing the formal logic used by the measure. */
    public var library: MutableList<Canonical.Builder> = mutableListOf()

    /**
     * Notices and disclaimers regarding the use of the measure or related to intellectual property
     * (such as code systems) referenced by the measure.
     */
    public var disclaimer: Markdown.Builder? = null

    /**
     * A description of the risk adjustment factors that may impact the resulting score for the
     * measure and how they may be accounted for when computing and reporting measure results.
     *
     * Describes the method of adjusting for clinical severity and conditions present at the start
     * of care that can influence patient outcomes for making valid comparisons of outcome measures
     * across providers. Indicates whether a measure is subject to the statistical process for
     * reducing, removing, or clarifying the influences of confounding factors to allow for more
     * useful comparisons.
     */
    public var riskAdjustment: Markdown.Builder? = null

    /**
     * Describes how to combine the information calculated, based on logic in each of several
     * populations, into one summarized result.
     *
     * The measure rate for an organization or clinician is based upon the entities’ aggregate data
     * and summarizes the performance of the entity over a given time period (e.g., monthly,
     * quarterly, yearly). The aggregated data are derived from the results of a specific measure
     * algorithm and, if appropriate, the application of specific risk adjustment models. Can also
     * be used to describe how to risk adjust the data based on supplemental data elements described
     * in the eMeasure (e.g., pneumonia hospital measures antibiotic selection in the ICU versus
     * non-ICU and then the roll-up of the two). This could be applied to aggregated cohort measure
     * definitions (e.g., CDC's aggregate reporting for TB at the state level).
     */
    public var rateAggregation: Markdown.Builder? = null

    /**
     * Provides a detailed justification of the need for the measure including statements pertaining
     * to importance criterion: impact, gap in care, and evidence.
     */
    public var rationale: Markdown.Builder? = null

    /**
     * Provides a summary of relevant clinical guidelines or other clinical recommendations
     * supporting the measure.
     */
    public var clinicalRecommendationStatement: Markdown.Builder? = null

    /** Provides a description of an individual term used within the measure. */
    public var term: MutableList<Term.Builder> = mutableListOf()

    /** A group of population criteria for the measure. */
    public var group: MutableList<Group.Builder> = mutableListOf()

    /**
     * The supplemental data criteria for the measure report, specified as either the name of a
     * valid CQL expression within a referenced library, or a valid FHIR Resource Path.
     *
     * Note that supplemental data are reported as resources for each patient and referenced in the
     * supplementalData element of the MeasureReport. If the supplementalData expression results in
     * a value other than a resource, it is reported using an Observation resource, typically
     * contained in the resulting MeasureReport. See the MeasureReport resource and the Quality
     * Reporting topic for more information.
     */
    public var supplementalData: MutableList<SupplementalData.Builder> = mutableListOf()

    override fun build(): Measure =
      Measure(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        url = url?.build(),
        identifier = identifier.buildList(),
        version = version?.build(),
        versionAlgorithm = versionAlgorithm,
        name = name?.build(),
        title = title?.build(),
        subtitle = subtitle?.build(),
        status = status,
        experimental = experimental?.build(),
        subject = subject,
        date = date?.build(),
        publisher = publisher?.build(),
        contact = contact.buildList(),
        description = description?.build(),
        useContext = useContext.buildList(),
        jurisdiction = jurisdiction.buildList(),
        purpose = purpose?.build(),
        usage = usage?.build(),
        copyright = copyright?.build(),
        copyrightLabel = copyrightLabel?.build(),
        approvalDate = approvalDate?.build(),
        lastReviewDate = lastReviewDate?.build(),
        effectivePeriod = effectivePeriod?.build(),
        reportingFrequency = reportingFrequency?.build(),
        topic = topic.buildList(),
        author = author.buildList(),
        editor = editor.buildList(),
        reviewer = reviewer.buildList(),
        endorser = endorser.buildList(),
        relatedArtifact = relatedArtifact.buildList(),
        library = library.buildList(),
        disclaimer = disclaimer?.build(),
        riskAdjustment = riskAdjustment?.build(),
        rateAggregation = rateAggregation?.build(),
        rationale = rationale?.build(),
        clinicalRecommendationStatement = clinicalRecommendationStatement?.build(),
        term = term.buildList(),
        group = group.buildList(),
        supplementalData = supplementalData.buildList(),
      )
  }
}
