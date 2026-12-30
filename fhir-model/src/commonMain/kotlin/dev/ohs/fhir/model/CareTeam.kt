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

import dev.ohs.fhir.model.serializers.CareTeamParticipantSerializer
import dev.ohs.fhir.model.serializers.CareTeamSerializer
import dev.ohs.fhir.model.terminologies.CareTeamStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The Care Team includes all the people, organizations, and care teams who participate or plan to
 * participate in the coordination and delivery of care.
 */
@Serializable(with = CareTeamSerializer::class)
@SerialName("CareTeam")
public data class CareTeam(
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
   * Business identifiers assigned to this care team by the performer or other systems which remain
   * constant as the resource is updated and propagates from server to server.
   *
   * This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices may occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types. For example, multiple Patient and a Person resource instance might share the
   * same social insurance number.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * Indicates the current state of the care team.
   *
   * This element is labeled as a modifier because the status contains the code entered-in-error
   * that marks the care team as not currently valid.
   */
  public val status: Enumeration<CareTeamStatus>? = null,
  /**
   * Identifies what kind of team. This is to support differentiation between multiple co-existing
   * teams, such as care plan team, episode of care team, longitudinal care team.
   *
   * There may be multiple axis of categorization and one team may serve multiple purposes.
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * A label for human use intended to distinguish like teams. E.g. the "red" vs. "green" trauma
   * teams.
   *
   * The meaning/purpose of the team is conveyed in CareTeam.category. This element may also convey
   * semantics of the team (e.g. "Red trauma team"), but its primary purpose is to distinguish
   * between identical teams in a human-friendly way. ("Team 18735" isn't as friendly.).
   */
  public val name: String? = null,
  /**
   * Identifies the patient or group whose intended care is handled by the team.
   *
   * Use Group for care provision to all members of the group (e.g. group therapy). Use Patient for
   * care provision to an individual patient.
   */
  public val subject: Reference? = null,
  /** Indicates when the team did (or is intended to) come into effect and end. */
  public val period: Period? = null,
  /** Identifies all people and organizations who are expected to be involved in the care team. */
  public val participant: List<Participant> = listOf(),
  /** Describes why the care team exists. */
  public val reason: List<CodeableReference> = listOf(),
  /** The organization responsible for the care team. */
  public val managingOrganization: List<Reference> = listOf(),
  /**
   * A central contact detail for the care team (that applies to all members).
   *
   * The ContactPoint.use code of home is not appropriate to use. These contacts are not the contact
   * details of individual care team members.
   */
  public val telecom: List<ContactPoint> = listOf(),
  /** Comments made about the CareTeam. */
  public val note: List<Annotation> = listOf(),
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
    builder.identifier = identifier.toBuilderList()
    builder.status = status
    builder.category = category.toBuilderList()
    builder.name = name?.toBuilder()
    builder.subject = subject?.toBuilder()
    builder.period = period?.toBuilder()
    builder.participant = participant.toBuilderList()
    builder.reason = reason.toBuilderList()
    builder.managingOrganization = managingOrganization.toBuilderList()
    builder.telecom = telecom.toBuilderList()
    builder.note = note.toBuilderList()
    return builder
  }

  /** Identifies all people and organizations who are expected to be involved in the care team. */
  @Serializable(with = CareTeamParticipantSerializer::class)
  public data class Participant(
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
     * Indicates specific responsibility of an individual within the care team, such as "Primary
     * care physician", "Trained social worker counselor", "Caregiver", etc.
     *
     * Roles may sometimes be inferred by type of Practitioner. These are relationships that hold
     * only within the context of the care team. General relationships should be handled as
     * properties of the Patient resource directly. If a participant has multiple roles within the
     * team, then there should be multiple participants.
     */
    public val role: CodeableConcept? = null,
    /**
     * The specific person or organization who is participating/expected to participate in the care
     * team.
     *
     * Patient only needs to be listed if they have a role other than "subject of care".
     *
     * Member is optional because some participants may be known only by their role, particularly in
     * draft plans. Using Group is only allowed when the group represents a family or a household
     * and should not represent groups of Practitioners.
     */
    public val member: Reference? = null,
    /**
     * Entity that the participant is acting as a proxy of, or an agent of, or in the interest of,
     * or as a representative of.
     *
     * Using Group is only allowed when the group represents a family or a household and should not
     * represent groups of Practitioners.
     */
    public val onBehalfOf: Reference? = null,
    /**
     * When the member is generally available within this care team.
     *
     * This is populated while creating / managing the CareTeam to ensure there is coverage when
     * servicing CarePlan activities from the Schedule.
     */
    public val effective: Effective? = null,
    /**
     * The basis for the member's role participation in care team. For example, supporting
     * documentation that establishes legal power of attorney or court ordered guardianship.
     *
     * Enables care providers a more efficient path to review the participation, if necessary.
     */
    public val supportingInfo: List<Reference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.role = role?.toBuilder()
      builder.member = member?.toBuilder()
      builder.onBehalfOf = onBehalfOf?.toBuilder()
      builder.effective = effective
      builder.supportingInfo = supportingInfo.toBuilderList()
      return builder
    }

    public sealed interface Effective : FhirChoice {
      public fun asPeriod(): Period? = this as? Period

      public fun asTiming(): Timing? = this as? Timing

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Effective

      public data class Timing(override val `value`: dev.ohs.fhir.model.Timing) : Effective

      public companion object {
        internal fun from(
          periodValue: dev.ohs.fhir.model.Period?,
          timingValue: dev.ohs.fhir.model.Timing?,
        ): Effective? {
          if (periodValue != null) return Period(periodValue)
          if (timingValue != null) return Timing(timingValue)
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
       * Indicates specific responsibility of an individual within the care team, such as "Primary
       * care physician", "Trained social worker counselor", "Caregiver", etc.
       *
       * Roles may sometimes be inferred by type of Practitioner. These are relationships that hold
       * only within the context of the care team. General relationships should be handled as
       * properties of the Patient resource directly. If a participant has multiple roles within the
       * team, then there should be multiple participants.
       */
      public var role: CodeableConcept.Builder? = null

      /**
       * The specific person or organization who is participating/expected to participate in the
       * care team.
       *
       * Patient only needs to be listed if they have a role other than "subject of care".
       *
       * Member is optional because some participants may be known only by their role, particularly
       * in draft plans. Using Group is only allowed when the group represents a family or a
       * household and should not represent groups of Practitioners.
       */
      public var member: Reference.Builder? = null

      /**
       * Entity that the participant is acting as a proxy of, or an agent of, or in the interest of,
       * or as a representative of.
       *
       * Using Group is only allowed when the group represents a family or a household and should
       * not represent groups of Practitioners.
       */
      public var onBehalfOf: Reference.Builder? = null

      /**
       * When the member is generally available within this care team.
       *
       * This is populated while creating / managing the CareTeam to ensure there is coverage when
       * servicing CarePlan activities from the Schedule.
       */
      public var effective: Effective? = null

      /**
       * The basis for the member's role participation in care team. For example, supporting
       * documentation that establishes legal power of attorney or court ordered guardianship.
       *
       * Enables care providers a more efficient path to review the participation, if necessary.
       */
      public var supportingInfo: MutableList<Reference.Builder> = mutableListOf()

      override fun build(): Participant =
        Participant(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          role = role?.build(),
          member = member?.build(),
          onBehalfOf = onBehalfOf?.build(),
          effective = effective,
          supportingInfo = supportingInfo.buildList(),
        )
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
     * Business identifiers assigned to this care team by the performer or other systems which
     * remain constant as the resource is updated and propagates from server to server.
     *
     * This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices may occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types. For example, multiple Patient and a Person resource instance might
     * share the same social insurance number.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Indicates the current state of the care team.
     *
     * This element is labeled as a modifier because the status contains the code entered-in-error
     * that marks the care team as not currently valid.
     */
    public var status: Enumeration<CareTeamStatus>? = null

    /**
     * Identifies what kind of team. This is to support differentiation between multiple co-existing
     * teams, such as care plan team, episode of care team, longitudinal care team.
     *
     * There may be multiple axis of categorization and one team may serve multiple purposes.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * A label for human use intended to distinguish like teams. E.g. the "red" vs. "green" trauma
     * teams.
     *
     * The meaning/purpose of the team is conveyed in CareTeam.category. This element may also
     * convey semantics of the team (e.g. "Red trauma team"), but its primary purpose is to
     * distinguish between identical teams in a human-friendly way. ("Team 18735" isn't as
     * friendly.).
     */
    public var name: String.Builder? = null

    /**
     * Identifies the patient or group whose intended care is handled by the team.
     *
     * Use Group for care provision to all members of the group (e.g. group therapy). Use Patient
     * for care provision to an individual patient.
     */
    public var subject: Reference.Builder? = null

    /** Indicates when the team did (or is intended to) come into effect and end. */
    public var period: Period.Builder? = null

    /** Identifies all people and organizations who are expected to be involved in the care team. */
    public var participant: MutableList<Participant.Builder> = mutableListOf()

    /** Describes why the care team exists. */
    public var reason: MutableList<CodeableReference.Builder> = mutableListOf()

    /** The organization responsible for the care team. */
    public var managingOrganization: MutableList<Reference.Builder> = mutableListOf()

    /**
     * A central contact detail for the care team (that applies to all members).
     *
     * The ContactPoint.use code of home is not appropriate to use. These contacts are not the
     * contact details of individual care team members.
     */
    public var telecom: MutableList<ContactPoint.Builder> = mutableListOf()

    /** Comments made about the CareTeam. */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    override fun build(): CareTeam =
      CareTeam(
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
        category = category.buildList(),
        name = name?.build(),
        subject = subject?.build(),
        period = period?.build(),
        participant = participant.buildList(),
        reason = reason.buildList(),
        managingOrganization = managingOrganization.buildList(),
        telecom = telecom.buildList(),
        note = note.buildList(),
      )
  }
}
