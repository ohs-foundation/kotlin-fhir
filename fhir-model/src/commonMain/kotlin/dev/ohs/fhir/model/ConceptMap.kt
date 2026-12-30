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

import dev.ohs.fhir.model.serializers.ConceptMapAdditionalAttributeSerializer
import dev.ohs.fhir.model.serializers.ConceptMapGroupElementSerializer
import dev.ohs.fhir.model.serializers.ConceptMapGroupElementTargetDependsOnSerializer
import dev.ohs.fhir.model.serializers.ConceptMapGroupElementTargetPropertySerializer
import dev.ohs.fhir.model.serializers.ConceptMapGroupElementTargetSerializer
import dev.ohs.fhir.model.serializers.ConceptMapGroupSerializer
import dev.ohs.fhir.model.serializers.ConceptMapGroupUnmappedSerializer
import dev.ohs.fhir.model.serializers.ConceptMapPropertySerializer
import dev.ohs.fhir.model.serializers.ConceptMapSerializer
import dev.ohs.fhir.model.terminologies.ConceptMapAttributeType
import dev.ohs.fhir.model.terminologies.ConceptMapGroupUnmappedMode
import dev.ohs.fhir.model.terminologies.ConceptMapPropertyType
import dev.ohs.fhir.model.terminologies.ConceptMapRelationship
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A statement of relationships from one set of concepts to one or more other concepts - either
 * concepts in code systems, or data element/data element concepts, or classes in class models.
 */
