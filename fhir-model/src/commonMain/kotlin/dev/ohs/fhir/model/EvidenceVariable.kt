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

import dev.ohs.fhir.model.serializers.EvidenceVariableCategorySerializer
import dev.ohs.fhir.model.serializers.EvidenceVariableConstraintSerializer
import dev.ohs.fhir.model.serializers.EvidenceVariableDataStorageSerializer
import dev.ohs.fhir.model.serializers.EvidenceVariableDefinitionModifierSerializer
import dev.ohs.fhir.model.serializers.EvidenceVariableRelatesToSerializer
import dev.ohs.fhir.model.serializers.EvidenceVariableSerializer
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** The EvidenceVariable resource describes an element that knowledge (Evidence) is about. */
@Serializable(with = EvidenceVariableSerializer::class)
@SerialName("EvidenceVariable")
public data class EvidenceVariable(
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
   * An absolute URI that is used to identify this evidence variable when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * evidence variable is (or will be) published. This URL can be the target of a canonical
   * reference. It SHALL remain the same when the evidence variable is stored on different servers.
   *
   * In some cases, the resource can no longer be found at the stated url, but the url itself cannot
   * change. Implementations can use the meta.source element to indicate where the current master
   * source of the resource can be found.
   */
  public val url: Uri? = null,
  /**
   * A formal identifier that is used to identify this evidence variable when it is represented in
   * other formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the evidence variable when it is
   * referenced in a specification, model, design or instance. This is an arbitrary value managed by
   * the evidence variable author and is not expected to be globally unique. For example, it might
   * be a timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no
   * expectation that versions can be placed in a lexicographical sequence. For more information on
   * versioning knowledge artifacts, refer to the Canonical Resource Management Infrastructure
   * (CRMI) implementation guide artifact versioning discussion
   * (http://hl7.org/fhir/uv/crmi/artifact-lifecycle.html#artifact-versioning).
   *
   * There may be different evidence variable instances that have the same identifier but different
   * versions. The version can be appended to the url in a reference to allow a reference to a
   * particular business version of the evidence variable with the format [url]|[version]. The
   * version SHOULD NOT contain a '#' - see [Business Version](resource.html#bv-format).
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
   * A natural language name identifying the evidence variable. This name should be usable as an
   * identifier for the module by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * name to ensure that it is machine-processing friendly.
   */
  public val name: String? = null,
  /**
   * A short, descriptive, user-friendly title for the evidence variable.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * The short title provides an alternate title for use in informal descriptive contexts where the
   * full, formal title is not necessary.
   */
  public val shortTitle: String? = null,
  /** Display of the suggested method of how to cite this EvidenceVariable. */
  public val citeAs: Markdown? = null,
  /**
   * The status of this EvidenceVariable. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of evidence variables that are appropriate for use versus not.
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
   * The date (and optionally time) when the evidence variable was last significantly changed. The
   * date must change when the business version changes and it must change if the status code
   * changes. In addition, it should change when the substantive content of the evidence variable
   * changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the evidence variable. Additional specific dates may be
   * added as extensions or be found by consulting Provenances associated with past versions of the
   * resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * An individual or organization primarily involved in the creation and maintenance of the
   * content.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   */
  public val author: List<ContactDetail> = listOf(),
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the evidence variable.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the evidence
   * variable is the organization or individual primarily responsible for the maintenance and upkeep
   * of the evidence variable. This is not necessarily the same individual or organization that
   * developed and initially authored the content. The publisher is the primary point of contact for
   * questions or issues with the evidence variable. This item SHOULD be populated unless the
   * information is available from context.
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
   * The person or entity that entered the data into the EvidenceVariable Resource instance, if
   * different than the author or creator of the intellectual property contained within the
   * EvidenceVariable Resource instance.
   *
   * The EvidenceVariable.recorder element is structured to support a name (with a string datatype)
   * and contact point information for the recorder, and is not structured to support unique
   * identifiers for the recorder. If detailed contributorship data is needed, then one can create a
   * Citation Resource for the EvidenceVariable Resource.
   */
  public val recorder: List<ContactDetail> = listOf(),
  /**
   * An individual or organization primarily responsible for internal coherence of the content.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   */
  public val editor: List<ContactDetail> = listOf(),
  /**
   * An individual or organization asserted by the publisher to be primarily responsible for review
   * of some aspect of the content.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val reviewer: List<ContactDetail> = listOf(),
  /**
   * An individual or organization asserted by the publisher to be responsible for officially
   * endorsing the content for use in some setting.
   *
   * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
   * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val endorser: List<ContactDetail> = listOf(),
  /**
   * A natural language summary of the evidence variable.
   *
   * This description can be used to capture details such as comments about misuse, instructions for
   * clinical use and interpretation, literature references, examples from the paper world, etc. It
   * is not a rendering of the evidence variable as conveyed in the 'text' field of the resource
   * itself. This item SHOULD be populated unless the information is available from context (e.g.
   * the language of the evidence variable is presumed to be the predominant language in the place
   * the evidence variable was created).
   */
  public val description: Markdown? = null,
  /** A human-readable string to clarify or explain concepts about the resource. */
  public val note: List<Annotation> = listOf(),
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate evidence variable instances.
   *
   * When multiple useContexts are specified, there is no expectation that all or any of the
   * contexts apply.
   */
  public val useContext: List<UsageContext> = listOf(),
  /**
   * Explanation of why this EvidenceVariable is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the EvidenceVariable. Instead, it provides
   * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
   * may be used to point to source materials or specifications that drove the structure of this
   * EvidenceVariable.
   */
  public val purpose: Markdown? = null,
  /**
   * A copyright statement relating to the EvidenceVariable and/or its contents. Copyright
   * statements are legal notices of intellectual property ownership and may include restrictions on
   * the use and publishing of the EvidenceVariable.
   */
  public val copyright: Markdown? = null,
  /**
   * A short string (<50 characters), suitable for inclusion in a page footer that identifies the
   * copyright holder, effective period, and optionally whether rights are restricted . (e.g. 'All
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
   * The period during which the resource content was or is planned to be in active use.
   *
   * The effective period for an EvidenceVariable determines when the content is applicable for
   * usage and is independent of publication and review dates. For example, a variable intended to
   * be used for the year 2016 might be published in 2015.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val effectivePeriod: Period? = null,
  /**
   * Relationships that this EvidenceVariable has with other FHIR or non-FHIR resources that already
   * exist.
   */
  public val relatesTo: List<RelatesTo> = listOf(),
  /**
   * True if the actual variable measured, false if a conceptual representation of the intended
   * variable.
   */
  public val `actual`: Boolean? = null,
  /** The meaning of the evidence variable. */
  public val definition: CodeableReference? = null,
  /** Further specification of the definition. */
  public val definitionModifier: List<DefinitionModifier> = listOf(),
  /**
   * The method of handling in statistical analysis.
   *
   * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm) for
   * Extensible and Preferred value sets for evidence-related terminologies.
   */
  public val handling: CodeableConcept? = null,
  /** A grouping for dichotomous, ordinal, or polychotomouos variables. */
  public val category: List<Category> = listOf(),
  /**
   * The context, situation, or parameters that determine whether the data is obtained to determine
   * the value of the variable.
   */
  public val conditional: Expression? = null,
  /** Classification of the variable. */
  public val classifier: List<CodeableConcept> = listOf(),
  /**
   * How the data element is organized and where the data element (expressing the value of the
   * variable) is found in the dataset.
   */
  public val dataStorage: List<DataStorage> = listOf(),
  /**
   * When the variable is observed in relation to a reference point in time defined by context or
   * event.
   */
  public val timing: RelativeTime? = null,
  /** When the variable is observed in relation to calendar dates and times. */
  public val period: Period? = null,
  /** Limit on acceptability of data used to express values of the variable. */
  public val constraint: List<Constraint> = listOf(),
  /** A method or transformation applied for missing data. */
  public val missingDataMeaning: List<CodeableConcept> = listOf(),
  /** A method or transformation applied for data that does not match required patterns. */
  public val unacceptableDataHandling: List<CodeableConcept> = listOf(),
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
    builder.shortTitle = shortTitle?.toBuilder()
    builder.citeAs = citeAs?.toBuilder()
    builder.status = status
    builder.experimental = experimental?.toBuilder()
    builder.date = date?.toBuilder()
    builder.author = author.toBuilderList()
    builder.publisher = publisher?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.recorder = recorder.toBuilderList()
    builder.editor = editor.toBuilderList()
    builder.reviewer = reviewer.toBuilderList()
    builder.endorser = endorser.toBuilderList()
    builder.description = description?.toBuilder()
    builder.note = note.toBuilderList()
    builder.useContext = useContext.toBuilderList()
    builder.purpose = purpose?.toBuilder()
    builder.copyright = copyright?.toBuilder()
    builder.copyrightLabel = copyrightLabel?.toBuilder()
    builder.approvalDate = approvalDate?.toBuilder()
    builder.lastReviewDate = lastReviewDate?.toBuilder()
    builder.effectivePeriod = effectivePeriod?.toBuilder()
    builder.relatesTo = relatesTo.toBuilderList()
    builder.`actual` = `actual`?.toBuilder()
    builder.definition = definition?.toBuilder()
    builder.definitionModifier = definitionModifier.toBuilderList()
    builder.handling = handling?.toBuilder()
    builder.category = category.toBuilderList()
    builder.conditional = conditional?.toBuilder()
    builder.classifier = classifier.toBuilderList()
    builder.dataStorage = dataStorage.toBuilderList()
    builder.timing = timing?.toBuilder()
    builder.period = period?.toBuilder()
    builder.constraint = constraint.toBuilderList()
    builder.missingDataMeaning = missingDataMeaning.toBuilderList()
    builder.unacceptableDataHandling = unacceptableDataHandling.toBuilderList()
    return builder
  }

  /**
   * Relationships that this EvidenceVariable has with other FHIR or non-FHIR resources that already
   * exist.
   */
  @Serializable(with = EvidenceVariableRelatesToSerializer::class)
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
    /** The artifact that is related to this EvidenceVariable Resource. */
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
      /** The artifact that is related to this EvidenceVariable Resource. */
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

  /** Further specification of the definition. */
  @Serializable(with = EvidenceVariableDefinitionModifierSerializer::class)
  public data class DefinitionModifier(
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
    /** Attribute of the definition. */
    public val code: CodeableConcept,
    /** Specification of the definition attribute. */
    public val `value`: Value,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          code.toBuilder(),
          `value`,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asPeriod(): Period? = this as? Period

      public fun asRelativeTime(): RelativeTime? = this as? RelativeTime

      public fun asReference(): Reference? = this as? Reference

      public fun asExpression(): Expression? = this as? Expression

      public fun asUri(): Uri? = this as? Uri

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

      public data class RelativeTime(override val `value`: dev.ohs.fhir.model.RelativeTime) : Value

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

      public data class Expression(override val `value`: dev.ohs.fhir.model.Expression) : Value

      public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : Value

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          periodValue: dev.ohs.fhir.model.Period?,
          relativeTimeValue: dev.ohs.fhir.model.RelativeTime?,
          referenceValue: dev.ohs.fhir.model.Reference?,
          expressionValue: dev.ohs.fhir.model.Expression?,
          uriValue: dev.ohs.fhir.model.Uri?,
        ): Value? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (periodValue != null) return Period(periodValue)
          if (relativeTimeValue != null) return RelativeTime(relativeTimeValue)
          if (referenceValue != null) return Reference(referenceValue)
          if (expressionValue != null) return Expression(expressionValue)
          if (uriValue != null) return Uri(uriValue)
          return null
        }
      }
    }

    public class Builder(
      /** Attribute of the definition. */
      public var code: CodeableConcept.Builder,
      /** Specification of the definition attribute. */
      public var `value`: Value,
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

      override fun build(): DefinitionModifier =
        DefinitionModifier(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.build(),
          `value` = `value`,
        )
    }
  }

  /** A grouping for dichotomous, ordinal, or polychotomouos variables. */
  @Serializable(with = EvidenceVariableCategorySerializer::class)
  public data class Category(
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
    /** Description of the grouping. */
    public val name: String? = null,
    /** Definition of the grouping. */
    public val `value`: Value? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.name = name?.toBuilder()
      builder.`value` = `value`
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asReference(): Reference? = this as? Reference

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          referenceValue: dev.ohs.fhir.model.Reference?,
        ): Value? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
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

      /** Description of the grouping. */
      public var name: String.Builder? = null

      /** Definition of the grouping. */
      public var `value`: Value? = null

      override fun build(): Category =
        Category(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          name = name?.build(),
          `value` = `value`,
        )
    }
  }

  /**
   * How the data element is organized and where the data element (expressing the value of the
   * variable) is found in the dataset.
   */
  @Serializable(with = EvidenceVariableDataStorageSerializer::class)
  public data class DataStorage(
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
    /** The type of data used to express values of the variable. */
    public val datatype: CodeableConcept? = null,
    /**
     * The mapping (order of elements) to reach the element containing the data element in the
     * dataset.
     */
    public val path: String? = null,
    /**
     * A character or series of characters that is used within a string to signal the separation of
     * discrete values.
     *
     * The delimiter element SHOULD only be used when the datatype element is a string- or
     * text-based datatype. The delimiter element is used when the data is stored in a string which
     * contains a list or array of values.
     */
    public val delimiter: String? = null,
    /** A part of the value for a variable that is stored in 2 or more parts. */
    public val component: List<DataStorage> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.datatype = datatype?.toBuilder()
      builder.path = path?.toBuilder()
      builder.delimiter = delimiter?.toBuilder()
      builder.component = component.toBuilderList()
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

      /** The type of data used to express values of the variable. */
      public var datatype: CodeableConcept.Builder? = null

      /**
       * The mapping (order of elements) to reach the element containing the data element in the
       * dataset.
       */
      public var path: String.Builder? = null

      /**
       * A character or series of characters that is used within a string to signal the separation
       * of discrete values.
       *
       * The delimiter element SHOULD only be used when the datatype element is a string- or
       * text-based datatype. The delimiter element is used when the data is stored in a string
       * which contains a list or array of values.
       */
      public var delimiter: String.Builder? = null

      /** A part of the value for a variable that is stored in 2 or more parts. */
      public var component: MutableList<Builder> = mutableListOf()

      override fun build(): DataStorage =
        DataStorage(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          datatype = datatype?.build(),
          path = path?.build(),
          delimiter = delimiter?.build(),
          component = component.buildList(),
        )
    }
  }

  /** Limit on acceptability of data used to express values of the variable. */
  @Serializable(with = EvidenceVariableConstraintSerializer::class)
  public data class Constraint(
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
    /** The context, situation, or parameters that determine whether this constraint applies. */
    public val conditional: CodeableConcept? = null,
    /**
     * The lowest permissible value of the variable, used with variables that have a number-based
     * datatype (with or without units).
     */
    public val minimumQuantity: Quantity? = null,
    /**
     * The highest permissible value of the variable, used with variables that have a number-based
     * datatype (with or without units).
     */
    public val maximumQuantity: Quantity? = null,
    /**
     * The earliest permissible value of the variable, used with variables that have a date-based or
     * dateTime-based datatype.
     */
    public val earliestDateTime: DateTime? = null,
    /**
     * The latest permissible value of the variable, used with variables that have a date-based or
     * dateTime-based datatype.
     */
    public val latestDateTime: DateTime? = null,
    /**
     * The lowest number of characters allowed for a value of the variable, used with variables that
     * have a string-based datatype.
     */
    public val minimumStringLength: UnsignedInt? = null,
    /**
     * The highest number of characters allowed for a value of the variable, used with variables
     * that have a string-based datatype.
     */
    public val maximumStringLength: PositiveInt? = null,
    /** A rule, such as a format or other expectation, for the data values. */
    public val code: CodeableConcept? = null,
    /**
     * A rule, such as a format or other expectation, for the data values, expressed as an
     * Expression.
     */
    public val expression: Expression? = null,
    /**
     * List of anticipated values used to express value of the variable, used with variables that
     * have a codeable concept-based datatype.
     */
    public val expectedValueSet: Reference? = null,
    /**
     * List of anticipated values used to express units for the value of the variable, used with
     * variables that have a Quantity-based datatype.
     */
    public val expectedUnitsValueSet: Reference? = null,
    /**
     * Whether the value expressed for a variable is allowed to not be restricted to the expected
     * value set.
     */
    public val anyValueAllowed: Boolean? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.conditional = conditional?.toBuilder()
      builder.minimumQuantity = minimumQuantity?.toBuilder()
      builder.maximumQuantity = maximumQuantity?.toBuilder()
      builder.earliestDateTime = earliestDateTime?.toBuilder()
      builder.latestDateTime = latestDateTime?.toBuilder()
      builder.minimumStringLength = minimumStringLength?.toBuilder()
      builder.maximumStringLength = maximumStringLength?.toBuilder()
      builder.code = code?.toBuilder()
      builder.expression = expression?.toBuilder()
      builder.expectedValueSet = expectedValueSet?.toBuilder()
      builder.expectedUnitsValueSet = expectedUnitsValueSet?.toBuilder()
      builder.anyValueAllowed = anyValueAllowed?.toBuilder()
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

      /** The context, situation, or parameters that determine whether this constraint applies. */
      public var conditional: CodeableConcept.Builder? = null

      /**
       * The lowest permissible value of the variable, used with variables that have a number-based
       * datatype (with or without units).
       */
      public var minimumQuantity: Quantity.Builder? = null

      /**
       * The highest permissible value of the variable, used with variables that have a number-based
       * datatype (with or without units).
       */
      public var maximumQuantity: Quantity.Builder? = null

      /**
       * The earliest permissible value of the variable, used with variables that have a date-based
       * or dateTime-based datatype.
       */
      public var earliestDateTime: DateTime.Builder? = null

      /**
       * The latest permissible value of the variable, used with variables that have a date-based or
       * dateTime-based datatype.
       */
      public var latestDateTime: DateTime.Builder? = null

      /**
       * The lowest number of characters allowed for a value of the variable, used with variables
       * that have a string-based datatype.
       */
      public var minimumStringLength: UnsignedInt.Builder? = null

      /**
       * The highest number of characters allowed for a value of the variable, used with variables
       * that have a string-based datatype.
       */
      public var maximumStringLength: PositiveInt.Builder? = null

      /** A rule, such as a format or other expectation, for the data values. */
      public var code: CodeableConcept.Builder? = null

      /**
       * A rule, such as a format or other expectation, for the data values, expressed as an
       * Expression.
       */
      public var expression: Expression.Builder? = null

      /**
       * List of anticipated values used to express value of the variable, used with variables that
       * have a codeable concept-based datatype.
       */
      public var expectedValueSet: Reference.Builder? = null

      /**
       * List of anticipated values used to express units for the value of the variable, used with
       * variables that have a Quantity-based datatype.
       */
      public var expectedUnitsValueSet: Reference.Builder? = null

      /**
       * Whether the value expressed for a variable is allowed to not be restricted to the expected
       * value set.
       */
      public var anyValueAllowed: Boolean.Builder? = null

      override fun build(): Constraint =
        Constraint(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          conditional = conditional?.build(),
          minimumQuantity = minimumQuantity?.build(),
          maximumQuantity = maximumQuantity?.build(),
          earliestDateTime = earliestDateTime?.build(),
          latestDateTime = latestDateTime?.build(),
          minimumStringLength = minimumStringLength?.build(),
          maximumStringLength = maximumStringLength?.build(),
          code = code?.build(),
          expression = expression?.build(),
          expectedValueSet = expectedValueSet?.build(),
          expectedUnitsValueSet = expectedUnitsValueSet?.build(),
          anyValueAllowed = anyValueAllowed?.build(),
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
     * An absolute URI that is used to identify this evidence variable when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this evidence variable is (or will be) published. This URL can be the target of a
     * canonical reference. It SHALL remain the same when the evidence variable is stored on
     * different servers.
     *
     * In some cases, the resource can no longer be found at the stated url, but the url itself
     * cannot change. Implementations can use the meta.source element to indicate where the current
     * master source of the resource can be found.
     */
    public var url: Uri.Builder? = null

    /**
     * A formal identifier that is used to identify this evidence variable when it is represented in
     * other formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the evidence variable when it is
     * referenced in a specification, model, design or instance. This is an arbitrary value managed
     * by the evidence variable author and is not expected to be globally unique. For example, it
     * might be a timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no
     * expectation that versions can be placed in a lexicographical sequence. For more information
     * on versioning knowledge artifacts, refer to the Canonical Resource Management Infrastructure
     * (CRMI) implementation guide artifact versioning discussion
     * (http://hl7.org/fhir/uv/crmi/artifact-lifecycle.html#artifact-versioning).
     *
     * There may be different evidence variable instances that have the same identifier but
     * different versions. The version can be appended to the url in a reference to allow a
     * reference to a particular business version of the evidence variable with the format
     * [url]|[version]. The version SHOULD NOT contain a '#' - see
     * [Business Version](resource.html#bv-format).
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
     * A natural language name identifying the evidence variable. This name should be usable as an
     * identifier for the module by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder? = null

    /**
     * A short, descriptive, user-friendly title for the evidence variable.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * The short title provides an alternate title for use in informal descriptive contexts where
     * the full, formal title is not necessary.
     */
    public var shortTitle: String.Builder? = null

    /** Display of the suggested method of how to cite this EvidenceVariable. */
    public var citeAs: Markdown.Builder? = null

    /**
     * The status of this EvidenceVariable. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of evidence variables that are appropriate for use versus not.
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
     * The date (and optionally time) when the evidence variable was last significantly changed. The
     * date must change when the business version changes and it must change if the status code
     * changes. In addition, it should change when the substantive content of the evidence variable
     * changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the evidence variable. Additional specific
     * dates may be added as extensions or be found by consulting Provenances associated with past
     * versions of the resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * An individual or organization primarily involved in the creation and maintenance of the
     * content.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     */
    public var author: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the evidence variable.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the evidence
     * variable is the organization or individual primarily responsible for the maintenance and
     * upkeep of the evidence variable. This is not necessarily the same individual or organization
     * that developed and initially authored the content. The publisher is the primary point of
     * contact for questions or issues with the evidence variable. This item SHOULD be populated
     * unless the information is available from context.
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
     * The person or entity that entered the data into the EvidenceVariable Resource instance, if
     * different than the author or creator of the intellectual property contained within the
     * EvidenceVariable Resource instance.
     *
     * The EvidenceVariable.recorder element is structured to support a name (with a string
     * datatype) and contact point information for the recorder, and is not structured to support
     * unique identifiers for the recorder. If detailed contributorship data is needed, then one can
     * create a Citation Resource for the EvidenceVariable Resource.
     */
    public var recorder: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization primarily responsible for internal coherence of the content.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     */
    public var editor: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization asserted by the publisher to be primarily responsible for
     * review of some aspect of the content.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var reviewer: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization asserted by the publisher to be responsible for officially
     * endorsing the content for use in some setting.
     *
     * Extensions to ContactDetail include: contactReference, contactAddress, and contributionTime
     * (see [Clinical Reasoning Module](clinicalreasoning-module.html)).
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var endorser: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * A natural language summary of the evidence variable.
     *
     * This description can be used to capture details such as comments about misuse, instructions
     * for clinical use and interpretation, literature references, examples from the paper world,
     * etc. It is not a rendering of the evidence variable as conveyed in the 'text' field of the
     * resource itself. This item SHOULD be populated unless the information is available from
     * context (e.g. the language of the evidence variable is presumed to be the predominant
     * language in the place the evidence variable was created).
     */
    public var description: Markdown.Builder? = null

    /** A human-readable string to clarify or explain concepts about the resource. */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate evidence variable instances.
     *
     * When multiple useContexts are specified, there is no expectation that all or any of the
     * contexts apply.
     */
    public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

    /**
     * Explanation of why this EvidenceVariable is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the EvidenceVariable. Instead, it provides
     * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
     * may be used to point to source materials or specifications that drove the structure of this
     * EvidenceVariable.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A copyright statement relating to the EvidenceVariable and/or its contents. Copyright
     * statements are legal notices of intellectual property ownership and may include restrictions
     * on the use and publishing of the EvidenceVariable.
     */
    public var copyright: Markdown.Builder? = null

    /**
     * A short string (<50 characters), suitable for inclusion in a page footer that identifies the
     * copyright holder, effective period, and optionally whether rights are restricted . (e.g. 'All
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
     * The period during which the resource content was or is planned to be in active use.
     *
     * The effective period for an EvidenceVariable determines when the content is applicable for
     * usage and is independent of publication and review dates. For example, a variable intended to
     * be used for the year 2016 might be published in 2015.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var effectivePeriod: Period.Builder? = null

    /**
     * Relationships that this EvidenceVariable has with other FHIR or non-FHIR resources that
     * already exist.
     */
    public var relatesTo: MutableList<RelatesTo.Builder> = mutableListOf()

    /**
     * True if the actual variable measured, false if a conceptual representation of the intended
     * variable.
     */
    public var `actual`: Boolean.Builder? = null

    /** The meaning of the evidence variable. */
    public var definition: CodeableReference.Builder? = null

    /** Further specification of the definition. */
    public var definitionModifier: MutableList<DefinitionModifier.Builder> = mutableListOf()

    /**
     * The method of handling in statistical analysis.
     *
     * See the Evidence Based Medicine on FHIR Implementation Guide (https://hl7.org/fhir/uv/ebm)
     * for Extensible and Preferred value sets for evidence-related terminologies.
     */
    public var handling: CodeableConcept.Builder? = null

    /** A grouping for dichotomous, ordinal, or polychotomouos variables. */
    public var category: MutableList<Category.Builder> = mutableListOf()

    /**
     * The context, situation, or parameters that determine whether the data is obtained to
     * determine the value of the variable.
     */
    public var conditional: Expression.Builder? = null

    /** Classification of the variable. */
    public var classifier: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * How the data element is organized and where the data element (expressing the value of the
     * variable) is found in the dataset.
     */
    public var dataStorage: MutableList<DataStorage.Builder> = mutableListOf()

    /**
     * When the variable is observed in relation to a reference point in time defined by context or
     * event.
     */
    public var timing: RelativeTime.Builder? = null

    /** When the variable is observed in relation to calendar dates and times. */
    public var period: Period.Builder? = null

    /** Limit on acceptability of data used to express values of the variable. */
    public var constraint: MutableList<Constraint.Builder> = mutableListOf()

    /** A method or transformation applied for missing data. */
    public var missingDataMeaning: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** A method or transformation applied for data that does not match required patterns. */
    public var unacceptableDataHandling: MutableList<CodeableConcept.Builder> = mutableListOf()

    override fun build(): EvidenceVariable =
      EvidenceVariable(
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
        shortTitle = shortTitle?.build(),
        citeAs = citeAs?.build(),
        status = status,
        experimental = experimental?.build(),
        date = date?.build(),
        author = author.buildList(),
        publisher = publisher?.build(),
        contact = contact.buildList(),
        recorder = recorder.buildList(),
        editor = editor.buildList(),
        reviewer = reviewer.buildList(),
        endorser = endorser.buildList(),
        description = description?.build(),
        note = note.buildList(),
        useContext = useContext.buildList(),
        purpose = purpose?.build(),
        copyright = copyright?.build(),
        copyrightLabel = copyrightLabel?.build(),
        approvalDate = approvalDate?.build(),
        lastReviewDate = lastReviewDate?.build(),
        effectivePeriod = effectivePeriod?.build(),
        relatesTo = relatesTo.buildList(),
        `actual` = `actual`?.build(),
        definition = definition?.build(),
        definitionModifier = definitionModifier.buildList(),
        handling = handling?.build(),
        category = category.buildList(),
        conditional = conditional?.build(),
        classifier = classifier.buildList(),
        dataStorage = dataStorage.buildList(),
        timing = timing?.build(),
        period = period?.build(),
        constraint = constraint.buildList(),
        missingDataMeaning = missingDataMeaning.buildList(),
        unacceptableDataHandling = unacceptableDataHandling.buildList(),
      )
  }
}
