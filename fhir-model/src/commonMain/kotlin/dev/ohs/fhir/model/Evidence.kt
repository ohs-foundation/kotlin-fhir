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

import dev.ohs.fhir.model.serializers.EvidenceCertaintySerializer
import dev.ohs.fhir.model.serializers.EvidenceClassificationSerializer
import dev.ohs.fhir.model.serializers.EvidenceRelatesToSerializer
import dev.ohs.fhir.model.serializers.EvidenceSerializer
import dev.ohs.fhir.model.serializers.EvidenceStatisticAttributeEstimateSerializer
import dev.ohs.fhir.model.serializers.EvidenceStatisticModelCharacteristicSerializer
import dev.ohs.fhir.model.serializers.EvidenceStatisticModelCharacteristicVariableSerializer
import dev.ohs.fhir.model.serializers.EvidenceStatisticSampleSizeSerializer
import dev.ohs.fhir.model.serializers.EvidenceStatisticSerializer
import dev.ohs.fhir.model.serializers.EvidenceVariableDefinitionSerializer
import dev.ohs.fhir.model.terminologies.EvidenceVariableRole
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The Evidence Resource provides a machine-interpretable expression of an evidence concept
 * including the evidence variables (e.g., population, exposures/interventions, comparators,
 * outcomes, measured variables, confounding variables), the statistics, and the certainty of this
 * evidence.
 */
