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

import dev.ohs.fhir.model.serializers.SearchParameterComponentSerializer
import dev.ohs.fhir.model.serializers.SearchParameterSerializer
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.SearchComparator
import dev.ohs.fhir.model.terminologies.SearchModifierAllCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import dev.ohs.fhir.model.terminologies.SearchProcessingModeType
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A search parameter that defines a named search item that can be used to search/filter on a
 * resource.
 */
@Serializable(with = SearchParameterSerializer::class)
@SerialName("SearchParameter")
public data class SearchParameter(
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
   * An absolute URI that is used to identify this search parameter when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * search parameter is (or will be) published. This URL can be the target of a canonical
   * reference. It SHALL remain the same when the search parameter is stored on different servers.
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
  public val url: Uri,
  /**
   * A formal identifier that is used to identify this search parameter when it is represented in
   * other formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the search parameter when it is
   * referenced in a specification, model, design or instance. This is an arbitrary value managed by
   * the search parameter author and is not expected to be globally unique. For example, it might be
   * a timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no expectation
   * that versions can be placed in a lexicographical sequence.
   *
   * There may be different search parameter instances that have the same identifier but different
   * versions. The version can be appended to the url in a reference to allow a reference to a
   * particular business version of the search parameter with the format [url]|[version]. The
   * version SHOULD NOT contain a '#' - see [Business Version](resource.html#bv-format).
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
   * A natural language name identifying the search parameter. This name should be usable as an
   * identifier for the module by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * name to ensure that it is machine-processing friendly.
   */
  public val name: String,
  /**
   * A short, descriptive, user-friendly title for the search parameter.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * Where this search parameter is originally defined. If a derivedFrom is provided, then the
   * details in the search parameter must be consistent with the definition from which it is
   * defined. i.e. the parameter should have the same meaning, and (usually) the functionality
   * should be a proper subset of the underlying search parameter.
   *
   * The intent of this is that a server can designate that it provides support for a search
   * parameter defined in the specification itself (e.g.
   * [`value-quantity`](http://hl7.org/fhir/SearchParameter/Observation-value-quantity), but detail
   * how it is supported by the server. This canonical reference SHOULD always be version-specific,
   * as different versions of the base resource may have changes that would cause the derived search
   * parameter to not be a valid derivation.
   */
  public val derivedFrom: Canonical? = null,
  /**
   * The status of this search parameter. Enables tracking the life-cycle of the content.
   *
   * Allows filtering of search parameters that are appropriate for use versus not.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val status: Enumeration<PublicationStatus>,
  /**
   * A Boolean value to indicate that this search parameter is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of search parameters that are appropriate for use versus not.. Experimental
   * resources might include example instances in implementation guides, instances created solely
   * for testing purposes, etc
   */
  public val experimental: Boolean? = null,
  /**
   * The date (and optionally time) when the search parameter was last significantly changed. The
   * date must change when the business version changes and it must change if the status code
   * changes. In addition, it should change when the substantive content of the search parameter
   * changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the search parameter. Additional specific dates may be
   * added as extensions or be found by consulting Provenances associated with past versions of the
   * resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the search parameter.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the search
   * parameter is the organization or individual primarily responsible for the maintenance and
   * upkeep of the search parameter. This is not necessarily the same individual or organization
   * that developed and initially authored the content. The publisher is the primary point of
   * contact for questions or issues with the search parameter. This item SHOULD be populated unless
   * the information is available from context.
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
   * And how it used.
   *
   * This description can be used to capture details such as comments about misuse, instructions for
   * clinical use and interpretation, literature references, examples from the paper world, etc. It
   * is not a rendering of the search parameter as conveyed in the 'text' field of the resource
   * itself. This item SHOULD be populated unless the information is available from context (e.g.
   * the language of the search parameter is presumed to be the predominant language in the place
   * the search parameter was created).
   */
  public val description: Markdown,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate search parameter instances.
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
   * It may be possible for the search parameter to be used in jurisdictions other than those for
   * which it was originally designed or intended.
   */
  public val jurisdiction: List<CodeableConcept> = listOf(),
  /**
   * Explanation of why this search parameter is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the search parameter. Instead, it provides
   * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
   * may be used to point to source materials or specifications that drove the structure of this
   * search parameter.
   */
  public val purpose: Markdown? = null,
  /**
   * A copyright statement relating to the search parameter and/or its contents. Copyright
   * statements are notices of intellectual property ownership and can include restrictions on the
   * use and publishing of the search parameter.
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
   * The label that is recommended to be used in the URL or the parameter name in a parameters
   * resource for this search parameter. In some cases, servers may need to use a different
   * CapabilityStatement searchParam.name to differentiate between multiple SearchParameters that
   * happen to have the same code.
   *
   * For maximum compatibility, use only lowercase ASCII characters and hyphens. The characters '.',
   * '$', '|' and whitespace are prohibited as they are used as separators in search parameter
   * processing. Note that HL7 will never define multiple search parameters with the same code.
   */
  public val code: Code,
  /**
   * Additional label that are recommended to be used in the URL or the parameter name in a
   * parameters resource for this search parameter. Typically used to provide
   * backwards-compatibility for renamed search parameters and translations into localized
   * languages.
   *
   * For maximum compatibility, use only lowercase ASCII characters and hyphens.
   */
  public val aliasCode: List<Code> = listOf(),
  /**
   * The base resource type(s) that this search parameter can be used against. This must be a
   * resource, or a type with a
   * [Structure Type Characterstics (Constraint Control)](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-structuredefinition-type-characteristics.html)
   * of
   * [can-be-target (Can Be Target)](https://build.fhir.org/ig/HL7/fhir-extensions/CodeSystem-type-characteristics-code.html#type-characteristics-code-can-be-target).
   *
   * A search parameter must always apply to at least one resource type. When search parameters
   * apply to more than one resource type, they can be used against any of the listed resource
   * types, or in a cross-type search (see [Cross Resource Search](http.html#xres-search)).
   */
  public val base: List<Uri>,
  /**
   * The type of value that a search parameter may contain, and how the content is interpreted.
   *
   * If pre-adopting a new type from a future FHIR version, use the 'special' code and communicate
   * the alternate type as an extension.
   */
  public val type: Enumeration<SearchParamType>,
  /**
   * A FHIRPath expression that returns a set of elements for the search parameter.
   *
   * Note that the elements returned by the expression are sometimes complex elements where logic is
   * required to determine quite how to handle them; e.g. CodeableConcepts may contain text and/or
   * multiple codings, where the codings themselves contain a code and a system. For composite
   * search parameters, the outcome of the expression must a collection of base elements from which
   * the composites are derived.
   */
  public val expression: String? = null,
  /**
   * How the search parameter relates to the set of elements returned by evaluating the expression
   * query.
   */
  public val processingMode: Enumeration<SearchProcessingModeType>? = null,
  /**
   * FHIRPath expression that defines/sets a complex constraint for when this SearchParameter is
   * applicable.
   */
  public val constraint: String? = null,
  /**
   * Types of resource (if a resource is referenced). This must be a resource, or a type with a
   * [Structure Type Characterstics (Constraint Control)](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-structuredefinition-type-characteristics.html)
   * of
   * [can-be-target (Can Be Target)](https://build.fhir.org/ig/HL7/fhir-extensions/CodeSystem-type-characteristics-code.html#type-characteristics-code-can-be-target).
   *
   * In some cases, targets may exist for a search parameter that do not exist for the specified
   * FHIRPath for all of the resources identified in SearchParameter.base. For example, the core
   * clinical-encounter search parameter allows both Encounter and EpisodeOfCare as targets, even
   * though not all of the base resources have EpisodeOfCare as a valid target.
   *
   * However, the list of targets SHOULD cover all targets that might appear that are permitted by
   * the specified FHIRPath.
   */
  public val target: List<Uri> = listOf(),
  /**
   * Whether multiple values are allowed for each time the parameter exists. Values are separated by
   * commas, and the parameter matches if any of the values match.
   */
  public val multipleOr: Boolean? = null,
  /**
   * Whether multiple parameters are allowed - e.g. more than one parameter with the same name. The
   * search matches if all the parameters match.
   */
  public val multipleAnd: Boolean? = null,
  /**
   * Comparators supported for the search parameter.
   *
   * If no comparators are listed, clients should not expect servers to support any comparators.
   */
  public val comparator: List<Enumeration<SearchComparator>> = listOf(),
  /** A modifier supported for the search parameter. */
  public val modifier: List<Enumeration<SearchModifierAllCodes>> = listOf(),
  /**
   * Contains the names of any search parameters which may be chained to the containing search
   * parameter. Chained parameters may be added to search parameters of type reference and specify
   * that resources will only be returned if they contain a reference to a resource which matches
   * the chained parameter value. Values for this field should be drawn from SearchParameter.code
   * for a parameter on the target resource type.
   *
   * Notes:
   *
   * * Not all systems will declare chain values. If no chain values are specified at all, then no
   *   presumptions can be made about the degree of chaining support available
   * * A server may use a single chain value of '*' to mean that all reference search types
   *   supported can be chained rather than enumerating all chain values
   * * If a particular reference search parameter is supported, but not subsequent chaining, then
   *   just list that search parameter name - e.g. for Patient.practitioner, the chain value would
   *   be ```practitioner```
   * * If a particular reference search parameter is supported with unlimited chaining beneath it,
   *   then follow the search parameter name with '.'. E.g. ```practitioner.```
   * * If there are specific (not unlimited) chaining paths allowed they can be explicitly
   *   enumerated. E.g. ```practitioner.organization```
   */
  public val chain: List<String> = listOf(),
  /** Used to define the parts of a composite search parameter. */
  public val component: List<Component> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        url.toBuilder(),
        name.toBuilder(),
        status,
        description.toBuilder(),
        code.toBuilder(),
        base.toBuilderList(),
        type,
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
    builder.version = version?.toBuilder()
    builder.versionAlgorithm = versionAlgorithm
    builder.title = title?.toBuilder()
    builder.derivedFrom = derivedFrom?.toBuilder()
    builder.experimental = experimental?.toBuilder()
    builder.date = date?.toBuilder()
    builder.publisher = publisher?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.useContext = useContext.toBuilderList()
    builder.jurisdiction = jurisdiction.toBuilderList()
    builder.purpose = purpose?.toBuilder()
    builder.copyright = copyright?.toBuilder()
    builder.copyrightLabel = copyrightLabel?.toBuilder()
    builder.aliasCode = aliasCode.toBuilderList()
    builder.expression = expression?.toBuilder()
    builder.processingMode = processingMode
    builder.constraint = constraint?.toBuilder()
    builder.target = target.toBuilderList()
    builder.multipleOr = multipleOr?.toBuilder()
    builder.multipleAnd = multipleAnd?.toBuilder()
    builder.comparator = comparator.toMutableList()
    builder.modifier = modifier.toMutableList()
    builder.chain = chain.toBuilderList()
    builder.component = component.toBuilderList()
    return builder
  }

  /** Used to define the parts of a composite search parameter. */
  @Serializable(with = SearchParameterComponentSerializer::class)
  public data class Component(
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
    /** The definition of the search parameter that describes this part. */
    public val definition: Canonical,
    /**
     * A sub-expression that defines how to extract values for this component from the output of the
     * main SearchParameter.expression.
     *
     * This expression overrides the expression in the definition and extracts the index values from
     * the outcome of the composite expression.
     */
    public val expression: String,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(definition.toBuilder(), expression.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public class Builder(
      /** The definition of the search parameter that describes this part. */
      public var definition: Canonical.Builder,
      /**
       * A sub-expression that defines how to extract values for this component from the output of
       * the main SearchParameter.expression.
       *
       * This expression overrides the expression in the definition and extracts the index values
       * from the outcome of the composite expression.
       */
      public var expression: String.Builder,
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

      override fun build(): Component =
        Component(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          definition = definition.build(),
          expression = expression.build(),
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
     * An absolute URI that is used to identify this search parameter when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this search parameter is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the search parameter is stored on different servers.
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
    public var url: Uri.Builder,
    /**
     * A natural language name identifying the search parameter. This name should be usable as an
     * identifier for the module by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder,
    /**
     * The status of this search parameter. Enables tracking the life-cycle of the content.
     *
     * Allows filtering of search parameters that are appropriate for use versus not.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var status: Enumeration<PublicationStatus>,
    /**
     * And how it used.
     *
     * This description can be used to capture details such as comments about misuse, instructions
     * for clinical use and interpretation, literature references, examples from the paper world,
     * etc. It is not a rendering of the search parameter as conveyed in the 'text' field of the
     * resource itself. This item SHOULD be populated unless the information is available from
     * context (e.g. the language of the search parameter is presumed to be the predominant language
     * in the place the search parameter was created).
     */
    public var description: Markdown.Builder,
    /**
     * The label that is recommended to be used in the URL or the parameter name in a parameters
     * resource for this search parameter. In some cases, servers may need to use a different
     * CapabilityStatement searchParam.name to differentiate between multiple SearchParameters that
     * happen to have the same code.
     *
     * For maximum compatibility, use only lowercase ASCII characters and hyphens. The characters
     * '.', '$', '|' and whitespace are prohibited as they are used as separators in search
     * parameter processing. Note that HL7 will never define multiple search parameters with the
     * same code.
     */
    public var code: Code.Builder,
    /**
     * The base resource type(s) that this search parameter can be used against. This must be a
     * resource, or a type with a
     * [Structure Type Characterstics (Constraint Control)](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-structuredefinition-type-characteristics.html)
     * of
     * [can-be-target (Can Be Target)](https://build.fhir.org/ig/HL7/fhir-extensions/CodeSystem-type-characteristics-code.html#type-characteristics-code-can-be-target).
     *
     * A search parameter must always apply to at least one resource type. When search parameters
     * apply to more than one resource type, they can be used against any of the listed resource
     * types, or in a cross-type search (see [Cross Resource Search](http.html#xres-search)).
     */
    public var base: MutableList<Uri.Builder>,
    /**
     * The type of value that a search parameter may contain, and how the content is interpreted.
     *
     * If pre-adopting a new type from a future FHIR version, use the 'special' code and communicate
     * the alternate type as an extension.
     */
    public var type: Enumeration<SearchParamType>,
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
     * A formal identifier that is used to identify this search parameter when it is represented in
     * other formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the search parameter when it is
     * referenced in a specification, model, design or instance. This is an arbitrary value managed
     * by the search parameter author and is not expected to be globally unique. For example, it
     * might be a timestamp (e.g. yyyymmdd) if a managed version is not available. There is also no
     * expectation that versions can be placed in a lexicographical sequence.
     *
     * There may be different search parameter instances that have the same identifier but different
     * versions. The version can be appended to the url in a reference to allow a reference to a
     * particular business version of the search parameter with the format [url]|[version]. The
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
     * A short, descriptive, user-friendly title for the search parameter.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * Where this search parameter is originally defined. If a derivedFrom is provided, then the
     * details in the search parameter must be consistent with the definition from which it is
     * defined. i.e. the parameter should have the same meaning, and (usually) the functionality
     * should be a proper subset of the underlying search parameter.
     *
     * The intent of this is that a server can designate that it provides support for a search
     * parameter defined in the specification itself (e.g.
     * [`value-quantity`](http://hl7.org/fhir/SearchParameter/Observation-value-quantity), but
     * detail how it is supported by the server. This canonical reference SHOULD always be
     * version-specific, as different versions of the base resource may have changes that would
     * cause the derived search parameter to not be a valid derivation.
     */
    public var derivedFrom: Canonical.Builder? = null

    /**
     * A Boolean value to indicate that this search parameter is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of search parameters that are appropriate for use versus not.. Experimental
     * resources might include example instances in implementation guides, instances created solely
     * for testing purposes, etc
     */
    public var experimental: Boolean.Builder? = null

    /**
     * The date (and optionally time) when the search parameter was last significantly changed. The
     * date must change when the business version changes and it must change if the status code
     * changes. In addition, it should change when the substantive content of the search parameter
     * changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the search parameter. Additional specific dates
     * may be added as extensions or be found by consulting Provenances associated with past
     * versions of the resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the search parameter.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the search
     * parameter is the organization or individual primarily responsible for the maintenance and
     * upkeep of the search parameter. This is not necessarily the same individual or organization
     * that developed and initially authored the content. The publisher is the primary point of
     * contact for questions or issues with the search parameter. This item SHOULD be populated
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
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate search parameter instances.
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
     * It may be possible for the search parameter to be used in jurisdictions other than those for
     * which it was originally designed or intended.
     */
    public var jurisdiction: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Explanation of why this search parameter is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the search parameter. Instead, it provides
     * traceability of ''why'' the resource is either needed or ''why'' it is defined as it is. This
     * may be used to point to source materials or specifications that drove the structure of this
     * search parameter.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A copyright statement relating to the search parameter and/or its contents. Copyright
     * statements are notices of intellectual property ownership and can include restrictions on the
     * use and publishing of the search parameter.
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
     * Additional label that are recommended to be used in the URL or the parameter name in a
     * parameters resource for this search parameter. Typically used to provide
     * backwards-compatibility for renamed search parameters and translations into localized
     * languages.
     *
     * For maximum compatibility, use only lowercase ASCII characters and hyphens.
     */
    public var aliasCode: MutableList<Code.Builder> = mutableListOf()

    /**
     * A FHIRPath expression that returns a set of elements for the search parameter.
     *
     * Note that the elements returned by the expression are sometimes complex elements where logic
     * is required to determine quite how to handle them; e.g. CodeableConcepts may contain text
     * and/or multiple codings, where the codings themselves contain a code and a system. For
     * composite search parameters, the outcome of the expression must a collection of base elements
     * from which the composites are derived.
     */
    public var expression: String.Builder? = null

    /**
     * How the search parameter relates to the set of elements returned by evaluating the expression
     * query.
     */
    public var processingMode: Enumeration<SearchProcessingModeType>? = null

    /**
     * FHIRPath expression that defines/sets a complex constraint for when this SearchParameter is
     * applicable.
     */
    public var constraint: String.Builder? = null

    /**
     * Types of resource (if a resource is referenced). This must be a resource, or a type with a
     * [Structure Type Characterstics (Constraint Control)](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-structuredefinition-type-characteristics.html)
     * of
     * [can-be-target (Can Be Target)](https://build.fhir.org/ig/HL7/fhir-extensions/CodeSystem-type-characteristics-code.html#type-characteristics-code-can-be-target).
     *
     * In some cases, targets may exist for a search parameter that do not exist for the specified
     * FHIRPath for all of the resources identified in SearchParameter.base. For example, the core
     * clinical-encounter search parameter allows both Encounter and EpisodeOfCare as targets, even
     * though not all of the base resources have EpisodeOfCare as a valid target.
     *
     * However, the list of targets SHOULD cover all targets that might appear that are permitted by
     * the specified FHIRPath.
     */
    public var target: MutableList<Uri.Builder> = mutableListOf()

    /**
     * Whether multiple values are allowed for each time the parameter exists. Values are separated
     * by commas, and the parameter matches if any of the values match.
     */
    public var multipleOr: Boolean.Builder? = null

    /**
     * Whether multiple parameters are allowed - e.g. more than one parameter with the same name.
     * The search matches if all the parameters match.
     */
    public var multipleAnd: Boolean.Builder? = null

    /**
     * Comparators supported for the search parameter.
     *
     * If no comparators are listed, clients should not expect servers to support any comparators.
     */
    public var comparator: MutableList<Enumeration<SearchComparator>> = mutableListOf()

    /** A modifier supported for the search parameter. */
    public var modifier: MutableList<Enumeration<SearchModifierAllCodes>> = mutableListOf()

    /**
     * Contains the names of any search parameters which may be chained to the containing search
     * parameter. Chained parameters may be added to search parameters of type reference and specify
     * that resources will only be returned if they contain a reference to a resource which matches
     * the chained parameter value. Values for this field should be drawn from SearchParameter.code
     * for a parameter on the target resource type.
     *
     * Notes:
     *
     * * Not all systems will declare chain values. If no chain values are specified at all, then no
     *   presumptions can be made about the degree of chaining support available
     * * A server may use a single chain value of '*' to mean that all reference search types
     *   supported can be chained rather than enumerating all chain values
     * * If a particular reference search parameter is supported, but not subsequent chaining, then
     *   just list that search parameter name - e.g. for Patient.practitioner, the chain value would
     *   be ```practitioner```
     * * If a particular reference search parameter is supported with unlimited chaining beneath it,
     *   then follow the search parameter name with '.'. E.g. ```practitioner.```
     * * If there are specific (not unlimited) chaining paths allowed they can be explicitly
     *   enumerated. E.g. ```practitioner.organization```
     */
    public var chain: MutableList<String.Builder> = mutableListOf()

    /** Used to define the parts of a composite search parameter. */
    public var component: MutableList<Component.Builder> = mutableListOf()

    override fun build(): SearchParameter =
      SearchParameter(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        url = url.build(),
        identifier = identifier.buildList(),
        version = version?.build(),
        versionAlgorithm = versionAlgorithm,
        name = name.build(),
        title = title?.build(),
        derivedFrom = derivedFrom?.build(),
        status = status,
        experimental = experimental?.build(),
        date = date?.build(),
        publisher = publisher?.build(),
        contact = contact.buildList(),
        description = description.build(),
        useContext = useContext.buildList(),
        jurisdiction = jurisdiction.buildList(),
        purpose = purpose?.build(),
        copyright = copyright?.build(),
        copyrightLabel = copyrightLabel?.build(),
        code = code.build(),
        aliasCode = aliasCode.buildList(),
        base = base.buildList(),
        type = type,
        expression = expression?.build(),
        processingMode = processingMode,
        constraint = constraint?.build(),
        target = target.buildList(),
        multipleOr = multipleOr?.build(),
        multipleAnd = multipleAnd?.build(),
        comparator = comparator,
        modifier = modifier,
        chain = chain.buildList(),
        component = component.buildList(),
      )
  }
}
