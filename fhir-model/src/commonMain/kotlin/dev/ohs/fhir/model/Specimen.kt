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

import dev.ohs.fhir.model.serializers.SpecimenCollectionSerializer
import dev.ohs.fhir.model.serializers.SpecimenContainerSerializer
import dev.ohs.fhir.model.serializers.SpecimenFeatureSerializer
import dev.ohs.fhir.model.serializers.SpecimenProcessingAdditiveSerializer
import dev.ohs.fhir.model.serializers.SpecimenProcessingSerializer
import dev.ohs.fhir.model.serializers.SpecimenSerializer
import dev.ohs.fhir.model.terminologies.SpecimenCombined
import dev.ohs.fhir.model.terminologies.SpecimenStatus
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** A sample to be used for analysis. */
@Serializable(with = SpecimenSerializer::class)
@SerialName("Specimen")
public data class Specimen(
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
   * Identifiers used for specimen identification. These could include but are not limited to
   * identifiers generated upon collection, accessioning, or other reasons for labeling a specimen.
   *
   * These are business identifiers, not Specimen.id - the resource identifier. More information in
   * this (see [discussion](resource.html#identifiers)). For accession identifiers, the Accession
   * Identifier code, ACSN, should be used in the Identifier.type.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The availability of the specimen.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid.
   */
  public val status: Enumeration<SpecimenStatus>? = null,
  /**
   * The kind of material that forms the specimen.
   *
   * The type can change the way that a specimen is handled and drives what kind of analyses can
   * properly be performed on the specimen. It is frequently used in diagnostic work flow decision
   * making systems.
   */
  public val type: CodeableConcept? = null,
  /**
   * The subject of record that the specimen is associated with. This subject may be a patient,
   * group, location, device, or another entity. If the specimen is collected from an entity
   * different from the subject of record (Specimen.subject), that entity should be recorded using
   * Specimen.focus. For example, a specimen may be collected from an animal for the purpose of
   * providing care to a person rather than the animal itself.
   *
   * If a specimen is from a BiologicallyDerivedProduct, it must be conveyed as the 'focus' (with
   * patient as the subject) if the referenced record identifies a source patient.
   *
   * Group must only appear as a subject if it is an appropriate 'record target' for the system.
   * This will be true for animal herds and for families in certain types of systems. If the record
   * is for a specific patient, then the group must be conveyed as the 'focus' with the patient as
   * the subject.
   */
  public val subject: Reference? = null,
  /**
   * The entity from which the specimen is collected when it is not the subject of record,
   * representing something or someone associated with the subject, such as an animal, donor, fetus,
   * implanted device, or environmental source. For example, a fetus specimen in a mother's record.
   *
   * Typically, a specimen is collected from the subject of record. The focus element is used when
   * the specimen is collected from an entity that is associated with, but not identical to, the
   * subject of record.
   *
   * This element is not intended to represent anatomical sites or body structures; use the
   * appropriate specimen collection elements for that purpose.
   */
  public val focus: Reference? = null,
  /** Time when specimen is received by the testing laboratory for processing or testing. */
  public val receivedTime: DateTime? = null,
  /**
   * Reference to the parent (source) specimen which is used when the specimen was either derived
   * from or a component of another specimen.
   *
   * The parent specimen could be the source from which the current specimen is derived by some
   * processing step (e.g. an aliquot or isolate or extracted nucleic acids from clinical samples)
   * or one of many specimens that were combined to create a pooled sample.
   */
  public val parent: List<Reference> = listOf(),
  /**
   * Details concerning a service request that required a specimen to be collected.
   *
   * The request may be explicit or implied such with a ServiceRequest that requires a blood draw.
   */
  public val request: List<Reference> = listOf(),
  /** This element signifies if the specimen is part of a group or pooled. */
  public val combined: Enumeration<SpecimenCombined>? = null,
  /** The role or reason for the specimen in the testing workflow. */
  public val role: List<CodeableConcept> = listOf(),
  /**
   * A physical feature or landmark on a specimen, highlighted for context by the collector of the
   * specimen (e.g. surgeon), that identifies the type of feature as well as its meaning (e.g. the
   * red ink indicating the resection margin of the right lobe of the excised prostate tissue or
   * wire loop at radiologically suspected tumor location).
   */
  public val feature: List<Feature> = listOf(),
  /** Details concerning the specimen collection. */
  public val collection: Collection? = null,
  /** Details concerning processing and processing steps for the specimen. */
  public val processing: List<Processing> = listOf(),
  /**
   * The container holding the specimen. The recursive nature of containers; i.e. blood in tube in
   * tray in rack is not addressed here.
   */
  public val container: List<Container> = listOf(),
  /**
   * A mode or state of being that describes the nature of the specimen.
   *
   * Specimen condition is an observation made about the specimen. It's a point-in-time assessment.
   * It can be used to assess its quality or appropriateness for a specific test.
   */
  public val condition: List<CodeableConcept> = listOf(),
  /**
   * To communicate any details or issues about the specimen or during the specimen collection. (for
   * example: broken vial, sent with patient, frozen).
   */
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
    builder.type = type?.toBuilder()
    builder.subject = subject?.toBuilder()
    builder.focus = focus?.toBuilder()
    builder.receivedTime = receivedTime?.toBuilder()
    builder.parent = parent.toBuilderList()
    builder.request = request.toBuilderList()
    builder.combined = combined
    builder.role = role.toBuilderList()
    builder.feature = feature.toBuilderList()
    builder.collection = collection?.toBuilder()
    builder.processing = processing.toBuilderList()
    builder.container = container.toBuilderList()
    builder.condition = condition.toBuilderList()
    builder.note = note.toBuilderList()
    return builder
  }

  /**
   * A physical feature or landmark on a specimen, highlighted for context by the collector of the
   * specimen (e.g. surgeon), that identifies the type of feature as well as its meaning (e.g. the
   * red ink indicating the resection margin of the right lobe of the excised prostate tissue or
   * wire loop at radiologically suspected tumor location).
   */
  @Serializable(with = SpecimenFeatureSerializer::class)
  public data class Feature(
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
    /** The landmark or feature being highlighted. */
    public val type: CodeableConcept,
    /** Description of the feature of the specimen. */
    public val description: String,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(type.toBuilder(), description.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      return builder
    }

    public class Builder(
      /** The landmark or feature being highlighted. */
      public var type: CodeableConcept.Builder,
      /** Description of the feature of the specimen. */
      public var description: String.Builder,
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

      override fun build(): Feature =
        Feature(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          type = type.build(),
          description = description.build(),
        )
    }
  }

  /** Details concerning the specimen collection. */
  @Serializable(with = SpecimenCollectionSerializer::class)
  public data class Collection(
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
    /** Person who collected the specimen. */
    public val collector: Reference? = null,
    /** Time when specimen was collected from subject - the physiologically relevant time. */
    public val collected: Collected? = null,
    /** The span of time over which the collection of a specimen occurred. */
    public val duration: Duration? = null,
    /**
     * The quantity of specimen collected; for instance the volume of a blood sample, or the
     * physical measurement of an anatomic pathology sample.
     */
    public val quantity: Quantity? = null,
    /** A coded value specifying the technique that is used to perform the procedure. */
    public val method: CodeableConcept? = null,
    /** A coded value specifying the device that is used to perform the procedure. */
    public val device: CodeableReference? = null,
    /**
     * The procedure event during which the specimen was collected (e.g. the surgery leading to the
     * collection of a pathology sample).
     */
    public val procedure: Reference? = null,
    /**
     * Anatomical location from which the specimen was collected (if subject is a patient). This is
     * the target site. This element is not used for environmental specimens.
     *
     * Reasons for using a BodyStructure reference include: 1.) Need to identify a specific site
     * instance (e.g. a specific mole), 2.) a single pre-coordinated coded concept for the body
     * structure does not exist, 3.) a desire to represent the body structure using multiple
     * attributes (e.g. modifiers).
     */
    public val bodyStructure: List<CodeableReference> = listOf(),
    /**
     * Abstinence or reduction from some or all food, drink, or both, for a period of time prior to
     * sample collection.
     *
     * Representing fasting status using this element is preferred to representing it with an
     * observation using a 'pre-coordinated code' such as LOINC 2005-7 (Calcium [Moles/​time] in 2
     * hour Urine --12 hours fasting), or using a component observation ` such as
     * `Observation.component code` = LOINC 49541-6 (Fasting status - Reported).
     */
    public val fastingStatus: FastingStatus? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.collector = collector?.toBuilder()
      builder.collected = collected
      builder.duration = duration?.toBuilder()
      builder.quantity = quantity?.toBuilder()
      builder.method = method?.toBuilder()
      builder.device = device?.toBuilder()
      builder.procedure = procedure?.toBuilder()
      builder.bodyStructure = bodyStructure.toBuilderList()
      builder.fastingStatus = fastingStatus
      return builder
    }

    public sealed interface Collected : FhirChoice {
      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asPeriod(): Period? = this as? Period

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Collected

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Collected

      public companion object {
        internal fun from(
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          periodValue: dev.ohs.fhir.model.Period?,
        ): Collected? {
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (periodValue != null) return Period(periodValue)
          return null
        }
      }
    }

    public sealed interface FastingStatus : FhirChoice {
      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asDuration(): Duration? = this as? Duration

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        FastingStatus

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : FastingStatus

      public companion object {
        internal fun from(
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          durationValue: dev.ohs.fhir.model.Duration?,
        ): FastingStatus? {
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (durationValue != null) return Duration(durationValue)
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

      /** Person who collected the specimen. */
      public var collector: Reference.Builder? = null

      /** Time when specimen was collected from subject - the physiologically relevant time. */
      public var collected: Collected? = null

      /** The span of time over which the collection of a specimen occurred. */
      public var duration: Duration.Builder? = null

      /**
       * The quantity of specimen collected; for instance the volume of a blood sample, or the
       * physical measurement of an anatomic pathology sample.
       */
      public var quantity: Quantity.Builder? = null

      /** A coded value specifying the technique that is used to perform the procedure. */
      public var method: CodeableConcept.Builder? = null

      /** A coded value specifying the device that is used to perform the procedure. */
      public var device: CodeableReference.Builder? = null

      /**
       * The procedure event during which the specimen was collected (e.g. the surgery leading to
       * the collection of a pathology sample).
       */
      public var procedure: Reference.Builder? = null

      /**
       * Anatomical location from which the specimen was collected (if subject is a patient). This
       * is the target site. This element is not used for environmental specimens.
       *
       * Reasons for using a BodyStructure reference include: 1.) Need to identify a specific site
       * instance (e.g. a specific mole), 2.) a single pre-coordinated coded concept for the body
       * structure does not exist, 3.) a desire to represent the body structure using multiple
       * attributes (e.g. modifiers).
       */
      public var bodyStructure: MutableList<CodeableReference.Builder> = mutableListOf()

      /**
       * Abstinence or reduction from some or all food, drink, or both, for a period of time prior
       * to sample collection.
       *
       * Representing fasting status using this element is preferred to representing it with an
       * observation using a 'pre-coordinated code' such as LOINC 2005-7 (Calcium [Moles/​time] in 2
       * hour Urine --12 hours fasting), or using a component observation ` such as
       * `Observation.component code` = LOINC 49541-6 (Fasting status - Reported).
       */
      public var fastingStatus: FastingStatus? = null

      override fun build(): Collection =
        Collection(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          collector = collector?.build(),
          collected = collected,
          duration = duration?.build(),
          quantity = quantity?.build(),
          method = method?.build(),
          device = device?.build(),
          procedure = procedure?.build(),
          bodyStructure = bodyStructure.buildList(),
          fastingStatus = fastingStatus,
        )
    }
  }

  /** Details concerning processing and processing steps for the specimen. */
  @Serializable(with = SpecimenProcessingSerializer::class)
  public data class Processing(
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
    /** Textual description of procedure. */
    public val description: String? = null,
    /** A coded value specifying the method used to process the specimen. */
    public val method: CodeableConcept? = null,
    /** The performer of the processing of the specimen. */
    public val performer: Reference? = null,
    /** The device used in the processing of the specimen. */
    public val device: CodeableReference? = null,
    /**
     * Material used in the processing step (typically an additive added to a container device, such
     * as a preservative or anticoagulant).
     */
    public val additive: List<Additive> = listOf(),
    /**
     * A record of the time or period when the specimen processing occurred. For example the time of
     * sample fixation or the period of time the sample was in formalin.
     */
    public val time: Time? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.description = description?.toBuilder()
      builder.method = method?.toBuilder()
      builder.performer = performer?.toBuilder()
      builder.device = device?.toBuilder()
      builder.additive = additive.toBuilderList()
      builder.time = time
      return builder
    }

    /**
     * Material used in the processing step (typically an additive added to a container device, such
     * as a preservative or anticoagulant).
     */
    @Serializable(with = SpecimenProcessingAdditiveSerializer::class)
    public data class Additive(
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
       * The type of the substance used in the processing step. This is represented as a concept
       * from a code system or described in a Substance or SubstanceDefinition resource.
       */
      public val type: CodeableReference,
      /**
       * The quantity of the additive substance in the container; may be volume, dimensions, or
       * other appropriate measurements, depending on the container and additive substance type.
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
         * The type of the substance used in the processing step. This is represented as a concept
         * from a code system or described in a Substance or SubstanceDefinition resource.
         */
        public var type: CodeableReference.Builder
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

    public sealed interface Time : FhirChoice {
      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asPeriod(): Period? = this as? Period

      public fun asDuration(): Duration? = this as? Duration

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : Time

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Time

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : Time

      public companion object {
        internal fun from(
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          periodValue: dev.ohs.fhir.model.Period?,
          durationValue: dev.ohs.fhir.model.Duration?,
        ): Time? {
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (periodValue != null) return Period(periodValue)
          if (durationValue != null) return Duration(durationValue)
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

      /** Textual description of procedure. */
      public var description: String.Builder? = null

      /** A coded value specifying the method used to process the specimen. */
      public var method: CodeableConcept.Builder? = null

      /** The performer of the processing of the specimen. */
      public var performer: Reference.Builder? = null

      /** The device used in the processing of the specimen. */
      public var device: CodeableReference.Builder? = null

      /**
       * Material used in the processing step (typically an additive added to a container device,
       * such as a preservative or anticoagulant).
       */
      public var additive: MutableList<Additive.Builder> = mutableListOf()

      /**
       * A record of the time or period when the specimen processing occurred. For example the time
       * of sample fixation or the period of time the sample was in formalin.
       */
      public var time: Time? = null

      override fun build(): Processing =
        Processing(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          description = description?.build(),
          method = method?.build(),
          performer = performer?.build(),
          device = device?.build(),
          additive = additive.buildList(),
          time = time,
        )
    }
  }

  /**
   * The container holding the specimen. The recursive nature of containers; i.e. blood in tube in
   * tray in rack is not addressed here.
   */
  @Serializable(with = SpecimenContainerSerializer::class)
  public data class Container(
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
     * The device resource for the container holding the specimen. If the container is in a holder
     * then the referenced device will point to a parent device.
     */
    public val device: CodeableReference,
    /**
     * The quantity of specimen in the container; may be volume, dimensions, or other appropriate
     * measurements, depending on the specimen type.
     */
    public val specimenQuantity: Quantity? = null,
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder(device.toBuilder())
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.specimenQuantity = specimenQuantity?.toBuilder()
      return builder
    }

    public class Builder(
      /**
       * The device resource for the container holding the specimen. If the container is in a holder
       * then the referenced device will point to a parent device.
       */
      public var device: CodeableReference.Builder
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
       * The quantity of specimen in the container; may be volume, dimensions, or other appropriate
       * measurements, depending on the specimen type.
       */
      public var specimenQuantity: Quantity.Builder? = null

      override fun build(): Container =
        Container(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          device = device.build(),
          specimenQuantity = specimenQuantity?.build(),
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
     * Identifiers used for specimen identification. These could include but are not limited to
     * identifiers generated upon collection, accessioning, or other reasons for labeling a
     * specimen.
     *
     * These are business identifiers, not Specimen.id - the resource identifier. More information
     * in this (see [discussion](resource.html#identifiers)). For accession identifiers, the
     * Accession Identifier code, ACSN, should be used in the Identifier.type.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The availability of the specimen.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid.
     */
    public var status: Enumeration<SpecimenStatus>? = null

    /**
     * The kind of material that forms the specimen.
     *
     * The type can change the way that a specimen is handled and drives what kind of analyses can
     * properly be performed on the specimen. It is frequently used in diagnostic work flow decision
     * making systems.
     */
    public var type: CodeableConcept.Builder? = null

    /**
     * The subject of record that the specimen is associated with. This subject may be a patient,
     * group, location, device, or another entity. If the specimen is collected from an entity
     * different from the subject of record (Specimen.subject), that entity should be recorded using
     * Specimen.focus. For example, a specimen may be collected from an animal for the purpose of
     * providing care to a person rather than the animal itself.
     *
     * If a specimen is from a BiologicallyDerivedProduct, it must be conveyed as the 'focus' (with
     * patient as the subject) if the referenced record identifies a source patient.
     *
     * Group must only appear as a subject if it is an appropriate 'record target' for the system.
     * This will be true for animal herds and for families in certain types of systems. If the
     * record is for a specific patient, then the group must be conveyed as the 'focus' with the
     * patient as the subject.
     */
    public var subject: Reference.Builder? = null

    /**
     * The entity from which the specimen is collected when it is not the subject of record,
     * representing something or someone associated with the subject, such as an animal, donor,
     * fetus, implanted device, or environmental source. For example, a fetus specimen in a mother's
     * record.
     *
     * Typically, a specimen is collected from the subject of record. The focus element is used when
     * the specimen is collected from an entity that is associated with, but not identical to, the
     * subject of record.
     *
     * This element is not intended to represent anatomical sites or body structures; use the
     * appropriate specimen collection elements for that purpose.
     */
    public var focus: Reference.Builder? = null

    /** Time when specimen is received by the testing laboratory for processing or testing. */
    public var receivedTime: DateTime.Builder? = null

    /**
     * Reference to the parent (source) specimen which is used when the specimen was either derived
     * from or a component of another specimen.
     *
     * The parent specimen could be the source from which the current specimen is derived by some
     * processing step (e.g. an aliquot or isolate or extracted nucleic acids from clinical samples)
     * or one of many specimens that were combined to create a pooled sample.
     */
    public var parent: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Details concerning a service request that required a specimen to be collected.
     *
     * The request may be explicit or implied such with a ServiceRequest that requires a blood draw.
     */
    public var request: MutableList<Reference.Builder> = mutableListOf()

    /** This element signifies if the specimen is part of a group or pooled. */
    public var combined: Enumeration<SpecimenCombined>? = null

    /** The role or reason for the specimen in the testing workflow. */
    public var role: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * A physical feature or landmark on a specimen, highlighted for context by the collector of the
     * specimen (e.g. surgeon), that identifies the type of feature as well as its meaning (e.g. the
     * red ink indicating the resection margin of the right lobe of the excised prostate tissue or
     * wire loop at radiologically suspected tumor location).
     */
    public var feature: MutableList<Feature.Builder> = mutableListOf()

    /** Details concerning the specimen collection. */
    public var collection: Collection.Builder? = null

    /** Details concerning processing and processing steps for the specimen. */
    public var processing: MutableList<Processing.Builder> = mutableListOf()

    /**
     * The container holding the specimen. The recursive nature of containers; i.e. blood in tube in
     * tray in rack is not addressed here.
     */
    public var container: MutableList<Container.Builder> = mutableListOf()

    /**
     * A mode or state of being that describes the nature of the specimen.
     *
     * Specimen condition is an observation made about the specimen. It's a point-in-time
     * assessment. It can be used to assess its quality or appropriateness for a specific test.
     */
    public var condition: MutableList<CodeableConcept.Builder> = mutableListOf()

    /**
     * To communicate any details or issues about the specimen or during the specimen collection.
     * (for example: broken vial, sent with patient, frozen).
     */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    override fun build(): Specimen =
      Specimen(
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
        type = type?.build(),
        subject = subject?.build(),
        focus = focus?.build(),
        receivedTime = receivedTime?.build(),
        parent = parent.buildList(),
        request = request.buildList(),
        combined = combined,
        role = role.buildList(),
        feature = feature.buildList(),
        collection = collection?.build(),
        processing = processing.buildList(),
        container = container.buildList(),
        condition = condition.buildList(),
        note = note.buildList(),
      )
  }
}
