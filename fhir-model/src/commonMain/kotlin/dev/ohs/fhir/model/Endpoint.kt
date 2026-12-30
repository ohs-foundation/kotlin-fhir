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

import dev.ohs.fhir.model.serializers.EndpointPayloadSerializer
import dev.ohs.fhir.model.serializers.EndpointSerializer
import dev.ohs.fhir.model.terminologies.EndpointStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The technical details of an endpoint that can be used for electronic services, such as for web
 * services providing XDS.b, a REST endpoint for another FHIR server, or a s/Mime email address.
 * This may include any security context information.
 */
@Serializable(with = EndpointSerializer::class)
@SerialName("Endpoint")
public data class Endpoint(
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
   * Identifier for the organization that is used to identify the endpoint across multiple disparate
   * systems.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The endpoint status represents whether the endpoint can currently be used for connections or
   * why it can't be used.
   *
   * This element is labeled as a modifier because the status contains codes that mark the endpoint
   * as not currently valid. Temporary downtimes or other unexpected short-term changes in
   * availability would not be represented in this property.
   */
  public val status: Enumeration<EndpointStatus>,
  /**
   * A coded value that represents the technical details of the usage of this endpoint, such as what
   * WSDLs should be used in what way. (e.g. XDS.b/DICOM/cds-hook).
   *
   * For additional connectivity details for the protocol, extensions will be used at this point, as
   * in the XDS example. If there are multiple payload types or mimetypes they are all applicable
   * for all connection types, and all have the same status.
   */
  public val connectionType: List<CodeableConcept>,
  /** A friendly name that this endpoint can be referred to with. */
  public val name: String? = null,
  /**
   * The description of the endpoint and what it is for (typically used as supplemental information
   * in an endpoint directory describing its usage/purpose).
   */
  public val description: String? = null,
  /** The type of environment(s) exposed at this endpoint (dev, prod, test, etc.). */
  public val environmentType: List<CodeableConcept> = listOf(),
  /**
   * The organization that provides technical management services for this endpoint. This would be
   * the organization that acts as the public help desk for when the endpoint is not functioning. It
   * does NOT necessarily represent the organization who is the steward of data being
   * provided/accepted by the endpoint.
   *
   * This property would NOT be used if the organization is only providing technical infrastructure.
   * For example, it would NOT refer to the cloud hosting provider if that provider were not
   * providing helpdesk support for the endpoint.
   *
   * This property would NOT be used to represent the entity that is the steward of the data exposed
   * by the endpoint. This should be represented via Organization.endpoint.
   * PractitionerRole.endpoint, Location.endpoint, or the other directory resources that may refer
   * to endpoints.
   *
   * This property is not typically used when searching for Endpoint resources for the purpose of
   * retrieving or sending clinical or administrative data. However you may use this property to
   * find endpoints for other technical administrative reasons such as if an organization that is
   * managing endpoints is going out of business, you may need to update to the new managing
   * organization.
   */
  public val managingOrganization: Reference? = null,
  /**
   * Contact details for a human to contact about the endpoint. The primary use of this for system
   * administrator troubleshooting.
   */
  public val contact: List<ContactPoint> = listOf(),
  /**
   * The interval during which the endpoint is expected to be operational.
   *
   * Temporary downtimes or other short-term changes in availability would not be represented in
   * this property.
   */
  public val period: Period? = null,
  /**
   * The times the endpoint is expected to be available, including transient downtimes and any
   * exceptions.
   *
   * Endpoint.availability is meant to represent specific availability, including temporary
   * downtimes or other short term changes in availability. Conversely, Endpoint.period is meant to
   * represent the general **planned** period of time when the Endpoint may be used, for example
   * when an endpoint is being commissioned or decommissioned. For example, if an Endpoint is only
   * available during business hours (9-5), the lack of availability during the night would not be
   * reflected in Endpoint.period,but would be reflected in Endpoint.availability.
   */
  public val availability: Availability? = null,
  /**
   * The set of payloads that are provided/available at this endpoint.
   *
   * Note that not all mimetypes or types will be listed under the one endpoint resource, there may
   * be multiple instances that information for cases where other header data such as the endpoint
   * address, active status/period etc. is different.
   */
  public val payload: List<Payload> = listOf(),
  /**
   * The uri that describes the actual end-point to connect to.
   *
   * For rest-hook, and websocket, the end-point must be an http: or https: URL; for email, a
   * mailto: url, for sms, a tel: url, and for message the endpoint can be in any form of url the
   * server understands (usually, http: or mllp:). The URI is allowed to be relative; in which case,
   * it is relative to the server end-point (since there may be more than one, clients should avoid
   * using relative URIs)
   *
   * This address will be to the service base, without any parameters, or sub-services or resources
   * tacked on.
   *
   * E.g. for a WADO-RS endpoint, the url should be "https://pacs.hospital.org/wado-rs"
   *
   * and not
   * "https://pacs.hospital.org/wado-rs/studies/1.2.250.1.59.40211.12345678.678910/series/1.2.250.1.59.40211.789001276.14556172.67789/instances/...".
   */
  public val address: Url,
  /**
   * Additional headers / information to send when connecting to the endpoint.
   *
   * Exactly what these mean depends on the connection type. The can convey additional information
   * to the recipient and/or meet security requirements.
   */
  public val `header`: List<String> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        connectionType.toBuilderList(),
        address.toBuilder(),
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
    builder.name = name?.toBuilder()
    builder.description = description?.toBuilder()
    builder.environmentType = environmentType.toBuilderList()
    builder.managingOrganization = managingOrganization?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.period = period?.toBuilder()
    builder.availability = availability?.toBuilder()
    builder.payload = payload.toBuilderList()
    builder.`header` = `header`.toBuilderList()
    return builder
  }

  /** The set of payloads that are provided/available at this endpoint. */
  @Serializable(with = EndpointPayloadSerializer::class)
  public data class Payload(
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
     * The payload type describes the acceptable content that can be communicated on the endpoint.
     *
     * The mimeType describes the serialization format of the data, where the payload.type indicates
     * the specific document/schema that is being transferred; e.g. DischargeSummary or CarePlan.
     */
    public val type: List<CodeableConcept> = listOf(),
    /**
     * The mime type to send the payload in - e.g. application/fhir+xml, application/fhir+json. If
     * the mime type is not specified, then the sender could send any content (including no content
     * depending on the connectionType).
     *
     * Sending the payload has obvious security consequences. The server is responsible for ensuring
     * that the content is appropriately secured.
     */
    public val mimeType: List<Code> = listOf(),
    /**
     * The FHIR profile that is expected at this endpoint. It describes the resources that are
     * handled, or even simply which resource types -e.g. Vital Sign Observations or
     * QuestionnaireResponse. The `profileUri` may be used when a FHIR Structure Definition is not
     * available/appropriate.
     */
    public val profileCanonical: List<Canonical> = listOf(),
    /**
     * The profile (as a uri) that is expected at this endpoint when not represented using a FHIR
     * profile.
     *
     * e.g. CDA Template ID expressed as an OID (in the Uri).
     */
    public val profileUri: List<Uri> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type.toBuilderList()
      builder.mimeType = mimeType.toBuilderList()
      builder.profileCanonical = profileCanonical.toBuilderList()
      builder.profileUri = profileUri.toBuilderList()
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

      /**
       * The payload type describes the acceptable content that can be communicated on the endpoint.
       *
       * The mimeType describes the serialization format of the data, where the payload.type
       * indicates the specific document/schema that is being transferred; e.g. DischargeSummary or
       * CarePlan.
       */
      public var type: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * The mime type to send the payload in - e.g. application/fhir+xml, application/fhir+json. If
       * the mime type is not specified, then the sender could send any content (including no
       * content depending on the connectionType).
       *
       * Sending the payload has obvious security consequences. The server is responsible for
       * ensuring that the content is appropriately secured.
       */
      public var mimeType: MutableList<Code.Builder> = mutableListOf()

      /**
       * The FHIR profile that is expected at this endpoint. It describes the resources that are
       * handled, or even simply which resource types -e.g. Vital Sign Observations or
       * QuestionnaireResponse. The `profileUri` may be used when a FHIR Structure Definition is not
       * available/appropriate.
       */
      public var profileCanonical: MutableList<Canonical.Builder> = mutableListOf()

      /**
       * The profile (as a uri) that is expected at this endpoint when not represented using a FHIR
       * profile.
       *
       * e.g. CDA Template ID expressed as an OID (in the Uri).
       */
      public var profileUri: MutableList<Uri.Builder> = mutableListOf()

      override fun build(): Payload =
        Payload(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.buildList(),
          mimeType = mimeType.buildList(),
          profileCanonical = profileCanonical.buildList(),
          profileUri = profileUri.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The endpoint status represents whether the endpoint can currently be used for connections or
     * why it can't be used.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * endpoint as not currently valid. Temporary downtimes or other unexpected short-term changes
     * in availability would not be represented in this property.
     */
    public var status: Enumeration<EndpointStatus>,
    /**
     * A coded value that represents the technical details of the usage of this endpoint, such as
     * what WSDLs should be used in what way. (e.g. XDS.b/DICOM/cds-hook).
     *
     * For additional connectivity details for the protocol, extensions will be used at this point,
     * as in the XDS example. If there are multiple payload types or mimetypes they are all
     * applicable for all connection types, and all have the same status.
     */
    public var connectionType: MutableList<CodeableConcept.Builder>,
    /**
     * The uri that describes the actual end-point to connect to.
     *
     * For rest-hook, and websocket, the end-point must be an http: or https: URL; for email, a
     * mailto: url, for sms, a tel: url, and for message the endpoint can be in any form of url the
     * server understands (usually, http: or mllp:). The URI is allowed to be relative; in which
     * case, it is relative to the server end-point (since there may be more than one, clients
     * should avoid using relative URIs)
     *
     * This address will be to the service base, without any parameters, or sub-services or
     * resources tacked on.
     *
     * E.g. for a WADO-RS endpoint, the url should be "https://pacs.hospital.org/wado-rs"
     *
     * and not
     * "https://pacs.hospital.org/wado-rs/studies/1.2.250.1.59.40211.12345678.678910/series/1.2.250.1.59.40211.789001276.14556172.67789/instances/...".
     */
    public var address: Url.Builder,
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
     * Identifier for the organization that is used to identify the endpoint across multiple
     * disparate systems.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** A friendly name that this endpoint can be referred to with. */
    public var name: String.Builder? = null

    /**
     * The description of the endpoint and what it is for (typically used as supplemental
     * information in an endpoint directory describing its usage/purpose).
     */
    public var description: String.Builder? = null

    /** The type of environment(s) exposed at this endpoint (dev, prod, test, etc.). */
    public var environmentType: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * The organization that provides technical management services for this endpoint. This would be
     * the organization that acts as the public help desk for when the endpoint is not functioning.
     * It does NOT necessarily represent the organization who is the steward of data being
     * provided/accepted by the endpoint.
     *
     * This property would NOT be used if the organization is only providing technical
     * infrastructure. For example, it would NOT refer to the cloud hosting provider if that
     * provider were not providing helpdesk support for the endpoint.
     *
     * This property would NOT be used to represent the entity that is the steward of the data
     * exposed by the endpoint. This should be represented via Organization.endpoint.
     * PractitionerRole.endpoint, Location.endpoint, or the other directory resources that may refer
     * to endpoints.
     *
     * This property is not typically used when searching for Endpoint resources for the purpose of
     * retrieving or sending clinical or administrative data. However you may use this property to
     * find endpoints for other technical administrative reasons such as if an organization that is
     * managing endpoints is going out of business, you may need to update to the new managing
     * organization.
     */
    public var managingOrganization: Reference.Builder? = null

    /**
     * Contact details for a human to contact about the endpoint. The primary use of this for system
     * administrator troubleshooting.
     */
    public var contact: MutableList<ContactPoint.Builder> = mutableListOf()

    /**
     * The interval during which the endpoint is expected to be operational.
     *
     * Temporary downtimes or other short-term changes in availability would not be represented in
     * this property.
     */
    public var period: Period.Builder? = null

    /**
     * The times the endpoint is expected to be available, including transient downtimes and any
     * exceptions.
     *
     * Endpoint.availability is meant to represent specific availability, including temporary
     * downtimes or other short term changes in availability. Conversely, Endpoint.period is meant
     * to represent the general **planned** period of time when the Endpoint may be used, for
     * example when an endpoint is being commissioned or decommissioned. For example, if an Endpoint
     * is only available during business hours (9-5), the lack of availability during the night
     * would not be reflected in Endpoint.period,but would be reflected in Endpoint.availability.
     */
    public var availability: Availability.Builder? = null

    /**
     * The set of payloads that are provided/available at this endpoint.
     *
     * Note that not all mimetypes or types will be listed under the one endpoint resource, there
     * may be multiple instances that information for cases where other header data such as the
     * endpoint address, active status/period etc. is different.
     */
    public var payload: MutableList<Payload.Builder> = mutableListOf()

    /**
     * Additional headers / information to send when connecting to the endpoint.
     *
     * Exactly what these mean depends on the connection type. The can convey additional information
     * to the recipient and/or meet security requirements.
     */
    public var `header`: MutableList<String.Builder> = mutableListOf()

    override fun build(): Endpoint =
      Endpoint(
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
        connectionType = connectionType.buildList(),
        name = name?.build(),
        description = description?.build(),
        environmentType = environmentType.buildList(),
        managingOrganization = managingOrganization?.build(),
        contact = contact.buildList(),
        period = period?.build(),
        availability = availability?.build(),
        payload = payload.buildList(),
        address = address.build(),
        `header` = `header`.buildList(),
      )
  }
}
