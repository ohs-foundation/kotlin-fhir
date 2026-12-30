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

import dev.ohs.fhir.model.serializers.PlanDefinitionActionConditionSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActionDynamicValueSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActionInputSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActionOutputSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActionParticipantSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActionRelatedActionSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActionSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActorOptionSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionActorSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionGoalSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionGoalTargetSerializer
import dev.ohs.fhir.model.serializers.PlanDefinitionSerializer
import dev.ohs.fhir.model.terminologies.ActionApplicabilityBehavior
import dev.ohs.fhir.model.terminologies.ActionCardinalityBehavior
import dev.ohs.fhir.model.terminologies.ActionConditionKind
import dev.ohs.fhir.model.terminologies.ActionGroupingBehavior
import dev.ohs.fhir.model.terminologies.ActionParticipantType
import dev.ohs.fhir.model.terminologies.ActionPrecheckBehavior
import dev.ohs.fhir.model.terminologies.ActionRelationshipType
import dev.ohs.fhir.model.terminologies.ActionRequiredBehavior
import dev.ohs.fhir.model.terminologies.ActionSelectionBehavior
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.RequestPriority
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * This resource allows for the definition of various types of plans as a sharable, consumable, and
 * executable artifact. The resource is general enough to support the description of a broad range
 * of clinical and non-clinical artifacts such as clinical decision support rules, order sets,
 * protocols, drug quality specifications, and drug manufacturing process.
 */
