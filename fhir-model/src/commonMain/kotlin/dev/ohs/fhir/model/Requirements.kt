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

import dev.ohs.fhir.model.serializers.RequirementsActorSerializer
import dev.ohs.fhir.model.serializers.RequirementsImportsSerializer
import dev.ohs.fhir.model.serializers.RequirementsSerializer
import dev.ohs.fhir.model.serializers.RequirementsStatementDerivedFromSerializer
import dev.ohs.fhir.model.serializers.RequirementsStatementPartOfSerializer
import dev.ohs.fhir.model.serializers.RequirementsStatementSerializer
import dev.ohs.fhir.model.terminologies.ConformanceExpectation
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The Requirements resource is used to describe an actor - a human or an application that plays a
 * role in data exchange, and that may have obligations associated with the role the actor plays.
 */
@Serializable(with = RequirementsSerializer::class)
@SerialName("Requirements")
public data class Requirements(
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
   * An absolute URI that is used to identify this Requirements when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * Requirements is (or will be) published. This URL can be the target of a canonical reference. It
   * SHALL remain the same when the Requirements is stored on different servers.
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
   * A formal identifier that is used to identify this Requirements when it is represented in other
   * formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the Requirements when it is referenced
   * in a specification, model, design or instance. This is an arbitrary value managed by the
   * Requirements author and is not expected to be globally unique. For example, it might be a
   * timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no expectation
   * that versions can be placed in a lexicographical sequence.
   *
   * There may be different Requirements instances that have the same identifier but different
   * versions. The version can be appended to the url in a reference to allow a reference to a
   * particular business version of the Requirements with the format [url]|[version]. The version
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
   * A natural language name identifying the Requirements. This name should be usable as an
   * identifier for the module by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * name to ensure that it is machine-processing friendly.
   */
  public val name: String? = null,
  /**
   * A short, descriptive, user-friendly title for the Requirements.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * The status of this Requirements. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of Requirements that are appropriate for use versus not.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val status: Enumeration<PublicationStatus>,
  /**
   * A Boolean value to indicate that this Requirements is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of Requirements that are appropriate for use versus not.. Experimental
   * resources might include example instances in implementation guides, instances created solely
   * for testing purposes, etc
   */
  public val experimental: Boolean? = null,
  /**
   * The date (and optionally time) when the Requirements was published. The date must change when
   * the business version changes and it must change if the status code changes. In addition, it
   * should change when the substantive content of the Requirements changes.
   *
   * Note that this is not the same as the resource last-modified-date, since the resource may be a
   * secondary representation of the Requirements. Additional specific dates may be added as
   * extensions or be found by consulting Provenances associated with past versions of the resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the Requirements.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the
   * Requirements is the organization or individual primarily responsible for the maintenance and
   * upkeep of the Requirements. This is not necessarily the same individual or organization that
   * developed and initially authored the content. The publisher is the primary point of contact for
   * questions or issues with the Requirements. This item SHOULD be populated unless the information
   * is available from context.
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
   * A free text natural language description of the requirements.
   *
   * This description can be used for a general description of the requirements, and which covers
   * why it was defined.
   */
  public val description: Markdown? = null,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate Requirements instances.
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
   * It may be possible for the Requirements to be used in jurisdictions other than those for which
   * it was originally designed or intended.
   */
  public val jurisdiction: List<CodeableConcept> = listOf(),
  /**
   * Explanation of why this Requirements is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the Requirements. Instead, it provides traceability
   * of ''why'' the resource is either needed or ''why'' it is defined as it is. This may be used to
   * point to source materials or specifications that drove the structure of this Requirements.
   */
  public val purpose: Markdown? = null,
  /**
   * A copyright statement relating to the Requirements and/or its contents. Copyright statements
   * are notices of intellectual property ownership and can include restrictions on the use and
   * publishing of the Requirements.
   *
   * ...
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
   * Another set of Requirements that this set of Requirements builds on and updates.
   *
   * Existing statements (by key) may be narrowed or clarified, and additional statements added.
   */
  public val derivedFrom: List<Canonical> = listOf(),
  /**
   * Points to requirements defined elsewhere that have the same force as if they were defined in
   * this instance.
   *
   * A given requirement should either appear here OR be listed as a derivedFrom in a statement, but
   * not both. I.e. you either include the referenced requirement unchanged or you include it in a
   * qualified manner.
   */
  public val imports: List<Imports> = listOf(),
  /**
   * A reference to another artifact that created this set of requirements. This could be a profile,
   * etc., or external regulation, or business requirements expressed elsewhere. This URI is
   * intended to point to a specific web page for an artifact, not a canonical URL. If pointing to
   * HL7 specifications, it is best to point to the version-specific URL.
   */
  public val reference: List<Url> = listOf(),
  /**
   * An actor these requirements are in regard to.
   *
   * If more than one actor is specified, then it's up to the statements to explicitly identify the
   * actors that are relevant if the statement doesn't apply to all actors.
   */
  public val actor: List<Actor> = listOf(),
  /** The actual statement of conformance requirement. */
  public val statement: List<Statement> = listOf(),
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
    builder.experimental = experimental?.toBuilder()
    builder.date = date?.toBuilder()
    builder.publisher = publisher?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.description = description?.toBuilder()
    builder.useContext = useContext.toBuilderList()
    builder.jurisdiction = jurisdiction.toBuilderList()
    builder.purpose = purpose?.toBuilder()
    builder.copyright = copyright?.toBuilder()
    builder.copyrightLabel = copyrightLabel?.toBuilder()
    builder.derivedFrom = derivedFrom.toBuilderList()
    builder.imports = imports.toBuilderList()
    builder.reference = reference.toBuilderList()
    builder.actor = actor.toBuilderList()
    builder.statement = statement.toBuilderList()
    return builder
  }

  /**
   * Points to requirements defined elsewhere that have the same force as if they were defined in
   * this instance.
   */
  @Serializable(with = RequirementsImportsSerializer::class)
  public data class Imports(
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
    /** The canonical for the Requirements resource to import statements from. */
    public val reference: Canonical,
    /**
     * The key of a statement to treat as part of the set of requirements defined in this instance.
     *
     * If no keys are specified, then the interpretation is that all statements in the referenced
     * Requirements instance apply to this instance.
     */
    public val key: List<Id> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(reference.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.key = key.toBuilderList()
      return builder
    }

    public class Builder(
      /** The canonical for the Requirements resource to import statements from. */
      public var reference: Canonical.Builder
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
       * The key of a statement to treat as part of the set of requirements defined in this
       * instance.
       *
       * If no keys are specified, then the interpretation is that all statements in the referenced
       * Requirements instance apply to this instance.
       */
      public var key: MutableList<Id.Builder> = mutableListOf()

      override fun build(): Imports =
        Imports(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          reference = reference.build(),
          key = key.buildList(),
        )
    }
  }

  /** An actor these requirements are in regard to. */
  @Serializable(with = RequirementsActorSerializer::class)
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
    /** The canonical for an actor relevant to some of the requirements. */
    public val reference: Canonical,
    /** A unique string used to reference the actor from specific requirements. */
    public val key: Id? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(reference.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.key = key?.toBuilder()
      return builder
    }

    public class Builder(
      /** The canonical for an actor relevant to some of the requirements. */
      public var reference: Canonical.Builder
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

      /** A unique string used to reference the actor from specific requirements. */
      public var key: Id.Builder? = null

      override fun build(): Actor =
        Actor(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          reference = reference.build(),
          key = key?.build(),
        )
    }
  }

  /** The actual statement of conformance requirement. */
  @Serializable(with = RequirementsStatementSerializer::class)
  public data class Statement(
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
     * Key that identifies this statement (unique within this resource).
     *
     * Refer directly to the statement by {url}#{key}
     */
    public val key: Id,
    /**
     * A short human usable label for this statement.
     *
     * The key is intended for computers, while this is intended for humans. In its absence, the key
     * should be convenient for a human to say (e.g. not a UUID)
     */
    public val label: String? = null,
    /**
     * A short human usable label for this statement.
     *
     * The conformance code is extracted from the requirement to make indexing and display easier.
     * The requirement needs to express the conformance verbs directly in the markdown content. It's
     * not unusual to mix verbs in a single sentence (e.g. System SHALL do X and SHOULD do Y)
     */
    public val conformance: List<Enumeration<ConformanceExpectation>> = listOf(),
    /**
     * This boolean flag is set to true of the text of the requirement is conditional on something
     * e.g. it includes language like 'if x then y'. This conditionality flag is introduced for
     * purposes of filtering and colour highlighting etc.
     *
     * There is no intent that the conditional statement by evaluatable
     */
    public val conditionality: Boolean? = null,
    /** The actual requirement for human consumption. */
    public val requirement: Markdown,
    /**
     * Categorization might be done automatically (inferred by code) or manually by user assertion.
     * The absence of a category may limit the ability to determine when the element should be
     * handled, so strong consideration should be given to how systems will be able to determine
     * category values for legacy data and how data that cannot be categorized will be handled. As
     * well, some categories might not be mutually exclusive, so systems should prepare for multiple
     * declared categories - even within a single category 'axis'.
     */
    public val category: List<Coding> = listOf(),
    /**
     * Indicates that this statement is refining, tightening, or establishing more context for the
     * referenced requirement/statement.
     *
     * With derivedFrom, the scope of what is being accomplished is the same (as opposed to partOf,
     * where the scope of what is being accomplished by the part is narrower). If only the key is
     * populated, this means the statement derives from another sibling statement in the same
     * Requirements resource. If both key and canonical are populated, this indicates the statement
     * derives from an external Requirements resource. The `canonical` must point to one of the
     * `Requirements.derivedFrom` values present in the current resource.
     */
    public val derivedFrom: DerivedFrom? = null,
    /**
     * Identifies a higher-level requirement or statement which this referencing statement is a
     * logical sub-requirement of. I.e. This statement is a necessary step to achieving the
     * referenced requirement/statement.
     *
     * If only the key is populated, this is partOf a statement within the same Requirements
     * resource. If both key and canonical are populated, this is partOf a statement in an external
     * Requirements resource.
     */
    public val partOf: PartOf? = null,
    /**
     * A reference to another artifact that satisfies this requirement. This could be a profile,
     * extension, or an element in one of those, or a CapabilityStatement, OperationDefinition,
     * SearchParameter, CodeSystem(/code), ValueSet, Library etc.
     *
     * This is for use when the requirement is met be a pre-existing artifact e.g. a rule that's met
     * by the base FHIR spec, or a national implementation guide. It is more typical to point from
     * the FHIR artifact satisfying the requirement to the requirement (using the
     * [satisfies-requirement](https://hl7.org/fhir/extensions/StructureDefinition-satisfies-requirement.html)
     * extension) to the Requirements resource. However, in some cases the author of the
     * Requirements and satisfying resource(s) won't be coordinated in that manner and this element
     * allows assertion of satisfaction without involvement from those managing the implementing
     * artifacts.
     */
    public val satisfiedBy: List<Url> = listOf(),
    /**
     * A reference to another artifact that created this requirement. This could be a profile, etc.,
     * or external regulation, or business requirements expressed elsewhere. This URI is intended to
     * point to a specific web page for an artifact, not a canonical URL. If pointing to HL7
     * specifications, it is best to point to the version-specific URL.
     */
    public val reference: List<Url> = listOf(),
    /**
     * Who asked for this statement to be a requirement. By default, it's assumed that the publisher
     * knows who it is if it matters.
     */
    public val source: List<Reference> = listOf(),
    /**
     * A reference to the key of an actor listed in Requirements.actor that is relevant to this
     * requirement statement.
     *
     * If not specified, all actors listed on the Requirements is presumed to be relevant to the
     * statement.
     */
    public val actor: List<Id> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(key.toBuilder(), requirement.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.label = label?.toBuilder()
      builder.conformance = conformance.toMutableList()
      builder.conditionality = conditionality?.toBuilder()
      builder.category = category.toBuilderList()
      builder.derivedFrom = derivedFrom?.toBuilder()
      builder.partOf = partOf?.toBuilder()
      builder.satisfiedBy = satisfiedBy.toBuilderList()
      builder.reference = reference.toBuilderList()
      builder.source = source.toBuilderList()
      builder.actor = actor.toBuilderList()
      return builder
    }

    /**
     * Indicates that this statement is refining, tightening, or establishing more context for the
     * referenced requirement/statement.
     */
    @Serializable(with = RequirementsStatementDerivedFromSerializer::class)
    public data class DerivedFrom(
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
      /** The canonical of the Requirements instance this statement is derivedFrom. */
      public val reference: Canonical? = null,
      /**
       * The key, either within this resource or the specified Requirements resource this statement
       * is derivedFrom.
       */
      public val key: Id,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(key.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.reference = reference?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * The key, either within this resource or the specified Requirements resource this
         * statement is derivedFrom.
         */
        public var key: Id.Builder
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

        /** The canonical of the Requirements instance this statement is derivedFrom. */
        public var reference: Canonical.Builder? = null

        override fun build(): DerivedFrom =
          DerivedFrom(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            reference = reference?.build(),
            key = key.build(),
          )
      }
    }

    /**
     * Identifies a higher-level requirement or statement which this referencing statement is a
     * logical sub-requirement of. I.e. This statement is a necessary step to achieving the
     * referenced requirement/statement.
     */
    @Serializable(with = RequirementsStatementPartOfSerializer::class)
    public data class PartOf(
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
      /** The canonical of the Requirements instance this statement is a part of. */
      public val reference: Canonical? = null,
      /**
       * The key, either within this resource or the specified Requirements resource this statement
       * is a part of.
       */
      public val key: Id,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(key.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.reference = reference?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * The key, either within this resource or the specified Requirements resource this
         * statement is a part of.
         */
        public var key: Id.Builder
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

        /** The canonical of the Requirements instance this statement is a part of. */
        public var reference: Canonical.Builder? = null

        override fun build(): PartOf =
          PartOf(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            reference = reference?.build(),
            key = key.build(),
          )
      }
    }

    public class Builder(
      /**
       * Key that identifies this statement (unique within this resource).
       *
       * Refer directly to the statement by {url}#{key}
       */
      public var key: Id.Builder,
      /** The actual requirement for human consumption. */
      public var requirement: Markdown.Builder,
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
       * A short human usable label for this statement.
       *
       * The key is intended for computers, while this is intended for humans. In its absence, the
       * key should be convenient for a human to say (e.g. not a UUID)
       */
      public var label: String.Builder? = null

      /**
       * A short human usable label for this statement.
       *
       * The conformance code is extracted from the requirement to make indexing and display easier.
       * The requirement needs to express the conformance verbs directly in the markdown content.
       * It's not unusual to mix verbs in a single sentence (e.g. System SHALL do X and SHOULD do Y)
       */
      public var conformance: MutableList<Enumeration<ConformanceExpectation>> = mutableListOf()

      /**
       * This boolean flag is set to true of the text of the requirement is conditional on something
       * e.g. it includes language like 'if x then y'. This conditionality flag is introduced for
       * purposes of filtering and colour highlighting etc.
       *
       * There is no intent that the conditional statement by evaluatable
       */
      public var conditionality: Boolean.Builder? = null

      /**
       * Categorization might be done automatically (inferred by code) or manually by user
       * assertion. The absence of a category may limit the ability to determine when the element
       * should be handled, so strong consideration should be given to how systems will be able to
       * determine category values for legacy data and how data that cannot be categorized will be
       * handled. As well, some categories might not be mutually exclusive, so systems should
       * prepare for multiple declared categories - even within a single category 'axis'.
       */
      public var category: MutableList<Coding.Builder> = mutableListOf()

      /**
       * Indicates that this statement is refining, tightening, or establishing more context for the
       * referenced requirement/statement.
       *
       * With derivedFrom, the scope of what is being accomplished is the same (as opposed to
       * partOf, where the scope of what is being accomplished by the part is narrower). If only the
       * key is populated, this means the statement derives from another sibling statement in the
       * same Requirements resource. If both key and canonical are populated, this indicates the
       * statement derives from an external Requirements resource. The `canonical` must point to one
       * of the `Requirements.derivedFrom` values present in the current resource.
       */
      public var derivedFrom: DerivedFrom.Builder? = null

      /**
       * Identifies a higher-level requirement or statement which this referencing statement is a
       * logical sub-requirement of. I.e. This statement is a necessary step to achieving the
       * referenced requirement/statement.
       *
       * If only the key is populated, this is partOf a statement within the same Requirements
       * resource. If both key and canonical are populated, this is partOf a statement in an
       * external Requirements resource.
       */
      public var partOf: PartOf.Builder? = null

      /**
       * A reference to another artifact that satisfies this requirement. This could be a profile,
       * extension, or an element in one of those, or a CapabilityStatement, OperationDefinition,
       * SearchParameter, CodeSystem(/code), ValueSet, Library etc.
       *
       * This is for use when the requirement is met be a pre-existing artifact e.g. a rule that's
       * met by the base FHIR spec, or a national implementation guide. It is more typical to point
       * from the FHIR artifact satisfying the requirement to the requirement (using the
       * [satisfies-requirement](https://hl7.org/fhir/extensions/StructureDefinition-satisfies-requirement.html)
       * extension) to the Requirements resource. However, in some cases the author of the
       * Requirements and satisfying resource(s) won't be coordinated in that manner and this
       * element allows assertion of satisfaction without involvement from those managing the
       * implementing artifacts.
       */
      public var satisfiedBy: MutableList<Url.Builder> = mutableListOf()

      /**
       * A reference to another artifact that created this requirement. This could be a profile,
       * etc., or external regulation, or business requirements expressed elsewhere. This URI is
       * intended to point to a specific web page for an artifact, not a canonical URL. If pointing
       * to HL7 specifications, it is best to point to the version-specific URL.
       */
      public var reference: MutableList<Url.Builder> = mutableListOf()

      /**
       * Who asked for this statement to be a requirement. By default, it's assumed that the
       * publisher knows who it is if it matters.
       */
      public var source: MutableList<Reference.Builder> = mutableListOf()

      /**
       * A reference to the key of an actor listed in Requirements.actor that is relevant to this
       * requirement statement.
       *
       * If not specified, all actors listed on the Requirements is presumed to be relevant to the
       * statement.
       */
      public var actor: MutableList<Id.Builder> = mutableListOf()

      override fun build(): Statement =
        Statement(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          key = key.build(),
          label = label?.build(),
          conformance = conformance,
          conditionality = conditionality?.build(),
          requirement = requirement.build(),
          category = category.buildList(),
          derivedFrom = derivedFrom?.build(),
          partOf = partOf?.build(),
          satisfiedBy = satisfiedBy.buildList(),
          reference = reference.buildList(),
          source = source.buildList(),
          actor = actor.buildList(),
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

  public class Builder(
    /**
     * The status of this Requirements. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of Requirements that are appropriate for use versus not.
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
     * An absolute URI that is used to identify this Requirements when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this Requirements is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the Requirements is stored on different servers.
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
     * A formal identifier that is used to identify this Requirements when it is represented in
     * other formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the Requirements when it is
     * referenced in a specification, model, design or instance. This is an arbitrary value managed
     * by the Requirements author and is not expected to be globally unique. For example, it might
     * be a timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no
     * expectation that versions can be placed in a lexicographical sequence.
     *
     * There may be different Requirements instances that have the same identifier but different
     * versions. The version can be appended to the url in a reference to allow a reference to a
     * particular business version of the Requirements with the format [url]|[version]. The version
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
     * A natural language name identifying the Requirements. This name should be usable as an
     * identifier for the module by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder? = null

    /**
     * A short, descriptive, user-friendly title for the Requirements.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * A Boolean value to indicate that this Requirements is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of Requirements that are appropriate for use versus not.. Experimental
     * resources might include example instances in implementation guides, instances created solely
     * for testing purposes, etc
     */
    public var experimental: Boolean.Builder? = null

    /**
     * The date (and optionally time) when the Requirements was published. The date must change when
     * the business version changes and it must change if the status code changes. In addition, it
     * should change when the substantive content of the Requirements changes.
     *
     * Note that this is not the same as the resource last-modified-date, since the resource may be
     * a secondary representation of the Requirements. Additional specific dates may be added as
     * extensions or be found by consulting Provenances associated with past versions of the
     * resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the Requirements.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the
     * Requirements is the organization or individual primarily responsible for the maintenance and
     * upkeep of the Requirements. This is not necessarily the same individual or organization that
     * developed and initially authored the content. The publisher is the primary point of contact
     * for questions or issues with the Requirements. This item SHOULD be populated unless the
     * information is available from context.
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
     * A free text natural language description of the requirements.
     *
     * This description can be used for a general description of the requirements, and which covers
     * why it was defined.
     */
    public var description: Markdown.Builder? = null

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate Requirements instances.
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
     * It may be possible for the Requirements to be used in jurisdictions other than those for
     * which it was originally designed or intended.
     */
    public var jurisdiction: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Explanation of why this Requirements is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the Requirements. Instead, it provides
     * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
     * may be used to point to source materials or specifications that drove the structure of this
     * Requirements.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A copyright statement relating to the Requirements and/or its contents. Copyright statements
     * are notices of intellectual property ownership and can include restrictions on the use and
     * publishing of the Requirements.
     *
     * ...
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
     * Another set of Requirements that this set of Requirements builds on and updates.
     *
     * Existing statements (by key) may be narrowed or clarified, and additional statements added.
     */
    public var derivedFrom: MutableList<Canonical.Builder> = mutableListOf()

    /**
     * Points to requirements defined elsewhere that have the same force as if they were defined in
     * this instance.
     *
     * A given requirement should either appear here OR be listed as a derivedFrom in a statement,
     * but not both. I.e. you either include the referenced requirement unchanged or you include it
     * in a qualified manner.
     */
    public var imports: MutableList<Imports.Builder> = mutableListOf()

    /**
     * A reference to another artifact that created this set of requirements. This could be a
     * profile, etc., or external regulation, or business requirements expressed elsewhere. This URI
     * is intended to point to a specific web page for an artifact, not a canonical URL. If pointing
     * to HL7 specifications, it is best to point to the version-specific URL.
     */
    public var reference: MutableList<Url.Builder> = mutableListOf()

    /**
     * An actor these requirements are in regard to.
     *
     * If more than one actor is specified, then it's up to the statements to explicitly identify
     * the actors that are relevant if the statement doesn't apply to all actors.
     */
    public var actor: MutableList<Actor.Builder> = mutableListOf()

    /** The actual statement of conformance requirement. */
    public var statement: MutableList<Statement.Builder> = mutableListOf()

    override fun build(): Requirements =
      Requirements(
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
        status = status,
        experimental = experimental?.build(),
        date = date?.build(),
        publisher = publisher?.build(),
        contact = contact.buildList(),
        description = description?.build(),
        useContext = useContext.buildList(),
        jurisdiction = jurisdiction.buildList(),
        purpose = purpose?.build(),
        copyright = copyright?.build(),
        copyrightLabel = copyrightLabel?.build(),
        derivedFrom = derivedFrom.buildList(),
        imports = imports.buildList(),
        reference = reference.buildList(),
        actor = actor.buildList(),
        statement = statement.buildList(),
      )
  }
}