@Serializable(with = EvidenceSerializer::class)
@SerialName("Evidence")
public data class Evidence(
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
   * An absolute URI that is used to identify this evidence when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * summary is (or will be) published. This URL can be the target of a canonical reference. It
   * SHALL remain the same when the summary is stored on different servers.
   *
   * In some cases, the resource can no longer be found at the stated url, but the url itself cannot
   * change. Implementations can use the meta.source element to indicate where the current master
   * source of the resource can be found.
   */
  public val url: Uri? = null,
  /**
   * A formal identifier that is used to identify this summary when it is represented in other
   * formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the summary when it is referenced in a
   * specification, model, design or instance. This is an arbitrary value managed by the summary
   * author and is not expected to be globally unique. For example, it might be a timestamp (e.g.
   * yyyymmdd) if a managed version is not available. There is also no expectation that versions can
   * be placed in a lexicographical sequence.
   *
   * The determination of when to create a new version of a resource (same url, new version) vs.
   * defining a new artifact is up to the author. Considerations for making this decision are found
   * in Technical and Business Versions.
   */
  public val version: String? = null,
  /**
   * Indicates the mechanism used to compare versions to determine which is more current.
   *
   * If set as a string, this is a FHIRPath expression that has two additional context variables
   * passed in - %version1 and %version2 and will return a negative number if version1 is newer, a
   * positive number if version2 is newer, and a 0 if the version ordering can't successfully be
   * determined.
   */
  public val versionAlgorithm: VersionAlgorithm? = null,
  /**
   * A natural language name identifying the evidence. This name should be usable as an identifier
   * for the module by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * name to ensure that it is machine-processing friendly.
   */
  public val name: String? = null,
  /** A short, descriptive, user-friendly title for the summary. */
  public val title: String? = null,
  /** Display of the suggested method of how to cite this Evidence. */
  public val citeAs: Markdown? = null,
  /**
   * The status of this summary. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of summaries that are appropriate for use versus not.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val status: Enumeration<PublicationStatus>? = null,
  /**
   * A Boolean value to indicate that this resource is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of artifacts that are appropriate for use versus not. Experimental resources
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
   * The date (and optionally time) when the summary was last significantly changed. The date must
   * change when the business version changes and it must change if the status code changes. In
   * addition, it should change when the substantive content of the summary changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the summary. Additional specific dates may be added as
   * extensions or be found by consulting Provenances associated with past versions of the resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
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
   * An individual, organization, or device primarily involved in the creation and maintenance of
   * the content.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   */
  public val author: List<ContactDetail> = listOf(),
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the evidence.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the evidence is
   * the organization or individual primarily responsible for the maintenance and upkeep of the
   * evidence. This is not necessarily the same individual or organization that developed and
   * initially authored the content. The publisher is the primary point of contact for questions or
   * issues with the evidence. This item SHOULD be populated unless the information is available
   * from context.
   */
  public val publisher: String? = null,
  /**
   * Contact details to assist a user in finding and communicating with the publisher.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val contact: List<ContactDetail> = listOf(),
  /**
   * Who entered the data for the evidence.
   *
   * The Evidence.recorder element is structured to support a name (with a string datatype) and
   * contact point information for the recorder, and is not structured to support unique identifiers
   * for the recorder. If detailed contributorship data is needed, then one can create a Citation
   * Resource for the Evidence Resource.
   */
  public val recorder: List<ContactDetail> = listOf(),
  /**
   * An individual, organization, or device primarily responsible for internal coherence of the
   * content.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   */
  public val editor: List<ContactDetail> = listOf(),
  /**
   * An individual, organization, or device primarily responsible for review of some aspect of the
   * content.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val reviewer: List<ContactDetail> = listOf(),
  /**
   * An individual, organization, or device responsible for officially endorsing the content for use
   * in some setting.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val endorser: List<ContactDetail> = listOf(),
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate evidence instances.
   *
   * When multiple useContexts are specified, there is no expectation that all or any of the
   * contexts apply.
   */
  public val useContext: List<UsageContext> = listOf(),
  /**
   * Explanation of why this Evidence is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the Evidence. Instead, it provides traceability of
   * ''why'' the resource is either needed or ''why'' it is defined as it is. This may be used to
   * point to source materials or specifications that drove the structure of this Evidence.
   */
  public val purpose: Markdown? = null,
  /**
   * A copyright statement relating to the Evidence and/or its contents. Copyright statements are
   * legal notices of intellectual property ownership and may include restrictions on the use and
   * publishing of the Evidence.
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
   * Relationships that this Evidence has with other FHIR or non-FHIR resources that already exist.
   */
  public val relatesTo: List<RelatesTo> = listOf(),
  /**
   * A natural language summary of the evidence.
   *
   * This description can be used to capture details such as comments about misuse, instructions for
   * clinical use and interpretation, literature references, examples from the paper world, etc. It
   * is not a rendering of the evidence as conveyed in the 'text' field of the resource itself. This
   * item SHOULD be populated unless the information is available from context (e.g. the language of
   * the evidence is presumed to be the predominant language in the place the evidence was created).
   */
  public val description: Markdown? = null,
  /** Declarative description of the Evidence, such as conclusion or bottom line statement. */
  public val assertion: Markdown? = null,
  /** Footnotes and/or explanatory notes. */
  public val note: List<Annotation> = listOf(),
  /**
   * The assignment to an organizing scheme, including the type of classification and one or more
   * classifier values.
   */
  public val classification: List<Classification> = listOf(),
  /**
   * Description, classification, and definition of a single variable. The collection of variables
   * defines what the evidence is about.
   *
   * Comparative evidence is often defined with a population variable, an exposure variable and an
   * outcome variable, while non comparative evidence is often defined with a population variable
   * and an outcome variable.
   */
  public val variableDefinition: List<VariableDefinition> = listOf(),
  /**
   * The design of the synthesis (combination of studies) that produced this evidence. The design is
   * described with any number of synthesis characteristics, such as type of meta-analysis.
   *
   * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm) for
   * Extensible and Preferred value sets for evidence-related terminologies.
   */
  public val synthesisType: List<CodeableConcept> = listOf(),
  /**
   * The design of the study that produced this evidence. The design is described with any number of
   * study design characteristics.
   *
   * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm) for
   * Extensible and Preferred value sets for evidence-related terminologies.
   */
  public val studyDesign: List<CodeableConcept> = listOf(),
  /** Values and parameters for a single statistic. */
  public val statistic: List<Statistic> = listOf(),
  /** Assessment of certainty, confidence in the estimates, or quality of the evidence. */
  public val certainty: List<Certainty> = listOf(),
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
    builder.url = url?.toBuilder()
    builder.identifier = identifier.toBuilderList()
    builder.version = version?.toBuilder()
    builder.versionAlgorithm = versionAlgorithm
    builder.name = name?.toBuilder()
    builder.title = title?.toBuilder()
    builder.citeAs = citeAs?.toBuilder()
    builder.status = status
    builder.experimental = experimental?.toBuilder()
    builder.date = date?.toBuilder()
    builder.approvalDate = approvalDate?.toBuilder()
    builder.lastReviewDate = lastReviewDate?.toBuilder()
    builder.author = author.toBuilderList()
    builder.publisher = publisher?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.recorder = recorder.toBuilderList()
    builder.editor = editor.toBuilderList()
    builder.reviewer = reviewer.toBuilderList()
    builder.endorser = endorser.toBuilderList()
    builder.useContext = useContext.toBuilderList()
    builder.purpose = purpose?.toBuilder()
    builder.copyright = copyright?.toBuilder()
    builder.copyrightLabel = copyrightLabel?.toBuilder()
    builder.relatesTo = relatesTo.toBuilderList()
    builder.description = description?.toBuilder()
    builder.assertion = assertion?.toBuilder()
    builder.note = note.toBuilderList()
    builder.classification = classification.toBuilderList()
    builder.variableDefinition = variableDefinition.toBuilderList()
    builder.synthesisType = synthesisType.toBuilderList()
    builder.studyDesign = studyDesign.toBuilderList()
    builder.statistic = statistic.toBuilderList()
    builder.certainty = certainty.toBuilderList()
    return builder
  }

  /**
   * Relationships that this Evidence has with other FHIR or non-FHIR resources that already exist.
   */
  @Serializable(with = EvidenceRelatesToSerializer::class)
  public data class RelatesTo(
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
    /** The type of relationship to the related artifact. */
    public val type: CodeableConcept,
    /** The artifact that is related to this Evidence Resource. */
    public val target: Target,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          type.toBuilder(),
          target,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public sealed interface Target : FhirChoice {
      public fun asUri(): Uri? = this as? Uri

      public fun asAttachment(): Attachment? = this as? Attachment

      public fun asCanonical(): Canonical? = this as? Canonical

      public fun asReference(): Reference? = this as? Reference

      public fun asMarkdown(): Markdown? = this as? Markdown

      public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : Target

      public data class Attachment(override val `value`: dev.ohs.fhir.model.Attachment) : Target

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Target

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Target

      public data class Markdown(override val `value`: dev.ohs.fhir.model.Markdown) : Target

      public companion object {
        internal fun from(
          uriValue: dev.ohs.fhir.model.Uri?,
          attachmentValue: dev.ohs.fhir.model.Attachment?,
          canonicalValue: dev.ohs.fhir.model.Canonical?,
          referenceValue: dev.ohs.fhir.model.Reference?,
          markdownValue: dev.ohs.fhir.model.Markdown?,
        ): Target? {
          if (uriValue != null) return Uri(uriValue)
          if (attachmentValue != null) return Attachment(attachmentValue)
          if (canonicalValue != null) return Canonical(canonicalValue)
          if (referenceValue != null) return Reference(referenceValue)
          if (markdownValue != null) return Markdown(markdownValue)
          return null
        }
      }
    }

    public class Builder(
      /** The type of relationship to the related artifact. */
      public var type: CodeableConcept.Builder,
      /** The artifact that is related to this Evidence Resource. */
      public var target: Target,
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

      override fun build(): RelatesTo =
        RelatesTo(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          target = target,
        )
    }
  }

  /**
   * The assignment to an organizing scheme, including the type of classification and one or more
   * classifier values.
   */
  @Serializable(with = EvidenceClassificationSerializer::class)
  public data class Classification(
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
    /** The kind of classifier (e.g. population, intervention, comparator, outcome). */
    public val type: CodeableConcept? = null,
    /** The specific classification value. */
    public val classifier: List<CodeableReference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.classifier = classifier.toBuilderList()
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

      /** The kind of classifier (e.g. population, intervention, comparator, outcome). */
      public var type: CodeableConcept.Builder? = null

      /** The specific classification value. */
      public var classifier: MutableList<CodeableReference.Builder> = mutableListOf()

      override fun build(): Classification =
        Classification(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          classifier = classifier.buildList(),
        )
    }
  }

  /**
   * Description, classification, and definition of a single variable. The collection of variables
   * defines what the evidence is about.
   */
  @Serializable(with = EvidenceVariableDefinitionSerializer::class)
  public data class VariableDefinition(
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
    /** A text description or summary of the variable. */
    public val description: Markdown? = null,
    /** Footnotes and/or explanatory notes. */
    public val note: List<Annotation> = listOf(),
    /** Classification of the role of the variable. */
    public val variableRole: Enumeration<EvidenceVariableRole>,
    /**
     * Sub-classification of the role of the variable.
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public val roleSubtype: CodeableConcept? = null,
    /**
     * The reference value used for comparison.
     *
     * Value should match EvidenceVariable.category.name in the EvidenceVariable referenced in the
     * observed or intended element.
     */
    public val comparatorCategory: String? = null,
    /**
     * Definition of the actual variable related to the statistic(s), i.e., the population being the
     * actual study sample or the measured variable (exposure, outcome, or covariate) being the
     * actual observation that occurred or will occur in the study.
     */
    public val observed: Reference? = null,
    /**
     * Definition of the intended variable related to the Evidence, i.e., the population, exposure,
     * or outcome for which the statistical finding is being interpreted.
     */
    public val intended: Reference? = null,
    /**
     * Indication of quality of match between intended variable to actual variable.
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public val directnessMatch: CodeableConcept? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(variableRole)
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.description = description?.toBuilder()
      builder.note = note.toBuilderList()
      builder.roleSubtype = roleSubtype?.toBuilder()
      builder.comparatorCategory = comparatorCategory?.toBuilder()
      builder.observed = observed?.toBuilder()
      builder.intended = intended?.toBuilder()
      builder.directnessMatch = directnessMatch?.toBuilder()
      return builder
    }

    public class Builder(
      /** Classification of the role of the variable. */
      public var variableRole: Enumeration<EvidenceVariableRole>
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

      /** A text description or summary of the variable. */
      public var description: Markdown.Builder? = null

      /** Footnotes and/or explanatory notes. */
      public var note: MutableList<Annotation.Builder> = mutableListOf()

      /**
       * Sub-classification of the role of the variable.
       *
       * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
       * for Extensible and Preferred value sets for evidence-related terminologies.
       */
      public var roleSubtype: CodeableConcept.Builder? = null

      /**
       * The reference value used for comparison.
       *
       * Value should match EvidenceVariable.category.name in the EvidenceVariable referenced in the
       * observed or intended element.
       */
      public var comparatorCategory: String.Builder? = null

      /**
       * Definition of the actual variable related to the statistic(s), i.e., the population being
       * the actual study sample or the measured variable (exposure, outcome, or covariate) being
       * the actual observation that occurred or will occur in the study.
       */
      public var observed: Reference.Builder? = null

      /**
       * Definition of the intended variable related to the Evidence, i.e., the population,
       * exposure, or outcome for which the statistical finding is being interpreted.
       */
      public var intended: Reference.Builder? = null

      /**
       * Indication of quality of match between intended variable to actual variable.
       *
       * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
       * for Extensible and Preferred value sets for evidence-related terminologies.
       */
      public var directnessMatch: CodeableConcept.Builder? = null

      override fun build(): VariableDefinition =
        VariableDefinition(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          description = description?.build(),
          note = note.buildList(),
          variableRole = variableRole,
          roleSubtype = roleSubtype?.build(),
          comparatorCategory = comparatorCategory?.build(),
          observed = observed?.build(),
          intended = intended?.build(),
          directnessMatch = directnessMatch?.build(),
        )
    }
  }

  /** Values and parameters for a single statistic. */
  @Serializable(with = EvidenceStatisticSerializer::class)
  public data class Statistic(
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
    /** A natural language summary of the statistic. */
    public val description: Markdown? = null,
    /** Footnotes and/or explanatory notes. */
    public val note: List<Annotation> = listOf(),
    /**
     * Type of statistic, e.g., relative risk. The statistic type is a classification that formally
     * defines the relationship between the variables (noted in Evidence.variableDefinition) and the
     * value specification (noted in Evidence.statistic.quantity).
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public val statisticType: CodeableConcept? = null,
    /**
     * When the measured variable (outcome) is handled categorically, the category element is used
     * to define which category the statistic is reporting.
     *
     * Simple strings can be used for descriptive purposes. Exact matching to
     * EvidenceVariable.category.name for the
     * Evidence.variableDefinition[variableRole=outcome].observed=Reference(EvidenceVariable) could
     * facilitate validation within datasets.
     */
    public val category: CodeableConcept? = null,
    /** Statistic value. */
    public val quantity: Quantity? = null,
    /**
     * The number of events associated with the statistic, where the unit of analysis is different
     * from numberAffected, sampleSize.knownDataCount and sampleSize.numberOfParticipants.
     *
     * When the number of events is the statistic, use Evidence.statistic.quantity and set
     * Evidence.statistic.type.coding.code=C25463 and Evidence.statistic.type.coding.display=Count.
     * When the statistic is an Event Rate (where individual participants may have 2 or more
     * events), use Evidence.statistic.numberOfEvents to record the total number of events rather
     * than the number of participants with events.
     */
    public val numberOfEvents: UnsignedInt? = null,
    /**
     * The number of participants affected where the unit of analysis is the same as
     * sampleSize.knownDataCount and sampleSize.numberOfParticipants.
     *
     * When the number affected is the statistic, use Evidence.statistic.quantity and set
     * Evidence.statistic.type.coding.code=C25463 and Evidence.statistic.type.coding.display=Count.
     * When the statistic is a Proportion, use Evidence.statistic.numberAffected and enter an
     * integer as the value. When the statistic is an Event Rate (where individual participants may
     * have 2 or more events), use Evidence.statistic.numberAffected to record the number of
     * participants with events rather than the total number of events.
     */
    public val numberAffected: UnsignedInt? = null,
    /** Count of participants in the study sample. */
    public val sampleSize: SampleSize? = null,
    /** A statistical attribute of the statistic such as a measure of heterogeneity. */
    public val attributeEstimate: List<AttributeEstimate> = listOf(),
    /** A component of the method to generate the statistic. */
    public val modelCharacteristic: List<ModelCharacteristic> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.description = description?.toBuilder()
      builder.note = note.toBuilderList()
      builder.statisticType = statisticType?.toBuilder()
      builder.category = category?.toBuilder()
      builder.quantity = quantity?.toBuilder()
      builder.numberOfEvents = numberOfEvents?.toBuilder()
      builder.numberAffected = numberAffected?.toBuilder()
      builder.sampleSize = sampleSize?.toBuilder()
      builder.attributeEstimate = attributeEstimate.toBuilderList()
      builder.modelCharacteristic = modelCharacteristic.toBuilderList()
      return builder
    }

    /** Count of participants in the study sample. */
    @Serializable(with = EvidenceStatisticSampleSizeSerializer::class)
    public data class SampleSize(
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
       * Human-readable summary of study sample size. A human-readable string to clarify or explain
       * concepts about the sample size.
       */
      public val description: Markdown? = null,
      /** Footnote or explanatory note about the sample size. */
      public val note: List<Annotation> = listOf(),
      /** Count of studies or samples combined to become the total sample for the statistic. */
      public val numberOfStudies: UnsignedInt? = null,
      /** Count of members in the total sample for the statistic. */
      public val numberOfParticipants: UnsignedInt? = null,
      /** Number of participants with known results for measured variables. */
      public val knownDataCount: UnsignedInt? = null,
      /** Total number of participants who were analayzed. */
      public val numberAnalyzed: UnsignedInt? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.description = description?.toBuilder()
        builder.note = note.toBuilderList()
        builder.numberOfStudies = numberOfStudies?.toBuilder()
        builder.numberOfParticipants = numberOfParticipants?.toBuilder()
        builder.knownDataCount = knownDataCount?.toBuilder()
        builder.numberAnalyzed = numberAnalyzed?.toBuilder()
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
         * Human-readable summary of study sample size. A human-readable string to clarify or
         * explain concepts about the sample size.
         */
        public var description: Markdown.Builder? = null

        /** Footnote or explanatory note about the sample size. */
        public var note: MutableList<Annotation.Builder> = mutableListOf()

        /** Count of studies or samples combined to become the total sample for the statistic. */
        public var numberOfStudies: UnsignedInt.Builder? = null

        /** Count of members in the total sample for the statistic. */
        public var numberOfParticipants: UnsignedInt.Builder? = null

        /** Number of participants with known results for measured variables. */
        public var knownDataCount: UnsignedInt.Builder? = null

        /** Total number of participants who were analayzed. */
        public var numberAnalyzed: UnsignedInt.Builder? = null

        override fun build(): SampleSize =
          SampleSize(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            description = description?.build(),
            note = note.buildList(),
            numberOfStudies = numberOfStudies?.build(),
            numberOfParticipants = numberOfParticipants?.build(),
            knownDataCount = knownDataCount?.build(),
            numberAnalyzed = numberAnalyzed?.build(),
          )
      }
    }

    /** A statistical attribute of the statistic such as a measure of heterogeneity. */
    @Serializable(with = EvidenceStatisticAttributeEstimateSerializer::class)
    public data class AttributeEstimate(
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
      /** Human-readable summary of the estimate. */
      public val description: Markdown? = null,
      /** Footnote or explanatory note about the estimate. */
      public val note: List<Annotation> = listOf(),
      /**
       * The type of attribute estimate, e.g., confidence interval or p value.
       *
       * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
       * for Extensible and Preferred value sets for evidence-related terminologies.
       */
      public val type: CodeableConcept? = null,
      /**
       * The singular quantity of the attribute estimate, for attribute estimates represented as
       * single values, which may include a unit of measure.
       *
       * Often the p value
       */
      public val quantity: Quantity? = null,
      /** Use 0.95 for a 95% confidence interval. */
      public val level: Decimal? = null,
      /** Lower and upper bound values of the attribute estimate. */
      public val range: Range? = null,
      /**
       * A nested attribute estimate; which is the attribute estimate of an attribute estimate.
       *
       * A nested attribute estimate; which is the attribute estimate of an attribute estimate
       */
      public val attributeEstimate: List<AttributeEstimate> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.description = description?.toBuilder()
        builder.note = note.toBuilderList()
        builder.type = type?.toBuilder()
        builder.quantity = quantity?.toBuilder()
        builder.level = level?.toBuilder()
        builder.range = range?.toBuilder()
        builder.attributeEstimate = attributeEstimate.toBuilderList()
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

        /** Human-readable summary of the estimate. */
        public var description: Markdown.Builder? = null

        /** Footnote or explanatory note about the estimate. */
        public var note: MutableList<Annotation.Builder> = mutableListOf()

        /**
         * The type of attribute estimate, e.g., confidence interval or p value.
         *
         * See the Evidence Based Medicine on FHIR Implementation Guide
         * (https://hl7.org/fhir/uv/ebm) for Extensible and Preferred value sets for
         * evidence-related terminologies.
         */
        public var type: CodeableConcept.Builder? = null

        /**
         * The singular quantity of the attribute estimate, for attribute estimates represented as
         * single values, which may include a unit of measure.
         *
         * Often the p value
         */
        public var quantity: Quantity.Builder? = null

        /** Use 0.95 for a 95% confidence interval. */
        public var level: Decimal.Builder? = null

        /** Lower and upper bound values of the attribute estimate. */
        public var range: Range.Builder? = null

        /**
         * A nested attribute estimate; which is the attribute estimate of an attribute estimate.
         *
         * A nested attribute estimate; which is the attribute estimate of an attribute estimate
         */
        public var attributeEstimate: MutableList<Builder> = mutableListOf()

        override fun build(): AttributeEstimate =
          AttributeEstimate(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            description = description?.build(),
            note = note.buildList(),
            type = type?.build(),
            quantity = quantity?.build(),
            level = level?.build(),
            range = range?.build(),
            attributeEstimate = attributeEstimate.buildList(),
          )
      }
    }

    /** A component of the method to generate the statistic. */
    @Serializable(with = EvidenceStatisticModelCharacteristicSerializer::class)
    public data class ModelCharacteristic(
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
       * Description of a component of the method to generate the statistic.
       *
       * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
       * for Extensible and Preferred value sets for evidence-related terminologies.
       */
      public val code: CodeableConcept,
      /**
       * Further specification of the value of the component of the method to generate the
       * statistic.
       */
      public val `value`: Value? = null,
      /** The plan for analysis. */
      public val intended: Boolean? = null,
      /**
       * This model characteristic is part of the analysis that was applied, whether or not the
       * analysis followed the plan.
       */
      public val applied: Boolean? = null,
      /** A variable adjusted for in the adjusted analysis. */
      public val variable: List<Variable> = listOf(),
      /** An attribute of the model characteristic. */
      public val attribute: List<AttributeEstimate> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(code.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.`value` = `value`
        builder.intended = intended?.toBuilder()
        builder.applied = applied?.toBuilder()
        builder.variable = variable.toBuilderList()
        builder.attribute = attribute.toBuilderList()
        return builder
      }

      /** A variable adjusted for in the adjusted analysis. */
      @Serializable(with = EvidenceStatisticModelCharacteristicVariableSerializer::class)
      public data class Variable(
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
        /** Description and definition of the variable. */
        public val variableDefinition: Reference,
        /**
         * How the variable is classified for use in adjusted analysis.
         *
         * See the Evidence Based Medicine on FHIR Implementation Guide
         * (https://hl7.org/fhir/uv/ebm) for Extensible and Preferred value sets for
         * evidence-related terminologies.
         */
        public val handling: CodeableConcept? = null,
        /**
         * Qualitative label used for grouping values of a dichotomous, ordinal, or polychotomous
         * variable.
         */
        public val valueCategory: List<CodeableConcept> = listOf(),
        /**
         * Quantitative label used for grouping values of a dichotomous, ordinal, or polychotomous
         * variable.
         */
        public val valueQuantity: List<Quantity> = listOf(),
        /**
         * Range of quantitative labels used for grouping values of a dichotomous, ordinal, or
         * polychotomous variable.
         */
        public val valueRange: List<Range> = listOf(),
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder(variableDefinition.toBuilder())
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.handling = handling?.toBuilder()
          builder.valueCategory = valueCategory.toBuilderList()
          builder.valueQuantity = valueQuantity.toBuilderList()
          builder.valueRange = valueRange.toBuilderList()
          return builder
        }

        public class Builder(
          /** Description and definition of the variable. */
          public var variableDefinition: Reference.Builder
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

          /**
           * How the variable is classified for use in adjusted analysis.
           *
           * See the Evidence Based Medicine on FHIR Implementation Guide
           * (https://hl7.org/fhir/uv/ebm) for Extensible and Preferred value sets for
           * evidence-related terminologies.
           */
          public var handling: CodeableConcept.Builder? = null

          /**
           * Qualitative label used for grouping values of a dichotomous, ordinal, or polychotomous
           * variable.
           */
          public var valueCategory: MutableList<CodeableConcept.Builder> = mutableListOf()

          /**
           * Quantitative label used for grouping values of a dichotomous, ordinal, or polychotomous
           * variable.
           */
          public var valueQuantity: MutableList<Quantity.Builder> = mutableListOf()

          /**
           * Range of quantitative labels used for grouping values of a dichotomous, ordinal, or
           * polychotomous variable.
           */
          public var valueRange: MutableList<Range.Builder> = mutableListOf()

          override fun build(): Variable =
            Variable(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              variableDefinition = variableDefinition.build(),
              handling = handling?.build(),
              valueCategory = valueCategory.buildList(),
              valueQuantity = valueQuantity.buildList(),
              valueRange = valueRange.buildList(),
            )
        }
      }

      public sealed interface Value : FhirChoice {
        public fun asQuantity(): Quantity? = this as? Quantity

        public fun asRange(): Range? = this as? Range

        public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

        public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

        public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

        public data class CodeableConcept(
          override val `value`: dev.ohs.fhir.model.CodeableConcept
        ) : Value

        public companion object {
          internal fun from(
            quantityValue: dev.ohs.fhir.model.Quantity?,
            rangeValue: dev.ohs.fhir.model.Range?,
            codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          ): Value? {
            if (quantityValue != null) return Quantity(quantityValue)
            if (rangeValue != null) return Range(rangeValue)
            if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
            return null
          }
        }
      }

      public class Builder(
        /**
         * Description of a component of the method to generate the statistic.
         *
         * See the Evidence Based Medicine on FHIR Implementation Guide
         * (https://hl7.org/fhir/uv/ebm) for Extensible and Preferred value sets for
         * evidence-related terminologies.
         */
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
         * Further specification of the value of the component of the method to generate the
         * statistic.
         */
        public var `value`: Value? = null

        /** The plan for analysis. */
        public var intended: Boolean.Builder? = null

        /**
         * This model characteristic is part of the analysis that was applied, whether or not the
         * analysis followed the plan.
         */
        public var applied: Boolean.Builder? = null

        /** A variable adjusted for in the adjusted analysis. */
        public var variable: MutableList<Variable.Builder> = mutableListOf()

        /** An attribute of the model characteristic. */
        public var attribute: MutableList<AttributeEstimate.Builder> = mutableListOf()

        override fun build(): ModelCharacteristic =
          ModelCharacteristic(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            code = code.build(),
            `value` = `value`,
            intended = intended?.build(),
            applied = applied?.build(),
            variable = variable.buildList(),
            attribute = attribute.buildList(),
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

      /** A natural language summary of the statistic. */
      public var description: Markdown.Builder? = null

      /** Footnotes and/or explanatory notes. */
      public var note: MutableList<Annotation.Builder> = mutableListOf()

      /**
       * Type of statistic, e.g., relative risk. The statistic type is a classification that
       * formally defines the relationship between the variables (noted in
       * Evidence.variableDefinition) and the value specification (noted in
       * Evidence.statistic.quantity).
       *
       * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
       * for Extensible and Preferred value sets for evidence-related terminologies.
       */
      public var statisticType: CodeableConcept.Builder? = null

      /**
       * When the measured variable (outcome) is handled categorically, the category element is used
       * to define which category the statistic is reporting.
       *
       * Simple strings can be used for descriptive purposes. Exact matching to
       * EvidenceVariable.category.name for the
       * Evidence.variableDefinition[variableRole=outcome].observed=Reference(EvidenceVariable)
       * could facilitate validation within datasets.
       */
      public var category: CodeableConcept.Builder? = null

      /** Statistic value. */
      public var quantity: Quantity.Builder? = null

      /**
       * The number of events associated with the statistic, where the unit of analysis is different
       * from numberAffected, sampleSize.knownDataCount and sampleSize.numberOfParticipants.
       *
       * When the number of events is the statistic, use Evidence.statistic.quantity and set
       * Evidence.statistic.type.coding.code=C25463 and
       * Evidence.statistic.type.coding.display=Count. When the statistic is an Event Rate (where
       * individual participants may have 2 or more events), use Evidence.statistic.numberOfEvents
       * to record the total number of events rather than the number of participants with events.
       */
      public var numberOfEvents: UnsignedInt.Builder? = null

      /**
       * The number of participants affected where the unit of analysis is the same as
       * sampleSize.knownDataCount and sampleSize.numberOfParticipants.
       *
       * When the number affected is the statistic, use Evidence.statistic.quantity and set
       * Evidence.statistic.type.coding.code=C25463 and
       * Evidence.statistic.type.coding.display=Count. When the statistic is a Proportion, use
       * Evidence.statistic.numberAffected and enter an integer as the value. When the statistic is
       * an Event Rate (where individual participants may have 2 or more events), use
       * Evidence.statistic.numberAffected to record the number of participants with events rather
       * than the total number of events.
       */
      public var numberAffected: UnsignedInt.Builder? = null

      /** Count of participants in the study sample. */
      public var sampleSize: SampleSize.Builder? = null

      /** A statistical attribute of the statistic such as a measure of heterogeneity. */
      public var attributeEstimate: MutableList<AttributeEstimate.Builder> = mutableListOf()

      /** A component of the method to generate the statistic. */
      public var modelCharacteristic: MutableList<ModelCharacteristic.Builder> = mutableListOf()

      override fun build(): Statistic =
        Statistic(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          description = description?.build(),
          note = note.buildList(),
          statisticType = statisticType?.build(),
          category = category?.build(),
          quantity = quantity?.build(),
          numberOfEvents = numberOfEvents?.build(),
          numberAffected = numberAffected?.build(),
          sampleSize = sampleSize?.build(),
          attributeEstimate = attributeEstimate.buildList(),
          modelCharacteristic = modelCharacteristic.buildList(),
        )
    }
  }

  /** Assessment of certainty, confidence in the estimates, or quality of the evidence. */
  @Serializable(with = EvidenceCertaintySerializer::class)
  public data class Certainty(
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
    /** Textual description of certainty. */
    public val description: Markdown? = null,
    /** Footnotes and/or explanatory notes. */
    public val note: List<Annotation> = listOf(),
    /**
     * Aspect of certainty being rated.
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public val type: CodeableConcept? = null,
    /**
     * Assessment or judgement of the aspect.
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public val rating: CodeableConcept? = null,
    /** Individual or group who did the rating. */
    public val rater: List<String> = listOf(),
    /** A domain or subdomain of certainty. */
    public val subcomponent: List<Certainty> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.description = description?.toBuilder()
      builder.note = note.toBuilderList()
      builder.type = type?.toBuilder()
      builder.rating = rating?.toBuilder()
      builder.rater = rater.toBuilderList()
      builder.subcomponent = subcomponent.toBuilderList()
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

      /** Textual description of certainty. */
      public var description: Markdown.Builder? = null

      /** Footnotes and/or explanatory notes. */
      public var note: MutableList<Annotation.Builder> = mutableListOf()

      /**
       * Aspect of certainty being rated.
       *
       * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
       * for Extensible and Preferred value sets for evidence-related terminologies.
       */
      public var type: CodeableConcept.Builder? = null

      /**
       * Assessment or judgement of the aspect.
       *
       * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
       * for Extensible and Preferred value sets for evidence-related terminologies.
       */
      public var rating: CodeableConcept.Builder? = null

      /** Individual or group who did the rating. */
      public var rater: MutableList<String.Builder> = mutableListOf()

      /** A domain or subdomain of certainty. */
      public var subcomponent: MutableList<Builder> = mutableListOf()

      override fun build(): Certainty =
        Certainty(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          description = description?.build(),
          note = note.buildList(),
          type = type?.build(),
          rating = rating?.build(),
          rater = rater.buildList(),
          subcomponent = subcomponent.buildList(),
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
     * An absolute URI that is used to identify this evidence when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this summary is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the summary is stored on different servers.
     *
     * In some cases, the resource can no longer be found at the stated url, but the url itself
     * cannot change. Implementations can use the meta.source element to indicate where the current
     * master source of the resource can be found.
     */
    public var url: Uri.Builder? = null

    /**
     * A formal identifier that is used to identify this summary when it is represented in other
     * formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the summary when it is referenced in
     * a specification, model, design or instance. This is an arbitrary value managed by the summary
     * author and is not expected to be globally unique. For example, it might be a timestamp (e.g.
     * yyyymmdd) if a managed version is not available. There is also no expectation that versions
     * can be placed in a lexicographical sequence.
     *
     * The determination of when to create a new version of a resource (same url, new version) vs.
     * defining a new artifact is up to the author. Considerations for making this decision are
     * found in Technical and Business Versions.
     */
    public var version: String.Builder? = null

    /**
     * Indicates the mechanism used to compare versions to determine which is more current.
     *
     * If set as a string, this is a FHIRPath expression that has two additional context variables
     * passed in - %version1 and %version2 and will return a negative number if version1 is newer, a
     * positive number if version2 is newer, and a 0 if the version ordering can't successfully be
     * determined.
     */
    public var versionAlgorithm: VersionAlgorithm? = null

    /**
     * A natural language name identifying the evidence. This name should be usable as an identifier
     * for the module by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder? = null

    /** A short, descriptive, user-friendly title for the summary. */
    public var title: String.Builder? = null

    /** Display of the suggested method of how to cite this Evidence. */
    public var citeAs: Markdown.Builder? = null

    /**
     * The status of this summary. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of summaries that are appropriate for use versus not.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var status: Enumeration<PublicationStatus>? = null

    /**
     * A Boolean value to indicate that this resource is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of artifacts that are appropriate for use versus not. Experimental resources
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
     * The date (and optionally time) when the summary was last significantly changed. The date must
     * change when the business version changes and it must change if the status code changes. In
     * addition, it should change when the substantive content of the summary changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the summary. Additional specific dates may be
     * added as extensions or be found by consulting Provenances associated with past versions of
     * the resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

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
     * An individual, organization, or device primarily involved in the creation and maintenance of
     * the content.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     */
    public var author: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the evidence.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the evidence
     * is the organization or individual primarily responsible for the maintenance and upkeep of the
     * evidence. This is not necessarily the same individual or organization that developed and
     * initially authored the content. The publisher is the primary point of contact for questions
     * or issues with the evidence. This item SHOULD be populated unless the information is
     * available from context.
     */
    public var publisher: String.Builder? = null

    /**
     * Contact details to assist a user in finding and communicating with the publisher.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var contact: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * Who entered the data for the evidence.
     *
     * The Evidence.recorder element is structured to support a name (with a string datatype) and
     * contact point information for the recorder, and is not structured to support unique
     * identifiers for the recorder. If detailed contributorship data is needed, then one can create
     * a Citation Resource for the Evidence Resource.
     */
    public var recorder: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual, organization, or device primarily responsible for internal coherence of the
     * content.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     */
    public var editor: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual, organization, or device primarily responsible for review of some aspect of the
     * content.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var reviewer: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual, organization, or device responsible for officially endorsing the content for
     * use in some setting.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var endorser: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate evidence instances.
     *
     * When multiple useContexts are specified, there is no expectation that all or any of the
     * contexts apply.
     */
    public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

    /**
     * Explanation of why this Evidence is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the Evidence. Instead, it provides traceability
     * of ''why'' the resource is either needed or ''why'' it is defined as it is. This may be used
     * to point to source materials or specifications that drove the structure of this Evidence.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A copyright statement relating to the Evidence and/or its contents. Copyright statements are
     * legal notices of intellectual property ownership and may include restrictions on the use and
     * publishing of the Evidence.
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
     * Relationships that this Evidence has with other FHIR or non-FHIR resources that already
     * exist.
     */
    public var relatesTo: MutableList<RelatesTo.Builder> = mutableListOf()

    /**
     * A natural language summary of the evidence.
     *
     * This description can be used to capture details such as comments about misuse, instructions
     * for clinical use and interpretation, literature references, examples from the paper world,
     * etc. It is not a rendering of the evidence as conveyed in the 'text' field of the resource
     * itself. This item SHOULD be populated unless the information is available from context (e.g.
     * the language of the evidence is presumed to be the predominant language in the place the
     * evidence was created).
     */
    public var description: Markdown.Builder? = null

    /** Declarative description of the Evidence, such as conclusion or bottom line statement. */
    public var assertion: Markdown.Builder? = null

    /** Footnotes and/or explanatory notes. */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * The assignment to an organizing scheme, including the type of classification and one or more
     * classifier values.
     */
    public var classification: MutableList<Classification.Builder> = mutableListOf()

    /**
     * Description, classification, and definition of a single variable. The collection of variables
     * defines what the evidence is about.
     *
     * Comparative evidence is often defined with a population variable, an exposure variable and an
     * outcome variable, while non comparative evidence is often defined with a population variable
     * and an outcome variable.
     */
    public var variableDefinition: MutableList<VariableDefinition.Builder> = mutableListOf()

    /**
     * The design of the synthesis (combination of studies) that produced this evidence. The design
     * is described with any number of synthesis characteristics, such as type of meta-analysis.
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public var synthesisType: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * The design of the study that produced this evidence. The design is described with any number
     * of study design characteristics.
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public var studyDesign: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** Values and parameters for a single statistic. */
    public var statistic: MutableList<Statistic.Builder> = mutableListOf()

    /** Assessment of certainty, confidence in the estimates, or quality of the evidence. */
    public var certainty: MutableList<Certainty.Builder> = mutableListOf()

    override fun build(): Evidence =
      Evidence(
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
        citeAs = citeAs?.build(),
        status = status,
        experimental = experimental?.build(),
        date = date?.build(),
        approvalDate = approvalDate?.build(),
        lastReviewDate = lastReviewDate?.build(),
        author = author.buildList(),
        publisher = publisher?.build(),
        contact = contact.buildList(),
        recorder = recorder.buildList(),
        editor = editor.buildList(),
        reviewer = reviewer.buildList(),
        endorser = endorser.buildList(),
        useContext = useContext.buildList(),
        purpose = purpose?.build(),
        copyright = copyright?.build(),
        copyrightLabel = copyrightLabel?.build(),
        relatesTo = relatesTo.buildList(),
        description = description?.build(),
        assertion = assertion?.build(),
        note = note.buildList(),
        classification = classification.buildList(),
        variableDefinition = variableDefinition.buildList(),
        synthesisType = synthesisType.buildList(),
        studyDesign = studyDesign.buildList(),
        statistic = statistic.buildList(),
        certainty = certainty.buildList(),
      )
  }
}
