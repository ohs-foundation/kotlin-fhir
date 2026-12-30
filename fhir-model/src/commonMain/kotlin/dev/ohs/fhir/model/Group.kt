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

import dev.ohs.fhir.model.serializers.GroupCharacteristicSerializer
import dev.ohs.fhir.model.serializers.GroupMemberSerializer
import dev.ohs.fhir.model.serializers.GroupSerializer
import dev.ohs.fhir.model.terminologies.GroupCharacteristicCombination
import dev.ohs.fhir.model.terminologies.GroupMembershipBasis
import dev.ohs.fhir.model.terminologies.GroupType
import dev.ohs.fhir.model.terminologies.PublicationStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents a defined collection of entities that may be discussed or acted upon collectively but
 * which are not typically expected to act collectively. These collections are also not typically
 * formally or legally recognized.
 *
 * NOTE: Group may be used to define families or households, which in some circumstances may act
 * collectively or have a degree of legal or formal recognition. This should be considered an
 * exception. When Group is used for types of entities other than Patient or RelatedPerson, the
 * expectation remains that the Group will not act collectively or have formal recognition - use
 * Organization if these behaviors are needed.
 */
@Serializable(with = GroupSerializer::class)
@SerialName("Group")
public data class Group(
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
   * An absolute URI that is used to identify this Group when it is referenced in a specification,
   * model, design or an instance; also called its canonical identifier. This SHOULD be globally
   * unique and SHOULD be a literal address at which an authoritative instance of this Group is (or
   * will be) published. This URL can be the target of a canonical reference. It SHALL remain the
   * same when the Group is stored on different servers.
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
   * Business identifiers assigned to this participant by one of the applications involved. These
   * identifiers remain constant as the resource is updated and propagates from server to server.
   *
   * Note: This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices may occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The identifier that is used to identify this version of the Group when it is referenced in a
   * specification, model, design or instance. This is an arbitrary value managed by the Group
   * author and is not expected to be globally unique. For example, it might be a timestamp (e.g.
   * yyyymmdd) if a managed version is not available. There is also no expectation that versions can
   * be placed in a lexicographical sequence without additional knowledge.
   *
   * There may be different Groups that have the same url but different versions. The version can be
   * appended to the url in a reference to allow a reference to a particular business version of the
   * Group with the format [url]|[version]. The version SHOULD NOT contain a '#' - see
   * [Business Version](resource.html#bv-format).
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
  /** A label assigned to the group for human identification and communication. */
  public val name: String? = null,
  /**
   * A short, descriptive, user-friendly title for the Group.
   *
   * This name does not need to be machine-processing friendly and may contain punctuation,
   * white-space, etc.
   */
  public val title: String? = null,
  /**
   * The current state of this Group.
   *
   * A nominal state-transition diagram can be found in the
   * [Definition pattern](definition.html#statemachine) documentation.
   *
   * Unknown does not represent 'other' - one of the defined statuses must apply. Unknown is used
   * when the authoring system is not sure what the current status is.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val status: Enumeration<PublicationStatus>? = null,
  /**
   * A Boolean value to indicate that this Group is authored for testing purposes (or
   * education/evaluation/marketing) and no version of this resource will ever be intended for
   * genuine usage.
   *
   * Allows filtering of Groups that are appropriate for use versus not. Experimental resources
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
   * The date (and optionally time) when the Group was last significantly changed. The date must
   * change when the business version changes and it must change if the status code changes. In
   * addition, it should change when the substantive content of the Group changes.
   *
   * The date is often not tracked until the resource is published, but may be present on draft
   * content. Note that this is not the same as the resource last-modified-date, since the resource
   * may be a secondary representation of the Group. Additional specific dates may be added as
   * extensions or be found by consulting Provenances associated with past versions of the resource.
   *
   * See guidance around (not) making local changes to elements
   * [here](canonicalresource.html#localization).
   */
  public val date: DateTime? = null,
  /**
   * The name of the organization or individual responsible for the release and ongoing maintenance
   * of the Group.
   *
   * Usually an organization but may be an individual. The publisher (or steward) of the Group is
   * the organization or individual primarily responsible for the maintenance and upkeep of the
   * Group. This is not necessarily the same individual or organization that developed and initially
   * authored the content. The publisher is the primary point of contact for questions or issues
   * with the Group. This item SHOULD be populated unless the information is available from context.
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
  /** Explanation of what the group represents and how it is intended to be used. */
  public val description: Markdown? = null,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate Groups.
   *
   * When multiple useContexts are specified, there is no expectation that all or even any of the
   * contexts apply.
   */
  public val useContext: List<UsageContext> = listOf(),
  /**
   * Explanation of why this Group is needed and why it has been designed as it has.
   *
   * This element does not describe the usage of the Group. Instead, it provides traceability of
   * "why" the resource is either needed or "why" it is defined as it is. This may be used to point
   * to source materials or specifications that drove the structure of this Group.
   */
  public val purpose: Markdown? = null,
  /**
   * A copyright statement relating to the Group and/or its contents. Copyright statements are
   * notices of intellectual property ownership and can include restrictions on the use and
   * publishing of the Group.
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
   * Identifies the broad classification of the kind of resources the group includes.
   *
   * Group members SHALL be of the appropriate resource type (Patient for person or animal; or
   * Practitioner, PractitionerRole, Device, CareTeam, HealthcareService, Location, Organization,
   * RelatedPerson, Specimen, Medication, Substance, BiologicallyDerivedProduct, or NutritionProduct
   * for the other types.), or a Group of the resources of the appropriate type.
   */
  public val type: Enumeration<GroupType>? = null,
  /**
   * Basis for membership in the Group:
   *
   * * 'definitional': The Group.characteristics specified are both necessary and sufficient to
   *   determine membership. All entities that meet the criteria are considered to be members of the
   *   group, whether referenced by the group or not. If members are present, they are individuals
   *   that happen to be known as meeting the Group.characteristics. The list cannot be presumed to
   *   be complete.
   * * 'conceptual': The Group.characteristics specified are both necessary and sufficient to
   *   determine membership. The 'conceptual' Group is a 'definitional' Group in which the
   *   Group.type is not bound to FHIR types.
   * * 'enumerated': The Group.characteristics are necessary but not sufficient to determine
   *   membership. Membership is determined by being listed as one of the Group.member.
   */
  public val membership: Enumeration<GroupMembershipBasis>? = null,
  /**
   * A code that describes the use of the group. The use of the group usually dictates what kind of
   * entities can be members of the group.
   *
   * The types of entities that can be members needs to align with Group.type
   */
  public val code: CodeableConcept? = null,
  /**
   * A count of the number of resource instances that are part of the group.
   *
   * Note that the quantity may be less than the number of members if some of the members are not
   * active.
   */
  public val quantity: UnsignedInt? = null,
  /**
   * Entity responsible for defining and maintaining Group characteristics and/or registered
   * members.
   *
   * This does not strictly align with ownership of a herd or flock, but may suffice to represent
   * that relationship in simple cases. More complex cases will require an extension.
   */
  public val managingEntity: Reference? = null,
  /**
   * Used to specify how two or more characteristics are combined.
   *
   * * 'all-of': Each of the characteristics must be met. This is functionally equivalent to
   *   combining all characteristics with an AND operator.
   * * 'any-of': At least one of the characteristics must be met. This is functionally equivalent to
   *   combining all characteristics with an OR operator.
   * * 'at-least': At least n of the characteristics must be met. Use Group.combinationThreshold to
   *   specify the value of n.
   * * 'at-most': At most n of the characteristics must be met. Use Group.combinationThreshold to
   *   specify the value of n.
   * * 'except-subset': The characteristics expressed as exclusion criteria are used as exceptions
   *   to meeting the characteristics expressed as inclusion criteria.
   */
  public val combinationMethod: Enumeration<GroupCharacteristicCombination>? = null,
  /**
   * Provides the value of "n" when "at-least" or "at-most" codes are used for combinationMethod.
   */
  public val combinationThreshold: PositiveInt? = null,
  /**
   * Identifies traits whose presence r absence is shared by members of the group.
   *
   * Some subset (as determined by combinationMethod) of the identified characteristics must be true
   * for an entity to a member of the group.
   */
  public val characteristic: List<Characteristic> = listOf(),
  /** Identifies the resource instances that are members of the group. */
  public val member: List<Member> = listOf(),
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
    builder.status = status
    builder.experimental = experimental?.toBuilder()
    builder.date = date?.toBuilder()
    builder.publisher = publisher?.toBuilder()
    builder.contact = contact.toBuilderList()
    builder.description = description?.toBuilder()
    builder.useContext = useContext.toBuilderList()
    builder.purpose = purpose?.toBuilder()
    builder.copyright = copyright?.toBuilder()
    builder.copyrightLabel = copyrightLabel?.toBuilder()
    builder.type = type
    builder.membership = membership
    builder.code = code?.toBuilder()
    builder.quantity = quantity?.toBuilder()
    builder.managingEntity = managingEntity?.toBuilder()
    builder.combinationMethod = combinationMethod
    builder.combinationThreshold = combinationThreshold?.toBuilder()
    builder.characteristic = characteristic.toBuilderList()
    builder.member = member.toBuilderList()
    return builder
  }

  /** Identifies traits whose presence r absence is shared by members of the group. */
  @Serializable(with = GroupCharacteristicSerializer::class)
  public data class Characteristic(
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
    /** A code that identifies the kind of trait being asserted. */
    public val code: CodeableConcept,
    /**
     * The value of the trait that holds (or does not hold - see 'exclude') for members of the
     * group.
     *
     * For Range, it means members of the group have a value that falls somewhere within the
     * specified range.
     */
    public val `value`: Value,
    /**
     * If true, indicates the characteristic is one that is NOT held by members of the group.
     *
     * This is labeled as "Is Modifier" because applications cannot wrongly include excluded members
     * as included or vice versa.
     */
    public val exclude: Boolean,
    /**
     * A short, natural language description of the characteristic that could be used to communicate
     * the criteria to an end-user.
     */
    public val description: Markdown? = null,
    /**
     * The method modifies the Group.characteristic.code and indicates how the value is to be
     * determined.
     */
    public val method: List<CodeableConcept> = listOf(),
    /**
     * A CQL, FHIRPath, or other expression that is used to generate the value for this
     * characteristic.
     */
    public val formula: Expression? = null,
    /**
     * The entity who is expected to evaluate the characteristic value for candidate group members.
     *
     * The expectation is that the determiner is someone who matches the characteristics specified
     * by the referenced entity, not necessarily that the actual reference in the instance is to the
     * entity. For example, if specifying a PractitionerRole with just a PractitionerRole.type, it's
     * fine for any PractitionerRole that matches or specializes that type to do the determination.
     */
    public val determiner: Reference? = null,
    /**
     * Defines the reference point for comparison when other than 0.
     *
     * As an example, to express a characteristic of a calcium level greater than the normal limit
     * or a hemoglobin level less than 1 g/dL below the reference range, the offset concept would
     * represent "normal limit" [upper limit] or "reference range" [lower limit].
     */
    public val offset: CodeableConcept? = null,
    /** Number of occurrences meeting the characteristic. */
    public val instances: Instances? = null,
    /** Length of time in which the characteristic is met. */
    public val duration: Duration? = null,
    /**
     * The period over which the characteristic is tested; e.g. the patient had an operation during
     * the month of June.
     */
    public val period: Period? = null,
    /** The relative time in which the characteristic is determined. */
    public val relativeTime: List<RelativeTime> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          code.toBuilder(),
          `value`,
          exclude.toBuilder(),
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.description = description?.toBuilder()
      builder.method = method.toBuilderList()
      builder.formula = formula?.toBuilder()
      builder.determiner = determiner?.toBuilder()
      builder.offset = offset?.toBuilder()
      builder.instances = instances
      builder.duration = duration
      builder.period = period?.toBuilder()
      builder.relativeTime = relativeTime.toBuilderList()
      return builder
    }

    public sealed interface Value : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asRange(): Range? = this as? Range

      public fun asReference(): Reference? = this as? Reference

      public fun asUri(): Uri? = this as? Uri

      public fun asExpression(): Expression? = this as? Expression

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        Value

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

      public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

      public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : Value

      public data class Expression(override val `value`: dev.ohs.fhir.model.Expression) : Value

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          quantityValue: dev.ohs.fhir.model.Quantity?,
          rangeValue: dev.ohs.fhir.model.Range?,
          referenceValue: dev.ohs.fhir.model.Reference?,
          uriValue: dev.ohs.fhir.model.Uri?,
          expressionValue: dev.ohs.fhir.model.Expression?,
        ): Value? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (quantityValue != null) return Quantity(quantityValue)
          if (rangeValue != null) return Range(rangeValue)
          if (referenceValue != null) return Reference(referenceValue)
          if (uriValue != null) return Uri(uriValue)
          if (expressionValue != null) return Expression(expressionValue)
          return null
        }
      }
    }

    public sealed interface Instances : FhirChoice {
      public fun asUnsignedInt(): UnsignedInt? = this as? UnsignedInt

      public fun asRange(): Range? = this as? Range

      public data class UnsignedInt(override val `value`: dev.ohs.fhir.model.UnsignedInt) :
        Instances

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Instances

      public companion object {
        internal fun from(
          unsignedIntValue: dev.ohs.fhir.model.UnsignedInt?,
          rangeValue: dev.ohs.fhir.model.Range?,
        ): Instances? {
          if (unsignedIntValue != null) return UnsignedInt(unsignedIntValue)
          if (rangeValue != null) return Range(rangeValue)
          return null
        }
      }
    }

    public sealed interface Duration : FhirChoice {
      public fun asDuration(): Duration? = this as? Duration

      public fun asRange(): Range? = this as? Range

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) :
        Characteristic.Duration

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) :
        Characteristic.Duration

      public companion object {
        internal fun from(
          durationValue: dev.ohs.fhir.model.Duration?,
          rangeValue: dev.ohs.fhir.model.Range?,
        ): Characteristic.Duration? {
          if (durationValue != null) return Duration(durationValue)
          if (rangeValue != null) return Range(rangeValue)
          return null
        }
      }
    }

    public class Builder(
      /** A code that identifies the kind of trait being asserted. */
      public var code: CodeableConcept.Builder,
      /**
       * The value of the trait that holds (or does not hold - see 'exclude') for members of the
       * group.
       *
       * For Range, it means members of the group have a value that falls somewhere within the
       * specified range.
       */
      public var `value`: Value,
      /**
       * If true, indicates the characteristic is one that is NOT held by members of the group.
       *
       * This is labeled as "Is Modifier" because applications cannot wrongly include excluded
       * members as included or vice versa.
       */
      public var exclude: Boolean.Builder,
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
       * A short, natural language description of the characteristic that could be used to
       * communicate the criteria to an end-user.
       */
      public var description: Markdown.Builder? = null

      /**
       * The method modifies the Group.characteristic.code and indicates how the value is to be
       * determined.
       */
      public var method: MutableList<CodeableConcept.Builder> = mutableListOf()

      /**
       * A CQL, FHIRPath, or other expression that is used to generate the value for this
       * characteristic.
       */
      public var formula: Expression.Builder? = null

      /**
       * The entity who is expected to evaluate the characteristic value for candidate group
       * members.
       *
       * The expectation is that the determiner is someone who matches the characteristics specified
       * by the referenced entity, not necessarily that the actual reference in the instance is to
       * the entity. For example, if specifying a PractitionerRole with just a
       * PractitionerRole.type, it's fine for any PractitionerRole that matches or specializes that
       * type to do the determination.
       */
      public var determiner: Reference.Builder? = null

      /**
       * Defines the reference point for comparison when other than 0.
       *
       * As an example, to express a characteristic of a calcium level greater than the normal limit
       * or a hemoglobin level less than 1 g/dL below the reference range, the offset concept would
       * represent "normal limit" [upper limit] or "reference range" [lower limit].
       */
      public var offset: CodeableConcept.Builder? = null

      /** Number of occurrences meeting the characteristic. */
      public var instances: Instances? = null

      /** Length of time in which the characteristic is met. */
      public var duration: Duration? = null

      /**
       * The period over which the characteristic is tested; e.g. the patient had an operation
       * during the month of June.
       */
      public var period: Period.Builder? = null

      /** The relative time in which the characteristic is determined. */
      public var relativeTime: MutableList<RelativeTime.Builder> = mutableListOf()

      override fun build(): Characteristic =
        Characteristic(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          code = code.build(),
          `value` = `value`,
          exclude = exclude.build(),
          description = description?.build(),
          method = method.buildList(),
          formula = formula?.build(),
          determiner = determiner?.build(),
          offset = offset?.build(),
          instances = instances,
          duration = duration,
          period = period?.build(),
          relativeTime = relativeTime.buildList(),
        )
    }
  }

  /** Identifies the resource instances that are members of the group. */
  @Serializable(with = GroupMemberSerializer::class)
  public data class Member(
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
     * A reference to the entity that is a member of the group. Must be consistent with Group.type.
     * If the entity is another group, then the type must be the same.
     */
    public val entity: Reference,
    /**
     * A code that describes how a user is involved in the group. Some groups (e.g. exposure-group)
     * typically don't have variance between members, or it is not tracked, while for other groups
     * (e.g. family, household) this may be meaningful.
     *
     * See [Relationships inside the group](group.html#relationships) for more detailed family
     * relationships.
     */
    public val involvement: List<CodeableConcept> = listOf(),
    /** The period that the member was in the group, if known. */
    public val period: Period? = null,
    /**
     * A flag to indicate that the member is no longer in the group, but previously may have been a
     * member.
     */
    public val inactive: Boolean? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(entity.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.involvement = involvement.toBuilderList()
      builder.period = period?.toBuilder()
      builder.inactive = inactive?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * A reference to the entity that is a member of the group. Must be consistent with
       * Group.type. If the entity is another group, then the type must be the same.
       */
      public var entity: Reference.Builder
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
       * A code that describes how a user is involved in the group. Some groups (e.g.
       * exposure-group) typically don't have variance between members, or it is not tracked, while
       * for other groups (e.g. family, household) this may be meaningful.
       *
       * See [Relationships inside the group](group.html#relationships) for more detailed family
       * relationships.
       */
      public var involvement: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The period that the member was in the group, if known. */
      public var period: Period.Builder? = null

      /**
       * A flag to indicate that the member is no longer in the group, but previously may have been
       * a member.
       */
      public var inactive: Boolean.Builder? = null

      override fun build(): Member =
        Member(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          entity = entity.build(),
          involvement = involvement.buildList(),
          period = period?.build(),
          inactive = inactive?.build(),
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
     * An absolute URI that is used to identify this Group when it is referenced in a specification,
     * model, design or an instance; also called its canonical identifier. This SHOULD be globally
     * unique and SHOULD be a literal address at which an authoritative instance of this Group is
     * (or will be) published. This URL can be the target of a canonical reference. It SHALL remain
     * the same when the Group is stored on different servers.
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
     * Business identifiers assigned to this participant by one of the applications involved. These
     * identifiers remain constant as the resource is updated and propagates from server to server.
     *
     * Note: This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices may occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The identifier that is used to identify this version of the Group when it is referenced in a
     * specification, model, design or instance. This is an arbitrary value managed by the Group
     * author and is not expected to be globally unique. For example, it might be a timestamp (e.g.
     * yyyymmdd) if a managed version is not available. There is also no expectation that versions
     * can be placed in a lexicographical sequence without additional knowledge.
     *
     * There may be different Groups that have the same url but different versions. The version can
     * be appended to the url in a reference to allow a reference to a particular business version
     * of the Group with the format [url]|[version]. The version SHOULD NOT contain a '#' - see
     * [Business Version](resource.html#bv-format).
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

    /** A label assigned to the group for human identification and communication. */
    public var name: String.Builder? = null

    /**
     * A short, descriptive, user-friendly title for the Group.
     *
     * This name does not need to be machine-processing friendly and may contain punctuation,
     * white-space, etc.
     */
    public var title: String.Builder? = null

    /**
     * The current state of this Group.
     *
     * A nominal state-transition diagram can be found in the
     * [Definition pattern](definition.html#statemachine) documentation.
     *
     * Unknown does not represent 'other' - one of the defined statuses must apply. Unknown is used
     * when the authoring system is not sure what the current status is.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var status: Enumeration<PublicationStatus>? = null

    /**
     * A Boolean value to indicate that this Group is authored for testing purposes (or
     * education/evaluation/marketing) and no version of this resource will ever be intended for
     * genuine usage.
     *
     * Allows filtering of Groups that are appropriate for use versus not. Experimental resources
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
     * The date (and optionally time) when the Group was last significantly changed. The date must
     * change when the business version changes and it must change if the status code changes. In
     * addition, it should change when the substantive content of the Group changes.
     *
     * The date is often not tracked until the resource is published, but may be present on draft
     * content. Note that this is not the same as the resource last-modified-date, since the
     * resource may be a secondary representation of the Group. Additional specific dates may be
     * added as extensions or be found by consulting Provenances associated with past versions of
     * the resource.
     *
     * See guidance around (not) making local changes to elements
     * [here](canonicalresource.html#localization).
     */
    public var date: DateTime.Builder? = null

    /**
     * The name of the organization or individual responsible for the release and ongoing
     * maintenance of the Group.
     *
     * Usually an organization but may be an individual. The publisher (or steward) of the Group is
     * the organization or individual primarily responsible for the maintenance and upkeep of the
     * Group. This is not necessarily the same individual or organization that developed and
     * initially authored the content. The publisher is the primary point of contact for questions
     * or issues with the Group. This item SHOULD be populated unless the information is available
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

    /** Explanation of what the group represents and how it is intended to be used. */
    public var description: Markdown.Builder? = null

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate Groups.
     *
     * When multiple useContexts are specified, there is no expectation that all or even any of the
     * contexts apply.
     */
    public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

    /**
     * Explanation of why this Group is needed and why it has been designed as it has.
     *
     * This element does not describe the usage of the Group. Instead, it provides traceability of
     * "why" the resource is either needed or "why" it is defined as it is. This may be used to
     * point to source materials or specifications that drove the structure of this Group.
     */
    public var purpose: Markdown.Builder? = null

    /**
     * A copyright statement relating to the Group and/or its contents. Copyright statements are
     * notices of intellectual property ownership and can include restrictions on the use and
     * publishing of the Group.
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
     * Identifies the broad classification of the kind of resources the group includes.
     *
     * Group members SHALL be of the appropriate resource type (Patient for person or animal; or
     * Practitioner, PractitionerRole, Device, CareTeam, HealthcareService, Location, Organization,
     * RelatedPerson, Specimen, Medication, Substance, BiologicallyDerivedProduct, or
     * NutritionProduct for the other types.), or a Group of the resources of the appropriate type.
     */
    public var type: Enumeration<GroupType>? = null

    /**
     * Basis for membership in the Group:
     *
     * * 'definitional': The Group.characteristics specified are both necessary and sufficient to
     *   determine membership. All entities that meet the criteria are considered to be members of
     *   the group, whether referenced by the group or not. If members are present, they are
     *   individuals that happen to be known as meeting the Group.characteristics. The list cannot
     *   be presumed to be complete.
     * * 'conceptual': The Group.characteristics specified are both necessary and sufficient to
     *   determine membership. The 'conceptual' Group is a 'definitional' Group in which the
     *   Group.type is not bound to FHIR types.
     * * 'enumerated': The Group.characteristics are necessary but not sufficient to determine
     *   membership. Membership is determined by being listed as one of the Group.member.
     */
    public var membership: Enumeration<GroupMembershipBasis>? = null

    /**
     * A code that describes the use of the group. The use of the group usually dictates what kind
     * of entities can be members of the group.
     *
     * The types of entities that can be members needs to align with Group.type
     */
    public var code: CodeableConcept.Builder? = null

    /**
     * A count of the number of resource instances that are part of the group.
     *
     * Note that the quantity may be less than the number of members if some of the members are not
     * active.
     */
    public var quantity: UnsignedInt.Builder? = null

    /**
     * Entity responsible for defining and maintaining Group characteristics and/or registered
     * members.
     *
     * This does not strictly align with ownership of a herd or flock, but may suffice to represent
     * that relationship in simple cases. More complex cases will require an extension.
     */
    public var managingEntity: Reference.Builder? = null

    /**
     * Used to specify how two or more characteristics are combined.
     *
     * * 'all-of': Each of the characteristics must be met. This is functionally equivalent to
     *   combining all characteristics with an AND operator.
     * * 'any-of': At least one of the characteristics must be met. This is functionally equivalent
     *   to combining all characteristics with an OR operator.
     * * 'at-least': At least n of the characteristics must be met. Use Group.combinationThreshold
     *   to specify the value of n.
     * * 'at-most': At most n of the characteristics must be met. Use Group.combinationThreshold to
     *   specify the value of n.
     * * 'except-subset': The characteristics expressed as exclusion criteria are used as exceptions
     *   to meeting the characteristics expressed as inclusion criteria.
     */
    public var combinationMethod: Enumeration<GroupCharacteristicCombination>? = null

    /**
     * Provides the value of "n" when "at-least" or "at-most" codes are used for combinationMethod.
     */
    public var combinationThreshold: PositiveInt.Builder? = null

    /**
     * Identifies traits whose presence r absence is shared by members of the group.
     *
     * Some subset (as determined by combinationMethod) of the identified characteristics must be
     * true for an entity to a member of the group.
     */
    public var characteristic: MutableList<Characteristic.Builder> = mutableListOf()

    /** Identifies the resource instances that are members of the group. */
    public var member: MutableList<Member.Builder> = mutableListOf()

    override fun build(): Group =
      Group(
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
        purpose = purpose?.build(),
        copyright = copyright?.build(),
        copyrightLabel = copyrightLabel?.build(),
        type = type,
        membership = membership,
        code = code?.build(),
        quantity = quantity?.build(),
        managingEntity = managingEntity?.build(),
        combinationMethod = combinationMethod,
        combinationThreshold = combinationThreshold?.build(),
        characteristic = characteristic.buildList(),
        member = member.buildList(),
      )
  }
}
