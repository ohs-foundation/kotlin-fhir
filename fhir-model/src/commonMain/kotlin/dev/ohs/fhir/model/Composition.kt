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

import dev.ohs.fhir.model.serializers.CompositionAttesterSerializer
import dev.ohs.fhir.model.serializers.CompositionClassificationSerializer
import dev.ohs.fhir.model.serializers.CompositionEventSerializer
import dev.ohs.fhir.model.serializers.CompositionParticipantSerializer
import dev.ohs.fhir.model.serializers.CompositionRelatesToSerializer
import dev.ohs.fhir.model.serializers.CompositionSectionSerializer
import dev.ohs.fhir.model.serializers.CompositionSerializer
import dev.ohs.fhir.model.terminologies.CompositionStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Composition provides the structural backbone for assembling a set of healthcare-related
 * information into a single logical package that provides a single coherent statement of meaning,
 * establishes its own context and has traceability to the author who is making the statement.
 */
@Serializable(with = CompositionSerializer::class)
@SerialName("Composition")
public data class Composition(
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
   * An absolute URI that is used to identify this Composition when it is referenced in a
   * specification, model, design or an instance; also called its canonical identifier. This SHOULD
   * be globally unique and SHOULD be a literal address at which an authoritative instance of this
   * Composition is (or will be) published. This URL can be the target of a canonical reference. It
   * SHALL remain the same when the Composition is stored on different servers.
   *
   * Can be a urn:uuid: or a urn:oid: but real http: addresses are preferred. Multiple instances may
   * share the same URL if they have a distinct version.
   */
  public val url: Uri? = null,
  /**
   * A version-independent identifier for the Composition. This identifier stays constant as the
   * composition is changed over time.
   *
   * Similar to ClinicalDocument/setId in CDA. See discussion in resource definition for how these
   * relate.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * An explicitly assigned identifier of a variation of the content in the Composition.
   *
   * This element is the author-assigned business version of the Composition (analogous to CDA
   * ClinicalDocument.versionNumber). It is distinct from Resource.meta.versionId, which is a
   * server-assigned technical version that every resource carries and that may change whenever the
   * resource is updated on a server. Composition.version reflects the version of a logical
   * document's content and remains constant even if the Composition or its referenced resources are
   * moved between servers and receive new meta.versionId values.
   */
  public val version: String? = null,
  /**
   * References the consents associated with this document. Examples include a consent to perform
   * the clinical service being documented (.event) or a consent for the information contained in
   * the document to be released to a third party.
   */
  public val consent: List<Reference> = listOf(),
  /** A plan, proposal or order that is fulfilled in whole or in part by this composition. */
  public val basedOn: List<Reference> = listOf(),
  /**
   * The workflow/clinical status of this composition. The status is a marker for the clinical
   * standing of the document.
   *
   * See section 2.8.3.2, The workflow/clinical status of the composition, for guidance. Because the
   * entered-in-error flag changes how this resource and its related elements must be interpreted,
   * status is labeled as a modifier element. Some reporting workflows require that the original
   * narrative of a final document never be altered; instead, only new narrative can be added. The
   * Composition resource has no explicit status for noting whether this business rule is in effect;
   * this would be handled by an extension if required.
   */
  public val status: Enumeration<CompositionStatus>,
  /**
   * Specifies the particular kind of composition (e.g. History and Physical, Discharge Summary,
   * Progress Note). This usually equates to the purpose of making the composition.
   *
   * For Composition type, LOINC is ubiquitous and strongly endorsed by HL7. Most implementation
   * guides will require a specific LOINC code, or use LOINC as an extensible binding.
   */
  public val type: CodeableConcept,
  /**
   * A categorization for the type of the composition - helps with indexing and searching. This may
   * be implied by or derived from the code specified in the Composition Type.
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * Who or what the composition is about. The composition can be about a person, (patient or
   * healthcare practitioner), a device (e.g. a machine) or even a group of subjects (such as a
   * document about a herd of livestock, or a set of patients that share a common exposure).
   *
   * For clinical documents, this is usually the patient.
   */
  public val subject: List<Reference> = listOf(),
  /** Describes the clinical encounter or type of care this documentation is associated with. */
  public val encounter: Reference? = null,
  /**
   * The composition editing time, when the composition was last logically changed by the author.
   *
   * The Last Modified Date on the composition may be after the date the document was attested
   * without being changed. This means that the date on an amended document is the date of the
   * amendment, not the date of original authorship.
   */
  public val date: DateTime,
  /**
   * The content was developed with a focus and intent of supporting the contexts that are listed.
   * These contexts may be general categories (gender, age, ...) or may be references to specific
   * programs (insurance plans, studies, ...) and may be used to assist with indexing and searching
   * for appropriate Composition instances.
   *
   * When multiple useContexts are specified, there is no expectation that all or any of the
   * contexts apply.
   */
  public val useContext: List<UsageContext> = listOf(),
  /**
   * Identifies who is responsible for the information in the composition, not necessarily who typed
   * it in.
   *
   * When the Composition is software-generated, a Device can be referenced. When a
   * software-generated Composition is verified by a human (but not authored by that human), use the
   * attester element to identify the human(s) who performed the verification.
   */
  public val author: List<Reference> = listOf(),
  /**
   * Identifies supporting entities, including parents, relatives, caregivers, insurance
   * policyholders, guarantors, and others related in some way to the patient. A supporting person
   * or organization is an individual or an organization with a relationship to the patient. A
   * supporting person who is playing multiple roles would be recorded in multiple participants
   * (e.g., emergency contact and next-of-kin).
   */
  public val participant: List<Participant> = listOf(),
  /**
   * A machine-friendly identifier suitable for code generation. For example, 'ClinicalDocument' or
   * 'Composition_v2'. See the Constraint description.
   *
   * The name is not expected to be globally unique. This field is used primarily by computers while
   * the title field includes information for human-display. Composition.type is used to provide a
   * CodeableConcept for the document type when available while Composition.name is an uncoded
   * string. Composition.identifier is used to identify the specific instance of a document.
   */
  public val name: String? = null,
  /**
   * Official human-readable label for the composition.
   *
   * For many compositions, the title is the same as the text or a display name of Composition.type
   * (e.g. a "consultation" or "progress note").
   */
  public val title: String? = null,
  /**
   * For any additional notes.
   *
   * A comment, general note or annotation not coded elsewhere.
   */
  public val note: List<Annotation> = listOf(),
  /**
   * The assignment to an organizing scheme, including the type of classification and one or more
   * classifier values.
   */
  public val classification: List<Classification> = listOf(),
  /**
   * A participant who has attested to the accuracy of the composition/document.
   *
   * Only list each attester once.
   */
  public val attester: List<Attester> = listOf(),
  /**
   * Identifies the organization or group who is responsible for ongoing maintenance of and access
   * to the composition/document information.
   *
   * This is useful when documents are derived from a composition - provides guidance for how to get
   * the latest version of the document. This is optional because this is sometimes not known by the
   * authoring system, and can be inferred by context. However, it is important that this
   * information be known when working with a derived document, so providing a custodian is
   * encouraged.
   */
  public val custodian: Reference? = null,
  /**
   * Relationships that this composition has with other compositions or documents (FHIR or non-FHIR
   * resources) that already exist.
   *
   * To reference (using relatesTo) a Bundle of type "document" or another Composition where you
   * only have the identifier, use a targetReference with an identifier.\ When a Composition is an
   * alternate representation of another type of document e.g. CDA, the other document could be
   * referenced in a DocumentReference resource. Here is an example of using relatesTo to reference
   * another Bundle of type "document" or Composition where you only have the identifier:
   * ```
   * "relatesTo": [{
   *   "type": "replaces",
   *   "targetReference": {
   *     "identifier": {
   *       "system": "...",
   *       "value": "..."
   *     }
   *   }
   * }]
   * ```
   */
  public val relatesTo: List<RelatesTo> = listOf(),
  /**
   * The clinical service, such as a colonoscopy or an appendectomy, being documented.
   *
   * The event needs to be consistent with the type element, though it can provide further
   * information if desired.
   */
  public val event: List<Event> = listOf(),
  /** The root of the sections that make up the composition. */
  public val section: List<Section> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        type.toBuilder(),
        date.toBuilder(),
      )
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
    builder.consent = consent.toBuilderList()
    builder.basedOn = basedOn.toBuilderList()
    builder.category = category.toBuilderList()
    builder.subject = subject.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.useContext = useContext.toBuilderList()
    builder.author = author.toBuilderList()
    builder.participant = participant.toBuilderList()
    builder.name = name?.toBuilder()
    builder.title = title?.toBuilder()
    builder.note = note.toBuilderList()
    builder.classification = classification.toBuilderList()
    builder.attester = attester.toBuilderList()
    builder.custodian = custodian?.toBuilder()
    builder.relatesTo = relatesTo.toBuilderList()
    builder.event = event.toBuilderList()
    builder.section = section.toBuilderList()
    return builder
  }

  /**
   * Identifies supporting entities, including parents, relatives, caregivers, insurance
   * policyholders, guarantors, and others related in some way to the patient. A supporting person
   * or organization is an individual or an organization with a relationship to the patient. A
   * supporting person who is playing multiple roles would be recorded in multiple participants
   * (e.g., emergency contact and next-of-kin).
   */
  @Serializable(with = CompositionParticipantSerializer::class)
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
     * Meaning and purpose of participation, in creation of the clinical document. The list
     * includes: data entry person, informant, primary information recipient, and tracker. Other
     * types are allowed.
     */
    public val type: List<CodeableConcept>,
    /**
     * Exact function of the participant in the creation of the clinical document. This is more
     * granular than type.
     */
    public val function: List<CodeableConcept> = listOf(),
    /** Time period of participation. */
    public val time: Period? = null,
    /** Who the participant is. */
    public val party: Reference,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder =
        Builder(
          type.toBuilderList(),
          party.toBuilder(),
        )
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.function = function.toBuilderList()
      builder.time = time?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * Meaning and purpose of participation, in creation of the clinical document. The list
       * includes: data entry person, informant, primary information recipient, and tracker. Other
       * types are allowed.
       */
      public var type: MutableList<CodeableConcept.Builder>,
      /** Who the participant is. */
      public var party: Reference.Builder,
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
       * Exact function of the participant in the creation of the clinical document. This is more
       * granular than type.
       */
      public var function: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** Time period of participation. */
      public var time: Period.Builder? = null

      override fun build(): Participant =
        Participant(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.buildList(),
          function = function.buildList(),
          time = time?.build(),
          party = party.build(),
        )
    }
  }

  /**
   * The assignment to an organizing scheme, including the type of classification and one or more
   * classifier values.
   */
  @Serializable(with = CompositionClassificationSerializer::class)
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
    /** The kind of classifier (e.g. population, intervention, comparator, outcome). */
    public val type: CodeableConcept? = null,
    /** The specific classification value. */
    public val classifier: List<CodeableReference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.classifier = classifier.toBuilderList()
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

      /** The kind of classifier (e.g. population, intervention, comparator, outcome). */
      public var type: CodeableConcept.Builder? = null

      /** The specific classification value. */
      public var classifier: MutableList<CodeableReference.Builder> = mutableListOf()

      override fun build(): Classification =
        Classification(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type?.build(),
          classifier = classifier.buildList(),
        )
    }
  }

  /** A participant who has attested to the accuracy of the composition/document. */
  @Serializable(with = CompositionAttesterSerializer::class)
  public data class Attester(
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
    /** The type of attestation the authenticator offers. */
    public val mode: CodeableConcept,
    /** When the composition was attested by the party. */
    public val time: DateTime? = null,
    /** Who attested the composition in the specified way. */
    public val party: Reference? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(mode.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.time = time?.toBuilder()
      builder.party = party?.toBuilder()
      return builder
    }

    public class Builder(
      /** The type of attestation the authenticator offers. */
      public var mode: CodeableConcept.Builder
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

      /** When the composition was attested by the party. */
      public var time: DateTime.Builder? = null

      /** Who attested the composition in the specified way. */
      public var party: Reference.Builder? = null

      override fun build(): Attester =
        Attester(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          mode = mode.build(),
          time = time?.build(),
          party = party?.build(),
        )
    }
  }

  /**
   * Relationships that this composition has with other compositions or documents (FHIR or non-FHIR
   * resources) that already exist.
   */
  @Serializable(with = CompositionRelatesToSerializer::class)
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
    /** The artifact that is related to this Composition Resource. */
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
      /** The artifact that is related to this Composition Resource. */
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

  /** The clinical service, such as a colonoscopy or an appendectomy, being documented. */
  @Serializable(with = CompositionEventSerializer::class)
  public data class Event(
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
     * The period of time covered by the documentation. There is no assertion that the documentation
     * is a complete representation for this period, only that it documents events during this time.
     */
    public val period: Period? = null,
    /**
     * Represents the main clinical acts, such as a colonoscopy or an appendectomy, being
     * documented. In some cases, the event is inherent in the typeCode, such as a "History and
     * Physical Report" in which case the procedure being documented is necessarily a "History and
     * Physical" act. The events may be included as a code or as a reference to another resource.
     *
     * An event can further specialize the act inherent in Composition.type, such as where it is
     * simply "Procedure Report" and the procedure was a "colonoscopy". If one or more events are
     * included, they SHALL NOT conflict with the values inherent in Composition.type as such a
     * conflict would create an ambiguous situation. This short list of codes is provided to be used
     * as key words for certain types of queries.
     */
    public val detail: List<CodeableReference> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.period = period?.toBuilder()
      builder.detail = detail.toBuilderList()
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
       * The period of time covered by the documentation. There is no assertion that the
       * documentation is a complete representation for this period, only that it documents events
       * during this time.
       */
      public var period: Period.Builder? = null

      /**
       * Represents the main clinical acts, such as a colonoscopy or an appendectomy, being
       * documented. In some cases, the event is inherent in the typeCode, such as a "History and
       * Physical Report" in which case the procedure being documented is necessarily a "History and
       * Physical" act. The events may be included as a code or as a reference to another resource.
       *
       * An event can further specialize the act inherent in Composition.type, such as where it is
       * simply "Procedure Report" and the procedure was a "colonoscopy". If one or more events are
       * included, they SHALL NOT conflict with the values inherent in Composition.type as such a
       * conflict would create an ambiguous situation. This short list of codes is provided to be
       * used as key words for certain types of queries.
       */
      public var detail: MutableList<CodeableReference.Builder> = mutableListOf()

      override fun build(): Event =
        Event(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          period = period?.build(),
          detail = detail.buildList(),
        )
    }
  }

  /** The root of the sections that make up the composition. */
  @Serializable(with = CompositionSectionSerializer::class)
  public data class Section(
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
     * The label for this particular section. This will be part of the rendered content for the
     * document, and is often used to build a table of contents.
     *
     * The title identifies the section for a human reader. The title must be consistent with the
     * narrative of the resource that is the target of the section.content reference. Generally,
     * sections SHOULD have titles, but in some documents, it is unnecessary or inappropriate.
     * Typically, this is where a section has subsections that have their own adequately
     * distinguishing title, or documents that only have a single section. Most Implementation
     * Guides will make section title a required element.
     */
    public val title: String? = null,
    /**
     * A code identifying the kind of content contained within the section. This must be consistent
     * with the section title.
     *
     * The code identifies the section for an automated processor of the document. This is
     * particularly relevant when using profiles to control the structure of the document.
     *
     * If the section has content (instead of sub-sections), the section.code does not change the
     * meaning or interpretation of the resource that is the content of the section.
     */
    public val code: CodeableConcept? = null,
    /**
     * Identifies who is responsible for the information in this section, not necessarily who typed
     * it in.
     *
     * The actual author of the section when it is not the author of the composition. If author is
     * not specified, the author is assumed to be the author of the parent section or the author of
     * the composition.
     */
    public val author: List<Reference> = listOf(),
    /**
     * The actual focus of the section when it is not the subject of the composition, but instead
     * represents something or someone associated with the subject such as (for a patient subject) a
     * spouse, parent, fetus, or donor. If no focus is specified, the focus is assumed to be focus
     * of the parent section, or, for a section in the Composition itself, the subject of the
     * composition. Sections with a focus SHALL only include resources where the logical subject
     * (patient, subject, focus, etc.) matches the section focus, or the resources have no logical
     * subject (few resources).
     *
     * Typically, sections in a document are about the subject of the document, whether that is a
     * patient, or group of patients, location, or device, or whatever. For some kinds of documents,
     * some sections actually contain data about related entities. Typical examples are a section in
     * a newborn discharge summary concerning the mother, or family history documents, with a
     * section about each family member, though there are many other examples.
     */
    public val focus: Reference? = null,
    /**
     * A human-readable narrative that contains the attested content of the section, used to
     * represent the content of the resource to a human. The narrative need not encode all the
     * structured data, but is required to contain sufficient detail to make it "clinically safe"
     * for a human to just read the narrative.
     *
     * Document profiles may define what content should be represented in the narrative to ensure
     * clinical safety.
     */
    public val text: Narrative? = null,
    /**
     * Information about the section contents that is not represented by any of the section entries.
     *
     * A comment, general note or annotation not coded elsewhere in the section.
     */
    public val note: List<Annotation> = listOf(),
    /**
     * Specifies the order applied to the items in the section entries.
     *
     * Applications SHOULD render ordered lists in the order provided, but MAY allow users to
     * re-order based on their own preferences as well. If there is no order specified, the order is
     * unknown, though there may still be some order.
     */
    public val orderedBy: CodeableConcept? = null,
    /**
     * A reference to the actual resource from which the narrative in the section is derived.
     *
     * If there are no entries in the list, an emptyReason SHOULD be provided.
     */
    public val entry: List<Reference> = listOf(),
    /**
     * If the section is empty, why the list is empty. An empty section typically has some text
     * explaining the empty reason.
     *
     * The various reasons for an empty section make a significant difference to its interpretation.
     * Note that this code is for use when the entire section content has been suppressed, and not
     * for when individual items are omitted - implementers may consider using a text note or a flag
     * on an entry in these cases.
     */
    public val emptyReason: CodeableConcept? = null,
    /**
     * A nested sub-section within this section.
     *
     * Nested sections are primarily used to help human readers navigate to particular portions of
     * the document.
     */
    public val section: List<Section> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.title = title?.toBuilder()
      builder.code = code?.toBuilder()
      builder.author = author.toBuilderList()
      builder.focus = focus?.toBuilder()
      builder.text = text?.toBuilder()
      builder.note = note.toBuilderList()
      builder.orderedBy = orderedBy?.toBuilder()
      builder.entry = entry.toBuilderList()
      builder.emptyReason = emptyReason?.toBuilder()
      builder.section = section.toBuilderList()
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
       * The label for this particular section. This will be part of the rendered content for the
       * document, and is often used to build a table of contents.
       *
       * The title identifies the section for a human reader. The title must be consistent with the
       * narrative of the resource that is the target of the section.content reference. Generally,
       * sections SHOULD have titles, but in some documents, it is unnecessary or inappropriate.
       * Typically, this is where a section has subsections that have their own adequately
       * distinguishing title, or documents that only have a single section. Most Implementation
       * Guides will make section title a required element.
       */
      public var title: String.Builder? = null

      /**
       * A code identifying the kind of content contained within the section. This must be
       * consistent with the section title.
       *
       * The code identifies the section for an automated processor of the document. This is
       * particularly relevant when using profiles to control the structure of the document.
       *
       * If the section has content (instead of sub-sections), the section.code does not change the
       * meaning or interpretation of the resource that is the content of the section.
       */
      public var code: CodeableConcept.Builder? = null

      /**
       * Identifies who is responsible for the information in this section, not necessarily who
       * typed it in.
       *
       * The actual author of the section when it is not the author of the composition. If author is
       * not specified, the author is assumed to be the author of the parent section or the author
       * of the composition.
       */
      public var author: MutableList<Reference.Builder> = mutableListOf()

      /**
       * The actual focus of the section when it is not the subject of the composition, but instead
       * represents something or someone associated with the subject such as (for a patient subject)
       * a spouse, parent, fetus, or donor. If no focus is specified, the focus is assumed to be
       * focus of the parent section, or, for a section in the Composition itself, the subject of
       * the composition. Sections with a focus SHALL only include resources where the logical
       * subject (patient, subject, focus, etc.) matches the section focus, or the resources have no
       * logical subject (few resources).
       *
       * Typically, sections in a document are about the subject of the document, whether that is a
       * patient, or group of patients, location, or device, or whatever. For some kinds of
       * documents, some sections actually contain data about related entities. Typical examples are
       * a section in a newborn discharge summary concerning the mother, or family history
       * documents, with a section about each family member, though there are many other examples.
       */
      public var focus: Reference.Builder? = null

      /**
       * A human-readable narrative that contains the attested content of the section, used to
       * represent the content of the resource to a human. The narrative need not encode all the
       * structured data, but is required to contain sufficient detail to make it "clinically safe"
       * for a human to just read the narrative.
       *
       * Document profiles may define what content should be represented in the narrative to ensure
       * clinical safety.
       */
      public var text: Narrative.Builder? = null

      /**
       * Information about the section contents that is not represented by any of the section
       * entries.
       *
       * A comment, general note or annotation not coded elsewhere in the section.
       */
      public var note: MutableList<Annotation.Builder> = mutableListOf()

      /**
       * Specifies the order applied to the items in the section entries.
       *
       * Applications SHOULD render ordered lists in the order provided, but MAY allow users to
       * re-order based on their own preferences as well. If there is no order specified, the order
       * is unknown, though there may still be some order.
       */
      public var orderedBy: CodeableConcept.Builder? = null

      /**
       * A reference to the actual resource from which the narrative in the section is derived.
       *
       * If there are no entries in the list, an emptyReason SHOULD be provided.
       */
      public var entry: MutableList<Reference.Builder> = mutableListOf()

      /**
       * If the section is empty, why the list is empty. An empty section typically has some text
       * explaining the empty reason.
       *
       * The various reasons for an empty section make a significant difference to its
       * interpretation. Note that this code is for use when the entire section content has been
       * suppressed, and not for when individual items are omitted - implementers may consider using
       * a text note or a flag on an entry in these cases.
       */
      public var emptyReason: CodeableConcept.Builder? = null

      /**
       * A nested sub-section within this section.
       *
       * Nested sections are primarily used to help human readers navigate to particular portions of
       * the document.
       */
      public var section: MutableList<Builder> = mutableListOf()

      override fun build(): Section =
        Section(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          title = title?.build(),
          code = code?.build(),
          author = author.buildList(),
          focus = focus?.build(),
          text = text?.build(),
          note = note.buildList(),
          orderedBy = orderedBy?.build(),
          entry = entry.buildList(),
          emptyReason = emptyReason?.build(),
          section = section.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The workflow/clinical status of this composition. The status is a marker for the clinical
     * standing of the document.
     *
     * See section 2.8.3.2, The workflow/clinical status of the composition, for guidance. Because
     * the entered-in-error flag changes how this resource and its related elements must be
     * interpreted, status is labeled as a modifier element. Some reporting workflows require that
     * the original narrative of a final document never be altered; instead, only new narrative can
     * be added. The Composition resource has no explicit status for noting whether this business
     * rule is in effect; this would be handled by an extension if required.
     */
    public var status: Enumeration<CompositionStatus>,
    /**
     * Specifies the particular kind of composition (e.g. History and Physical, Discharge Summary,
     * Progress Note). This usually equates to the purpose of making the composition.
     *
     * For Composition type, LOINC is ubiquitous and strongly endorsed by HL7. Most implementation
     * guides will require a specific LOINC code, or use LOINC as an extensible binding.
     */
    public var type: CodeableConcept.Builder,
    /**
     * The composition editing time, when the composition was last logically changed by the author.
     *
     * The Last Modified Date on the composition may be after the date the document was attested
     * without being changed. This means that the date on an amended document is the date of the
     * amendment, not the date of original authorship.
     */
    public var date: DateTime.Builder,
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
     * An absolute URI that is used to identify this Composition when it is referenced in a
     * specification, model, design or an instance; also called its canonical identifier. This
     * SHOULD be globally unique and SHOULD be a literal address at which an authoritative instance
     * of this Composition is (or will be) published. This URL can be the target of a canonical
     * reference. It SHALL remain the same when the Composition is stored on different servers.
     *
     * Can be a urn:uuid: or a urn:oid: but real http: addresses are preferred. Multiple instances
     * may share the same URL if they have a distinct version.
     */
    public var url: Uri.Builder? = null

    /**
     * A version-independent identifier for the Composition. This identifier stays constant as the
     * composition is changed over time.
     *
     * Similar to ClinicalDocument/setId in CDA. See discussion in resource definition for how these
     * relate.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * An explicitly assigned identifier of a variation of the content in the Composition.
     *
     * This element is the author-assigned business version of the Composition (analogous to CDA
     * ClinicalDocument.versionNumber). It is distinct from Resource.meta.versionId, which is a
     * server-assigned technical version that every resource carries and that may change whenever
     * the resource is updated on a server. Composition.version reflects the version of a logical
     * document's content and remains constant even if the Composition or its referenced resources
     * are moved between servers and receive new meta.versionId values.
     */
    public var version: String.Builder? = null

    /**
     * References the consents associated with this document. Examples include a consent to perform
     * the clinical service being documented (.event) or a consent for the information contained in
     * the document to be released to a third party.
     */
    public var consent: MutableList<Reference.Builder> = mutableListOf()

    /** A plan, proposal or order that is fulfilled in whole or in part by this composition. */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /**
     * A categorization for the type of the composition - helps with indexing and searching. This
     * may be implied by or derived from the code specified in the Composition Type.
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * Who or what the composition is about. The composition can be about a person, (patient or
     * healthcare practitioner), a device (e.g. a machine) or even a group of subjects (such as a
     * document about a herd of livestock, or a set of patients that share a common exposure).
     *
     * For clinical documents, this is usually the patient.
     */
    public var subject: MutableList<Reference.Builder> = mutableListOf()

    /** Describes the clinical encounter or type of care this documentation is associated with. */
    public var encounter: Reference.Builder? = null

    /**
     * The content was developed with a focus and intent of supporting the contexts that are listed.
     * These contexts may be general categories (gender, age, ...) or may be references to specific
     * programs (insurance plans, studies, ...) and may be used to assist with indexing and
     * searching for appropriate Composition instances.
     *
     * When multiple useContexts are specified, there is no expectation that all or any of the
     * contexts apply.
     */
    public var useContext: MutableList<UsageContext.Builder> = mutableListOf()

    /**
     * Identifies who is responsible for the information in the composition, not necessarily who
     * typed it in.
     *
     * When the Composition is software-generated, a Device can be referenced. When a
     * software-generated Composition is verified by a human (but not authored by that human), use
     * the attester element to identify the human(s) who performed the verification.
     */
    public var author: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Identifies supporting entities, including parents, relatives, caregivers, insurance
     * policyholders, guarantors, and others related in some way to the patient. A supporting person
     * or organization is an individual or an organization with a relationship to the patient. A
     * supporting person who is playing multiple roles would be recorded in multiple participants
     * (e.g., emergency contact and next-of-kin).
     */
    public var participant: MutableList<Participant.Builder> = mutableListOf()

    /**
     * A machine-friendly identifier suitable for code generation. For example, 'ClinicalDocument'
     * or 'Composition_v2'. See the Constraint description.
     *
     * The name is not expected to be globally unique. This field is used primarily by computers
     * while the title field includes information for human-display. Composition.type is used to
     * provide a CodeableConcept for the document type when available while Composition.name is an
     * uncoded string. Composition.identifier is used to identify the specific instance of a
     * document.
     */
    public var name: String.Builder? = null

    /**
     * Official human-readable label for the composition.
     *
     * For many compositions, the title is the same as the text or a display name of
     * Composition.type (e.g. a "consultation" or "progress note").
     */
    public var title: String.Builder? = null

    /**
     * For any additional notes.
     *
     * A comment, general note or annotation not coded elsewhere.
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * The assignment to an organizing scheme, including the type of classification and one or more
     * classifier values.
     */
    public var classification: MutableList<Classification.Builder> = mutableListOf()

    /**
     * A participant who has attested to the accuracy of the composition/document.
     *
     * Only list each attester once.
     */
    public var attester: MutableList<Attester.Builder> = mutableListOf()

    /**
     * Identifies the organization or group who is responsible for ongoing maintenance of and access
     * to the composition/document information.
     *
     * This is useful when documents are derived from a composition - provides guidance for how to
     * get the latest version of the document. This is optional because this is sometimes not known
     * by the authoring system, and can be inferred by context. However, it is important that this
     * information be known when working with a derived document, so providing a custodian is
     * encouraged.
     */
    public var custodian: Reference.Builder? = null

    /**
     * Relationships that this composition has with other compositions or documents (FHIR or
     * non-FHIR resources) that already exist.
     *
     * To reference (using relatesTo) a Bundle of type "document" or another Composition where you
     * only have the identifier, use a targetReference with an identifier.\ When a Composition is an
     * alternate representation of another type of document e.g. CDA, the other document could be
     * referenced in a DocumentReference resource. Here is an example of using relatesTo to
     * reference another Bundle of type "document" or Composition where you only have the
     * identifier:
     * ```
     * "relatesTo": [{
     *   "type": "replaces",
     *   "targetReference": {
     *     "identifier": {
     *       "system": "...",
     *       "value": "..."
     *     }
     *   }
     * }]
     * ```
     */
    public var relatesTo: MutableList<RelatesTo.Builder> = mutableListOf()

    /**
     * The clinical service, such as a colonoscopy or an appendectomy, being documented.
     *
     * The event needs to be consistent with the type element, though it can provide further
     * information if desired.
     */
    public var event: MutableList<Event.Builder> = mutableListOf()

    /** The root of the sections that make up the composition. */
    public var section: MutableList<Section.Builder> = mutableListOf()

    override fun build(): Composition =
      Composition(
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
        consent = consent.buildList(),
        basedOn = basedOn.buildList(),
        status = status,
        type = type.build(),
        category = category.buildList(),
        subject = subject.buildList(),
        encounter = encounter?.build(),
        date = date.build(),
        useContext = useContext.buildList(),
        author = author.buildList(),
        participant = participant.buildList(),
        name = name?.build(),
        title = title?.build(),
        note = note.buildList(),
        classification = classification.buildList(),
        attester = attester.buildList(),
        custodian = custodian?.build(),
        relatesTo = relatesTo.buildList(),
        event = event.buildList(),
        section = section.buildList(),
      )
  }
}
