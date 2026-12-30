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

import dev.ohs.fhir.model.serializers.MedicationDispensePerformerSerializer
import dev.ohs.fhir.model.serializers.MedicationDispenseSerializer
import dev.ohs.fhir.model.serializers.MedicationDispenseSubstitutionSerializer
import dev.ohs.fhir.model.terminologies.MedicationDispenseStatusCodes
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Indicates that a medication product is to be or has been dispensed for a named person/patient.
 * This includes a description of the medication product (supply) provided and the instructions for
 * administering the medication. The medication dispense is the result of a pharmacy system
 * responding to a medication order.
 */
@Serializable(with = MedicationDispenseSerializer::class)
@SerialName("MedicationDispense")
public data class MedicationDispense(
  /**
   * The logical id of the resource, as used in the URL for the resource. Once assigned, this value
   * never changes.
   *
   * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
   * like the create and conditional update. Otherwise, the use of the resource id depends on the
   * given use case.
   */
  override val id: String? = null,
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
   * Identifiers associated with this Medication Dispense that are defined by business processes
   * and/or used to refer to it when a direct URL reference to the resource itself is not
   * appropriate. They are business identifiers assigned to this resource by the performer or other
   * systems and remain constant as the resource is updated and propagates from server to server.
   *
   * This is a business identifier, not a resource identifier.
   */
  public val identifier: List<Identifier> = listOf(),
  /** A plan that is fulfilled in whole or in part by this MedicationDispense. */
  public val basedOn: List<Reference> = listOf(),
  /**
   * The procedure or medication administration that triggered the dispense.
   *
   * While both a procedure and a medication administration may have triggered the dispense, but it
   * is not expected that multiple procedures and/or multiple medication administrations would be
   * triggers.
   */
  public val partOf: List<Reference> = listOf(),
  /**
   * A code specifying the state of the set of dispense events.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid.
   */
  public val status: Enumeration<MedicationDispenseStatusCodes>,
  /** Indicates the reason why a dispense was not performed. */
  public val notPerformedReason: CodeableReference? = null,
  /** The date (and maybe time) when the status of the dispense record changed. */
  public val statusChanged: DateTime? = null,
  /**
   * Indicates the type of medication dispense (for example, drug classification like ATC, where
   * meds would be administered, legal category of the medication.).
   *
   * The category can be used to include where the medication is expected to be consumed or other
   * types of dispenses. Invariants can be used to bind to different value sets when profiling to
   * bind.
   *
   * The committee will revisit these codes, expecting to use a codesystem from
   * [terminology.hl7.org](http://terminology.hl7.org).
   */
  public val category: List<CodeableConcept> = listOf(),
  /**
   * Identifies the medication supplied (or intended to be supplied). This is either a link to a
   * resource representing the details of the medication or a simple attribute carrying a code that
   * identifies the medication from a known list of medications.
   *
   * If only a code is specified, then it needs to be a code for a specific product. If more
   * information is required, then the use of the medication resource is recommended. For example,
   * if you require form or lot number, then you must reference the Medication resource.
   */
  public val medication: CodeableReference,
  /**
   * A link to a resource representing the person or the group to whom the medication will be given.
   *
   * SubstanceAdministration->subject->Patient.
   */
  public val subject: Reference,
  /** The encounter that establishes the context for this event. */
  public val encounter: Reference? = null,
  /**
   * Additional information that supports the medication being dispensed. For example, there may be
   * requirements that a specific lab test has been completed prior to dispensing or the patient's
   * weight at the time of dispensing is documented.
   */
  public val supportingInformation: List<Reference> = listOf(),
  /** Indicates who or what performed the event. */
  public val performer: List<Performer> = listOf(),
  /** The principal physical location where the dispense was performed. */
  public val location: Reference? = null,
  /**
   * Indicates the medication order that is being dispensed against.
   *
   * Maps to basedOn in Event logical model.
   */
  public val authorizingPrescription: List<Reference> = listOf(),
  /**
   * Indicates the type of dispensing event that is performed. For example, Trial Fill, Completion
   * of Trial, Partial Fill, Emergency Fill, Samples, etc.
   */
  public val type: CodeableConcept? = null,
  /**
   * The amount of medication that has been (or was intended to be) dispensed. Includes unit of
   * measure.
   */
  public val quantity: Quantity? = null,
  /** The amount of medication expressed as a timing amount. */
  public val daysSupply: Quantity? = null,
  /**
   * Represents the known number of the fill over the entire lifetime of the prescription, i.e. if
   * this is the first dispense by this pharmacy but the third fill overall, then the fillNumber
   * will be 3. Each fill number represents one dispensation, even if that dispensation is not for
   * the full quantity. Partial fills are not represented by decimal quantities, i.e., a partial
   * fill of 40 tablets (full quantity is 100 tablets) adds 1 to the prior fill number, not 0.4.
   * This means that the 'fillNumber' may sometimes be higher than the
   * MedicationRequest.numberOfRepeatsAllowed, as the latter assumes full fills, while fillNumber
   * does not.
   *
   * This element may be inaccurate as it relies on the dispensing pharmacy to be aware of all fills
   * that have occurred for the request.
   */
  public val fillNumber: PositiveInt? = null,
  /** The date the occurrence of the MedicationDispense was first captured in the system. */
  public val recorded: DateTime? = null,
  /** The time when the dispensed product was packaged and reviewed. */
  public val whenPrepared: DateTime? = null,
  /** The time the dispensed product was provided to the patient or their representative. */
  public val whenHandedOver: DateTime? = null,
  /**
   * Identification of the facility/location where the medication was/will be shipped to, as part of
   * the dispense event.
   */
  public val destination: Reference? = null,
  /**
   * Identifies the person who picked up the medication or the location or organization where the
   * medication was delivered. This will usually be a patient or their caregiver, but some cases
   * exist where it can be a healthcare professional or a location, or organization.
   */
  public val `receiver`: List<Reference> = listOf(),
  /** Extra information about the dispense that could not be conveyed in the other attributes. */
  public val note: List<Annotation> = listOf(),
  /**
   * Indicates how the medication is to be used by the patient.
   *
   * When the dose or rate is intended to change over the entire administration period (e.g.
   * Tapering dose prescriptions), multiple instances of dosage instructions will need to be
   * supplied to convey the different doses/rates. The pharmacist reviews the medication order prior
   * to dispense and updates the dosageInstruction based on the actual product being dispensed.
   */
  public val dosageInstruction: DosageDetails? = null,
  /**
   * Provides information about the type of adherence packaging supplied for the medication
   * dispense.
   *
   * When the dose or rate is intended to change over the entire administration period (e.g.
   * Tapering dose prescriptions), multiple instances of dosage instructions will need to be
   * supplied to convey the different doses/rates. The pharmacist reviews the medication order prior
   * to dispense and updates the dosageInstruction based on the actual product being dispensed.
   */
  public val doseAdministrationAid: CodeableConcept? = null,
  /**
   * Indicates whether or not substitution was made as part of the dispense. In some cases,
   * substitution will be expected but does not happen, in other cases substitution is not expected
   * but does happen. This block explains what substitution did or did not happen and why. If
   * nothing is specified, substitution was not done.
   */
  public val substitution: Substitution? = null,
  /**
   * A summary of the events of interest that have occurred, such as when the dispense was verified.
   *
   * This might not include provenances for all versions of the request – only those deemed
   * “relevant” or important. This SHALL NOT include the Provenance associated with this current
   * version of the resource. (If that provenance is deemed to be a “relevant” change, it will need
   * to be added as part of a later update. Until then, it can be queried directly as the Provenance
   * that points to this version using _revinclude All Provenances should have some historical
   * version of this Request as their subject.).
   */
  public val eventHistory: List<Reference> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        medication.toBuilder(),
        subject.toBuilder(),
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
    builder.basedOn = basedOn.toBuilderList()
    builder.partOf = partOf.toBuilderList()
    builder.notPerformedReason = notPerformedReason?.toBuilder()
    builder.statusChanged = statusChanged?.toBuilder()
    builder.category = category.toBuilderList()
    builder.encounter = encounter?.toBuilder()
    builder.supportingInformation = supportingInformation.toBuilderList()
    builder.performer = performer.toBuilderList()
    builder.location = location?.toBuilder()
    builder.authorizingPrescription = authorizingPrescription.toBuilderList()
    builder.type = type?.toBuilder()
    builder.quantity = quantity?.toBuilder()
    builder.daysSupply = daysSupply?.toBuilder()
    builder.fillNumber = fillNumber?.toBuilder()
    builder.recorded = recorded?.toBuilder()
    builder.whenPrepared = whenPrepared?.toBuilder()
    builder.whenHandedOver = whenHandedOver?.toBuilder()
    builder.destination = destination?.toBuilder()
    builder.`receiver` = `receiver`.toBuilderList()
    builder.note = note.toBuilderList()
    builder.dosageInstruction = dosageInstruction?.toBuilder()
    builder.doseAdministrationAid = doseAdministrationAid?.toBuilder()
    builder.substitution = substitution?.toBuilder()
    builder.eventHistory = eventHistory.toBuilderList()
    return builder
  }

  /** Indicates who or what performed the event. */
  @Serializable(with = MedicationDispensePerformerSerializer::class)
  public data class Performer(
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    override val id: String? = null,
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
     * Distinguishes the type of performer in the dispense. For example, date enterer, packager,
     * final checker.
     */
    public val function: CodeableConcept? = null,
    /**
     * The device, practitioner, etc. who performed the action. It should be assumed that the actor
     * is the dispenser of the medication.
     *
     * The different performer functions within a dispense process can vary - and some of these
     * functions may be restricted to clinical professionals - such distinction is usually specific
     * to a jurisdiction and context. While performer.function and performer.actor don't add
     * restrictions on which resources can be referenced, this element is expected to be used
     * according to the local restrictions, for example not allowing Group (e.g., household) or
     * RelatedPerson to be the dispenser.
     */
    public val actor: Reference,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(actor.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.function = function?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * The device, practitioner, etc. who performed the action. It should be assumed that the
       * actor is the dispenser of the medication.
       *
       * The different performer functions within a dispense process can vary - and some of these
       * functions may be restricted to clinical professionals - such distinction is usually
       * specific to a jurisdiction and context. While performer.function and performer.actor don't
       * add restrictions on which resources can be referenced, this element is expected to be used
       * according to the local restrictions, for example not allowing Group (e.g., household) or
       * RelatedPerson to be the dispenser.
       */
      public var actor: Reference.Builder
    ) : FhirBuilder {
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      public var id: String? = null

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
       * Distinguishes the type of performer in the dispense. For example, date enterer, packager,
       * final checker.
       */
      public var function: CodeableConcept.Builder? = null

      override fun build(): Performer =
        Performer(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          function = function?.build(),
          actor = actor.build(),
        )
    }
  }

  /**
   * Indicates whether or not substitution was made as part of the dispense. In some cases,
   * substitution will be expected but does not happen, in other cases substitution is not expected
   * but does happen. This block explains what substitution did or did not happen and why. If
   * nothing is specified, substitution was not done.
   */
  @Serializable(with = MedicationDispenseSubstitutionSerializer::class)
  public data class Substitution(
    /**
     * Unique id for the element within a resource (for internal references). This may be any string
     * value that does not contain spaces.
     */
    override val id: String? = null,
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
    /** True if the dispenser dispensed a different drug or product from what was prescribed. */
    public val wasSubstituted: Boolean,
    /** A code signifying whether a different drug was dispensed from what was prescribed. */
    public val type: CodeableConcept? = null,
    /**
     * Indicates the reason for the substitution (or lack of substitution) from what was prescribed.
     */
    public val reason: List<CodeableConcept> = listOf(),
    /** The person or organization that has primary responsibility for the substitution. */
    public val responsibleParty: Reference? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(wasSubstituted.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.type = type?.toBuilder()
      builder.reason = reason.toBuilderList()
      builder.responsibleParty = responsibleParty?.toBuilder()
      return builder
    }

    public class Builder(
      /** True if the dispenser dispensed a different drug or product from what was prescribed. */
      public var wasSubstituted: Boolean.Builder
    ) : FhirBuilder {
      /**
       * Unique id for the element within a resource (for internal references). This may be any
       * string value that does not contain spaces.
       */
      public var id: String? = null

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

      /** A code signifying whether a different drug was dispensed from what was prescribed. */
      public var type: CodeableConcept.Builder? = null

      /**
       * Indicates the reason for the substitution (or lack of substitution) from what was
       * prescribed.
       */
      public var reason: MutableList<CodeableConcept.Builder> = mutableListOf()

      /** The person or organization that has primary responsibility for the substitution. */
      public var responsibleParty: Reference.Builder? = null

      override fun build(): Substitution =
        Substitution(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          wasSubstituted = wasSubstituted.build(),
          type = type?.build(),
          reason = reason.buildList(),
          responsibleParty = responsibleParty?.build(),
        )
    }
  }

  public class Builder(
    /**
     * A code specifying the state of the set of dispense events.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid.
     */
    public var status: Enumeration<MedicationDispenseStatusCodes>,
    /**
     * Identifies the medication supplied (or intended to be supplied). This is either a link to a
     * resource representing the details of the medication or a simple attribute carrying a code
     * that identifies the medication from a known list of medications.
     *
     * If only a code is specified, then it needs to be a code for a specific product. If more
     * information is required, then the use of the medication resource is recommended. For example,
     * if you require form or lot number, then you must reference the Medication resource.
     */
    public var medication: CodeableReference.Builder,
    /**
     * A link to a resource representing the person or the group to whom the medication will be
     * given.
     *
     * SubstanceAdministration->subject->Patient.
     */
    public var subject: Reference.Builder,
  ) : DomainResource.Builder() {
    /**
     * The logical id of the resource, as used in the URL for the resource. Once assigned, this
     * value never changes.
     *
     * Within the context of the FHIR RESTful interactions, the resource has an id except for cases
     * like the create and conditional update. Otherwise, the use of the resource id depends on the
     * given use case.
     */
    override var id: String? = null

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
     * Identifiers associated with this Medication Dispense that are defined by business processes
     * and/or used to refer to it when a direct URL reference to the resource itself is not
     * appropriate. They are business identifiers assigned to this resource by the performer or
     * other systems and remain constant as the resource is updated and propagates from server to
     * server.
     *
     * This is a business identifier, not a resource identifier.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /** A plan that is fulfilled in whole or in part by this MedicationDispense. */
    public var basedOn: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The procedure or medication administration that triggered the dispense.
     *
     * While both a procedure and a medication administration may have triggered the dispense, but
     * it is not expected that multiple procedures and/or multiple medication administrations would
     * be triggers.
     */
    public var partOf: MutableList<Reference.Builder> = mutableListOf()

    /** Indicates the reason why a dispense was not performed. */
    public var notPerformedReason: CodeableReference.Builder? = null

    /** The date (and maybe time) when the status of the dispense record changed. */
    public var statusChanged: DateTime.Builder? = null

    /**
     * Indicates the type of medication dispense (for example, drug classification like ATC, where
     * meds would be administered, legal category of the medication.).
     *
     * The category can be used to include where the medication is expected to be consumed or other
     * types of dispenses. Invariants can be used to bind to different value sets when profiling to
     * bind.
     *
     * The committee will revisit these codes, expecting to use a codesystem from
     * [terminology.hl7.org](http://terminology.hl7.org).
     */
    public var category: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** The encounter that establishes the context for this event. */
    public var encounter: Reference.Builder? = null

    /**
     * Additional information that supports the medication being dispensed. For example, there may
     * be requirements that a specific lab test has been completed prior to dispensing or the
     * patient's weight at the time of dispensing is documented.
     */
    public var supportingInformation: MutableList<Reference.Builder> = mutableListOf()

    /** Indicates who or what performed the event. */
    public var performer: MutableList<Performer.Builder> = mutableListOf()

    /** The principal physical location where the dispense was performed. */
    public var location: Reference.Builder? = null

    /**
     * Indicates the medication order that is being dispensed against.
     *
     * Maps to basedOn in Event logical model.
     */
    public var authorizingPrescription: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Indicates the type of dispensing event that is performed. For example, Trial Fill, Completion
     * of Trial, Partial Fill, Emergency Fill, Samples, etc.
     */
    public var type: CodeableConcept.Builder? = null

    /**
     * The amount of medication that has been (or was intended to be) dispensed. Includes unit of
     * measure.
     */
    public var quantity: Quantity.Builder? = null

    /** The amount of medication expressed as a timing amount. */
    public var daysSupply: Quantity.Builder? = null

    /**
     * Represents the known number of the fill over the entire lifetime of the prescription, i.e. if
     * this is the first dispense by this pharmacy but the third fill overall, then the fillNumber
     * will be 3. Each fill number represents one dispensation, even if that dispensation is not for
     * the full quantity. Partial fills are not represented by decimal quantities, i.e., a partial
     * fill of 40 tablets (full quantity is 100 tablets) adds 1 to the prior fill number, not 0.4.
     * This means that the 'fillNumber' may sometimes be higher than the
     * MedicationRequest.numberOfRepeatsAllowed, as the latter assumes full fills, while fillNumber
     * does not.
     *
     * This element may be inaccurate as it relies on the dispensing pharmacy to be aware of all
     * fills that have occurred for the request.
     */
    public var fillNumber: PositiveInt.Builder? = null

    /** The date the occurrence of the MedicationDispense was first captured in the system. */
    public var recorded: DateTime.Builder? = null

    /** The time when the dispensed product was packaged and reviewed. */
    public var whenPrepared: DateTime.Builder? = null

    /** The time the dispensed product was provided to the patient or their representative. */
    public var whenHandedOver: DateTime.Builder? = null

    /**
     * Identification of the facility/location where the medication was/will be shipped to, as part
     * of the dispense event.
     */
    public var destination: Reference.Builder? = null

    /**
     * Identifies the person who picked up the medication or the location or organization where the
     * medication was delivered. This will usually be a patient or their caregiver, but some cases
     * exist where it can be a healthcare professional or a location, or organization.
     */
    public var `receiver`: MutableList<Reference.Builder> = mutableListOf()

    /** Extra information about the dispense that could not be conveyed in the other attributes. */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * Indicates how the medication is to be used by the patient.
     *
     * When the dose or rate is intended to change over the entire administration period (e.g.
     * Tapering dose prescriptions), multiple instances of dosage instructions will need to be
     * supplied to convey the different doses/rates. The pharmacist reviews the medication order
     * prior to dispense and updates the dosageInstruction based on the actual product being
     * dispensed.
     */
    public var dosageInstruction: DosageDetails.Builder? = null

    /**
     * Provides information about the type of adherence packaging supplied for the medication
     * dispense.
     *
     * When the dose or rate is intended to change over the entire administration period (e.g.
     * Tapering dose prescriptions), multiple instances of dosage instructions will need to be
     * supplied to convey the different doses/rates. The pharmacist reviews the medication order
     * prior to dispense and updates the dosageInstruction based on the actual product being
     * dispensed.
     */
    public var doseAdministrationAid: CodeableConcept.Builder? = null

    /**
     * Indicates whether or not substitution was made as part of the dispense. In some cases,
     * substitution will be expected but does not happen, in other cases substitution is not
     * expected but does happen. This block explains what substitution did or did not happen and
     * why. If nothing is specified, substitution was not done.
     */
    public var substitution: Substitution.Builder? = null

    /**
     * A summary of the events of interest that have occurred, such as when the dispense was
     * verified.
     *
     * This might not include provenances for all versions of the request – only those deemed
     * “relevant” or important. This SHALL NOT include the Provenance associated with this current
     * version of the resource. (If that provenance is deemed to be a “relevant” change, it will
     * need to be added as part of a later update. Until then, it can be queried directly as the
     * Provenance that points to this version using _revinclude All Provenances should have some
     * historical version of this Request as their subject.).
     */
    public var eventHistory: MutableList<Reference.Builder> = mutableListOf()

    override fun build(): MedicationDispense =
      MedicationDispense(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        basedOn = basedOn.buildList(),
        partOf = partOf.buildList(),
        status = status,
        notPerformedReason = notPerformedReason?.build(),
        statusChanged = statusChanged?.build(),
        category = category.buildList(),
        medication = medication.build(),
        subject = subject.build(),
        encounter = encounter?.build(),
        supportingInformation = supportingInformation.buildList(),
        performer = performer.buildList(),
        location = location?.build(),
        authorizingPrescription = authorizingPrescription.buildList(),
        type = type?.build(),
        quantity = quantity?.build(),
        daysSupply = daysSupply?.build(),
        fillNumber = fillNumber?.build(),
        recorded = recorded?.build(),
        whenPrepared = whenPrepared?.build(),
        whenHandedOver = whenHandedOver?.build(),
        destination = destination?.build(),
        `receiver` = `receiver`.buildList(),
        note = note.buildList(),
        dosageInstruction = dosageInstruction?.build(),
        doseAdministrationAid = doseAdministrationAid?.build(),
        substitution = substitution?.build(),
        eventHistory = eventHistory.buildList(),
      )
  }
}
