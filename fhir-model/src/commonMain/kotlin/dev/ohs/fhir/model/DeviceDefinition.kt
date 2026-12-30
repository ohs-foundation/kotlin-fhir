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

import dev.ohs.fhir.model.serializers.DeviceDefinitionAdditiveSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionChargeItemSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionClassificationSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionConformsToSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionCorrectiveActionSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionDeviceNameSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionDeviceVersionSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionGuidelineSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionHasPartSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionLinkSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionMaterialSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionPackagingDistributorSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionPackagingSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionPropertySerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionRegulatoryIdentifierSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionUdiDeviceIdentifierMarketDistributionSerializer
import dev.ohs.fhir.model.serializers.DeviceDefinitionUdiDeviceIdentifierSerializer
import dev.ohs.fhir.model.terminologies.DeviceCorrectiveActionScope
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** This is a specialized resource that defines the characteristics and capabilities of a device. */
@Serializable(with = DeviceDefinitionSerializer::class)
@SerialName("DeviceDefinition")
public data class DeviceDefinition(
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
   * An absolute URI that is used to identify this DeviceDefinition when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * DeviceDefinition is (or will be) published. This URL can be the target of a canonical
   * reference. It SHALL remain the same when the DeviceDefinition is stored on different servers.
   *
   * Can be a urn:uuid: or a urn:oid: but real http: addresses are preferred. Multiple instances may
   * share the same URL if they have a distinct version. The determination of when to create a new
   * version of a resource (same url, new version) vs. defining a new artifact is up to the author.
   * Considerations for making this decision are found in
   * [Technical and Business Versions](resource.html#versions). In some cases, the resource can no
   * longer be found at the stated url, but the url itself cannot change. Implementations can use
   * the [meta.source](resource.html#meta) element to indicate where the current master source of
   * the resource can be found.
   */
  public val url: Uri? = null,
  /**
   * A formal identifier that is used to identify this DeviceDefinition when it is represented in
   * other formats, or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the DeviceDefinition when it is
   * referenced in a specification.
   *
   * There may be different DeviceDefinitions that have the same url but different versions. The
   * version can be appended to the url in a reference to allow a reference to a particular business
   * version of the DeviceDefinition with the format [url]|[version]. The version SHOULD NOT contain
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
   * A natural language name identifying the DeviceDefinition. This name should be usable as an
   * identifier for the resource by machine processing applications such as code generation.
   *
   * The name is not expected to be globally unique. The name should be a simple alphanumeric type
   * no-whitespace name to ensure that it is machine-processing friendly.
   */
  public val name: String? = null,
  /**
   * A short, descriptive, user-friendly title for the DeviceDefinition.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * The current state of this DeviceDefinition.
   *
   * A nominal state-transition diagram can be found in the
   * [Definition pattern](definition.html#statemachine) documentation. Unknown does not represent
   * 'other' - one of the defined statuses must apply. Unknown is used when the authoring system is
   * not sure what the current status is. See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization). If a server wishes to reflect whether a given
   * canonical resource is 'supported' or 'enabled' on that server, this is NOT done with status.
   * Instead, expose support for the resource using a 'feature' in the server's CapabilityStatement.
   * (Not all supported canonical resources will necessarily be searchable on a server, and
   * availability of a canonical resource in a search result does not imply support of the resource
   * for any particular usage.)
   */
  public val status: Enumeration<PublicationStatus>,
  /**
   * A Boolean value to indicate that this DeviceDefinition is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of DeviceDefinitions that are appropriate for use versus not. Experimental
   * resources might include example instances in implementation guides, instances created solely
   * for testing purposes, etc. If experimental is 'true' for any version of a resource, it should
   * be true for all versions of the resource. (If experimental changes, then it is being misused or
   * a resource that was never intended for real-world use has unexpectedly changed its purpose.).
   * Experimental resources are not expected to be stable and may well have breaking changes without
   * a corresponding change to the 'version' element.
   */
  public val experimental: Boolean? = null,
  /**
   * The date (and optionally time) when the DeviceDefinition was last significantly changed. The
   * date must change when the business version changes and it must change if the status code
   * changes. In addition, it should change when the substantive content of the DeviceDefinition
   * changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the DeviceDefinition. Additional specific dates may be
   * added as extensions or be found by consulting Provenances associated with past versions of the
   * resource. See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the DeviceDefinition.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the
   * DeviceDefinition is the organization or individual primarily responsible for the maintenance
   * and upkeep of the DeviceDefinition. This is not necessarily the same individual or organization
   * that developed and initially authored the content. The publisher is the primary point of
   * contact for questions or issues with the DeviceDefinition. This item SHOULD be populated unless
   * the information is available from context.
   */
  public val publisher: String? = null,
  /**
   * Contact details to assist a user in finding and communicating with the publisher.
   *
   * May be a web site, an email address, a telephone number, etc. See guidance around (not) making
   * local changes to elements [here](canonicalresource.html#localization).
   */
  public val contact: List<ContactDetail> = listOf(),
  /**
   * A free text natural language description of the DeviceDefinition from a consumer's perspective.
   *
   * This description can be used to capture details such as comments about misuse, instructions for
   * clinical use and interpretation, literature references, examples from the paper world, etc. It
   * is not a rendering of the DeviceDefinition as conveyed in the 'text' field of the resource
   * itself. This item SHOULD be populated unless the information is available from context.
   */
  public val description: Markdown? = null,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate DeviceDefinitions.
   *
   * When multiple useContexts are specified, there is no expectation that all or even any of the
   * contexts apply.
   */
  public val useContext: List<UsageContext> = listOf(),
  /**
   * A legal or geographic region in which the authority that maintains the resource is operating.
   * In general, the jurisdiction is also found in the useContext. The useContext may reference
   * additional jurisdictions because the defining jurisdiction does not necessarily limit the
   * jurisdictions of use.
   *
   * It may be possible for the DeviceDefinition to be used in jurisdictions other than those for
   * which it was originally designed or intended. DEPRECATION NOTE: For consistency,
   * implementations are encouraged to migrate to using the new 'jurisdiction' code in the
   * useContext element. (I.e. useContext.code indicating
   * http://terminology.hl7.org/CodeSystem/usage-context-type#jurisdiction and
   * useContext.valueCodeableConcept indicating the jurisdiction.)
   */
  public val jurisdiction: List<CodeableConcept> = listOf(),
  /**
   * Explanation of why this DeviceDefinition is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the DeviceDefinition. Instead, it provides
   * traceability of "why" the resource is either needed or "why" it is defined as it is. This may
   * be used to point to source materials or specifications that drove the structure of this
   * DeviceDefinition.
   */
  public val purpose: Markdown? = null,
  /**
   * A copyright statement relating to the DeviceDefinition and/or its contents. Copyright
   * statements are notices of intellectual property ownership and can include restrictions on the
   * use and publishing of the DeviceDefinition.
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
   * The date on which the asset content was approved by the publisher. Approval happens once when
   * the content is officially approved for usage.
   *
   * The date may be more recent than the approval date because of minor changes / editorial
   * corrections.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val approvalDate: Date? = null,
  /**
   * The date on which the asset content was last reviewed. Review happens periodically after that,
   * but doesn't change the original approval date.
   *
   * If specified, this is usually after the approval date.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val lastReviewDate: Date? = null,
  /**
   * The period during which the DeviceDefinition content was or is planned to be effective.
   *
   * The effective period for a DeviceDefinition determines when the content is applicable for usage
   * and is independent of publication and review dates. For example, a measure intended to be used
   * for the year 2021 might be published in 2020.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val effectivePeriod: Period? = null,
  /**
   * The part number or catalog number of the device.
   *
   * Alphanumeric Maximum 20.
   */
  public val partNumber: String? = null,
  /**
   * A name of the manufacturer or legal representative e.g. labeler. Whether this is the actual
   * manufacturer or the labeler or responsible depends on implementation and jurisdiction.
   */
  public val manufacturer: Reference? = null,
  /**
   * The model number for the device for example as defined by the manufacturer or labeler, or other
   * agency.
   */
  public val modelNumber: String? = null,
  /**
   * The Device Identifier (DI) portion of the Unique Device Identifier (UDI) placed on a device
   * label or package. Also known as UDI-DI. Note that the DeviceDefinition may include multiple
   * UDI-DIs if it is sold in multiple jurisdictions.
   */
  public val udiDeviceIdentifier: List<UdiDeviceIdentifier> = listOf(),
  /**
   * Identifier associated with the regulatory documentation (certificates, technical documentation,
   * post-market surveillance documentation and reports) of a set of device models sharing the same
   * intended purpose, risk class and essential design and manufacturing characteristics. One
   * example is the Basic UDI-DI in Europe.
   *
   * This should not be used for regulatory authorization numbers which are to be captured
   * elsewhere.
   */
  public val regulatoryIdentifier: List<RegulatoryIdentifier> = listOf(),
  /** The name or names of the device as given by the manufacturer. */
  public val deviceName: List<DeviceName> = listOf(),
  /**
   * What kind of device or device system this is.
   *
   * In this element various classifications can be used, such as GMDN, EMDN, SNOMED CT, risk
   * classes, national product codes.
   */
  public val classification: List<Classification> = listOf(),
  /**
   * Identifies the standards, specifications, or formal guidances for the capabilities supported by
   * the device. The device may be certified as conformant to these specifications e.g.,
   * communication, performance, process, measurement, or specialization standards.
   */
  public val conformsTo: List<ConformsTo> = listOf(),
  /** A device that is part (for example a component) of the present device. */
  public val hasPart: List<HasPart> = listOf(),
  /** Information about the packaging of the device, i.e. how the device is packaged. */
  public val packaging: List<Packaging> = listOf(),
  /** The version of the device or software. */
  public val deviceVersion: List<DeviceVersion> = listOf(),
  /** Safety characteristics of the device. */
  public val safety: List<CodeableConcept> = listOf(),
  /** Shelf Life and storage information. */
  public val shelfLifeStorage: List<ProductShelfLife> = listOf(),
  /** Language code for the human-readable text strings produced by the device (all supported). */
  public val outputLanguage: List<Code> = listOf(),
  /**
   * Static or essentially fixed characteristics or features of this kind of device that are
   * otherwise not captured in more specific attributes, e.g., time or timing attributes,
   * resolution, accuracy, and physical attributes.
   *
   * Dynamic or current properties, such as settings, of an individual device are described using a
   * Device instance-specific DeviceMetric and recorded using Observation. Static characteristics of
   * an individual device could also be documented in a [Device] instance. The Device instance's
   * properties, and their values, could be, but need not be, the same as in the associated
   * DeviceDefinition.
   */
  public val `property`: List<Property> = listOf(),
  /**
   * An associated device, attached to, used with, communicating with or linking a previous or new
   * device model to the focal device.
   */
  public val link: List<Link> = listOf(),
  /**
   * Descriptive information, usage information or implantation information that is not captured in
   * an existing element.
   */
  public val note: List<Annotation> = listOf(),
  /** A substance used to create the material(s) of which the device is made. */
  public val material: List<Material> = listOf(),
  /**
   * Material added to a container device (typically used in specimen collection or initial
   * processing). The material may be added by the device manufacturer or by a different party
   * subsequent to manufacturing.
   *
   * A Procedure can be used to document details of the addition of a substance to the device.
   */
  public val additive: List<Additive> = listOf(),
  /**
   * Indicates the production identifier(s) that are expected to appear in the UDI carrier on the
   * device label.
   *
   * Jurisdictions may define other production identifier types and by way of regulation and/or
   * implementation guidance indicate which identifier(s) are to be used for that jurisdiction.
   */
  public val productionIdentifierInUDI: List<CodeableConcept> = listOf(),
  /**
   * Information aimed at providing directions for the usage of this model of device.
   *
   * For more structured data, a ClinicalUseDefinition that points to the DeviceDefinition can be
   * used.
   */
  public val guideline: Guideline? = null,
  /** Tracking of latest field safety corrective action. */
  public val correctiveAction: CorrectiveAction? = null,
  /** Billing code or reference associated with the device. */
  public val chargeItem: List<ChargeItem> = listOf(),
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
    builder.partNumber = partNumber?.toBuilder()
    builder.manufacturer = manufacturer?.toBuilder()
    builder.modelNumber = modelNumber?.toBuilder()
    builder.udiDeviceIdentifier = udiDeviceIdentifier.toBuilderList()
    builder.regulatoryIdentifier = regulatoryIdentifier.toBuilderList()
    builder.deviceName = deviceName.toBuilderList()
    builder.classification = classification.toBuilderList()
    builder.conformsTo = conformsTo.toBuilderList()
    builder.hasPart = hasPart.toBuilderList()
    builder.packaging = packaging.toBuilderList()
    builder.deviceVersion = deviceVersion.toBuilderList()
    builder.safety = safety.toBuilderList()
    builder.shelfLifeStorage = shelfLifeStorage.toBuilderList()
    builder.outputLanguage = outputLanguage.toBuilderList()
    builder.`property` = `property`.toBuilderList()
    builder.link = link.toBuilderList()
    builder.note = note.toBuilderList()
    builder.material = material.toBuilderList()
    builder.additive = additive.toBuilderList()
    builder.productionIdentifierInUDI = productionIdentifierInUDI.toBuilderList()
    builder.guideline = guideline?.toBuilder()
    builder.correctiveAction = correctiveAction?.toBuilder()
    builder.chargeItem = chargeItem.toBuilderList()
    return builder
  }

  /**
   * The Device Identifier (DI) portion of the Unique Device Identifier (UDI) placed on a device
   * label or package. Also known as UDI-DI. Note that the DeviceDefinition may include multiple
   * UDI-DIs if it is sold in multiple jurisdictions.
   */
  @Serializable(with = DeviceDefinitionUdiDeviceIdentifierSerializer::class)
  public data class UdiDeviceIdentifier(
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
     * The identifier that is to be associated with every Device that references this
     * DeviceDefintiion for the issuer and jurisdiction provided in the
     * DeviceDefinition.udiDeviceIdentifier.
     */
    public val deviceIdentifier: String,
    /** The organization that assigns the identifier algorithm. */
    public val issuer: Uri,
    /** The jurisdiction to which the deviceIdentifier applies. */
    public val jurisdiction: Uri,
    /** Indicates where and when the device is available on the market. */
    public val marketDistribution: List<MarketDistribution> = listOf(),
    /**
     * Establishes the namespace for the issuing agency's system (e.g, GS1's GTIN, ICCBBA's
     * ISBT-128) used to create the device identifier.
     */
    public val deviceIdentifierSystem: Uri? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(deviceIdentifier.toBuilder(), issuer.toBuilder(), jurisdiction.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.marketDistribution = marketDistribution.toBuilderList()
      builder.deviceIdentifierSystem = deviceIdentifierSystem?.toBuilder()
      return builder
    }

    /** Indicates where and when the device is available on the market. */
    @Serializable(with = DeviceDefinitionUdiDeviceIdentifierMarketDistributionSerializer::class)
    public data class MarketDistribution(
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
      /** Begin and end dates for the commercial distribution of the device. */
      public val marketPeriod: Period,
      /**
       * National state or territory to which the marketDistribution recers, typically where the
       * device is commercialized.
       */
      public val subJurisdiction: Uri,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder(marketPeriod.toBuilder(), subJurisdiction.toBuilder())
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        return builder
      }

      public class Builder(
        /** Begin and end dates for the commercial distribution of the device. */
        public var marketPeriod: Period.Builder,
        /**
         * National state or territory to which the marketDistribution recers, typically where the
         * device is commercialized.
         */
        public var subJurisdiction: Uri.Builder,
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

        override fun build(): MarketDistribution =
          MarketDistribution(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            marketPeriod = marketPeriod.build(),
            subJurisdiction = subJurisdiction.build(),
          )
      }
    }

    public class Builder(
      /**
       * The identifier that is to be associated with every Device that references this
       * DeviceDefintiion for the issuer and jurisdiction provided in the
       * DeviceDefinition.udiDeviceIdentifier.
       */
      public var deviceIdentifier: String.Builder,
      /** The organization that assigns the identifier algorithm. */
      public var issuer: Uri.Builder,
      /** The jurisdiction to which the deviceIdentifier applies. */
      public var jurisdiction: Uri.Builder,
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

      /** Indicates where and when the device is available on the market. */
      public var marketDistribution: MutableList<MarketDistribution.Builder> = mutableListOf()

      /**
       * Establishes the namespace for the issuing agency's system (e.g, GS1's GTIN, ICCBBA's
       * ISBT-128) used to create the device identifier.
       */
      public var deviceIdentifierSystem: Uri.Builder? = null

      override fun build(): UdiDeviceIdentifier =
        UdiDeviceIdentifier(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          deviceIdentifier = deviceIdentifier.build(),
          issuer = issuer.build(),
          jurisdiction = jurisdiction.build(),
          marketDistribution = marketDistribution.buildList(),
          deviceIdentifierSystem = deviceIdentifierSystem?.build(),
        )
    }
  }

  /**
   * Identifier associated with the regulatory documentation (certificates, technical documentation,
   * post-market surveillance documentation and reports) of a set of device models sharing the same
   * intended purpose, risk class and essential design and manufacturing characteristics. One
   * example is the Basic UDI-DI in Europe.
   */
  @Serializable(with = DeviceDefinitionRegulatoryIdentifierSerializer::class)
  public data class RegulatoryIdentifier(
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
    /** The type of identifier itself. */
    public val type: CodeableConcept,
    /** The identifier used in the associated regulatory context. */
    public val identifier: String,
    /** The organization that issued this identifier. */
    public val issuer: Uri,
    /** The applicable jurisdiction overseeing the enforcement of the Identifier. */
    public val jurisdiction: Uri,
    /**
     * Establishes the namespace for the issuing agency's system (e.g, GS1's GTIN, ICCBBA's
     * ISBT-128) used to create the identifier.
     */
    public val identifierSystem: Uri? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          type.toBuilder(),
          identifier.toBuilder(),
          issuer.toBuilder(),
          jurisdiction.toBuilder(),
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.identifierSystem = identifierSystem?.toBuilder()
      return builder
    }

    public class Builder(
      /** The type of identifier itself. */
      public var type: CodeableConcept.Builder,
      /** The identifier used in the associated regulatory context. */
      public var identifier: String.Builder,
      /** The organization that issued this identifier. */
      public var issuer: Uri.Builder,
      /** The applicable jurisdiction overseeing the enforcement of the Identifier. */
      public var jurisdiction: Uri.Builder,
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
       * Establishes the namespace for the issuing agency's system (e.g, GS1's GTIN, ICCBBA's
       * ISBT-128) used to create the identifier.
       */
      public var identifierSystem: Uri.Builder? = null

      override fun build(): RegulatoryIdentifier =
        RegulatoryIdentifier(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          identifier = identifier.build(),
          issuer = issuer.build(),
          jurisdiction = jurisdiction.build(),
          identifierSystem = identifierSystem?.build(),
        )
    }
  }

  /** The name or names of the device as given by the manufacturer. */
  @Serializable(with = DeviceDefinitionDeviceNameSerializer::class)
  public data class DeviceName(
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
     * A human-friendly name that is used to refer to the device - depending on the type, it can be
     * the brand name, the common name or alias, or other.
     */
    public val name: String,
    /**
     * The type of deviceName. RegisteredName | UserFriendlyName | PatientReportedName.
     *
     * The implementation or jurisdiction must clarify which name is to be used as the
     * registered-name. As a result a device definition may have multiple names that are the same,
     * but then used for different purposes per the name type and jurisdictional guidance.
     */
    public val type: CodeableConcept,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(name.toBuilder(), type.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * A human-friendly name that is used to refer to the device - depending on the type, it can
       * be the brand name, the common name or alias, or other.
       */
      public var name: String.Builder,
      /**
       * The type of deviceName. RegisteredName | UserFriendlyName | PatientReportedName.
       *
       * The implementation or jurisdiction must clarify which name is to be used as the
       * registered-name. As a result a device definition may have multiple names that are the same,
       * but then used for different purposes per the name type and jurisdictional guidance.
       */
      public var type: CodeableConcept.Builder,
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

      override fun build(): DeviceName =
        DeviceName(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          name = name.build(),
          type = type.build(),
        )
    }
  }

  /** What kind of device or device system this is. */
  @Serializable(with = DeviceDefinitionClassificationSerializer::class)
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
    /** A classification or risk class of the device model. */
    public val type: CodeableConcept,
    /** Further information qualifying this classification of the device model. */
    public val justification: List<RelatedArtifact> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.justification = justification.toBuilderList()
      return builder
    }

    public class Builder(
      /** A classification or risk class of the device model. */
      public var type: CodeableConcept.Builder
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

      /** Further information qualifying this classification of the device model. */
      public var justification: MutableList<RelatedArtifact.Builder> = mutableListOf()

      override fun build(): Classification =
        Classification(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          justification = justification.buildList(),
        )
    }
  }

  /**
   * Identifies the standards, specifications, or formal guidances for the capabilities supported by
   * the device. The device may be certified as conformant to these specifications e.g.,
   * communication, performance, process, measurement, or specialization standards.
   */
  @Serializable(with = DeviceDefinitionConformsToSerializer::class)
  public data class ConformsTo(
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
    /** Describes the type of the standard, specification, or formal guidance. */
    public val category: CodeableConcept? = null,
    /**
     * Code that identifies the specific standard, specification, protocol, formal guidance,
     * regulation, legislation, or certification scheme to which the device adheres.
     */
    public val specification: CodeableConcept,
    /**
     * Identifies the specific form or variant of the standard, specification, or formal guidance.
     * This may be a 'version number', release, document edition, publication year, or other label.
     */
    public val version: List<String> = listOf(),
    /**
     * Standard, regulation, certification, or guidance website, document, or other publication, or
     * similar, supporting the conformance.
     */
    public val source: List<RelatedArtifact> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(specification.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.category = category?.toBuilder()
      builder.version = version.toBuilderList()
      builder.source = source.toBuilderList()
      return builder
    }

    public class Builder(
      /**
       * Code that identifies the specific standard, specification, protocol, formal guidance,
       * regulation, legislation, or certification scheme to which the device adheres.
       */
      public var specification: CodeableConcept.Builder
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

      /** Describes the type of the standard, specification, or formal guidance. */
      public var category: CodeableConcept.Builder? = null

      /**
       * Identifies the specific form or variant of the standard, specification, or formal guidance.
       * This may be a 'version number', release, document edition, publication year, or other
       * label.
       */
      public var version: MutableList<String.Builder> = mutableListOf()

      /**
       * Standard, regulation, certification, or guidance website, document, or other publication,
       * or similar, supporting the conformance.
       */
      public var source: MutableList<RelatedArtifact.Builder> = mutableListOf()

      override fun build(): ConformsTo =
        ConformsTo(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          category = category?.build(),
          specification = specification.build(),
          version = version.buildList(),
          source = source.buildList(),
        )
    }
  }

  /** A device that is part (for example a component) of the present device. */
  @Serializable(with = DeviceDefinitionHasPartSerializer::class)
  public data class HasPart(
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
    /** The device that is part of the current device. */
    public val definition: Definition,
    /** Number of instances of the component device in the current device. */
    public val count: Integer? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(definition)
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.count = count?.toBuilder()
      return builder
    }

    public sealed interface Definition : FhirChoice {
      public fun asCanonical(): Canonical? = this as? Canonical

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Definition

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Definition

      public companion object {
        internal fun from(
          canonicalValue: dev.ohs.fhir.model.Canonical?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        ): Definition? {
          if (canonicalValue != null) return Canonical(canonicalValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          return null
        }
      }
    }

    public class Builder(
      /** The device that is part of the current device. */
      public var definition: Definition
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

      /** Number of instances of the component device in the current device. */
      public var count: Integer.Builder? = null

      override fun build(): HasPart =
        HasPart(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          definition = definition,
          count = count?.build(),
        )
    }
  }

  /** Information about the packaging of the device, i.e. how the device is packaged. */
  @Serializable(with = DeviceDefinitionPackagingSerializer::class)
  public data class Packaging(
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
    /** The business identifiers of the packaged device. */
    public val identifier: List<Identifier> = listOf(),
    /** A code that defines the specific type of packaging. */
    public val type: CodeableConcept? = null,
    /** The number of items contained in the package (devices or sub-packages). */
    public val count: Integer? = null,
    /** An organization that distributes the packaged device. */
    public val distributor: List<Distributor> = listOf(),
    /** Unique Device Identifier (UDI) Barcode string on the packaging. */
    public val udiDeviceIdentifier: List<UdiDeviceIdentifier> = listOf(),
    /** Allows packages within packages. */
    public val packaging: List<Packaging> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.identifier = identifier.toBuilderList()
      builder.type = type?.toBuilder()
      builder.count = count?.toBuilder()
      builder.distributor = distributor.toBuilderList()
      builder.udiDeviceIdentifier = udiDeviceIdentifier.toBuilderList()
      builder.packaging = packaging.toBuilderList()
      return builder
    }

    /** An organization that distributes the packaged device. */
    @Serializable(with = DeviceDefinitionPackagingDistributorSerializer::class)
    public data class Distributor(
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
      /** Distributor's human-readable name. */
      public val name: String? = null,
      /** Distributor as an Organization resource. */
      public val organizationReference: List<Reference> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.name = name?.toBuilder()
        builder.organizationReference = organizationReference.toBuilderList()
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

        /** Distributor's human-readable name. */
        public var name: String.Builder? = null

        /** Distributor as an Organization resource. */
        public var organizationReference: MutableList<Reference.Builder> = mutableListOf()

        override fun build(): Distributor =
          Distributor(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            name = name?.build(),
            organizationReference = organizationReference.buildList(),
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

      /** The business identifiers of the packaged device. */
      public var identifier: MutableList<Identifier.Builder> = mutableListOf()

      /** A code that defines the specific type of packaging. */
      public var type: CodeableConcept.Builder? = null

      /** The number of items contained in the package (devices or sub-packages). */
      public var count: Integer.Builder? = null

      /** An organization that distributes the packaged device. */
      public var distributor: MutableList<Distributor.Builder> = mutableListOf()

      /** Unique Device Identifier (UDI) Barcode string on the packaging. */
      public var udiDeviceIdentifier: MutableList<UdiDeviceIdentifier.Builder> = mutableListOf()

      /** Allows packages within packages. */
      public var packaging: MutableList<Builder> = mutableListOf()

      override fun build(): Packaging =
        Packaging(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          identifier = identifier.buildList(),
          type = type?.build(),
          count = count?.build(),
          distributor = distributor.buildList(),
          udiDeviceIdentifier = udiDeviceIdentifier.buildList(),
          packaging = packaging.buildList(),
        )
    }
  }

  /** The version of the device or software. */
  @Serializable(with = DeviceDefinitionDeviceVersionSerializer::class)
  public data class DeviceVersion(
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
    /** The type of the device version, e.g. manufacturer, approved, internal. */
    public val type: CodeableConcept? = null,
    /**
     * The hardware or software module of the device to which the version applies.
     *
     * Note that the module of the device would not need to be tracked as a separate device, e.g.,
     * using different UDI, thus would typically involve one or more software modules. For example,
     * a device may involve two software modules each on a different version.
     */
    public val component: Identifier? = null,
    /** The version text. */
    public val `value`: String,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(`value`.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.component = component?.toBuilder()
      return builder
    }

    public class Builder(
      /** The version text. */
      public var `value`: String.Builder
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

      /** The type of the device version, e.g. manufacturer, approved, internal. */
      public var type: CodeableConcept.Builder? = null

      /**
       * The hardware or software module of the device to which the version applies.
       *
       * Note that the module of the device would not need to be tracked as a separate device, e.g.,
       * using different UDI, thus would typically involve one or more software modules. For
       * example, a device may involve two software modules each on a different version.
       */
      public var component: Identifier.Builder? = null

      override fun build(): DeviceVersion =
        DeviceVersion(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          component = component?.build(),
          `value` = `value`.build(),
        )
    }
  }

  /**
   * Static or essentially fixed characteristics or features of this kind of device that are
   * otherwise not captured in more specific attributes, e.g., time or timing attributes,
   * resolution, accuracy, and physical attributes.
   */
  @Serializable(with = DeviceDefinitionPropertySerializer::class)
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
    /** Code that specifies the property such as a resolution or color being represented. */
    public val type: CodeableConcept,
    /**
     * The value of the property specified by the associated property.type code.
     *
     * This use of string or CodeableConcept is supported to address different purposes The text
     * element of the valueCodeableConcept choice type is used for properties which would usually be
     * coded (such as the size of an implant, or a security classification) but for which there is
     * not currently an appropriate concept in the vocabulary (e.g., a custom implant size, or a
     * security classification which depends on configuration. Otherwise the valueString choice type
     * is used for textual descriptive device properties that cannot be expressed in other elements.
     */
    public val `value`: Value,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          type.toBuilder(),
          `value`,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asString(): String? = this as? String

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asInteger(): Integer? = this as? Integer

      public fun asRange(): Range? = this as? Range

      public fun asAttachment(): Attachment? = this as? Attachment

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Integer(override val `value`: dev.ohs.fhir.model.Integer) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Attachment(override val `value`: dev.ohs.fhir.model.Attachment) : Value

      public companion object {
        internal fun from(
          quantityValue: dev.ohs.fhir.model.Quantity?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          stringValue: dev.ohs.fhir.model.String?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          integerValue: dev.ohs.fhir.model.Integer?,
          rangeValue: dev.ohs.fhir.model.Range?,
          attachmentValue: dev.ohs.fhir.model.Attachment?,
        ): Value? {
          if (quantityValue != null) return Quantity(quantityValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (stringValue != null) return String(stringValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (integerValue != null) return Integer(integerValue)
          if (rangeValue != null) return Range(rangeValue)
          if (attachmentValue != null) return Attachment(attachmentValue)
          return null
        }
      }
    }

    public class Builder(
      /** Code that specifies the property such as a resolution or color being represented. */
      public var type: CodeableConcept.Builder,
      /**
       * The value of the property specified by the associated property.type code.
       *
       * This use of string or CodeableConcept is supported to address different purposes The text
       * element of the valueCodeableConcept choice type is used for properties which would usually
       * be coded (such as the size of an implant, or a security classification) but for which there
       * is not currently an appropriate concept in the vocabulary (e.g., a custom implant size, or
       * a security classification which depends on configuration. Otherwise the valueString choice
       * type is used for textual descriptive device properties that cannot be expressed in other
       * elements.
       */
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

      override fun build(): Property =
        Property(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          `value` = `value`,
        )
    }
  }

  /**
   * An associated device, attached to, used with, communicating with or linking a previous or new
   * device model to the focal device.
   */
  @Serializable(with = DeviceDefinitionLinkSerializer::class)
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
    /** The type indicates the relationship of the related device to the device instance. */
    public val relation: Coding,
    /** A reference to the linked device. */
    public val relatedDevice: RelatedDevice,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          relation.toBuilder(),
          relatedDevice,
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public sealed interface RelatedDevice : FhirChoice {
      public fun asCanonical(): Canonical? = this as? Canonical

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) :
        RelatedDevice

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        RelatedDevice

      public companion object {
        internal fun from(
          canonicalValue: dev.ohs.fhir.model.Canonical?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
        ): RelatedDevice? {
          if (canonicalValue != null) return Canonical(canonicalValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          return null
        }
      }
    }

    public class Builder(
      /** The type indicates the relationship of the related device to the device instance. */
      public var relation: Coding.Builder,
      /** A reference to the linked device. */
      public var relatedDevice: RelatedDevice,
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
          relation = relation.build(),
          relatedDevice = relatedDevice,
        )
    }
  }

  /** A substance used to create the material(s) of which the device is made. */
  @Serializable(with = DeviceDefinitionMaterialSerializer::class)
  public data class Material(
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
     * A substance that the device contains, may contain, or is made of - for example latex - to be
     * used to determine patient compatibility. This is not intended to represent the composition of
     * the device, only the clinically relevant materials.
     */
    public val substance: CodeableConcept,
    /** Indicates an alternative material of the device. */
    public val alternate: Boolean? = null,
    /** Whether the substance is a known or suspected allergen. */
    public val allergenicIndicator: Boolean? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(substance.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.alternate = alternate?.toBuilder()
      builder.allergenicIndicator = allergenicIndicator?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * A substance that the device contains, may contain, or is made of - for example latex - to
       * be used to determine patient compatibility. This is not intended to represent the
       * composition of the device, only the clinically relevant materials.
       */
      public var substance: CodeableConcept.Builder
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

      /** Indicates an alternative material of the device. */
      public var alternate: Boolean.Builder? = null

      /** Whether the substance is a known or suspected allergen. */
      public var allergenicIndicator: Boolean.Builder? = null

      override fun build(): Material =
        Material(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          substance = substance.build(),
          alternate = alternate?.build(),
          allergenicIndicator = allergenicIndicator?.build(),
        )
    }
  }

  /**
   * Material added to a container device (typically used in specimen collection or initial
   * processing). The material may be added by the device manufacturer or by a different party
   * subsequent to manufacturing.
   */
  @Serializable(with = DeviceDefinitionAdditiveSerializer::class)
  public data class Additive(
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
     * The type of the substance added to the container. This is represented as a concept from a
     * code system or described in a SubstanceDefinition resource.
     */
    public val type: CodeableReference,
    /**
     * The quantity of the additive substance in the container; may be volume, dimensions, or other
     * appropriate measurements, depending on the container and additive substance type.
     */
    public val quantity: Quantity? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.quantity = quantity?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * The type of the substance added to the container. This is represented as a concept from a
       * code system or described in a SubstanceDefinition resource.
       */
      public var type: CodeableReference.Builder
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
       * The quantity of the additive substance in the container; may be volume, dimensions, or
       * other appropriate measurements, depending on the container and additive substance type.
       */
      public var quantity: Quantity.Builder? = null

      override fun build(): Additive =
        Additive(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          quantity = quantity?.build(),
        )
    }
  }

  /** Information aimed at providing directions for the usage of this model of device. */
  @Serializable(with = DeviceDefinitionGuidelineSerializer::class)
  public data class Guideline(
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
    /** The circumstances that form the setting for using the device. */
    public val useContext: List<UsageContext> = listOf(),
    /** Detailed written and visual directions for the user on how to use the device. */
    public val usageInstruction: Markdown? = null,
    /** A source of information or reference for this guideline. */
    public val relatedArtifact: List<RelatedArtifact> = listOf(),
    /**
     * A clinical condition for which the device was designed to be used.
     *
     * A ClinicalUseDefinition that points to the DeviceDefinition can be used if more structured
     * data is needed.
     */
    public val indication: List<CodeableConcept> = listOf(),
    /**
     * A specific situation when a device should not be used because it may cause harm.
     *
     * A ClinicalUseDefinition that points to the DeviceDefinition can be used if more structured
     * data is needed.
     */
    public val contraindication: List<CodeableConcept> = listOf(),
    /**
     * Specific hazard alert information that a user needs to know before using the device.
     *
     * A ClinicalUseDefinition that points to the DeviceDefinition can be used if more structured
     * data is needed.
     */
    public val warning: List<CodeableConcept> = listOf(),
    /** A description of the general purpose or medical use of the device or its function. */
    public val intendedUse: String? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.useContext = useContext.toBuilderList()
      builder.usageInstruction = usageInstruction?.toBuilder()
      builder.relatedArtifact = relatedArtifact.toBuilderList()
      builder.indication = indication.toBuilderList()
      builder.contraindication = contraindication.toBuilderList()
      builder.warning = warning.toBuilderList()
      builder.intendedUse = intendedUse?.toBuilder()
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

      /** The circumstances that form the setting for using the device. */
      public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

      /** Detailed written and visual directions for the user on how to use the device. */
      public var usageInstruction: Markdown.Builder? = null

      /** A source of information or reference for this guideline. */
      public var relatedArtifact: MutableList<RelatedArtifact.Builder> = mutableListOf()

      /**
       * A clinical condition for which the device was designed to be used.
       *
       * A ClinicalUseDefinition that points to the DeviceDefinition can be used if more structured
       * data is needed.
       */
      public var indication: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * A specific situation when a device should not be used because it may cause harm.
       *
       * A ClinicalUseDefinition that points to the DeviceDefinition can be used if more structured
       * data is needed.
       */
      public var contraindication: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * Specific hazard alert information that a user needs to know before using the device.
       *
       * A ClinicalUseDefinition that points to the DeviceDefinition can be used if more structured
       * data is needed.
       */
      public var warning: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** A description of the general purpose or medical use of the device or its function. */
      public var intendedUse: String.Builder? = null

      override fun build(): Guideline =
        Guideline(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          useContext = useContext.buildList(),
          usageInstruction = usageInstruction?.build(),
          relatedArtifact = relatedArtifact.buildList(),
          indication = indication.buildList(),
          contraindication = contraindication.buildList(),
          warning = warning.buildList(),
          intendedUse = intendedUse?.build(),
        )
    }
  }

  /** Tracking of latest field safety corrective action. */
  @Serializable(with = DeviceDefinitionCorrectiveActionSerializer::class)
  public data class CorrectiveAction(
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
     * Whether the last corrective action known for this device was a recall.
     *
     * When a field safety action has been initiated but not yet resulted in a recall, this element
     * will be set to 'false'.
     */
    public val recall: Boolean,
    /**
     * The scope of the corrective action - whether the action targeted all units of a given device
     * model, or only a specific set of batches identified by lot numbers, or individually
     * identified devices identified by the serial name.
     */
    public val scope: Enumeration<DeviceCorrectiveActionScope>? = null,
    /** Start and end dates of the corrective action. */
    public val period: Period,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(recall.toBuilder(), period.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.scope = scope
      return builder
    }

    public class Builder(
      /**
       * Whether the last corrective action known for this device was a recall.
       *
       * When a field safety action has been initiated but not yet resulted in a recall, this
       * element will be set to 'false'.
       */
      public var recall: Boolean.Builder,
      /** Start and end dates of the corrective action. */
      public var period: Period.Builder,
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
       * The scope of the corrective action - whether the action targeted all units of a given
       * device model, or only a specific set of batches identified by lot numbers, or individually
       * identified devices identified by the serial name.
       */
      public var scope: Enumeration<DeviceCorrectiveActionScope>? = null

      override fun build(): CorrectiveAction =
        CorrectiveAction(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          recall = recall.build(),
          scope = scope,
          period = period.build(),
        )
    }
  }

  /** Billing code or reference associated with the device. */
  @Serializable(with = DeviceDefinitionChargeItemSerializer::class)
  public data class ChargeItem(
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
    /** The code or reference for the charge item. */
    public val chargeItemCode: CodeableReference,
    /** Coefficient applicable to the billing code. */
    public val count: Quantity,
    /** A specific time period in which this charge item applies. */
    public val effectivePeriod: Period? = null,
    /** The context to which this charge item applies. */
    public val useContext: List<UsageContext> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(chargeItemCode.toBuilder(), count.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.effectivePeriod = effectivePeriod?.toBuilder()
      builder.useContext = useContext.toBuilderList()
      return builder
    }

    public class Builder(
      /** The code or reference for the charge item. */
      public var chargeItemCode: CodeableReference.Builder,
      /** Coefficient applicable to the billing code. */
      public var count: Quantity.Builder,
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

      /** A specific time period in which this charge item applies. */
      public var effectivePeriod: Period.Builder? = null

      /** The context to which this charge item applies. */
      public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

      override fun build(): ChargeItem =
        ChargeItem(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          chargeItemCode = chargeItemCode.build(),
          count = count.build(),
          effectivePeriod = effectivePeriod?.build(),
          useContext = useContext.buildList(),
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
     * The current state of this DeviceDefinition.
     *
     * A nominal state-transition diagram can be found in the
     * [Definition pattern](definition.html#statemachine) documentation. Unknown does not represent
     * 'other' - one of the defined statuses must apply. Unknown is used when the authoring system
     * is not sure what the current status is. See guidance around (not) making local changes to
     * elements [here](canonicalresource.html#localization). If a server wishes to reflect whether a
     * given canonical resource is 'supported' or 'enabled' on that server, this is NOT done with
     * status. Instead, expose support for the resource using a 'feature' in the server's
     * CapabilityStatement. (Not all supported canonical resources will necessarily be searchable on
     * a server, and availability of a canonical resource in a search result does not imply support
     * of the resource for any particular usage.)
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
     * An absolute URI that is used to identify this DeviceDefinition when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this DeviceDefinition is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the DeviceDefinition is stored on different servers.
     *
     * Can be a urn:uuid: or a urn:oid: but real http: addresses are preferred. Multiple instances
     * may share the same URL if they have a distinct version. The determination of when to create a
     * new version of a resource (same url, new version) vs. defining a new artifact is up to the
     * author. Considerations for making this decision are found in
     * [Technical and Business Versions](resource.html#versions). In some cases, the resource can no
     * longer be found at the stated url, but the url itself cannot change. Implementations can use
     * the [meta.source](resource.html#meta) element to indicate where the current master source of
     * the resource can be found.
     */
    public var url: Uri.Builder? = null

    /**
     * A formal identifier that is used to identify this DeviceDefinition when it is represented in
     * other formats, or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the DeviceDefinition when it is
     * referenced in a specification.
     *
     * There may be different DeviceDefinitions that have the same url but different versions. The
     * version can be appended to the url in a reference to allow a reference to a particular
     * business version of the DeviceDefinition with the format [url]|[version]. The version SHOULD
     * NOT contain a '#' - see [Business Version](resource.html#bv-format).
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
     * A natural language name identifying the DeviceDefinition. This name should be usable as an
     * identifier for the resource by machine processing applications such as code generation.
     *
     * The name is not expected to be globally unique. The name should be a simple alphanumeric type
     * no-whitespace name to ensure that it is machine-processing friendly.
     */
    public var name: String.Builder? = null

    /**
     * A short, descriptive, user-friendly title for the DeviceDefinition.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * A Boolean value to indicate that this DeviceDefinition is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of DeviceDefinitions that are appropriate for use versus not. Experimental
     * resources might include example instances in implementation guides, instances created solely
     * for testing purposes, etc. If experimental is 'true' for any version of a resource, it should
     * be true for all versions of the resource. (If experimental changes, then it is being misused
     * or a resource that was never intended for real-world use has unexpectedly changed its
     * purpose.). Experimental resources are not expected to be stable and may well have breaking
     * changes without a corresponding change to the 'version' element.
     */
    public var experimental: Boolean.Builder? = null

    /**
     * The date (and optionally time) when the DeviceDefinition was last significantly changed. The
     * date must change when the business version changes and it must change if the status code
     * changes. In addition, it should change when the substantive content of the DeviceDefinition
     * changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the DeviceDefinition. Additional specific dates
     * may be added as extensions or be found by consulting Provenances associated with past
     * versions of the resource. See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the DeviceDefinition.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the
     * DeviceDefinition is the organization or individual primarily responsible for the maintenance
     * and upkeep of the DeviceDefinition. This is not necessarily the same individual or
     * organization that developed and initially authored the content. The publisher is the primary
     * point of contact for questions or issues with the DeviceDefinition. This item SHOULD be
     * populated unless the information is available from context.
     */
    public var publisher: String.Builder? = null

    /**
     * Contact details to assist a user in finding and communicating with the publisher.
     *
     * May be a web site, an email address, a telephone number, etc. See guidance around (not)
     * making local changes to elements [here](canonicalresource.html#localization).
     */
    public var contact: MutableList<ContactDetail.Builder> = mutableListOf()

    /**
     * A free text natural language description of the DeviceDefinition from a consumer's
     * perspective.
     *
     * This description can be used to capture details such as comments about misuse, instructions
     * for clinical use and interpretation, literature references, examples from the paper world,
     * etc. It is not a rendering of the DeviceDefinition as conveyed in the 'text' field of the
     * resource itself. This item SHOULD be populated unless the information is available from
     * context.
     */
    public var description: Markdown.Builder? = null

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate DeviceDefinitions.
     *
     * When multiple useContexts are specified, there is no expectation that all or even any of the
     * contexts apply.
     */
    public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

    /**
     * A legal or geographic region in which the authority that maintains the resource is operating.
     * In general, the jurisdiction is also found in the useContext. The useContext may reference
     * additional jurisdictions because the defining jurisdiction does not necessarily limit the
     * jurisdictions of use.
     *
     * It may be possible for the DeviceDefinition to be used in jurisdictions other than those for
     * which it was originally designed or intended. DEPRECATION NOTE: For consistency,
     * implementations are encouraged to migrate to using the new 'jurisdiction' code in the
     * useContext element. (I.e. useContext.code indicating
     * http://terminology.hl7.org/CodeSystem/usage-context-type#jurisdiction and
     * useContext.valueCodeableConcept indicating the jurisdiction.)
     */
    public var jurisdiction: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Explanation of why this DeviceDefinition is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the DeviceDefinition. Instead, it provides
     * traceability of "why" the resource is either needed or "why" it is defined as it is. This may
     * be used to point to source materials or specifications that drove the structure of this
     * DeviceDefinition.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A copyright statement relating to the DeviceDefinition and/or its contents. Copyright
     * statements are notices of intellectual property ownership and can include restrictions on the
     * use and publishing of the DeviceDefinition.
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
     * The date on which the asset content was approved by the publisher. Approval happens once when
     * the content is officially approved for usage.
     *
     * The date may be more recent than the approval date because of minor changes / editorial
     * corrections.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var approvalDate: Date.Builder? = null

    /**
     * The date on which the asset content was last reviewed. Review happens periodically after
     * that, but doesn't change the original approval date.
     *
     * If specified, this is usually after the approval date.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var lastReviewDate: Date.Builder? = null

    /**
     * The period during which the DeviceDefinition content was or is planned to be effective.
     *
     * The effective period for a DeviceDefinition determines when the content is applicable for
     * usage and is independent of publication and review dates. For example, a measure intended to
     * be used for the year 2021 might be published in 2020.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var effectivePeriod: Period.Builder? = null

    /**
     * The part number or catalog number of the device.
     *
     * Alphanumeric Maximum 20.
     */
    public var partNumber: String.Builder? = null

    /**
     * A name of the manufacturer or legal representative e.g. labeler. Whether this is the actual
     * manufacturer or the labeler or responsible depends on implementation and jurisdiction.
     */
    public var manufacturer: Reference.Builder? = null

    /**
     * The model number for the device for example as defined by the manufacturer or labeler, or
     * other agency.
     */
    public var modelNumber: String.Builder? = null

    /**
     * The Device Identifier (DI) portion of the Unique Device Identifier (UDI) placed on a device
     * label or package. Also known as UDI-DI. Note that the DeviceDefinition may include multiple
     * UDI-DIs if it is sold in multiple jurisdictions.
     */
    public var udiDeviceIdentifier: MutableList<UdiDeviceIdentifier.Builder> = mutableListOf()

    /**
     * Identifier associated with the regulatory documentation (certificates, technical
     * documentation, post-market surveillance documentation and reports) of a set of device models
     * sharing the same intended purpose, risk class and essential design and manufacturing
     * characteristics. One example is the Basic UDI-DI in Europe.
     *
     * This should not be used for regulatory authorization numbers which are to be captured
     * elsewhere.
     */
    public var regulatoryIdentifier: MutableList<RegulatoryIdentifier.Builder> = mutableListOf()

    /** The name or names of the device as given by the manufacturer. */
    public var deviceName: MutableList<DeviceName.Builder> = mutableListOf()

    /**
     * What kind of device or device system this is.
     *
     * In this element various classifications can be used, such as GMDN, EMDN, SNOMED CT, risk
     * classes, national product codes.
     */
    public var classification: MutableList<Classification.Builder> = mutableListOf()

    /**
     * Identifies the standards, specifications, or formal guidances for the capabilities supported
     * by the device. The device may be certified as conformant to these specifications e.g.,
     * communication, performance, process, measurement, or specialization standards.
     */
    public var conformsTo: MutableList<ConformsTo.Builder> = mutableListOf()

    /** A device that is part (for example a component) of the present device. */
    public var hasPart: MutableList<HasPart.Builder> = mutableListOf()

    /** Information about the packaging of the device, i.e. how the device is packaged. */
    public var packaging: MutableList<Packaging.Builder> = mutableListOf()

    /** The version of the device or software. */
    public var deviceVersion: MutableList<DeviceVersion.Builder> = mutableListOf()

    /** Safety characteristics of the device. */
    public var safety: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** Shelf Life and storage information. */
    public var shelfLifeStorage: MutableList<ProductShelfLife.Builder> = mutableListOf()

    /** Language code for the human-readable text strings produced by the device (all supported). */
    public var outputLanguage: MutableList<Code.Builder> = mutableListOf()

    /**
     * Static or essentially fixed characteristics or features of this kind of device that are
     * otherwise not captured in more specific attributes, e.g., time or timing attributes,
     * resolution, accuracy, and physical attributes.
     *
     * Dynamic or current properties, such as settings, of an individual device are described using
     * a Device instance-specific DeviceMetric and recorded using Observation. Static
     * characteristics of an individual device could also be documented in a [Device] instance. The
     * Device instance's properties, and their values, could be, but need not be, the same as in the
     * associated DeviceDefinition.
     */
    public var `property`: MutableList<Property.Builder> = mutableListOf()

    /**
     * An associated device, attached to, used with, communicating with or linking a previous or new
     * device model to the focal device.
     */
    public var link: MutableList<Link.Builder> = mutableListOf()

    /**
     * Descriptive information, usage information or implantation information that is not captured
     * in an existing element.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /** A substance used to create the material(s) of which the device is made. */
    public var material: MutableList<Material.Builder> = mutableListOf()

    /**
     * Material added to a container device (typically used in specimen collection or initial
     * processing). The material may be added by the device manufacturer or by a different party
     * subsequent to manufacturing.
     *
     * A Procedure can be used to document details of the addition of a substance to the device.
     */
    public var additive: MutableList<Additive.Builder> = mutableListOf()

    /**
     * Indicates the production identifier(s) that are expected to appear in the UDI carrier on the
     * device label.
     *
     * Jurisdictions may define other production identifier types and by way of regulation and/or
     * implementation guidance indicate which identifier(s) are to be used for that jurisdiction.
     */
    public var productionIdentifierInUDI: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Information aimed at providing directions for the usage of this model of device.
     *
     * For more structured data, a ClinicalUseDefinition that points to the DeviceDefinition can be
     * used.
     */
    public var guideline: Guideline.Builder? = null

    /** Tracking of latest field safety corrective action. */
    public var correctiveAction: CorrectiveAction.Builder? = null

    /** Billing code or reference associated with the device. */
    public var chargeItem: MutableList<ChargeItem.Builder> = mutableListOf()

    override fun build(): DeviceDefinition =
      DeviceDefinition(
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
        partNumber = partNumber?.build(),
        manufacturer = manufacturer?.build(),
        modelNumber = modelNumber?.build(),
        udiDeviceIdentifier = udiDeviceIdentifier.buildList(),
        regulatoryIdentifier = regulatoryIdentifier.buildList(),
        deviceName = deviceName.buildList(),
        classification = classification.buildList(),
        conformsTo = conformsTo.buildList(),
        hasPart = hasPart.buildList(),
        packaging = packaging.buildList(),
        deviceVersion = deviceVersion.buildList(),
        safety = safety.buildList(),
        shelfLifeStorage = shelfLifeStorage.buildList(),
        outputLanguage = outputLanguage.buildList(),
        `property` = `property`.buildList(),
        link = link.buildList(),
        note = note.buildList(),
        material = material.buildList(),
        additive = additive.buildList(),
        productionIdentifierInUDI = productionIdentifierInUDI.buildList(),
        guideline = guideline?.build(),
        correctiveAction = correctiveAction?.build(),
        chargeItem = chargeItem.buildList(),
      )
  }
}