@Serializable(with = PlanDefinitionSerializer::class)
@SerialName("PlanDefinition")
public data class PlanDefinition(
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
   * An absolute URI that is used to identify this plan definition when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * plan definition is (or will be) published. This URL can be the target of a canonical reference.
   * It SHALL remain the same when the plan definition is stored on different servers.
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
   * A formal identifier that is used to identify this plan definition when it is represented in
   * other formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the plan definition when it is
   * referenced in a specification, model, design or instance. This is an arbitrary value managed by
   * the plan definition author and is not expected to be globally unique. For example, it might be
   * a timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no expectation
   * that versions can be placed in a lexicographical sequence. For more information on versioning
   * knowledge artifacts, refer to the Canonical Resource Management Infrastructure (CRMI)
   * implementation guide artifact versioning discussion
   * (http://hl7.org/fhir/uv/crmi/artifact-lifecycle.html#artifact-versioning).
   *
   * There may be different plan definition instances that have the same identifier but different
   * versions. The version can be appended to the url in a reference to allow a reference to a
   * particular business version of the plan definition with the format [url]|[version]. The version
   * SHOULD NOT contain a '#' - see [Business Version](resource.html#bv-format).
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
   * A natural language name identifying the plan definition. This name should be usable as an
   * identifier for the module by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * name to ensure that it is machine-processing friendly.
   */
  public val name: String? = null,
  /**
   * A short, descriptive, user-friendly title for the plan definition.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * An explanatory or alternate title for the plan definition giving additional information about
   * its content.
   */
  public val subtitle: String? = null,
  /**
   * A high-level category for the plan definition that distinguishes the kinds of systems that
   * would be interested in the plan definition.
   */
  public val type: CodeableConcept? = null,
  /**
   * The status of this plan definition. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of plan definitions that are appropriate for use versus not.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val status: Enumeration<PublicationStatus>,
  /**
   * A Boolean value to indicate that this plan definition is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of plan definitions that are appropriate for use versus not.. Experimental
   * resources might include example instances in implementation guides, instances created solely
   * for testing purposes, etc
   */
  public val experimental: Boolean? = null,
  /**
   * A code, group definition, or canonical reference that describes or identifies the intended
   * subject of the plan definition. Canonical references are allowed to support the definition of
   * protocols for drug and substance quality specifications, and is allowed to reference a
   * MedicinalProductDefinition, SubstanceDefinition, AdministrableProductDefinition,
   * ManufacturedItemDefinition, or PackagedProductDefinition resource.
   *
   * Note that the choice of canonical for the subject element was introduced in R4B to support
   * pharmaceutical quality use cases. To ensure as much backwards-compatibility as possible, it is
   * recommended to only use the new canonical type with these use cases.
   */
  public val subject: Subject? = null,
  /**
   * The date (and optionally time) when the plan definition was last significantly changed. The
   * date must change when the business version changes and it must change if the status code
   * changes. In addition, it should change when the substantive content of the plan definition
   * changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the plan definition. Additional specific dates may be
   * added as extensions or be found by consulting Provenances associated with past versions of the
   * resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the plan definition.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the plan
   * definition is the organization or individual primarily responsible for the maintenance and
   * upkeep of the plan definition. This is not necessarily the same individual or organization that
   * developed and initially authored the content. The publisher is the primary point of contact for
   * questions or issues with the plan definition. This item SHOULD be populated unless the
   * information is available from context.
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
   * A free text natural language description of the plan definition from a consumer's perspective.
   *
   * This description can be used to capture details such as comments about misuse, instructions for
   * clinical use and interpretation, literature references, examples from the paper world, etc. It
   * is not a rendering of the plan definition as conveyed in the 'text' field of the resource
   * itself. This item SHOULD be populated unless the information is available from context (e.g.
   * the language of the plan definition is presumed to be the predominant language in the place the
   * plan definition was created).
   */
  public val description: Markdown? = null,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate plan definition instances.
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
   * It may be possible for the plan definition to be used in jurisdictions other than those for
   * which it was originally designed or intended.
   */
  public val jurisdiction: List<CodeableConcept> = listOf(),
  /**
   * Explanation of why this plan definition is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the plan definition. Instead, it provides
   * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
   * may be used to point to source materials or specifications that drove the structure of this
   * plan definition.
   */
  public val purpose: Markdown? = null,
  /** A detailed description of how the plan definition is used from a clinical perspective. */
  public val usage: Markdown? = null,
  /**
   * A copyright statement relating to the plan definition and/or its contents. Copyright statements
   * are notices of intellectual property ownership and can include restrictions on the use and
   * publishing of the plan definition.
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
   * The period during which the plan definition content was or is planned to be in active use.
   *
   * The effective period for a plan definition determines when the content is applicable for usage
   * and is independent of publication and review dates. For example, a plan definition intended to
   * be used for the year 2016 might be published in 2015.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val effectivePeriod: Period? = null,
  /**
   * Descriptive topics related to the content of the plan definition. Topics provide a high-level
   * categorization of the definition that can be useful for filtering and searching.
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
   * both. In addition, the successor or predecessor of a PlanDefinition SHOULD be a PlanDefinition,
   * dependencies of a PlanDefinition SHOULD reference a resource, and a PlanDefinition SHOULD NOT
   * have components.
   */
  public val relatedArtifact: List<RelatedArtifact> = listOf(),
  /** A reference to a Library resource containing any formal logic used by the plan definition. */
  public val library: List<Canonical> = listOf(),
  /**
   * A goal describes an expected outcome that activities within the plan are intended to achieve.
   * For example, weight loss, restoring an activity of daily living, obtaining herd immunity via
   * immunization, meeting a process improvement objective, meeting the acceptance criteria for a
   * test as specified by a quality specification, etc.
   */
  public val goal: List<Goal> = listOf(),
  /**
   * Actors represent the individuals or groups involved in the execution of the defined set of
   * activities.
   */
  public val actor: List<Actor> = listOf(),
  /**
   * An action or group of actions to be taken as part of the plan. For example, in clinical care,
   * an action would be to prescribe a particular indicated medication, or perform a particular test
   * as appropriate. In pharmaceutical quality, an action would be the test that needs to be
   * performed on a drug product as defined in the quality specification or the steps that are
   * planned in a manufacturing process of a drug product or a drug substance.
   *
   * Note that there is overlap between many of the elements defined here and the ActivityDefinition
   * resource. When an ActivityDefinition is referenced (using the definition element), the
   * overlapping elements in the plan override the content of the referenced ActivityDefinition
   * unless otherwise documented in the specific elements. See the PlanDefinition resource for more
   * detailed information.
   */
  public val action: List<Action> = listOf(),
  /**
   * If a CodeableConcept is present, it indicates the pre-condition for performing the service. For
   * example "pain", "on flare-up", etc.
   */
  public val asNeeded: AsNeeded? = null,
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
    builder.type = type?.toBuilder()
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
    builder.topic = topic.toBuilderList()
    builder.author = author.toBuilderList()
    builder.editor = editor.toBuilderList()
    builder.reviewer = reviewer.toBuilderList()
    builder.endorser = endorser.toBuilderList()
    builder.relatedArtifact = relatedArtifact.toBuilderList()
    builder.library = library.toBuilderList()
    builder.goal = goal.toBuilderList()
    builder.actor = actor.toBuilderList()
    builder.action = action.toBuilderList()
    builder.asNeeded = asNeeded
    return builder
  }

  /**
   * A goal describes an expected outcome that activities within the plan are intended to achieve.
   * For example, weight loss, restoring an activity of daily living, obtaining herd immunity via
   * immunization, meeting a process improvement objective, meeting the acceptance criteria for a
   * test as specified by a quality specification, etc.
   */
  @Serializable(with = PlanDefinitionGoalSerializer::class)
  public data class Goal(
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
    /** Indicates a category the goal falls within. */
    public val category: CodeableConcept? = null,
    /**
     * Human-readable and/or coded description of a specific desired objective of care, such as
     * "control blood pressure" or "negotiate an obstacle course" or "dance with child at wedding".
     *
     * If no code is available, use CodeableConcept.text.
     */
    public val description: CodeableConcept,
    /**
     * Identifies the expected level of importance associated with reaching/sustaining the defined
     * goal.
     */
    public val priority: CodeableConcept? = null,
    /** The event after which the goal should begin being pursued. */
    public val start: CodeableConcept? = null,
    /** Identifies problems, conditions, issues, or concerns the goal is intended to address. */
    public val addresses: List<CodeableConcept> = listOf(),
    /**
     * Didactic or other informational resources associated with the goal that provide further
     * supporting information about the goal. Information resources can include inline text
     * commentary and links to web resources.
     */
    public val documentation: List<RelatedArtifact> = listOf(),
    /** Indicates what should be done and within what timeframe. */
    public val target: List<Target> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(description.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.category = category?.toBuilder()
      builder.priority = priority?.toBuilder()
      builder.start = start?.toBuilder()
      builder.addresses = addresses.toBuilderList()
      builder.documentation = documentation.toBuilderList()
      builder.target = target.toBuilderList()
      return builder
    }

    /** Indicates what should be done and within what timeframe. */
    @Serializable(with = PlanDefinitionGoalTargetSerializer::class)
    public data class Target(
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
       * The parameter whose value is to be tracked, e.g. body weight, blood pressure, or hemoglobin
       * A1c level.
       */
      public val measure: CodeableConcept? = null,
      /**
       * The target value of the measure to be achieved to signify fulfillment of the goal, e.g. 150
       * pounds or 7.0%, or in the case of pharmaceutical quality - NMT 0.6%, Clear solution, etc.
       * Either the high or low or both values of the range can be specified. When a low value is
       * missing, it indicates that the goal is achieved at any value at or below the high value.
       * Similarly, if the high value is missing, it indicates that the goal is achieved at any
       * value at or above the low value.
       *
       * A CodeableConcept with just a text would be used instead of a string if the field was
       * usually coded, or if the type associated with the goal.target.measure defines a coded
       * value.
       */
      public val detail: Detail? = null,
      /** Indicates the timeframe after the start of the goal in which the goal should be met. */
      public val due: Duration? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.measure = measure?.toBuilder()
        builder.detail = detail
        builder.due = due?.toBuilder()
        return builder
      }

      public sealed interface Detail : FhirChoice {
        public fun asQuantity(): Quantity? = this as? Quantity

        public fun asRange(): Range? = this as? Range

        public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

        public fun asString(): String? = this as? String

        public fun asBoolean(): Boolean? = this as? Boolean

        public fun asInteger(): Integer? = this as? Integer

        public fun asRatio(): Ratio? = this as? Ratio

        public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Detail

        public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Detail

        public data class CodeableConcept(
          override val `value`: dev.ohs.fhir.model.CodeableConcept
        ) : Detail

        public data class String(override val `value`: dev.ohs.fhir.model.String) : Detail

        public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Detail

        public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Detail

        public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : Detail

        public companion object {
          internal fun from(
            quantityValue: dev.ohs.fhir.model.Quantity?,
            rangeValue: dev.ohs.fhir.model.Range?,
            codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
            stringValue: dev.ohs.fhir.model.String?,
            booleanValue: dev.ohs.fhir.model.Boolean?,
            integerValue: dev.ohs.fhir.model.Integer?,
            ratioValue: dev.ohs.fhir.model.Ratio?,
          ): Detail? {
            if (quantityValue != null) return Quantity(quantityValue)
            if (rangeValue != null) return Range(rangeValue)
            if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
            if (stringValue != null) return String(stringValue)
            if (booleanValue != null) return Boolean(booleanValue)
            if (integerValue != null) return Integer(integerValue)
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

        /**
         * The parameter whose value is to be tracked, e.g. body weight, blood pressure, or
         * hemoglobin A1c level.
         */
        public var measure: CodeableConcept.Builder? = null

        /**
         * The target value of the measure to be achieved to signify fulfillment of the goal, e.g.
         * 150 pounds or 7.0%, or in the case of pharmaceutical quality - NMT 0.6%, Clear solution,
         * etc. Either the high or low or both values of the range can be specified. When a low
         * value is missing, it indicates that the goal is achieved at any value at or below the
         * high value. Similarly, if the high value is missing, it indicates that the goal is
         * achieved at any value at or above the low value.
         *
         * A CodeableConcept with just a text would be used instead of a string if the field was
         * usually coded, or if the type associated with the goal.target.measure defines a coded
         * value.
         */
        public var detail: Detail? = null

        /** Indicates the timeframe after the start of the goal in which the goal should be met. */
        public var due: Duration.Builder? = null

        override fun build(): Target =
          Target(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            measure = measure?.build(),
            detail = detail,
            due = due?.build(),
          )
      }
    }

    public class Builder(
      /**
       * Human-readable and/or coded description of a specific desired objective of care, such as
       * "control blood pressure" or "negotiate an obstacle course" or "dance with child at
       * wedding".
       *
       * If no code is available, use CodeableConcept.text.
       */
      public var description: CodeableConcept.Builder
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

      /** Indicates a category the goal falls within. */
      public var category: CodeableConcept.Builder? = null

      /**
       * Identifies the expected level of importance associated with reaching/sustaining the defined
       * goal.
       */
      public var priority: CodeableConcept.Builder? = null

      /** The event after which the goal should begin being pursued. */
      public var start: CodeableConcept.Builder? = null

      /** Identifies problems, conditions, issues, or concerns the goal is intended to address. */
      public var addresses: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Didactic or other informational resources associated with the goal that provide further
       * supporting information about the goal. Information resources can include inline text
       * commentary and links to web resources.
       */
      public var documentation: MutableList<RelatedArtifact.Builder> = mutableListOf()

      /** Indicates what should be done and within what timeframe. */
      public var target: MutableList<Target.Builder> = mutableListOf()

      override fun build(): Goal =
        Goal(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          category = category?.build(),
          description = description.build(),
          priority = priority?.build(),
          start = start?.build(),
          addresses = addresses.buildList(),
          documentation = documentation.buildList(),
          target = target.buildList(),
        )
    }
  }

  /**
   * Actors represent the individuals or groups involved in the execution of the defined set of
   * activities.
   */
  @Serializable(with = PlanDefinitionActorSerializer::class)
  public data class Actor(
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
    /** A descriptive label for the actor. */
    public val title: String? = null,
    /** A description of how the actor fits into the overall actions of the plan definition. */
    public val description: Markdown? = null,
    /** The characteristics of the candidates that could serve as the actor. */
    public val option: List<Option>,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(option.toBuilderList())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.title = title?.toBuilder()
      builder.description = description?.toBuilder()
      return builder
    }

    /** The characteristics of the candidates that could serve as the actor. */
    @Serializable(with = PlanDefinitionActorOptionSerializer::class)
    public data class Option(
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
      /** The type of participant in the action. */
      public val type: Enumeration<ActionParticipantType>? = null,
      /** The type of participant in the action. */
      public val typeCanonical: Canonical? = null,
      /**
       * The type of participant in the action.
       *
       * When this element is a reference, it SHOULD be a reference to a definitional resource (for
       * example, a location type, rather than a specific location). Note that specimen as a
       * participant in cell-line research is acceptable, but specimen in clinical research would
       * typically be represented as the focus rather the subject.
       */
      public val typeReference: Reference? = null,
      /** The role the participant should play in performing the described action. */
      public val role: CodeableConcept? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.type = type
        builder.typeCanonical = typeCanonical?.toBuilder()
        builder.typeReference = typeReference?.toBuilder()
        builder.role = role?.toBuilder()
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

        /** The type of participant in the action. */
        public var type: Enumeration<ActionParticipantType>? = null

        /** The type of participant in the action. */
        public var typeCanonical: Canonical.Builder? = null

        /**
         * The type of participant in the action.
         *
         * When this element is a reference, it SHOULD be a reference to a definitional resource
         * (for example, a location type, rather than a specific location). Note that specimen as a
         * participant in cell-line research is acceptable, but specimen in clinical research would
         * typically be represented as the focus rather the subject.
         */
        public var typeReference: Reference.Builder? = null

        /** The role the participant should play in performing the described action. */
        public var role: CodeableConcept.Builder? = null

        override fun build(): Option =
          Option(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            type = type,
            typeCanonical = typeCanonical?.build(),
            typeReference = typeReference?.build(),
            role = role?.build(),
          )
      }
    }

    public class Builder(
      /** The characteristics of the candidates that could serve as the actor. */
      public var option: MutableList<Option.Builder>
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

      /** A descriptive label for the actor. */
      public var title: String.Builder? = null

      /** A description of how the actor fits into the overall actions of the plan definition. */
      public var description: Markdown.Builder? = null

      override fun build(): Actor =
        Actor(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          title = title?.build(),
          description = description?.build(),
          option = option.buildList(),
        )
    }
  }

  /**
   * An action or group of actions to be taken as part of the plan. For example, in clinical care,
   * an action would be to prescribe a particular indicated medication, or perform a particular test
   * as appropriate. In pharmaceutical quality, an action would be the test that needs to be
   * performed on a drug product as defined in the quality specification or the steps that are
   * planned in a manufacturing process of a drug product or a drug substance.
   */
  @Serializable(with = PlanDefinitionActionSerializer::class)
  public data class Action(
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
     * An identifier that is unique within the PlanDefinition to allow linkage within the realized
     * CarePlan and/or RequestOrchestration.
     */
    public val linkId: String? = null,
    /**
     * A user-visible prefix for the action. For example a section or item numbering such as 1. or
     * A.
     */
    public val prefix: String? = null,
    /**
     * The textual description of the action displayed to a user. For example, when the action is a
     * test to be performed, the title would be the title of the test such as Assay by HPLC.
     */
    public val title: String? = null,
    /** A brief description of the action used to provide a summary to display to the user. */
    public val description: Markdown? = null,
    /**
     * A text equivalent of the action to be performed. This provides a human-interpretable
     * description of the action when the definition is consumed by a system that might not be
     * capable of interpreting it dynamically.
     */
    public val textEquivalent: Markdown? = null,
    /** Indicates how quickly the action should be addressed with respect to other actions. */
    public val priority: Enumeration<RequestPriority>? = null,
    /**
     * A code that provides a meaning, grouping, or classification for the action or action group.
     * For example, a section may have a LOINC code for the section of a documentation template. In
     * pharmaceutical quality, an action (Test) such as pH could be classified as a physical
     * property.
     */
    public val code: CodeableConcept? = null,
    /**
     * A description of why this action is necessary or appropriate.
     *
     * This is different than the clinical evidence documentation, it's an actual business
     * description of the reason for performing the action.
     */
    public val reason: List<CodeableConcept> = listOf(),
    /**
     * Didactic or other informational resources associated with the action that can be provided to
     * the CDS recipient. Information resources can include inline text commentary and links to web
     * resources.
     */
    public val documentation: List<RelatedArtifact> = listOf(),
    /**
     * Identifies goals that this action supports. The reference must be to a goal element defined
     * within this plan definition. In pharmaceutical quality, a goal represents acceptance criteria
     * (Goal) for a given action (Test), so the goalId would be the unique id of a defined goal
     * element establishing the acceptance criteria for the action.
     */
    public val goalId: List<String> = listOf(),
    /**
     * A code, group definition, or canonical reference that describes the intended subject of the
     * action and its children, if any. Canonical references are allowed to support the definition
     * of protocols for drug and substance quality specifications, and is allowed to reference a
     * MedicinalProductDefinition, SubstanceDefinition, AdministrableProductDefinition,
     * ManufacturedItemDefinition, or PackagedProductDefinition resource.
     *
     * The subject of an action overrides the subject at a parent action or on the root of the
     * PlanDefinition if specified.
     *
     * In addition, because the subject needs to be resolved during realization, use of subjects in
     * actions (or in the ActivityDefinition referenced by the action) resolves based on the set of
     * subjects supplied in context and by type (i.e. the patient subject would resolve to a
     * resource of type Patient).
     */
    public val subject: Subject? = null,
    /**
     * A description of when the action should be triggered. When multiple triggers are specified on
     * an action, any triggering event invokes the action.
     */
    public val trigger: List<TriggerDefinition> = listOf(),
    /**
     * An expression that describes applicability criteria or start/stop conditions for the action.
     *
     * If no applicability conditions are present, the action is considered applicable (i.e. it
     * should be performed). When multiple conditions of the same kind are present, the effects are
     * combined using AND semantics, so the overall condition is true only if all the conditions are
     * true. Conditions of different kinds are always considered separately (e.g. applicability and
     * start criteria are never considered together)
     */
    public val condition: List<Condition> = listOf(),
    /** Defines input data requirements for the action. */
    public val input: List<Input> = listOf(),
    /** Defines the outputs of the action, if any. */
    public val output: List<Output> = listOf(),
    /**
     * A relationship to another action such as "before" or "30-60 minutes after start of".
     *
     * When an action depends on multiple actions, the meaning is that all actions are dependencies,
     * rather than that any of the actions are a dependency.
     */
    public val relatedAction: List<RelatedAction> = listOf(),
    /**
     * An optional value describing when the action should be performed.
     *
     * The intent of the timing element is to provide timing when the action should be performed. As
     * a definitional resource, this timing is interpreted as part of an apply operation so that the
     * timing of the result actions in a CarePlan or RequestOrchestration, for example, would be
     * specified by evaluating the timing definition in the context of the apply and setting the
     * resulting timing on the appropriate elements of the target resource. If the timing is an Age,
     * the activity is expected to be performed when the subject is the given Age. When the timing
     * is a Duration, the activity is expected to be performed within the specified duration from
     * the apply. When the timing is a Range, it may be a range of Ages or Durations, providing a
     * range for the expected timing of the resulting activity. When the timing is a Timing, it is
     * establishing a schedule for the timing of the resulting activity.
     */
    public val timing: Timing? = null,
    /**
     * Identifies the facility where the action will occur; e.g. home, hospital, specific clinic,
     * etc.
     *
     * May reference a specific clinical location or may just identify a type of location.
     */
    public val location: CodeableReference? = null,
    /** Indicates who should participate in performing the action described. */
    public val participant: List<Participant> = listOf(),
    /** The type of action to perform (create, update, remove). */
    public val type: CodeableConcept? = null,
    /**
     * All - meaning the applicability of each child action is evaluated independently; if a child
     * action is applicable according to the applicability criteria, it is applied. Any - meaning
     * that each child action is evaluated in order, and the first action that returns an
     * applicability of true will be applied, and processing of the parent action will stop. If not
     * specified, the default behavior of All is used.
     */
    public val applicabilityBehavior: Enumeration<ActionApplicabilityBehavior>? = null,
    /** Defines the grouping behavior for the action and its children. */
    public val groupingBehavior: Enumeration<ActionGroupingBehavior>? = null,
    /** Defines the selection behavior for the action and its children. */
    public val selectionBehavior: Enumeration<ActionSelectionBehavior>? = null,
    /** Defines the required behavior for the action. */
    public val requiredBehavior: Enumeration<ActionRequiredBehavior>? = null,
    /** Defines whether the action should usually be preselected. */
    public val precheckBehavior: Enumeration<ActionPrecheckBehavior>? = null,
    /** Defines whether the action can be selected multiple times. */
    public val cardinalityBehavior: Enumeration<ActionCardinalityBehavior>? = null,
    /**
     * A reference to an ActivityDefinition that describes the action to be taken in detail, a
     * Measure defining a measure to be evaluated, a MessageDefinition describing a message to be
     * sent, a PlanDefinition that describes a series of actions to be taken, a Questionnaire that
     * should be filled out, a SpecimenDefinition describing a specimen to be collected, an
     * ObservationDefinition that specifies what observation should be captured, or an
     * OperationDefinition that specifies what operation should be invoked. When the value is a uri,
     * it is intended to be a reference to non-FHIR content that characterizes the action to be
     * performed. This option is allowed to enable the PlanDefinition to be used to provide
     * semi-structured representation, when the guidance is not computable, but there is still value
     * in elaborating the overall structure with a PlanDefinition. The intended behavior when a
     * definitionUri is realized as part of an apply is that it is copied to the resulting
     * RequestOrchestration so that it is available to the consuming system. How that system
     * interprets that uri is not specified.
     *
     * Note that the definition is optional, and if no definition is specified, a dynamicValue with
     * a root ($this) path can be used to define the entire resource dynamically. If the reference
     * is to an ActivityDefinition or a PlanDefinition, the realization processing documented in
     * those resources is followed. For the other definitional resource types, implementations
     * SHOULD realize the action as a Task resource with a focus of the definitional resource to
     * indicate that the activity should be carried out (e.g. evaluating a measure, gathering a
     * specimen, filling out a questionnaire, sending a message, invoking an operation, etc.).
     */
    public val definition: Definition? = null,
    /**
     * A reference to a StructureMap resource that defines a transform that can be executed to
     * produce the intent resource using the ActivityDefinition instance as the input.
     *
     * Note that when a referenced ActivityDefinition also defines a transform, the transform
     * specified here generally takes precedence. In addition, if both a transform and dynamic
     * values are specific, the dynamic values are applied to the result of the transform.
     */
    public val transform: Canonical? = null,
    /**
     * Customizations that should be applied to the statically defined resource. For example, if the
     * dosage of a medication must be computed based on the patient's weight, a customization would
     * be used to specify an expression that calculated the weight, and the path on the resource
     * that would contain the result.
     *
     * Dynamic values are applied in the order in which they are defined in the PlanDefinition
     * resource. Note that when dynamic values are also specified by a referenced
     * ActivityDefinition, the dynamicValues from the ActivityDefinition are applied first, followed
     * by the dynamicValues specified here. In addition, if both a transform and dynamic values are
     * specific, the dynamic values are applied to the result of the transform.
     */
    public val dynamicValue: List<DynamicValue> = listOf(),
    /**
     * Sub actions that are contained within the action. The behavior of this action determines the
     * functionality of the sub-actions. For example, a selection behavior of at-most-one indicates
     * that of the sub-actions, at most one may be chosen as part of realizing the action
     * definition.
     */
    public val action: List<Action> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.linkId = linkId?.toBuilder()
      builder.prefix = prefix?.toBuilder()
      builder.title = title?.toBuilder()
      builder.description = description?.toBuilder()
      builder.textEquivalent = textEquivalent?.toBuilder()
      builder.priority = priority
      builder.code = code?.toBuilder()
      builder.reason = reason.toBuilderList()
      builder.documentation = documentation.toBuilderList()
      builder.goalId = goalId.toBuilderList()
      builder.subject = subject
      builder.trigger = trigger.toBuilderList()
      builder.condition = condition.toBuilderList()
      builder.input = input.toBuilderList()
      builder.output = output.toBuilderList()
      builder.relatedAction = relatedAction.toBuilderList()
      builder.timing = timing
      builder.location = location?.toBuilder()
      builder.participant = participant.toBuilderList()
      builder.type = type?.toBuilder()
      builder.applicabilityBehavior = applicabilityBehavior
      builder.groupingBehavior = groupingBehavior
      builder.selectionBehavior = selectionBehavior
      builder.requiredBehavior = requiredBehavior
      builder.precheckBehavior = precheckBehavior
      builder.cardinalityBehavior = cardinalityBehavior
      builder.definition = definition
      builder.transform = transform?.toBuilder()
      builder.dynamicValue = dynamicValue.toBuilderList()
      builder.action = action.toBuilderList()
      return builder
    }

    /**
     * An expression that describes applicability criteria or start/stop conditions for the action.
     */
    @Serializable(with = PlanDefinitionActionConditionSerializer::class)
    public data class Condition(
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
       * The kind of condition.
       *
       * Applicability criteria are used to determine immediate applicability when a plan definition
       * is applied to a given context. Start and stop criteria are carried through application and
       * used to describe enter/exit criteria for an action.
       */
      public val kind: Enumeration<ActionConditionKind>,
      /**
       * An expression that returns true or false, indicating whether the condition is satisfied.
       *
       * The expression may be inlined or may be a reference to a named expression within a logic
       * library referenced by the library element.
       */
      public val expression: Expression? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(kind)
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.expression = expression?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * The kind of condition.
         *
         * Applicability criteria are used to determine immediate applicability when a plan
         * definition is applied to a given context. Start and stop criteria are carried through
         * application and used to describe enter/exit criteria for an action.
         */
        public var kind: Enumeration<ActionConditionKind>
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
         * An expression that returns true or false, indicating whether the condition is satisfied.
         *
         * The expression may be inlined or may be a reference to a named expression within a logic
         * library referenced by the library element.
         */
        public var expression: Expression.Builder? = null

        override fun build(): Condition =
          Condition(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            kind = kind,
            expression = expression?.build(),
          )
      }
    }

    /** Defines input data requirements for the action. */
    @Serializable(with = PlanDefinitionActionInputSerializer::class)
    public data class Input(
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
       * A human-readable label for the data requirement used to label data flows in BPMN or similar
       * diagrams. Also provides a human readable label when rendering the data requirement that
       * conveys its purpose to human readers.
       */
      public val title: String? = null,
      /** Defines the data that is to be provided as input to the action. */
      public val requirement: DataRequirement? = null,
      /**
       * Points to an existing input or output element that provides data to this input.
       *
       * The relatedData element allows indicating that an input to a parent action is an input to
       * specific child actions. It also allows the output of one action to be identified as the
       * input to a different action
       */
      public val relatedData: String? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.title = title?.toBuilder()
        builder.requirement = requirement?.toBuilder()
        builder.relatedData = relatedData?.toBuilder()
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
         * A human-readable label for the data requirement used to label data flows in BPMN or
         * similar diagrams. Also provides a human readable label when rendering the data
         * requirement that conveys its purpose to human readers.
         */
        public var title: String.Builder? = null

        /** Defines the data that is to be provided as input to the action. */
        public var requirement: DataRequirement.Builder? = null

        /**
         * Points to an existing input or output element that provides data to this input.
         *
         * The relatedData element allows indicating that an input to a parent action is an input to
         * specific child actions. It also allows the output of one action to be identified as the
         * input to a different action
         */
        public var relatedData: String.Builder? = null

        override fun build(): Input =
          Input(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            title = title?.build(),
            requirement = requirement?.build(),
            relatedData = relatedData?.build(),
          )
      }
    }

    /** Defines the outputs of the action, if any. */
    @Serializable(with = PlanDefinitionActionOutputSerializer::class)
    public data class Output(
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
       * A human-readable label for the data requirement used to label data flows in BPMN or similar
       * diagrams. Also provides a human readable label when rendering the data requirement that
       * conveys its purpose to human readers.
       */
      public val title: String? = null,
      /** Defines the data that results as output from the action. */
      public val requirement: DataRequirement? = null,
      /**
       * Points to an existing input or output element that is results as output from the action.
       *
       * The relatedData element allows indicating that the output of child action is also the
       * output of a parent action. It also allows the input of one action to be identified as the
       * output of a different action
       */
      public val relatedData: String? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.title = title?.toBuilder()
        builder.requirement = requirement?.toBuilder()
        builder.relatedData = relatedData?.toBuilder()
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
         * A human-readable label for the data requirement used to label data flows in BPMN or
         * similar diagrams. Also provides a human readable label when rendering the data
         * requirement that conveys its purpose to human readers.
         */
        public var title: String.Builder? = null

        /** Defines the data that results as output from the action. */
        public var requirement: DataRequirement.Builder? = null

        /**
         * Points to an existing input or output element that is results as output from the action.
         *
         * The relatedData element allows indicating that the output of child action is also the
         * output of a parent action. It also allows the input of one action to be identified as the
         * output of a different action
         */
        public var relatedData: String.Builder? = null

        override fun build(): Output =
          Output(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            title = title?.build(),
            requirement = requirement?.build(),
            relatedData = relatedData?.build(),
          )
      }
    }

    /** A relationship to another action such as "before" or "30-60 minutes after start of". */
    @Serializable(with = PlanDefinitionActionRelatedActionSerializer::class)
    public data class RelatedAction(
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
      /** The element id of the target related action. */
      public val targetId: String,
      /** The relationship of the start of this action to the related action. */
      public val relationship: Enumeration<ActionRelationshipType>,
      /** The relationship of the end of this action to the related action. */
      public val endRelationship: Enumeration<ActionRelationshipType>? = null,
      /**
       * A duration or range of durations to apply to the relationship. For example, 30-60 minutes
       * before.
       */
      public val offset: Offset? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder =
          Builder(
            targetId.toBuilder(),
            relationship,
          )
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.endRelationship = endRelationship
        builder.offset = offset
        return builder
      }

      public sealed interface Offset : FhirChoice {
        public fun asDuration(): Duration? = this as? Duration

        public fun asRange(): Range? = this as? Range

        public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : Offset

        public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Offset

        public companion object {
          internal fun from(
            durationValue: dev.ohs.fhir.model.Duration?,
            rangeValue: dev.ohs.fhir.model.Range?,
          ): Offset? {
            if (durationValue != null) return Duration(durationValue)
            if (rangeValue != null) return Range(rangeValue)
            return null
          }
        }
      }

      public class Builder(
        /** The element id of the target related action. */
        public var targetId: String.Builder,
        /** The relationship of the start of this action to the related action. */
        public var relationship: Enumeration<ActionRelationshipType>,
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

        /** The relationship of the end of this action to the related action. */
        public var endRelationship: Enumeration<ActionRelationshipType>? = null

        /**
         * A duration or range of durations to apply to the relationship. For example, 30-60 minutes
         * before.
         */
        public var offset: Offset? = null

        override fun build(): RelatedAction =
          RelatedAction(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            targetId = targetId.build(),
            relationship = relationship,
            endRelationship = endRelationship,
            offset = offset,
          )
      }
    }

    /** Indicates who should participate in performing the action described. */
    @Serializable(with = PlanDefinitionActionParticipantSerializer::class)
    public data class Participant(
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
      /** A reference to the id element of the actor who will participate in this action. */
      public val actorId: String? = null,
      /** The type of participant in the action. */
      public val type: Enumeration<ActionParticipantType>? = null,
      /** The type of participant in the action. */
      public val typeCanonical: Canonical? = null,
      /**
       * The type of participant in the action.
       *
       * When this element is a reference, it SHOULD be a reference to a definitional resource (for
       * example, a location type, rather than a specific location). Note that specimen as a
       * participant in cell-line research is acceptable, but specimen in clinical research would
       * typically be represented as the focus rather the subject.
       */
      public val typeReference: Reference? = null,
      /** The role the participant should play in performing the described action. */
      public val role: CodeableConcept? = null,
      /**
       * Indicates how the actor will be involved in the action - author, reviewer, witness, etc.
       */
      public val function: CodeableConcept? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.actorId = actorId?.toBuilder()
        builder.type = type
        builder.typeCanonical = typeCanonical?.toBuilder()
        builder.typeReference = typeReference?.toBuilder()
        builder.role = role?.toBuilder()
        builder.function = function?.toBuilder()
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

        /** A reference to the id element of the actor who will participate in this action. */
        public var actorId: String.Builder? = null

        /** The type of participant in the action. */
        public var type: Enumeration<ActionParticipantType>? = null

        /** The type of participant in the action. */
        public var typeCanonical: Canonical.Builder? = null

        /**
         * The type of participant in the action.
         *
         * When this element is a reference, it SHOULD be a reference to a definitional resource
         * (for example, a location type, rather than a specific location). Note that specimen as a
         * participant in cell-line research is acceptable, but specimen in clinical research would
         * typically be represented as the focus rather the subject.
         */
        public var typeReference: Reference.Builder? = null

        /** The role the participant should play in performing the described action. */
        public var role: CodeableConcept.Builder? = null

        /**
         * Indicates how the actor will be involved in the action - author, reviewer, witness, etc.
         */
        public var function: CodeableConcept.Builder? = null

        override fun build(): Participant =
          Participant(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            actorId = actorId?.build(),
            type = type,
            typeCanonical = typeCanonical?.build(),
            typeReference = typeReference?.build(),
            role = role?.build(),
            function = function?.build(),
          )
      }
    }

    /**
     * Customizations that should be applied to the statically defined resource. For example, if the
     * dosage of a medication must be computed based on the patient's weight, a customization would
     * be used to specify an expression that calculated the weight, and the path on the resource
     * that would contain the result.
     */
    @Serializable(with = PlanDefinitionActionDynamicValueSerializer::class)
    public data class DynamicValue(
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
       * The path to the element to be customized. This is the path on the resource that will hold
       * the result of the calculation defined by the expression. The specified path SHALL be a
       * FHIRPath resolvable on the specified target type of the ActivityDefinition, and SHALL
       * consist only of identifiers, constant indexers, and a restricted subset of functions. The
       * path is allowed to contain qualifiers (.) to traverse sub-elements, as well as indexers
       * ([x]) to traverse multiple-cardinality sub-elements (see the
       * [Simple FHIRPath Profile](fhirpath.html#simple) for full details).
       *
       * To specify the path to the current action being realized, the %action environment variable
       * is available in this path. For example, to specify the description element of the target
       * action, the path would be %action.description. The path attribute contains a
       * [Simple FHIRPath Subset](fhirpath.html#simple) that allows path traversal, but not
       * calculation.
       */
      public val path: String? = null,
      /**
       * An expression specifying the value of the customized element.
       *
       * The expression may be inlined or may be a reference to a named expression within a logic
       * library referenced by the library element.
       */
      public val expression: Expression? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.path = path?.toBuilder()
        builder.expression = expression?.toBuilder()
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
         * The path to the element to be customized. This is the path on the resource that will hold
         * the result of the calculation defined by the expression. The specified path SHALL be a
         * FHIRPath resolvable on the specified target type of the ActivityDefinition, and SHALL
         * consist only of identifiers, constant indexers, and a restricted subset of functions. The
         * path is allowed to contain qualifiers (.) to traverse sub-elements, as well as indexers
         * ([x]) to traverse multiple-cardinality sub-elements (see the
         * [Simple FHIRPath Profile](fhirpath.html#simple) for full details).
         *
         * To specify the path to the current action being realized, the %action environment
         * variable is available in this path. For example, to specify the description element of
         * the target action, the path would be %action.description. The path attribute contains a
         * [Simple FHIRPath Subset](fhirpath.html#simple) that allows path traversal, but not
         * calculation.
         */
        public var path: String.Builder? = null

        /**
         * An expression specifying the value of the customized element.
         *
         * The expression may be inlined or may be a reference to a named expression within a logic
         * library referenced by the library element.
         */
        public var expression: Expression.Builder? = null

        override fun build(): DynamicValue =
          DynamicValue(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            path = path?.build(),
            expression = expression?.build(),
          )
      }
    }

    public sealed interface Subject : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asReference(): Reference? = this as? Reference

      public fun asCanonical(): Canonical? = this as? Canonical

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Subject

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Subject

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Subject

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          referenceValue: dev.ohs.fhir.model.Reference?,
          canonicalValue: dev.ohs.fhir.model.Canonical?,
        ): Subject? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (referenceValue != null) return Reference(referenceValue)
          if (canonicalValue != null) return Canonical(canonicalValue)
          return null
        }
      }
    }

    public sealed interface Timing : FhirChoice {
      public fun asAge(): Age? = this as? Age

      public fun asDuration(): Duration? = this as? Duration

      public fun asRange(): Range? = this as? Range

      public fun asTiming(): Timing? = this as? Timing

      public fun asRelativeTime(): RelativeTime? = this as? RelativeTime

      public data class Age(override val `value`: dev.ohs.fhir.model.Age) : Action.Timing

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : Action.Timing

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Action.Timing

      public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) : Action.Timing

      public data class RelativeTime(override val `value`: dev.ohs.fhir.model.RelativeTime) :
        Action.Timing

      public companion object {
        internal fun from(
          ageValue: dev.ohs.fhir.model.Age?,
          durationValue: dev.ohs.fhir.model.Duration?,
          rangeValue: dev.ohs.fhir.model.Range?,
          timingValue: dev.ohs.fhir.model.Timing?,
          relativeTimeValue: dev.ohs.fhir.model.RelativeTime?,
        ): Action.Timing? {
          if (ageValue != null) return Age(ageValue)
          if (durationValue != null) return Duration(durationValue)
          if (rangeValue != null) return Range(rangeValue)
          if (timingValue != null) return Timing(timingValue)
          if (relativeTimeValue != null) return RelativeTime(relativeTimeValue)
          return null
        }
      }
    }

    public sealed interface Definition : FhirChoice {
      public fun asCanonical(): Canonical? = this as? Canonical

      public fun asUri(): Uri? = this as? Uri

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Definition

      public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : Definition

      public companion object {
        internal fun from(
          canonicalValue: dev.ohs.fhir.model.Canonical?,
          uriValue: dev.ohs.fhir.model.Uri?,
        ): Definition? {
          if (canonicalValue != null) return Canonical(canonicalValue)
          if (uriValue != null) return Uri(uriValue)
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
       * An identifier that is unique within the PlanDefinition to allow linkage within the realized
       * CarePlan and/or RequestOrchestration.
       */
      public var linkId: String.Builder? = null

      /**
       * A user-visible prefix for the action. For example a section or item numbering such as 1. or
       * A.
       */
      public var prefix: String.Builder? = null

      /**
       * The textual description of the action displayed to a user. For example, when the action is
       * a test to be performed, the title would be the title of the test such as Assay by HPLC.
       */
      public var title: String.Builder? = null

      /** A brief description of the action used to provide a summary to display to the user. */
      public var description: Markdown.Builder? = null

      /**
       * A text equivalent of the action to be performed. This provides a human-interpretable
       * description of the action when the definition is consumed by a system that might not be
       * capable of interpreting it dynamically.
       */
      public var textEquivalent: Markdown.Builder? = null

      /** Indicates how quickly the action should be addressed with respect to other actions. */
      public var priority: Enumeration<RequestPriority>? = null

      /**
       * A code that provides a meaning, grouping, or classification for the action or action group.
       * For example, a section may have a LOINC code for the section of a documentation template.
       * In pharmaceutical quality, an action (Test) such as pH could be classified as a physical
       * property.
       */
      public var code: CodeableConcept.Builder? = null

      /**
       * A description of why this action is necessary or appropriate.
       *
       * This is different than the clinical evidence documentation, it's an actual business
       * description of the reason for performing the action.
       */
      public var reason: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Didactic or other informational resources associated with the action that can be provided
       * to the CDS recipient. Information resources can include inline text commentary and links to
       * web resources.
       */
      public var documentation: MutableList<RelatedArtifact.Builder> = mutableListOf()

      /**
       * Identifies goals that this action supports. The reference must be to a goal element defined
       * within this plan definition. In pharmaceutical quality, a goal represents acceptance
       * criteria (Goal) for a given action (Test), so the goalId would be the unique id of a
       * defined goal element establishing the acceptance criteria for the action.
       */
      public var goalId: MutableList<String.Builder> = mutableListOf()

      /**
       * A code, group definition, or canonical reference that describes the intended subject of the
       * action and its children, if any. Canonical references are allowed to support the definition
       * of protocols for drug and substance quality specifications, and is allowed to reference a
       * MedicinalProductDefinition, SubstanceDefinition, AdministrableProductDefinition,
       * ManufacturedItemDefinition, or PackagedProductDefinition resource.
       *
       * The subject of an action overrides the subject at a parent action or on the root of the
       * PlanDefinition if specified.
       *
       * In addition, because the subject needs to be resolved during realization, use of subjects
       * in actions (or in the ActivityDefinition referenced by the action) resolves based on the
       * set of subjects supplied in context and by type (i.e. the patient subject would resolve to
       * a resource of type Patient).
       */
      public var subject: Subject? = null

      /**
       * A description of when the action should be triggered. When multiple triggers are specified
       * on an action, any triggering event invokes the action.
       */
      public var trigger: MutableList<TriggerDefinition.Builder> = mutableListOf()

      /**
       * An expression that describes applicability criteria or start/stop conditions for the
       * action.
       *
       * If no applicability conditions are present, the action is considered applicable (i.e. it
       * should be performed). When multiple conditions of the same kind are present, the effects
       * are combined using AND semantics, so the overall condition is true only if all the
       * conditions are true. Conditions of different kinds are always considered separately (e.g.
       * applicability and start criteria are never considered together)
       */
      public var condition: MutableList<Condition.Builder> = mutableListOf()

      /** Defines input data requirements for the action. */
      public var input: MutableList<Input.Builder> = mutableListOf()

      /** Defines the outputs of the action, if any. */
      public var output: MutableList<Output.Builder> = mutableListOf()

      /**
       * A relationship to another action such as "before" or "30-60 minutes after start of".
       *
       * When an action depends on multiple actions, the meaning is that all actions are
       * dependencies, rather than that any of the actions are a dependency.
       */
      public var relatedAction: MutableList<RelatedAction.Builder> = mutableListOf()

      /**
       * An optional value describing when the action should be performed.
       *
       * The intent of the timing element is to provide timing when the action should be performed.
       * As a definitional resource, this timing is interpreted as part of an apply operation so
       * that the timing of the result actions in a CarePlan or RequestOrchestration, for example,
       * would be specified by evaluating the timing definition in the context of the apply and
       * setting the resulting timing on the appropriate elements of the target resource. If the
       * timing is an Age, the activity is expected to be performed when the subject is the given
       * Age. When the timing is a Duration, the activity is expected to be performed within the
       * specified duration from the apply. When the timing is a Range, it may be a range of Ages or
       * Durations, providing a range for the expected timing of the resulting activity. When the
       * timing is a Timing, it is establishing a schedule for the timing of the resulting activity.
       */
      public var timing: Timing? = null

      /**
       * Identifies the facility where the action will occur; e.g. home, hospital, specific clinic,
       * etc.
       *
       * May reference a specific clinical location or may just identify a type of location.
       */
      public var location: CodeableReference.Builder? = null

      /** Indicates who should participate in performing the action described. */
      public var participant: MutableList<Participant.Builder> = mutableListOf()

      /** The type of action to perform (create, update, remove). */
      public var type: CodeableConcept.Builder? = null

      /**
       * All - meaning the applicability of each child action is evaluated independently; if a child
       * action is applicable according to the applicability criteria, it is applied. Any - meaning
       * that each child action is evaluated in order, and the first action that returns an
       * applicability of true will be applied, and processing of the parent action will stop. If
       * not specified, the default behavior of All is used.
       */
      public var applicabilityBehavior: Enumeration<ActionApplicabilityBehavior>? = null

      /** Defines the grouping behavior for the action and its children. */
      public var groupingBehavior: Enumeration<ActionGroupingBehavior>? = null

      /** Defines the selection behavior for the action and its children. */
      public var selectionBehavior: Enumeration<ActionSelectionBehavior>? = null

      /** Defines the required behavior for the action. */
      public var requiredBehavior: Enumeration<ActionRequiredBehavior>? = null

      /** Defines whether the action should usually be preselected. */
      public var precheckBehavior: Enumeration<ActionPrecheckBehavior>? = null

      /** Defines whether the action can be selected multiple times. */
      public var cardinalityBehavior: Enumeration<ActionCardinalityBehavior>? = null

      /**
       * A reference to an ActivityDefinition that describes the action to be taken in detail, a
       * Measure defining a measure to be evaluated, a MessageDefinition describing a message to be
       * sent, a PlanDefinition that describes a series of actions to be taken, a Questionnaire that
       * should be filled out, a SpecimenDefinition describing a specimen to be collected, an
       * ObservationDefinition that specifies what observation should be captured, or an
       * OperationDefinition that specifies what operation should be invoked. When the value is a
       * uri, it is intended to be a reference to non-FHIR content that characterizes the action to
       * be performed. This option is allowed to enable the PlanDefinition to be used to provide
       * semi-structured representation, when the guidance is not computable, but there is still
       * value in elaborating the overall structure with a PlanDefinition. The intended behavior
       * when a definitionUri is realized as part of an apply is that it is copied to the resulting
       * RequestOrchestration so that it is available to the consuming system. How that system
       * interprets that uri is not specified.
       *
       * Note that the definition is optional, and if no definition is specified, a dynamicValue
       * with a root ($this) path can be used to define the entire resource dynamically. If the
       * reference is to an ActivityDefinition or a PlanDefinition, the realization processing
       * documented in those resources is followed. For the other definitional resource types,
       * implementations SHOULD realize the action as a Task resource with a focus of the
       * definitional resource to indicate that the activity should be carried out (e.g. evaluating
       * a measure, gathering a specimen, filling out a questionnaire, sending a message, invoking
       * an operation, etc.).
       */
      public var definition: Definition? = null

      /**
       * A reference to a StructureMap resource that defines a transform that can be executed to
       * produce the intent resource using the ActivityDefinition instance as the input.
       *
       * Note that when a referenced ActivityDefinition also defines a transform, the transform
       * specified here generally takes precedence. In addition, if both a transform and dynamic
       * values are specific, the dynamic values are applied to the result of the transform.
       */
      public var transform: Canonical.Builder? = null

      /**
       * Customizations that should be applied to the statically defined resource. For example, if
       * the dosage of a medication must be computed based on the patient's weight, a customization
       * would be used to specify an expression that calculated the weight, and the path on the
       * resource that would contain the result.
       *
       * Dynamic values are applied in the order in which they are defined in the PlanDefinition
       * resource. Note that when dynamic values are also specified by a referenced
       * ActivityDefinition, the dynamicValues from the ActivityDefinition are applied first,
       * followed by the dynamicValues specified here. In addition, if both a transform and dynamic
       * values are specific, the dynamic values are applied to the result of the transform.
       */
      public var dynamicValue: MutableList<DynamicValue.Builder> = mutableListOf()

      /**
       * Sub actions that are contained within the action. The behavior of this action determines
       * the functionality of the sub-actions. For example, a selection behavior of at-most-one
       * indicates that of the sub-actions, at most one may be chosen as part of realizing the
       * action definition.
       */
      public var action: MutableList<Builder> = mutableListOf()

      override fun build(): Action =
        Action(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          linkId = linkId?.build(),
          prefix = prefix?.build(),
          title = title?.build(),
          description = description?.build(),
          textEquivalent = textEquivalent?.build(),
          priority = priority,
          code = code?.build(),
          reason = reason.buildList(),
          documentation = documentation.buildList(),
          goalId = goalId.buildList(),
          subject = subject,
          trigger = trigger.buildList(),
          condition = condition.buildList(),
          input = input.buildList(),
          output = output.buildList(),
          relatedAction = relatedAction.buildList(),
          timing = timing,
          location = location?.build(),
          participant = participant.buildList(),
          type = type?.build(),
          applicabilityBehavior = applicabilityBehavior,
          groupingBehavior = groupingBehavior,
          selectionBehavior = selectionBehavior,
          requiredBehavior = requiredBehavior,
          precheckBehavior = precheckBehavior,
          cardinalityBehavior = cardinalityBehavior,
          definition = definition,
          transform = transform?.build(),
          dynamicValue = dynamicValue.buildList(),
          action = action.buildList(),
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

    public fun asCanonical(): Canonical? = this as? Canonical

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      Subject

    public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Subject

    public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Subject

    public companion object {
      internal fun from(
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        referenceValue: dev.ohs.fhir.model.Reference?,
        canonicalValue: dev.ohs.fhir.model.Canonical?,
      ): Subject? {
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        if (referenceValue != null) return Reference(referenceValue)
        if (canonicalValue != null) return Canonical(canonicalValue)
        return null
      }
    }
  }

  public sealed interface AsNeeded : FhirChoice {
    public fun asBoolean(): Boolean? = this as? Boolean

    public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

    public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : AsNeeded

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      AsNeeded

    public companion object {
      internal fun from(
        booleanValue: dev.ohs.fhir.model.Boolean?,
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
      ): AsNeeded? {
        if (booleanValue != null) return Boolean(booleanValue)
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * The status of this plan definition. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of plan definitions that are appropriate for use versus not.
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
     * An absolute URI that is used to identify this plan definition when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this plan definition is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the plan definition is stored on different servers.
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
     * A formal identifier that is used to identify this plan definition when it is represented in
     * other formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the plan definition when it is
     * referenced in a specification, model, design or instance. This is an arbitrary value managed
     * by the plan definition author and is not expected to be globally unique. For example, it
     * might be a timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no
     * expectation that versions can be placed in a lexicographical sequence. For more information
     * on versioning knowledge artifacts, refer to the Canonical Resource Management Infrastructure
     * (CRMI) implementation guide artifact versioning discussion
     * (http://hl7.org/fhir/uv/crmi/artifact-lifecycle.html#artifact-versioning).
     *
     * There may be different plan definition instances that have the same identifier but different
     * versions. The version can be appended to the url in a reference to allow a reference to a
     * particular business version of the plan definition with the format [url]|[version]. The
     * version SHOULD NOT contain a '#' - see [Business Version](resource.html#bv-format).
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
     * A natural language name identifying the plan definition. This name should be usable as an
     * identifier for the module by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder? = null

    /**
     * A short, descriptive, user-friendly title for the plan definition.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * An explanatory or alternate title for the plan definition giving additional information about
     * its content.
     */
    public var subtitle: String.Builder? = null

    /**
     * A high-level category for the plan definition that distinguishes the kinds of systems that
     * would be interested in the plan definition.
     */
    public var type: CodeableConcept.Builder? = null

    /**
     * A Boolean value to indicate that this plan definition is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of plan definitions that are appropriate for use versus not.. Experimental
     * resources might include example instances in implementation guides, instances created solely
     * for testing purposes, etc
     */
    public var experimental: Boolean.Builder? = null

    /**
     * A code, group definition, or canonical reference that describes or identifies the intended
     * subject of the plan definition. Canonical references are allowed to support the definition of
     * protocols for drug and substance quality specifications, and is allowed to reference a
     * MedicinalProductDefinition, SubstanceDefinition, AdministrableProductDefinition,
     * ManufacturedItemDefinition, or PackagedProductDefinition resource.
     *
     * Note that the choice of canonical for the subject element was introduced in R4B to support
     * pharmaceutical quality use cases. To ensure as much backwards-compatibility as possible, it
     * is recommended to only use the new canonical type with these use cases.
     */
    public var subject: Subject? = null

    /**
     * The date (and optionally time) when the plan definition was last significantly changed. The
     * date must change when the business version changes and it must change if the status code
     * changes. In addition, it should change when the substantive content of the plan definition
     * changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the plan definition. Additional specific dates
     * may be added as extensions or be found by consulting Provenances associated with past
     * versions of the resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the plan definition.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the plan
     * definition is the organization or individual primarily responsible for the maintenance and
     * upkeep of the plan definition. This is not necessarily the same individual or organization
     * that developed and initially authored the content. The publisher is the primary point of
     * contact for questions or issues with the plan definition. This item SHOULD be populated
     * unless the information is available from context.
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
     * A free text natural language description of the plan definition from a consumer's
     * perspective.
     *
     * This description can be used to capture details such as comments about misuse, instructions
     * for clinical use and interpretation, literature references, examples from the paper world,
     * etc. It is not a rendering of the plan definition as conveyed in the 'text' field of the
     * resource itself. This item SHOULD be populated unless the information is available from
     * context (e.g. the language of the plan definition is presumed to be the predominant language
     * in the place the plan definition was created).
     */
    public var description: Markdown.Builder? = null

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate plan definition instances.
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
     * It may be possible for the plan definition to be used in jurisdictions other than those for
     * which it was originally designed or intended.
     */
    public var jurisdiction: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Explanation of why this plan definition is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the plan definition. Instead, it provides
     * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
     * may be used to point to source materials or specifications that drove the structure of this
     * plan definition.
     */
    public var purpose: Markdown.Builder? = null

    /** A detailed description of how the plan definition is used from a clinical perspective. */
    public var usage: Markdown.Builder? = null

    /**
     * A copyright statement relating to the plan definition and/or its contents. Copyright
     * statements are notices of intellectual property ownership and can include restrictions on the
     * use and publishing of the plan definition.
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
     * The period during which the plan definition content was or is planned to be in active use.
     *
     * The effective period for a plan definition determines when the content is applicable for
     * usage and is independent of publication and review dates. For example, a plan definition
     * intended to be used for the year 2016 might be published in 2015.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var effectivePeriod: Period.Builder? = null

    /**
     * Descriptive topics related to the content of the plan definition. Topics provide a high-level
     * categorization of the definition that can be useful for filtering and searching.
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
     * both. In addition, the successor or predecessor of a PlanDefinition SHOULD be a
     * PlanDefinition, dependencies of a PlanDefinition SHOULD reference a resource, and a
     * PlanDefinition SHOULD NOT have components.
     */
    public var relatedArtifact: MutableList<RelatedArtifact.Builder> = mutableListOf()

    /**
     * A reference to a Library resource containing any formal logic used by the plan definition.
     */
    public var library: MutableList<Canonical.Builder> = mutableListOf()

    /**
     * A goal describes an expected outcome that activities within the plan are intended to achieve.
     * For example, weight loss, restoring an activity of daily living, obtaining herd immunity via
     * immunization, meeting a process improvement objective, meeting the acceptance criteria for a
     * test as specified by a quality specification, etc.
     */
    public var goal: MutableList<Goal.Builder> = mutableListOf()

    /**
     * Actors represent the individuals or groups involved in the execution of the defined set of
     * activities.
     */
    public var actor: MutableList<Actor.Builder> = mutableListOf()

    /**
     * An action or group of actions to be taken as part of the plan. For example, in clinical care,
     * an action would be to prescribe a particular indicated medication, or perform a particular
     * test as appropriate. In pharmaceutical quality, an action would be the test that needs to be
     * performed on a drug product as defined in the quality specification or the steps that are
     * planned in a manufacturing process of a drug product or a drug substance.
     *
     * Note that there is overlap between many of the elements defined here and the
     * ActivityDefinition resource. When an ActivityDefinition is referenced (using the definition
     * element), the overlapping elements in the plan override the content of the referenced
     * ActivityDefinition unless otherwise documented in the specific elements. See the
     * PlanDefinition resource for more detailed information.
     */
    public var action: MutableList<Action.Builder> = mutableListOf()

    /**
     * If a CodeableConcept is present, it indicates the pre-condition for performing the service.
     * For example "pain", "on flare-up", etc.
     */
    public var asNeeded: AsNeeded? = null

    override fun build(): PlanDefinition =
      PlanDefinition(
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
        type = type?.build(),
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
        topic = topic.buildList(),
        author = author.buildList(),
        editor = editor.buildList(),
        reviewer = reviewer.buildList(),
        endorser = endorser.buildList(),
        relatedArtifact = relatedArtifact.buildList(),
        library = library.buildList(),
        goal = goal.buildList(),
        actor = actor.buildList(),
        action = action.buildList(),
        asNeeded = asNeeded,
      )
  }
}
