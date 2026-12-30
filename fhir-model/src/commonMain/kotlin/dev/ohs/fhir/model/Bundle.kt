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

import dev.ohs.fhir.model.serializers.BundleEntryRequestSerializer
import dev.ohs.fhir.model.serializers.BundleEntryResponseSerializer
import dev.ohs.fhir.model.serializers.BundleEntrySearchSerializer
import dev.ohs.fhir.model.serializers.BundleEntrySerializer
import dev.ohs.fhir.model.serializers.BundleLinkSerializer
import dev.ohs.fhir.model.serializers.BundleSerializer
import dev.ohs.fhir.model.terminologies.BundleType
import dev.ohs.fhir.model.terminologies.HTTPVerb
import dev.ohs.fhir.model.terminologies.LinkRelationTypes
import dev.ohs.fhir.model.terminologies.SearchEntryMode
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** A container for a collection of resources. */
@Serializable(with = BundleSerializer::class)
@SerialName("Bundle")
public data class Bundle(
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
   * A persistent identifier for the bundle that won't change as a bundle is copied from server to
   * server.
   *
   * Persistent identity generally only matters for batches of type Document, Message, and
   * Collection. It would not normally be populated for search and history results and servers
   * ignore Bundle.identifier when processing batches and transactions. For Documents the
   * .identifier SHALL be populated such that the .identifier is globally unique.
   */
  public val identifier: Identifier? = null,
  /**
   * Indicates the purpose of this bundle - how it is intended to be used.
   *
   * It's possible to use a bundle for other purposes (e.g. a document can be accepted as a
   * transaction). This is primarily defined so that there can be specific rules for some of the
   * bundle types. If dealing with some other type of Bundle that doesn't map cleanly to a more
   * specialized type, use 'collection' as it imposes the least constraints and has the most
   * flexible semantic.
   */
  public val type: Enumeration<BundleType>,
  /**
   * The date/time that the bundle was assembled - i.e. when the resources were placed in the
   * bundle.
   *
   * For many bundles, the timestamp is equal to .meta.lastUpdated, because they are not stored
   * (e.g. search results). When a bundle is placed in a persistent store, .meta.lastUpdated will be
   * usually be changed by the server. When the bundle is a message, a middleware agent altering the
   * message (even if not stored) SHOULD update .meta.lastUpdated. .timestamp is used to track the
   * original time of the Bundle, and SHOULD be populated.
   *
   * Usage:
   *
   * * document : the date the document was created. Note: the composition may predate the document,
   *   or be associated with multiple documents. The date of the composition - the authoring time -
   *   may be earlier than the document assembly time
   * * message : the date that the content of the message was assembled. This date is not changed by
   *   middleware engines unless they add additional data that changes the meaning of the time of
   *   the message
   * * history : the date that the history was assembled. This time would be used as the _since time
   *   to ask for subsequent updates
   * * searchset : the time that the search set was assembled. Note that different pages MAY have
   *   different timestamps but need not. Having different timestamps does not imply that subsequent
   *   pages will represent or include changes made since the initial query
   * * transaction | transaction-response | batch | batch-response | collection : no particular
   *   assigned meaning
   *
   * The timestamp value should be greater than the lastUpdated and other timestamps in the
   * resources in the bundle, and it should be equal or earlier than the .meta.lastUpdated on the
   * Bundle itself.
   */
  public val timestamp: Instant? = null,
  /**
   * If a set of search matches or a history, this is the (potentially estimated) total number of
   * entries of type 'match' across all pages in the search. It does not include search.mode =
   * 'include' or 'outcome' entries and it does not provide a count of the number of entries in the
   * Bundle.
   *
   * Only used if the bundle is a search or history result set. The total does not include resources
   * such as OperationOutcome and included resources, only the total number of matching resources.
   */
  public val total: UnsignedInt? = null,
  /**
   * A series of links that provide context to this bundle.
   *
   * Both Bundle.link and Bundle.entry.link are defined to support providing additional context when
   * Bundles are used (e.g. [HATEOAS](http://en.wikipedia.org/wiki/HATEOAS)).
   *
   * Bundle.entry.link corresponds to links found in the HTTP header if the resource in the entry
   * was [read](http.html#read) directly.
   *
   * This specification defines some specific uses of Bundle.link for
   * [searching](search.html#conformance) and [paging](http.html#paging), but no specific uses for
   * Bundle.entry.link, and no defined function in a transaction - the meaning is implementation
   * specific. The behavior of navigation link types (next/prev/first/last) are well defined for
   * searchset and history Bundles but are not currently defined for other types. Implementers who
   * choose to use such link relationships for other bundle types will need to negotiate behavior
   * with their interoperability partners.
   */
  public val link: List<Link> = listOf(),
  /**
   * An entry in a bundle resource - will either contain a resource or information about a resource
   * (transactions and history only).
   */
  public val entry: List<Entry> = listOf(),
  /**
   * An OperationOutcome that captures issues and warnings that relate to the construction of the
   * Bundle and the content within it.
   *
   * Usage notes: These issues and warnings must apply to the Bundle as a whole, not to individual
   * entries. Messages relating to the processing of individual entries (e.g. in a batch or
   * transaction) SHALL be reported in the entry.response.outcome for that entry. If there are
   * errors that arise in the creation of the Bundle, then that should be handled by an
   * OperationOutcome being returned instead of the Bundle.
   */
  public val issues: Resource? = null,
) : Resource() {
  override fun toBuilder(): Builder {
    val builder = Builder(type)
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.identifier = identifier?.toBuilder()
    builder.timestamp = timestamp?.toBuilder()
    builder.total = total?.toBuilder()
    builder.link = link.toBuilderList()
    builder.entry = entry.toBuilderList()
    builder.issues = issues?.toBuilder()
    return builder
  }

  /** A series of links that provide context to this bundle. */
  @Serializable(with = BundleLinkSerializer::class)
  public data class Link(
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
     * A name which details the functional use for this link - see
     * [http://www.iana.org/assignments/link-relations/link-relations.xhtml#link-relations-1](http://www.iana.org/assignments/link-relations/link-relations.xhtml#link-relations-1).
     */
    public val relation: Enumeration<LinkRelationTypes>,
    /** The reference details for the link. */
    public val url: Uri,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          relation,
          url.toBuilder(),
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * A name which details the functional use for this link - see
       * [http://www.iana.org/assignments/link-relations/link-relations.xhtml#link-relations-1](http://www.iana.org/assignments/link-relations/link-relations.xhtml#link-relations-1).
       */
      public var relation: Enumeration<LinkRelationTypes>,
      /** The reference details for the link. */
      public var url: Uri.Builder,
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

      override fun build(): Link =
        Link(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          relation = relation,
          url = url.build(),
        )
    }
  }

  /**
   * An entry in a bundle resource - will either contain a resource or information about a resource
   * (transactions and history only).
   */
  @Serializable(with = BundleEntrySerializer::class)
  public data class Entry(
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
    /** A series of links that provide context to this entry. */
    public val link: List<Link> = listOf(),
    /**
     * The Absolute URL for the resource. Except for transactions and batches, each entry in a
     * Bundle must have a fullUrl. The fullUrl SHALL NOT disagree with the id in the resource - i.e.
     * if the fullUrl is not a urn:uuid, the URL shall be version-independent URL consistent with
     * the Resource.id. The fullUrl is a version independent reference to the resource. Even when
     * not required, fullUrl MAY be set to a urn:uuid to allow referencing entries in a transaction.
     * The fullUrl can be an arbitrary URI and is not limited to urn:uuid, urn:oid, http, and https.
     * The fullUrl element SHALL have a value unless:
     * * the Bundle is a batch or transaction request or response AND
     * * the entry is
     *         * invoking a create
     *     * invoking or responding to an operation where the body is not a single identified
     *       resource
     *     * invoking or returning the results of a search or history operation.
     *
     * fullUrl might not be [unique in the context of a resource](bundle.html#bundle-unique). Note
     * that since [FHIR resources do not need to be served through the FHIR API](references.html),
     * the fullUrl might be a URN or an absolute URL that does not end with the logical id of the
     * resource (Resource.id). However, if the fullUrl does look like a RESTful server URL (e.g.
     * meets the [regex](references.html#regex), then the portion of the URL that, by FHIR syntax,
     * corresponds to the resource type and id within the fullUrl SHALL match the resource type and
     * id of the resource.
     *
     * Note that the fullUrl is not the same as the canonical URL - it's an absolute url for an
     * endpoint serving the resource (these will happen to have the same value on the canonical
     * server for the resource with the canonical URL).
     */
    public val fullUrl: Uri? = null,
    /**
     * The Resource for the entry. The purpose/meaning of the resource is determined by the
     * Bundle.type.
     *
     * This may be a resource defined in the FHIR specification, or an
     * [additional resource](resource.html#additional)
     */
    public val resource: Resource? = null,
    /** Information about the search process that lead to the creation of this entry. */
    public val search: Search? = null,
    /**
     * Additional information about how this entry should be processed as part of a transaction or
     * batch. For history, it shows how the entry was processed to create the version contained in
     * the entry.
     */
    public val request: Request? = null,
    /**
     * Indicates the results of processing the corresponding 'request' entry in the batch or
     * transaction being responded to or what the results of an operation where when returning
     * history.
     */
    public val response: Response? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.link = link.toBuilderList()
      builder.fullUrl = fullUrl?.toBuilder()
      builder.resource = resource?.toBuilder()
      builder.search = search?.toBuilder()
      builder.request = request?.toBuilder()
      builder.response = response?.toBuilder()
      return builder
    }

    /** Information about the search process that lead to the creation of this entry. */
    @Serializable(with = BundleEntrySearchSerializer::class)
    public data class Search(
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
       * Why this entry is in the result set - whether it's included as a match or because of an
       * _include requirement, or to convey information or warning information about the search
       * process.
       *
       * There is only one mode. In some corner cases, a resource may be included because it is both
       * a match and an include. In these circumstances, 'match' takes precedence.
       */
      public val mode: Enumeration<SearchEntryMode>? = null,
      /**
       * When searching, the server's search ranking score for the entry.
       *
       * Servers are not required to return a ranking score. 1 is most relevant, and 0 is least
       * relevant. Often, search results are sorted by score, but the client may specify a different
       * sort order.
       *
       * See [Patient Match](patient-operation-match.html) for the EMPI search which relates to this
       * element.
       */
      public val score: Decimal? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.mode = mode
        builder.score = score?.toBuilder()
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
         * Why this entry is in the result set - whether it's included as a match or because of an
         * _include requirement, or to convey information or warning information about the search
         * process.
         *
         * There is only one mode. In some corner cases, a resource may be included because it is
         * both a match and an include. In these circumstances, 'match' takes precedence.
         */
        public var mode: Enumeration<SearchEntryMode>? = null

        /**
         * When searching, the server's search ranking score for the entry.
         *
         * Servers are not required to return a ranking score. 1 is most relevant, and 0 is least
         * relevant. Often, search results are sorted by score, but the client may specify a
         * different sort order.
         *
         * See [Patient Match](patient-operation-match.html) for the EMPI search which relates to
         * this element.
         */
        public var score: Decimal.Builder? = null

        override fun build(): Search =
          Search(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            mode = mode,
            score = score?.build(),
          )
      }
    }

    /**
     * Additional information about how this entry should be processed as part of a transaction or
     * batch. For history, it shows how the entry was processed to create the version contained in
     * the entry.
     */
    @Serializable(with = BundleEntryRequestSerializer::class)
    public data class Request(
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
       * In a transaction or batch, this is the HTTP action to be executed for this entry. In a
       * history bundle, this indicates the HTTP action that occurred.
       */
      public val method: Enumeration<HTTPVerb>,
      /**
       * The URL for this entry, relative to the root (the address to which the request is posted).
       *
       * E.g. for a Patient Create, the method would be "POST" and the URL would be "Patient". For a
       * Patient Update, the method would be PUT and the URL would be "Patient/[id]".
       */
      public val url: Uri,
      /**
       * If the ETag values match, return a 304 Not Modified status. See the API documentation for
       * ["Conditional Read"](http.html#cread).
       */
      public val ifNoneMatch: String? = null,
      /**
       * Only perform the operation if the last updated date matches. See the API documentation for
       * ["Conditional Read"](http.html#cread).
       */
      public val ifModifiedSince: Instant? = null,
      /**
       * Only perform the operation if the Etag value matches. For more information, see the API
       * section ["Managing Resource Contention"](http.html#concurrency).
       */
      public val ifMatch: String? = null,
      /**
       * Instruct the server not to perform the create if a specified resource already exists. For
       * further information, see the API documentation for
       * ["Conditional Create"](http.html#ccreate). This is just the query portion of the URL - what
       * follows the "?" (not including the "?").
       */
      public val ifNoneExist: String? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder =
          Builder(
            method,
            url.toBuilder(),
          )
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.ifNoneMatch = ifNoneMatch?.toBuilder()
        builder.ifModifiedSince = ifModifiedSince?.toBuilder()
        builder.ifMatch = ifMatch?.toBuilder()
        builder.ifNoneExist = ifNoneExist?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * In a transaction or batch, this is the HTTP action to be executed for this entry. In a
         * history bundle, this indicates the HTTP action that occurred.
         */
        public var method: Enumeration<HTTPVerb>,
        /**
         * The URL for this entry, relative to the root (the address to which the request is
         * posted).
         *
         * E.g. for a Patient Create, the method would be "POST" and the URL would be "Patient". For
         * a Patient Update, the method would be PUT and the URL would be "Patient/[id]".
         */
        public var url: Uri.Builder,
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
         * If the ETag values match, return a 304 Not Modified status. See the API documentation for
         * ["Conditional Read"](http.html#cread).
         */
        public var ifNoneMatch: String.Builder? = null

        /**
         * Only perform the operation if the last updated date matches. See the API documentation
         * for ["Conditional Read"](http.html#cread).
         */
        public var ifModifiedSince: Instant.Builder? = null

        /**
         * Only perform the operation if the Etag value matches. For more information, see the API
         * section ["Managing Resource Contention"](http.html#concurrency).
         */
        public var ifMatch: String.Builder? = null

        /**
         * Instruct the server not to perform the create if a specified resource already exists. For
         * further information, see the API documentation for
         * ["Conditional Create"](http.html#ccreate). This is just the query portion of the URL -
         * what follows the "?" (not including the "?").
         */
        public var ifNoneExist: String.Builder? = null

        override fun build(): Request =
          Request(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            method = method,
            url = url.build(),
            ifNoneMatch = ifNoneMatch?.build(),
            ifModifiedSince = ifModifiedSince?.build(),
            ifMatch = ifMatch?.build(),
            ifNoneExist = ifNoneExist?.build(),
          )
      }
    }

    /**
     * Indicates the results of processing the corresponding 'request' entry in the batch or
     * transaction being responded to or what the results of an operation where when returning
     * history.
     */
    @Serializable(with = BundleEntryResponseSerializer::class)
    public data class Response(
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
       * The status code returned by processing this entry. The status SHALL start with a 3 digit
       * HTTP code (e.g. 404) and may contain the standard HTTP description associated with the
       * status code.
       */
      public val status: String,
      /**
       * The location header created by processing this operation, populated if the operation
       * returns a location.
       */
      public val location: Uri? = null,
      /**
       * The Etag for the resource, if the operation for the entry produced a versioned resource
       * (see [Resource Metadata and Versioning](http.html#versioning) and
       * [Managing Resource Contention](http.html#concurrency)).
       *
       * Etags match the Resource.meta.versionId. The ETag has to match the version id in the header
       * if a resource is included - e.g. W/'1'
       */
      public val etag: String? = null,
      /**
       * The date/time that the resource was modified on the server.
       *
       * This has to match the same time in the meta header (meta.lastUpdated) if a resource is
       * included.
       */
      public val lastModified: Instant? = null,
      /**
       * An OperationOutcome containing hints and warnings produced as part of processing this entry
       * in a batch or transaction.
       *
       * For a POST/PUT operation, this is the equivalent outcome that would be returned for prefer
       * = operationoutcome - except that the resource is always returned whether or not the outcome
       * is returned.
       *
       * This outcome is not used for error responses in batch/transaction, only for hints and
       * warnings. In a batch operation, the error will be in Bundle.entry.response, and for
       * transaction, there will be a single OperationOutcome instead of a bundle in the case of an
       * error.
       */
      public val outcome: Resource? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(status.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.location = location?.toBuilder()
        builder.etag = etag?.toBuilder()
        builder.lastModified = lastModified?.toBuilder()
        builder.outcome = outcome?.toBuilder()
        return builder
      }

      public class Builder(
        /**
         * The status code returned by processing this entry. The status SHALL start with a 3 digit
         * HTTP code (e.g. 404) and may contain the standard HTTP description associated with the
         * status code.
         */
        public var status: String.Builder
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
         * The location header created by processing this operation, populated if the operation
         * returns a location.
         */
        public var location: Uri.Builder? = null

        /**
         * The Etag for the resource, if the operation for the entry produced a versioned resource
         * (see [Resource Metadata and Versioning](http.html#versioning) and
         * [Managing Resource Contention](http.html#concurrency)).
         *
         * Etags match the Resource.meta.versionId. The ETag has to match the version id in the
         * header if a resource is included - e.g. W/'1'
         */
        public var etag: String.Builder? = null

        /**
         * The date/time that the resource was modified on the server.
         *
         * This has to match the same time in the meta header (meta.lastUpdated) if a resource is
         * included.
         */
        public var lastModified: Instant.Builder? = null

        /**
         * An OperationOutcome containing hints and warnings produced as part of processing this
         * entry in a batch or transaction.
         *
         * For a POST/PUT operation, this is the equivalent outcome that would be returned for
         * prefer = operationoutcome - except that the resource is always returned whether or not
         * the outcome is returned.
         *
         * This outcome is not used for error responses in batch/transaction, only for hints and
         * warnings. In a batch operation, the error will be in Bundle.entry.response, and for
         * transaction, there will be a single OperationOutcome instead of a bundle in the case of
         * an error.
         */
        public var outcome: Resource.Builder? = null

        override fun build(): Response =
          Response(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            status = status.build(),
            location = location?.build(),
            etag = etag?.build(),
            lastModified = lastModified?.build(),
            outcome = outcome?.build(),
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

      /** A series of links that provide context to this entry. */
      public var link: MutableList<Link.Builder> = mutableListOf()

      /**
       * The Absolute URL for the resource. Except for transactions and batches, each entry in a
       * Bundle must have a fullUrl. The fullUrl SHALL NOT disagree with the id in the resource -
       * i.e. if the fullUrl is not a urn:uuid, the URL shall be version-independent URL consistent
       * with the Resource.id. The fullUrl is a version independent reference to the resource. Even
       * when not required, fullUrl MAY be set to a urn:uuid to allow referencing entries in a
       * transaction. The fullUrl can be an arbitrary URI and is not limited to urn:uuid, urn:oid,
       * http, and https. The fullUrl element SHALL have a value unless:
       * * the Bundle is a batch or transaction request or response AND
       * * the entry is
       *         * invoking a create
       *     * invoking or responding to an operation where the body is not a single identified
       *       resource
       *     * invoking or returning the results of a search or history operation.
       *
       * fullUrl might not be [unique in the context of a resource](bundle.html#bundle-unique). Note
       * that since [FHIR resources do not need to be served through the FHIR API](references.html),
       * the fullUrl might be a URN or an absolute URL that does not end with the logical id of the
       * resource (Resource.id). However, if the fullUrl does look like a RESTful server URL (e.g.
       * meets the [regex](references.html#regex), then the portion of the URL that, by FHIR syntax,
       * corresponds to the resource type and id within the fullUrl SHALL match the resource type
       * and id of the resource.
       *
       * Note that the fullUrl is not the same as the canonical URL - it's an absolute url for an
       * endpoint serving the resource (these will happen to have the same value on the canonical
       * server for the resource with the canonical URL).
       */
      public var fullUrl: Uri.Builder? = null

      /**
       * The Resource for the entry. The purpose/meaning of the resource is determined by the
       * Bundle.type.
       *
       * This may be a resource defined in the FHIR specification, or an
       * [additional resource](resource.html#additional)
       */
      public var resource: Resource.Builder? = null

      /** Information about the search process that lead to the creation of this entry. */
      public var search: Search.Builder? = null

      /**
       * Additional information about how this entry should be processed as part of a transaction or
       * batch. For history, it shows how the entry was processed to create the version contained in
       * the entry.
       */
      public var request: Request.Builder? = null

      /**
       * Indicates the results of processing the corresponding 'request' entry in the batch or
       * transaction being responded to or what the results of an operation where when returning
       * history.
       */
      public var response: Response.Builder? = null

      override fun build(): Entry =
        Entry(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          link = link.buildList(),
          fullUrl = fullUrl?.build(),
          resource = resource?.build(),
          search = search?.build(),
          request = request?.build(),
          response = response?.build(),
        )
    }
  }

  public class Builder(
    /**
     * Indicates the purpose of this bundle - how it is intended to be used.
     *
     * It's possible to use a bundle for other purposes (e.g. a document can be accepted as a
     * transaction). This is primarily defined so that there can be specific rules for some of the
     * bundle types. If dealing with some other type of Bundle that doesn't map cleanly to a more
     * specialized type, use 'collection' as it imposes the least constraints and has the most
     * flexible semantic.
     */
    public var type: Enumeration<BundleType>
  ) : Resource.Builder() {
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
     * A persistent identifier for the bundle that won't change as a bundle is copied from server to
     * server.
     *
     * Persistent identity generally only matters for batches of type Document, Message, and
     * Collection. It would not normally be populated for search and history results and servers
     * ignore Bundle.identifier when processing batches and transactions. For Documents the
     * .identifier SHALL be populated such that the .identifier is globally unique.
     */
    public var identifier: Identifier.Builder? = null

    /**
     * The date/time that the bundle was assembled - i.e. when the resources were placed in the
     * bundle.
     *
     * For many bundles, the timestamp is equal to .meta.lastUpdated, because they are not stored
     * (e.g. search results). When a bundle is placed in a persistent store, .meta.lastUpdated will
     * be usually be changed by the server. When the bundle is a message, a middleware agent
     * altering the message (even if not stored) SHOULD update .meta.lastUpdated. .timestamp is used
     * to track the original time of the Bundle, and SHOULD be populated.
     *
     * Usage:
     *
     * * document : the date the document was created. Note: the composition may predate the
     *   document, or be associated with multiple documents. The date of the composition - the
     *   authoring time - may be earlier than the document assembly time
     * * message : the date that the content of the message was assembled. This date is not changed
     *   by middleware engines unless they add additional data that changes the meaning of the time
     *   of the message
     * * history : the date that the history was assembled. This time would be used as the _since
     *   time to ask for subsequent updates
     * * searchset : the time that the search set was assembled. Note that different pages MAY have
     *   different timestamps but need not. Having different timestamps does not imply that
     *   subsequent pages will represent or include changes made since the initial query
     * * transaction | transaction-response | batch | batch-response | collection : no particular
     *   assigned meaning
     *
     * The timestamp value should be greater than the lastUpdated and other timestamps in the
     * resources in the bundle, and it should be equal or earlier than the .meta.lastUpdated on the
     * Bundle itself.
     */
    public var timestamp: Instant.Builder? = null

    /**
     * If a set of search matches or a history, this is the (potentially estimated) total number of
     * entries of type 'match' across all pages in the search. It does not include search.mode =
     * 'include' or 'outcome' entries and it does not provide a count of the number of entries in
     * the Bundle.
     *
     * Only used if the bundle is a search or history result set. The total does not include
     * resources such as OperationOutcome and included resources, only the total number of matching
     * resources.
     */
    public var total: UnsignedInt.Builder? = null

    /**
     * A series of links that provide context to this bundle.
     *
     * Both Bundle.link and Bundle.entry.link are defined to support providing additional context
     * when Bundles are used (e.g. [HATEOAS](http://en.wikipedia.org/wiki/HATEOAS)).
     *
     * Bundle.entry.link corresponds to links found in the HTTP header if the resource in the entry
     * was [read](http.html#read) directly.
     *
     * This specification defines some specific uses of Bundle.link for
     * [searching](search.html#conformance) and [paging](http.html#paging), but no specific uses for
     * Bundle.entry.link, and no defined function in a transaction - the meaning is implementation
     * specific. The behavior of navigation link types (next/prev/first/last) are well defined for
     * searchset and history Bundles but are not currently defined for other types. Implementers who
     * choose to use such link relationships for other bundle types will need to negotiate behavior
     * with their interoperability partners.
     */
    public var link: MutableList<Link.Builder> = mutableListOf()

    /**
     * An entry in a bundle resource - will either contain a resource or information about a
     * resource (transactions and history only).
     */
    public var entry: MutableList<Entry.Builder> = mutableListOf()

    /**
     * An OperationOutcome that captures issues and warnings that relate to the construction of the
     * Bundle and the content within it.
     *
     * Usage notes: These issues and warnings must apply to the Bundle as a whole, not to individual
     * entries. Messages relating to the processing of individual entries (e.g. in a batch or
     * transaction) SHALL be reported in the entry.response.outcome for that entry. If there are
     * errors that arise in the creation of the Bundle, then that should be handled by an
     * OperationOutcome being returned instead of the Bundle.
     */
    public var issues: Resource.Builder? = null

    override fun build(): Bundle =
      Bundle(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        identifier = identifier?.build(),
        type = type,
        timestamp = timestamp?.build(),
        total = total?.build(),
        link = link.buildList(),
        entry = entry.buildList(),
        issues = issues?.build(),
      )
  }
}