@Serializable(with = ConceptMapSerializer::class)
@SerialName("ConceptMap")
public data class ConceptMap(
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
   * An absolute URI that is used to identify this concept map when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * concept map is (or will be) published. This URL can be the target of a canonical reference. It
   * SHALL remain the same when the concept map is stored on different servers.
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
   * A formal identifier that is used to identify this concept map when it is represented in other
   * formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the concept map when it is referenced
   * in a specification, model, design or instance. This is an arbitrary value managed by the
   * concept map author and is not expected to be globally unique. For example, it might be a
   * timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no expectation
   * that versions can be placed in a lexicographical sequence.
   *
   * There may be different concept map instances that have the same identifier but different
   * versions. The version can be appended to the url in a reference to allow a reference to a
   * particular business version of the concept map with the format [url]|[version]. The version
   * SHOULD NOT contain a '#' - see [Business Version](resource.html#bv-format).
   */
  public val version: String? = null,
  /**
   * Indicates the mechanism used to compare versions to determine which ConceptMap is more current.
   *
   * If set as a string, this is a FHIRPath expression that has two additional context variables
   * passed in - %version1 and %version2 and will return a negative number if version1 is newer, a
   * positive number if version2 and a 0 if the version ordering can't be successfully be
   * determined.
   */
  public val versionAlgorithm: VersionAlgorithm? = null,
  /**
   * A natural language name identifying the concept map. This name should be usable as an
   * identifier for the module by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * name to ensure that it is machine-processing friendly.
   */
  public val name: String? = null,
  /**
   * A short, descriptive, user-friendly title for the concept map.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * The status of this concept map. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of concept maps that are appropriate for use versus not.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val status: Enumeration<PublicationStatus>,
  /**
   * A Boolean value to indicate that this concept map is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of concept maps that are appropriate for use versus not.. Experimental
   * resources might include example instances in implementation guides, instances created solely
   * for testing purposes, etc. If experimental is 'true' for any version of a resource, it should
   * be true for all versions of the resource. (If experimental changes, then it is being misused or
   * a resource that was never intended for real-world use has unexpectedly changed its purpose.).
   *
   * Experimental resources are not expected to be stable and may well have breaking changes without
   * a corresponding change to the 'version' element.
   */
  public val experimental: Boolean? = null,
  /**
   * The date (and optionally time) when the concept map was last significantly changed. The date
   * must change when the business version changes and it must change if the status code changes. In
   * addition, it should change when the substantive content of the concept map changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the concept map. Additional specific dates may be added as
   * extensions or be found by consulting Provenances associated with past versions of the resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the concept map.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the concept map
   * is the organization or individual primarily responsible for the maintenance and upkeep of the
   * concept map. This is not necessarily the same individual or organization that developed and
   * initially authored the content. The publisher is the primary point of contact for questions or
   * issues with the concept map. This item SHOULD be populated unless the information is available
   * from context.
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
   * A free text natural language description of the concept map from a consumer's perspective.
   *
   * The description is not intended to describe the semantics of the concept map. The description
   * should capture its intended use, which is needed for ensuring integrity for its use in models
   * across future changes.
   */
  public val description: Markdown? = null,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate concept map instances.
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
   * It may be possible for the concept map to be used in jurisdictions other than those for which
   * it was originally designed or intended.
   */
  public val jurisdiction: List<CodeableConcept> = listOf(),
  /**
   * Explanation of why this concept map is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the concept map. Instead, it provides traceability
   * of ''why'' the resource is either needed or ''why'' it is defined as it is. This may be used to
   * point to source materials or specifications that drove the structure of this concept map.
   */
  public val purpose: Markdown? = null,
  /**
   * A copyright statement relating to the concept map and/or its contents. Copyright statements are
   * notices of intellectual property ownership and can include restrictions on the use and
   * publishing of the concept map.
   *
   * Frequently the copyright differs between the concept map and codes that are included. The
   * copyright statement should clearly differentiate between these when required.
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
   * The period during which the ConceptMap content was or is planned to be in active use.
   *
   * The effective period for a ConceptMap determines when the content is applicable for usage and
   * is independent of publication and review dates. For example, a map intended to be used for the
   * year 2016 might be published in 2015.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val effectivePeriod: Period? = null,
  /**
   * Descriptions related to the content of the ConceptMap. Topics provide a high-level
   * categorization as well as keywords for the ConceptMap that can be useful for filtering and
   * searching.
   */
  public val topic: List<CodeableConcept> = listOf(),
  /**
   * An individual or organization primarily involved in the creation and maintenance of the
   * ConceptMap.
   */
  public val author: List<ContactDetail> = listOf(),
  /**
   * An individual or organization primarily responsible for internal coherence of the ConceptMap.
   */
  public val editor: List<ContactDetail> = listOf(),
  /**
   * An individual or organization asserted by the publisher to be primarily responsible for review
   * of some aspect of the ConceptMap.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val reviewer: List<ContactDetail> = listOf(),
  /**
   * An individual or organization asserted by the publisher to be responsible for officially
   * endorsing the ConceptMap for use in some setting.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val endorser: List<ContactDetail> = listOf(),
  /**
   * Related artifacts such as additional documentation, justification, dependencies, bibliographic
   * references, and predecessor and successor artifacts. If the type is `successor` or
   * `predecessor`, the related resource must be a ConceptMap.
   *
   * Each related artifact is either an attachment, or a reference to another resource, but not
   * both.
   */
  public val relatedArtifact: List<RelatedArtifact> = listOf(),
  /**
   * A property defines a slot through which additional information can be provided about a map from
   * source -> target.
   *
   * Properties may be used to supply for example, mapping priority, provenance, presentation hints,
   * flag as experimental, and additional documentation. Multiple occurrences of
   * ConceptMap.group.element.target.property may occur for a ConceptMap.property where
   * ConceptMap.group.element.target.property.code is the same and the values in
   * ConceptMap.group.element.target.property.value differ.
   */
  public val `property`: List<Property> = listOf(),
  /**
   * An additionalAttribute defines an additional data element found in the source or target data
   * model where the data will come from or be mapped to. Some mappings are based on data in
   * addition to the source data element, where codes in multiple fields are combined to a single
   * field (or vice versa).
   *
   * Additional attributes are used to define additional data elements where mapping data can be
   * found. For an example, see [Specimen Type v2 -> SNOMED CT
   * Mapping(conceptmap-example-specimen-type.html)
   */
  public val additionalAttribute: List<AdditionalAttribute> = listOf(),
  /**
   * The only values that can be used to populate the ConceptMap.group.element.target.relationship
   * in this ConceptMap.
   */
  public val allowedRelationship: List<Enumeration<ConceptMapRelationship>> = listOf(),
  /**
   * Identifier for the source value set that contains the concepts that are being mapped and
   * provides context for the mappings. Limits the scope of the map to source codes
   * (ConceptMap.group.element code or valueSet) that are members of this value set.
   *
   * Should be a version specific reference. URIs SHOULD be absolute. If there is no sourceScope or
   * targetScope value set, there is no specified context for the map (not recommended). The
   * sourceScope value set may select codes from either an explicit (standard or local) or implicit
   * code system.
   */
  public val sourceScope: SourceScope? = null,
  /**
   * Identifier for the target value set that provides important context about how the mapping
   * choices are made. Limits the scope of the map to target codes (ConceptMap.group.element.target
   * code or valueSet) that are members of this value set.
   *
   * Should be a version specific reference. URIs SHOULD be absolute. If there is no sourceScope or
   * targetScope value set, there is no specified context for the map (not recommended). The
   * targetScope value set may select codes from either an explicit (standard or local) or implicit
   * code system.
   */
  public val targetScope: TargetScope? = null,
  /** A group of mappings that all have the same source and target system. */
  public val group: List<Group> = listOf(),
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
    builder.approvalDate = approvalDate?.toBuilder()
    builder.lastReviewDate = lastReviewDate?.toBuilder()
    builder.effectivePeriod = effectivePeriod?.toBuilder()
    builder.topic = topic.toBuilderList()
    builder.author = author.toBuilderList()
    builder.editor = editor.toBuilderList()
    builder.reviewer = reviewer.toBuilderList()
    builder.endorser = endorser.toBuilderList()
    builder.relatedArtifact = relatedArtifact.toBuilderList()
    builder.`property` = `property`.toBuilderList()
    builder.additionalAttribute = additionalAttribute.toBuilderList()
    builder.allowedRelationship = allowedRelationship.toMutableList()
    builder.sourceScope = sourceScope
    builder.targetScope = targetScope
    builder.group = group.toBuilderList()
    return builder
  }

  /**
   * A property defines a slot through which additional information can be provided about a map from
   * source -> target.
   */
  @Serializable(with = ConceptMapPropertySerializer::class)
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
    /**
     * A code that is used to identify the property. The code is used internally (in
     * ConceptMap.group.element.target.property.code) and also in the $translate operation.
     */
    public val code: Code,
    /** Reference to the formal meaning of the property. */
    public val uri: Uri? = null,
    /** A description of the property - why it is defined, and how its value might be used. */
    public val description: String? = null,
    /** The type of the property value. */
    public val type: Enumeration<ConceptMapPropertyType>,
    /**
     * The CodeSystem that defines the codes from which values of type ```code``` in property
     * values.
     */
    public val system: Canonical? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          code.toBuilder(),
          type,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.uri = uri?.toBuilder()
      builder.description = description?.toBuilder()
      builder.system = system?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * A code that is used to identify the property. The code is used internally (in
       * ConceptMap.group.element.target.property.code) and also in the $translate operation.
       */
      public var code: Code.Builder,
      /** The type of the property value. */
      public var type: Enumeration<ConceptMapPropertyType>,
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

      /** Reference to the formal meaning of the property. */
      public var uri: Uri.Builder? = null

      /** A description of the property - why it is defined, and how its value might be used. */
      public var description: String.Builder? = null

      /**
       * The CodeSystem that defines the codes from which values of type ```code``` in property
       * values.
       */
      public var system: Canonical.Builder? = null

      override fun build(): Property =
        Property(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.build(),
          uri = uri?.build(),
          description = description?.build(),
          type = type,
          system = system?.build(),
        )
    }
  }

  /**
   * An additionalAttribute defines an additional data element found in the source or target data
   * model where the data will come from or be mapped to. Some mappings are based on data in
   * addition to the source data element, where codes in multiple fields are combined to a single
   * field (or vice versa).
   */
  @Serializable(with = ConceptMapAdditionalAttributeSerializer::class)
  public data class AdditionalAttribute(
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
     * A code that is used to identify this additional data attribute. The code is used internally
     * in ConceptMap.group.element.target.dependsOn.attribute and
     * ConceptMap.group.element.target.product.attribute.
     */
    public val code: Code,
    /**
     * Reference to the formal definition of the source/target data element. For elements defined by
     * the FHIR specification, or using a FHIR logical model, the correct format is
     * {canonical-url}#{element-id}.
     */
    public val uri: Uri? = null,
    /**
     * A description of the additional attribute and/or the data element it refers to - why it is
     * defined, and how the value might be used in mappings, and a discussion of issues associated
     * with the use of the data element.
     */
    public val description: String? = null,
    /**
     * The type of the source data contained in this concept map for this data element.
     *
     * When the source or target is not content defined by FHIR, some additional application logic
     * might be required to map from the FHIR Datatype to the externally defined content
     */
    public val type: Enumeration<ConceptMapAttributeType>,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          code.toBuilder(),
          type,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.uri = uri?.toBuilder()
      builder.description = description?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * A code that is used to identify this additional data attribute. The code is used internally
       * in ConceptMap.group.element.target.dependsOn.attribute and
       * ConceptMap.group.element.target.product.attribute.
       */
      public var code: Code.Builder,
      /**
       * The type of the source data contained in this concept map for this data element.
       *
       * When the source or target is not content defined by FHIR, some additional application logic
       * might be required to map from the FHIR Datatype to the externally defined content
       */
      public var type: Enumeration<ConceptMapAttributeType>,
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
       * Reference to the formal definition of the source/target data element. For elements defined
       * by the FHIR specification, or using a FHIR logical model, the correct format is
       * {canonical-url}#{element-id}.
       */
      public var uri: Uri.Builder? = null

      /**
       * A description of the additional attribute and/or the data element it refers to - why it is
       * defined, and how the value might be used in mappings, and a discussion of issues associated
       * with the use of the data element.
       */
      public var description: String.Builder? = null

      override fun build(): AdditionalAttribute =
        AdditionalAttribute(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.build(),
          uri = uri?.build(),
          description = description?.build(),
          type = type,
        )
    }
  }

  /** A group of mappings that all have the same source and target system. */
  @Serializable(with = ConceptMapGroupSerializer::class)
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
     * An absolute URI that identifies the source system where the concepts to be mapped are
     * defined.
     *
     * This is not needed if the source value set is specified and it contains concepts from only a
     * single system.
     */
    public val source: Canonical? = null,
    /**
     * An absolute URI that identifies the target system that the concepts will be mapped to.
     *
     * This is not needed if the target value set is specified and it contains concepts from only a
     * single system. The group target may also be omitted if all of the target element relationship
     * values are 'not-related-to'.
     */
    public val target: Canonical? = null,
    /**
     * Mappings for an individual concept in the source to one or more concepts in the target.
     *
     * Generally, the ideal is that there would only be one mapping for each concept in the source
     * value set, but a given concept may be mapped multiple times with different comments or
     * dependencies.
     */
    public val element: List<Element>,
    /**
     * What to do when there is no mapping to a target concept from the source concept and
     * ConceptMap.group.element.noMap is not true. This provides the "default" to be applied when
     * there is no target concept mapping specified or the expansion of
     * ConceptMap.group.element.target.valueSet is empty.
     *
     * The 'unmapped' element is ignored if a code is specified to have relationship =
     * not-related-to or if ConceptMap.group.element.noMap = true.
     */
    public val unmapped: Unmapped? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(element.toBuilderList())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.source = source?.toBuilder()
      builder.target = target?.toBuilder()
      builder.unmapped = unmapped?.toBuilder()
      return builder
    }

    /** Mappings for an individual concept in the source to one or more concepts in the target. */
    @Serializable(with = ConceptMapGroupElementSerializer::class)
    public data class Element(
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
      /** Identity (code or path) or the element/item being mapped. */
      public val code: Code? = null,
      /**
       * The display for the code. The display is only provided to help editors when editing the
       * concept map.
       *
       * The display is ignored when processing the map.
       */
      public val display: String? = null,
      /**
       * The set of concepts from the ConceptMap.group.source code system which are all being mapped
       * to the target as part of this mapping rule.
       *
       * If the value set expansion is empty then there are no source concepts to map in this rule.
       */
      public val valueSet: Canonical? = null,
      /**
       * If noMap = true this indicates that no mapping to a target concept exists for this source
       * concept.
       *
       * If noMap = true, then the behavior of ConceptMap.group.unmapped (if present) does not
       * apply.
       */
      public val noMap: Boolean? = null,
      /**
       * Comments related to the mapping of the source element, potentially including why there is
       * no target.
       */
      public val comment: String? = null,
      /**
       * A concept from the target value set that this concept maps to.
       *
       * Ideally there would only be one map, with an 'equivalent' mapping. But multiple maps are
       * allowed for several narrower (i.e. source-is-broader-than-target) options, or to assert
       * that other concepts are not related.
       */
      public val target: List<Target> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.code = code?.toBuilder()
        builder.display = display?.toBuilder()
        builder.valueSet = valueSet?.toBuilder()
        builder.noMap = noMap?.toBuilder()
        builder.comment = comment?.toBuilder()
        builder.target = target.toBuilderList()
        return builder
      }

      /** A concept from the target value set that this concept maps to. */
      @Serializable(with = ConceptMapGroupElementTargetSerializer::class)
      public data class Target(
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
        /** Identity (code or path) or the element/item that the map refers to. */
        public val code: Code? = null,
        /**
         * The display for the code. The display is only provided to help editors when editing the
         * concept map.
         *
         * The display is ignored when processing the map.
         */
        public val display: String? = null,
        /**
         * The set of concepts from the ConceptMap.group.target code system which are all being
         * mapped to as part of this mapping rule. The effect of using this data element is the same
         * as having multiple ConceptMap.group.element.target elements with one for each concept in
         * the ConceptMap.group.element.target.valueSet value set.
         *
         * If the the value set expansion is empty then the source concept(s) are unmapped and the
         * behavior of ConceptMap.group.unmapped (if present) applies.
         */
        public val valueSet: Canonical? = null,
        /**
         * The relationship between the source and target concepts. The relationship is read from
         * source to target (e.g. source-is-narrower-than-target).
         *
         * This element is labeled as a modifier because it may indicate that there is no mapping.
         */
        public val relationship: Enumeration<ConceptMapRelationship>,
        /** Comments related to the mapping to the target element. */
        public val comment: String? = null,
        /** A property value for this source -> target mapping. */
        public val `property`: List<Property> = listOf(),
        /**
         * A set of additional dependencies for this mapping to hold. This mapping is only
         * applicable if the specified data attribute can be resolved, and it has the specified
         * value.
         */
        public val dependsOn: List<DependsOn> = listOf(),
        /**
         * Product is the output of a ConceptMap that provides additional values that go in other
         * attributes / data elemnts of the target data.
         */
        public val product: List<DependsOn> = listOf(),
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder(relationship)
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.code = code?.toBuilder()
          builder.display = display?.toBuilder()
          builder.valueSet = valueSet?.toBuilder()
          builder.comment = comment?.toBuilder()
          builder.`property` = `property`.toBuilderList()
          builder.dependsOn = dependsOn.toBuilderList()
          builder.product = product.toBuilderList()
          return builder
        }

        /** A property value for this source -> target mapping. */
        @Serializable(with = ConceptMapGroupElementTargetPropertySerializer::class)
        public data class Property(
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
          /** A reference to a mapping property defined in ConceptMap.property. */
          public val code: Code,
          /**
           * The value of this property. If the type chosen for this element is 'code', then the
           * property SHALL be defined in a ConceptMap.property element and that ConceptMap.property
           * element SHALL have a system element.
           */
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
            public fun asCoding(): Coding? = this as? Coding

            public fun asString(): String? = this as? String

            public fun asInteger(): Integer? = this as? Integer

            public fun asBoolean(): Boolean? = this as? Boolean

            public fun asDateTime(): DateTime? = this as? DateTime

            public fun asDecimal(): Decimal? = this as? Decimal

            public fun asCode(): Code? = this as? Code

            public data class Coding(override val `value`: dev.ohs.fhir.model.Coding) : Value

            public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

            public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Value

            public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

            public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Value

            public data class Decimal(override val `value`: dev.ohs.fhir.model.Decimal) : Value

            public data class Code(override val `value`: dev.ohs.fhir.model.Code) : Value

            public companion object {
              internal fun from(
                codingValue: dev.ohs.fhir.model.Coding?,
                stringValue: dev.ohs.fhir.model.String?,
                integerValue: dev.ohs.fhir.model.Integer?,
                booleanValue: dev.ohs.fhir.model.Boolean?,
                dateTimeValue: dev.ohs.fhir.model.DateTime?,
                decimalValue: dev.ohs.fhir.model.Decimal?,
                codeValue: dev.ohs.fhir.model.Code?,
              ): Value? {
                if (codingValue != null) return Coding(codingValue)
                if (stringValue != null) return String(stringValue)
                if (integerValue != null) return Integer(integerValue)
                if (booleanValue != null) return Boolean(booleanValue)
                if (dateTimeValue != null) return DateTime(dateTimeValue)
                if (decimalValue != null) return Decimal(decimalValue)
                if (codeValue != null) return Code(codeValue)
                return null
              }
            }
          }

          public class Builder(
            /** A reference to a mapping property defined in ConceptMap.property. */
            public var code: Code.Builder,
            /**
             * The value of this property. If the type chosen for this element is 'code', then the
             * property SHALL be defined in a ConceptMap.property element and that
             * ConceptMap.property element SHALL have a system element.
             */
            public var `value`: Value,
          ) : FhirBuilder {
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

            override fun build(): Property =
              Property(
                id = id,
                extension = extension.buildList(),
                modifierExtension = modifierExtension.buildList(),
                code = code.build(),
                `value` = `value`,
              )
          }
        }

        /**
         * A set of additional dependencies for this mapping to hold. This mapping is only
         * applicable if the specified data attribute can be resolved, and it has the specified
         * value.
         */
        @Serializable(with = ConceptMapGroupElementTargetDependsOnSerializer::class)
        public data class DependsOn(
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
          /** A reference to the additional attribute that holds a value the map depends on. */
          public val attribute: Code,
          /**
           * Data element value that the map depends on / produces. If the data type is a code, that
           * code SHALL come from the .group.source code system for .dependsOn.valueCode or from the
           * .group.target code system for .product.valueCode.
           */
          public val `value`: Value? = null,
          /** This mapping applies if the data element value is a code from this value set. */
          public val valueSet: Canonical? = null,
        ) : BackboneElement(), FhirBuildable {
          override fun toBuilder(): Builder {
            val builder = Builder(attribute.toBuilder())
            builder.id = id
            builder.extension = extension.toBuilderList()
            builder.modifierExtension = modifierExtension.toBuilderList()
            builder.`value` = `value`
            builder.valueSet = valueSet?.toBuilder()
            return builder
          }

          public sealed interface Value : FhirChoice {
            public fun asCode(): Code? = this as? Code

            public fun asCoding(): Coding? = this as? Coding

            public fun asString(): String? = this as? String

            public fun asBoolean(): Boolean? = this as? Boolean

            public fun asQuantity(): Quantity? = this as? Quantity

            public data class Code(override val `value`: dev.ohs.fhir.model.Code) : Value

            public data class Coding(override val `value`: dev.ohs.fhir.model.Coding) : Value

            public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

            public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

            public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

            public companion object {
              internal fun from(
                codeValue: dev.ohs.fhir.model.Code?,
                codingValue: dev.ohs.fhir.model.Coding?,
                stringValue: dev.ohs.fhir.model.String?,
                booleanValue: dev.ohs.fhir.model.Boolean?,
                quantityValue: dev.ohs.fhir.model.Quantity?,
              ): Value? {
                if (codeValue != null) return Code(codeValue)
                if (codingValue != null) return Coding(codingValue)
                if (stringValue != null) return String(stringValue)
                if (booleanValue != null) return Boolean(booleanValue)
                if (quantityValue != null) return Quantity(quantityValue)
                return null
              }
            }
          }

          public class Builder(
            /** A reference to the additional attribute that holds a value the map depends on. */
            public var attribute: Code.Builder
          ) : FhirBuilder {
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

            /**
             * Data element value that the map depends on / produces. If the data type is a code,
             * that code SHALL come from the .group.source code system for .dependsOn.valueCode or
             * from the .group.target code system for .product.valueCode.
             */
            public var `value`: Value? = null

            /** This mapping applies if the data element value is a code from this value set. */
            public var valueSet: Canonical.Builder? = null

            override fun build(): DependsOn =
              DependsOn(
                id = id,
                extension = extension.buildList(),
                modifierExtension = modifierExtension.buildList(),
                attribute = attribute.build(),
                `value` = `value`,
                valueSet = valueSet?.build(),
              )
          }
        }

        public class Builder(
          /**
           * The relationship between the source and target concepts. The relationship is read from
           * source to target (e.g. source-is-narrower-than-target).
           *
           * This element is labeled as a modifier because it may indicate that there is no mapping.
           */
          public var relationship: Enumeration<ConceptMapRelationship>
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

          /** Identity (code or path) or the element/item that the map refers to. */
          public var code: Code.Builder? = null

          /**
           * The display for the code. The display is only provided to help editors when editing the
           * concept map.
           *
           * The display is ignored when processing the map.
           */
          public var display: String.Builder? = null

          /**
           * The set of concepts from the ConceptMap.group.target code system which are all being
           * mapped to as part of this mapping rule. The effect of using this data element is the
           * same as having multiple ConceptMap.group.element.target elements with one for each
           * concept in the ConceptMap.group.element.target.valueSet value set.
           *
           * If the the value set expansion is empty then the source concept(s) are unmapped and the
           * behavior of ConceptMap.group.unmapped (if present) applies.
           */
          public var valueSet: Canonical.Builder? = null

          /** Comments related to the mapping to the target element. */
          public var comment: String.Builder? = null

          /** A property value for this source -> target mapping. */
          public var `property`: MutableList<Property.Builder> = mutableListOf()

          /**
           * A set of additional dependencies for this mapping to hold. This mapping is only
           * applicable if the specified data attribute can be resolved, and it has the specified
           * value.
           */
          public var dependsOn: MutableList<DependsOn.Builder> = mutableListOf()

          /**
           * Product is the output of a ConceptMap that provides additional values that go in other
           * attributes / data elemnts of the target data.
           */
          public var product: MutableList<DependsOn.Builder> = mutableListOf()

          override fun build(): Target =
            Target(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              code = code?.build(),
              display = display?.build(),
              valueSet = valueSet?.build(),
              relationship = relationship,
              comment = comment?.build(),
              `property` = `property`.buildList(),
              dependsOn = dependsOn.buildList(),
              product = product.buildList(),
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

        /** Identity (code or path) or the element/item being mapped. */
        public var code: Code.Builder? = null

        /**
         * The display for the code. The display is only provided to help editors when editing the
         * concept map.
         *
         * The display is ignored when processing the map.
         */
        public var display: String.Builder? = null

        /**
         * The set of concepts from the ConceptMap.group.source code system which are all being
         * mapped to the target as part of this mapping rule.
         *
         * If the value set expansion is empty then there are no source concepts to map in this
         * rule.
         */
        public var valueSet: Canonical.Builder? = null

        /**
         * If noMap = true this indicates that no mapping to a target concept exists for this source
         * concept.
         *
         * If noMap = true, then the behavior of ConceptMap.group.unmapped (if present) does not
         * apply.
         */
        public var noMap: Boolean.Builder? = null

        /**
         * Comments related to the mapping of the source element, potentially including why there is
         * no target.
         */
        public var comment: String.Builder? = null

        /**
         * A concept from the target value set that this concept maps to.
         *
         * Ideally there would only be one map, with an 'equivalent' mapping. But multiple maps are
         * allowed for several narrower (i.e. source-is-broader-than-target) options, or to assert
         * that other concepts are not related.
         */
        public var target: MutableList<Target.Builder> = mutableListOf()

        override fun build(): Element =
          Element(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            code = code?.build(),
            display = display?.build(),
            valueSet = valueSet?.build(),
            noMap = noMap?.build(),
            comment = comment?.build(),
            target = target.buildList(),
          )
      }
    }

    /**
     * What to do when there is no mapping to a target concept from the source concept and
     * ConceptMap.group.element.noMap is not true. This provides the "default" to be applied when
     * there is no target concept mapping specified or the expansion of
     * ConceptMap.group.element.target.valueSet is empty.
     */
    @Serializable(with = ConceptMapGroupUnmappedSerializer::class)
    public data class Unmapped(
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
       * Defines which action to take if there is no match for the source concept in the target
       * system designated for the group. One of 3 actions are possible: use the unmapped source
       * code (this is useful when doing a mapping between versions, and only a few codes have
       * changed), use a fixed code (a default code), or alternatively, a reference to a different
       * concept map can be provided (by canonical URL).
       */
      public val mode: Enumeration<ConceptMapGroupUnmappedMode>,
      /**
       * The fixed code to use when the mode = 'fixed' - all unmapped codes are mapped to a single
       * fixed code.
       */
      public val code: Code? = null,
      /**
       * The display for the code. The display is only provided to help editors when editing the
       * concept map.
       *
       * The display is ignored when processing the map.
       */
      public val display: String? = null,
      /** Comments related to the choice of how to handle unmapped elements. */
      public val comment: String? = null,
      /**
       * The set of fixed codes to use when the mode = 'fixed' - all unmapped codes are mapped to
       * each of the fixed codes.
       */
      public val valueSet: Canonical? = null,
      /**
       * The default relationship value to apply between the source and target concepts when the
       * source code is unmapped and the mode is 'fixed' or 'use-source-code'.
       *
       * This element is labeled as a modifier because it may indicate that there is no mapping.
       */
      public val relationship: Enumeration<ConceptMapRelationship>? = null,
      /**
       * The canonical reference to an additional ConceptMap resource instance to use for mapping if
       * this ConceptMap resource contains no matching mapping for the source concept.
       */
      public val otherMap: Canonical? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(mode)
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.code = code?.toBuilder()
        builder.display = display?.toBuilder()
        builder.comment = comment?.toBuilder()
        builder.valueSet = valueSet?.toBuilder()
        builder.relationship = relationship
        builder.otherMap = otherMap?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * Defines which action to take if there is no match for the source concept in the target
         * system designated for the group. One of 3 actions are possible: use the unmapped source
         * code (this is useful when doing a mapping between versions, and only a few codes have
         * changed), use a fixed code (a default code), or alternatively, a reference to a different
         * concept map can be provided (by canonical URL).
         */
        public var mode: Enumeration<ConceptMapGroupUnmappedMode>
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
         * The fixed code to use when the mode = 'fixed' - all unmapped codes are mapped to a single
         * fixed code.
         */
        public var code: Code.Builder? = null

        /**
         * The display for the code. The display is only provided to help editors when editing the
         * concept map.
         *
         * The display is ignored when processing the map.
         */
        public var display: String.Builder? = null

        /** Comments related to the choice of how to handle unmapped elements. */
        public var comment: String.Builder? = null

        /**
         * The set of fixed codes to use when the mode = 'fixed' - all unmapped codes are mapped to
         * each of the fixed codes.
         */
        public var valueSet: Canonical.Builder? = null

        /**
         * The default relationship value to apply between the source and target concepts when the
         * source code is unmapped and the mode is 'fixed' or 'use-source-code'.
         *
         * This element is labeled as a modifier because it may indicate that there is no mapping.
         */
        public var relationship: Enumeration<ConceptMapRelationship>? = null

        /**
         * The canonical reference to an additional ConceptMap resource instance to use for mapping
         * if this ConceptMap resource contains no matching mapping for the source concept.
         */
        public var otherMap: Canonical.Builder? = null

        override fun build(): Unmapped =
          Unmapped(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            mode = mode,
            code = code?.build(),
            display = display?.build(),
            comment = comment?.build(),
            valueSet = valueSet?.build(),
            relationship = relationship,
            otherMap = otherMap?.build(),
          )
      }
    }

    public class Builder(
      /**
       * Mappings for an individual concept in the source to one or more concepts in the target.
       *
       * Generally, the ideal is that there would only be one mapping for each concept in the source
       * value set, but a given concept may be mapped multiple times with different comments or
       * dependencies.
       */
      public var element: MutableList<Element.Builder>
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
       * An absolute URI that identifies the source system where the concepts to be mapped are
       * defined.
       *
       * This is not needed if the source value set is specified and it contains concepts from only
       * a single system.
       */
      public var source: Canonical.Builder? = null

      /**
       * An absolute URI that identifies the target system that the concepts will be mapped to.
       *
       * This is not needed if the target value set is specified and it contains concepts from only
       * a single system. The group target may also be omitted if all of the target element
       * relationship values are 'not-related-to'.
       */
      public var target: Canonical.Builder? = null

      /**
       * What to do when there is no mapping to a target concept from the source concept and
       * ConceptMap.group.element.noMap is not true. This provides the "default" to be applied when
       * there is no target concept mapping specified or the expansion of
       * ConceptMap.group.element.target.valueSet is empty.
       *
       * The 'unmapped' element is ignored if a code is specified to have relationship =
       * not-related-to or if ConceptMap.group.element.noMap = true.
       */
      public var unmapped: Unmapped.Builder? = null

      override fun build(): Group =
        Group(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          source = source?.build(),
          target = target?.build(),
          element = element.buildList(),
          unmapped = unmapped?.build(),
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

  public sealed interface SourceScope : FhirChoice {
    public fun asUri(): Uri? = this as? Uri

    public fun asCanonical(): Canonical? = this as? Canonical

    public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : SourceScope

    public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : SourceScope

    public companion object {
      internal fun from(
        uriValue: dev.ohs.fhir.model.Uri?,
        canonicalValue: dev.ohs.fhir.model.Canonical?,
      ): SourceScope? {
        if (uriValue != null) return Uri(uriValue)
        if (canonicalValue != null) return Canonical(canonicalValue)
        return null
      }
    }
  }

  public sealed interface TargetScope : FhirChoice {
    public fun asUri(): Uri? = this as? Uri

    public fun asCanonical(): Canonical? = this as? Canonical

    public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : TargetScope

    public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : TargetScope

    public companion object {
      internal fun from(
        uriValue: dev.ohs.fhir.model.Uri?,
        canonicalValue: dev.ohs.fhir.model.Canonical?,
      ): TargetScope? {
        if (uriValue != null) return Uri(uriValue)
        if (canonicalValue != null) return Canonical(canonicalValue)
        return null
      }
    }
  }

  public class Builder(
    /**
     * The status of this concept map. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of concept maps that are appropriate for use versus not.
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
     * An absolute URI that is used to identify this concept map when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this concept map is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the concept map is stored on different servers.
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
     * A formal identifier that is used to identify this concept map when it is represented in other
     * formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the concept map when it is referenced
     * in a specification, model, design or instance. This is an arbitrary value managed by the
     * concept map author and is not expected to be globally unique. For example, it might be a
     * timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no expectation
     * that versions can be placed in a lexicographical sequence.
     *
     * There may be different concept map instances that have the same identifier but different
     * versions. The version can be appended to the url in a reference to allow a reference to a
     * particular business version of the concept map with the format [url]|[version]. The version
     * SHOULD NOT contain a '#' - see [Business Version](resource.html#bv-format).
     */
    public var version: String.Builder? = null

    /**
     * Indicates the mechanism used to compare versions to determine which ConceptMap is more
     * current.
     *
     * If set as a string, this is a FHIRPath expression that has two additional context variables
     * passed in - %version1 and %version2 and will return a negative number if version1 is newer, a
     * positive number if version2 and a 0 if the version ordering can't be successfully be
     * determined.
     */
    public var versionAlgorithm: VersionAlgorithm? = null

    /**
     * A natural language name identifying the concept map. This name should be usable as an
     * identifier for the module by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder? = null

    /**
     * A short, descriptive, user-friendly title for the concept map.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * A Boolean value to indicate that this concept map is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of concept maps that are appropriate for use versus not.. Experimental
     * resources might include example instances in implementation guides, instances created solely
     * for testing purposes, etc. If experimental is 'true' for any version of a resource, it should
     * be true for all versions of the resource. (If experimental changes, then it is being misused
     * or a resource that was never intended for real-world use has unexpectedly changed its
     * purpose.).
     *
     * Experimental resources are not expected to be stable and may well have breaking changes
     * without a corresponding change to the 'version' element.
     */
    public var experimental: Boolean.Builder? = null

    /**
     * The date (and optionally time) when the concept map was last significantly changed. The date
     * must change when the business version changes and it must change if the status code changes.
     * In addition, it should change when the substantive content of the concept map changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the concept map. Additional specific dates may
     * be added as extensions or be found by consulting Provenances associated with past versions of
     * the resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the concept map.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the concept
     * map is the organization or individual primarily responsible for the maintenance and upkeep of
     * the concept map. This is not necessarily the same individual or organization that developed
     * and initially authored the content. The publisher is the primary point of contact for
     * questions or issues with the concept map. This item SHOULD be populated unless the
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
     * A free text natural language description of the concept map from a consumer's perspective.
     *
     * The description is not intended to describe the semantics of the concept map. The description
     * should capture its intended use, which is needed for ensuring integrity for its use in models
     * across future changes.
     */
    public var description: Markdown.Builder? = null

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate concept map instances.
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
     * It may be possible for the concept map to be used in jurisdictions other than those for which
     * it was originally designed or intended.
     */
    public var jurisdiction: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Explanation of why this concept map is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the concept map. Instead, it provides
     * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
     * may be used to point to source materials or specifications that drove the structure of this
     * concept map.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A copyright statement relating to the concept map and/or its contents. Copyright statements
     * are notices of intellectual property ownership and can include restrictions on the use and
     * publishing of the concept map.
     *
     * Frequently the copyright differs between the concept map and codes that are included. The
     * copyright statement should clearly differentiate between these when required.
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
     * The period during which the ConceptMap content was or is planned to be in active use.
     *
     * The effective period for a ConceptMap determines when the content is applicable for usage and
     * is independent of publication and review dates. For example, a map intended to be used for
     * the year 2016 might be published in 2015.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var effectivePeriod: Period.Builder? = null

    /**
     * Descriptions related to the content of the ConceptMap. Topics provide a high-level
     * categorization as well as keywords for the ConceptMap that can be useful for filtering and
     * searching.
     */
    public var topic: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * An individual or organization primarily involved in the creation and maintenance of the
     * ConceptMap.
     */
    public var author: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization primarily responsible for internal coherence of the ConceptMap.
     */
    public var editor: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization asserted by the publisher to be primarily responsible for
     * review of some aspect of the ConceptMap.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var reviewer: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * An individual or organization asserted by the publisher to be responsible for officially
     * endorsing the ConceptMap for use in some setting.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var endorser: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * Related artifacts such as additional documentation, justification, dependencies,
     * bibliographic references, and predecessor and successor artifacts. If the type is `successor`
     * or `predecessor`, the related resource must be a ConceptMap.
     *
     * Each related artifact is either an attachment, or a reference to another resource, but not
     * both.
     */
    public var relatedArtifact: MutableList<RelatedArtifact.Builder> = mutableListOf()

    /**
     * A property defines a slot through which additional information can be provided about a map
     * from source -> target.
     *
     * Properties may be used to supply for example, mapping priority, provenance, presentation
     * hints, flag as experimental, and additional documentation. Multiple occurrences of
     * ConceptMap.group.element.target.property may occur for a ConceptMap.property where
     * ConceptMap.group.element.target.property.code is the same and the values in
     * ConceptMap.group.element.target.property.value differ.
     */
    public var `property`: MutableList<Property.Builder> = mutableListOf()

    /**
     * An additionalAttribute defines an additional data element found in the source or target data
     * model where the data will come from or be mapped to. Some mappings are based on data in
     * addition to the source data element, where codes in multiple fields are combined to a single
     * field (or vice versa).
     *
     * Additional attributes are used to define additional data elements where mapping data can be
     * found. For an example, see [Specimen Type v2 -> SNOMED CT
     * Mapping(conceptmap-example-specimen-type.html)
     */
    public var additionalAttribute: MutableList<AdditionalAttribute.Builder> = mutableListOf()

    /**
     * The only values that can be used to populate the ConceptMap.group.element.target.relationship
     * in this ConceptMap.
     */
    public var allowedRelationship: MutableList<Enumeration<ConceptMapRelationship>> =
      mutableListOf()

    /**
     * Identifier for the source value set that contains the concepts that are being mapped and
     * provides context for the mappings. Limits the scope of the map to source codes
     * (ConceptMap.group.element code or valueSet) that are members of this value set.
     *
     * Should be a version specific reference. URIs SHOULD be absolute. If there is no sourceScope
     * or targetScope value set, there is no specified context for the map (not recommended). The
     * sourceScope value set may select codes from either an explicit (standard or local) or
     * implicit code system.
     */
    public var sourceScope: SourceScope? = null

    /**
     * Identifier for the target value set that provides important context about how the mapping
     * choices are made. Limits the scope of the map to target codes
     * (ConceptMap.group.element.target code or valueSet) that are members of this value set.
     *
     * Should be a version specific reference. URIs SHOULD be absolute. If there is no sourceScope
     * or targetScope value set, there is no specified context for the map (not recommended). The
     * targetScope value set may select codes from either an explicit (standard or local) or
     * implicit code system.
     */
    public var targetScope: TargetScope? = null

    /** A group of mappings that all have the same source and target system. */
    public var group: MutableList<Group.Builder> = mutableListOf()

    override fun build(): ConceptMap =
      ConceptMap(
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
        approvalDate = approvalDate?.build(),
        lastReviewDate = lastReviewDate?.build(),
        effectivePeriod = effectivePeriod?.build(),
        topic = topic.buildList(),
        author = author.buildList(),
        editor = editor.buildList(),
        reviewer = reviewer.buildList(),
        endorser = endorser.buildList(),
        relatedArtifact = relatedArtifact.buildList(),
        `property` = `property`.buildList(),
        additionalAttribute = additionalAttribute.buildList(),
        allowedRelationship = allowedRelationship,
        sourceScope = sourceScope,
        targetScope = targetScope,
        group = group.buildList(),
      )
  }
}
