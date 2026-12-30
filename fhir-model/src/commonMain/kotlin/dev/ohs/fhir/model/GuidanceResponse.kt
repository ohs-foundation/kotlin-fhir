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

import dev.ohs.fhir.model.serializers.GuidanceResponseSerializer
import dev.ohs.fhir.model.terminologies.GuidanceResponseStatus
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A guidance response is the formal response to a guidance request, including any output parameters
 * returned by the evaluation, as well as the description of any proposed actions to be taken.
 */
@Serializable(with = GuidanceResponseSerializer::class)
@SerialName("GuidanceResponse")
public data class GuidanceResponse(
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
   * The identifier of the request associated with this response. If an identifier was given as part
   * of the request, it will be reproduced here to enable the requester to more easily identify the
   * response in a multi-request scenario.
   */
  public val requestIdentifier: Identifier? = null,
  /**
   * Business identifiers assigned to this guidance response by the performer and/or other systems.
   * These identifiers remain constant as the resource is updated and propagates from server to
   * server.
   *
   * Note: This is a business identifier, not a resource identifier (see
   * [discussion](resource.html#identifiers)). It is best practice for the identifier to only appear
   * on a single resource instance, however business practices may occasionally dictate that
   * multiple resource instances with the same identifier can exist - possibly even with different
   * resource types. For example, multiple Patient and a Person resource instance might share the
   * same social insurance number.
   */
  public val identifier: List<Identifier> = listOf(),
  /** An identifier, CodeableConcept or canonical reference to the guidance that was requested. */
  public val module: Module,
  /**
   * Descriptive topics related to the guidance. Topics provide a high-level categorization of the
   * guidance that can be useful for filtering and searching.
   *
   * When the guidance response was produced by an artifact that has a topic element, the topics
   * from the artifact may be added to the guidance response as appropriate.
   */
  public val topic: List<CodeableConcept> = listOf(),
  /**
   * The status of the response. If the evaluation is completed successfully, the status will
   * indicate success. However, in order to complete the evaluation, the engine may require more
   * information. In this case, the status will be data-required, and the response will contain a
   * description of the additional required information. If the evaluation completed successfully,
   * but the engine determines that a potentially more accurate response could be provided if more
   * data was available, the status will be data-requested, and the response will contain a
   * description of the additional requested information.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid. Note that as an event resource, the entered-in-error status is used to
   * provide a way for systems to mark incorrectly entered information without removing the record.
   * In addition, the status of a GuidanceResponse reflects the ability of the delivering system to
   * produce the guidance (i.e. the output of the rule engine or AI), not the ability to deliver or
   * display that guidance, nor of the acceptance of that guidance by the user.
   */
  public val status: Enumeration<GuidanceResponseStatus>,
  /** The individual or set of individuals the action is being or was performed on. */
  public val subject: Reference? = null,
  /**
   * The Encounter during which this guidance response was created or to which the creation of this
   * record is tightly associated.
   *
   * This will typically be the encounter the guidance response was created during, but some
   * guidance responses may be initiated prior to or after the official completion of an encounter
   * but still be tied to the context of the encounter (e.g. pre-admission lab tests).
   */
  public val encounter: Reference? = null,
  /** Indicates when the guidance response was processed. */
  public val occurrenceDateTime: DateTime? = null,
  /** Provides a reference to the device that performed the guidance. */
  public val performer: Reference? = null,
  /** The principal physical location where the guidance response was performed. */
  public val location: Reference? = null,
  /**
   * Describes the reason for the guidance response in coded or textual form, or Indicates the
   * reason the request was initiated. This is typically provided as a parameter to the evaluation
   * and echoed by the service, although for some use cases, such as subscription- or event-based
   * scenarios, it may provide an indication of the cause for the response.
   *
   * Although this reference can be used to point to any resource, it is typically expected to refer
   * to subject-specific data appropriate to the subject of the guidance. For example, patient-based
   * decision support would be expected to reference patient-level data. In addition,
   * implementations should provide as much detail as possible by using the
   * [Target element](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-targetElement.html)
   * and
   * [Target path](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-targetPath.html)
   * extensions to indicate the specific elements relevant to providing the reason for the guidance.
   */
  public val reason: List<CodeableReference> = listOf(),
  /** Provides a mechanism to communicate additional information about the response. */
  public val note: List<Annotation> = listOf(),
  /**
   * Messages resulting from the evaluation of the artifact or artifacts. As part of evaluating the
   * request, the engine may produce informational or warning messages. These messages will be
   * provided by this element.
   *
   * Note that the element is multiple cardinality to allow for the possibility of responses from
   * multiple steps in the processing to be provided directly, rather than having to collapse them
   * into a single OperationOutcome.
   */
  public val evaluationMessage: List<Reference> = listOf(),
  /**
   * The parameters that were provided as input to the operation that provided the guidance
   * response. This is typically a reference to a contained Parameters resource.
   */
  public val inputParameters: Reference? = null,
  /**
   * The output parameters of the evaluation, if any. Many modules will result in the return of
   * specific resources such as procedure or communication requests that are returned as part of the
   * operation result. However, modules may define specific outputs that would be returned as the
   * result of the evaluation, and these would be returned in this element.
   */
  public val outputParameters: Reference? = null,
  /** An indicator of the urgency or importance of the guidance response. */
  public val indicator: CodeableConcept? = null,
  /** The actions, if any, produced by the evaluation of the artifact. */
  public val result: List<Reference> = listOf(),
  /**
   * If the evaluation could not be completed due to lack of information, or additional information
   * would potentially result in a more accurate response, this element will a description of the
   * data required in order to proceed with the evaluation. A subsequent request to the service
   * should include this data.
   */
  public val dataRequirement: List<DataRequirement> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        module,
        status,
      )
    builder.id = id
    builder.meta = meta?.toBuilder()
    builder.implicitRules = implicitRules?.toBuilder()
    builder.language = language?.toBuilder()
    builder.text = text?.toBuilder()
    builder.contained = contained.toBuilderList()
    builder.extension = extension.toBuilderList()
    builder.modifierExtension = modifierExtension.toBuilderList()
    builder.requestIdentifier = requestIdentifier?.toBuilder()
    builder.identifier = identifier.toBuilderList()
    builder.topic = topic.toBuilderList()
    builder.subject = subject?.toBuilder()
    builder.encounter = encounter?.toBuilder()
    builder.occurrenceDateTime = occurrenceDateTime?.toBuilder()
    builder.performer = performer?.toBuilder()
    builder.location = location?.toBuilder()
    builder.reason = reason.toBuilderList()
    builder.note = note.toBuilderList()
    builder.evaluationMessage = evaluationMessage.toBuilderList()
    builder.inputParameters = inputParameters?.toBuilder()
    builder.outputParameters = outputParameters?.toBuilder()
    builder.indicator = indicator?.toBuilder()
    builder.result = result.toBuilderList()
    builder.dataRequirement = dataRequirement.toBuilderList()
    return builder
  }

  public sealed interface Module : FhirChoice {
    public fun asUri(): Uri? = this as? Uri

    public fun asCanonical(): Canonical? = this as? Canonical

    public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

    public data class Uri(override val `value`: dev.ohs.fhir.model.Uri) : Module

    public data class Canonical(override val `value`: dev.ohs.fhir.model.Canonical) : Module

    public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
      Module

    public companion object {
      internal fun from(
        uriValue: dev.ohs.fhir.model.Uri?,
        canonicalValue: dev.ohs.fhir.model.Canonical?,
        codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
      ): Module? {
        if (uriValue != null) return Uri(uriValue)
        if (canonicalValue != null) return Canonical(canonicalValue)
        if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
        return null
      }
    }
  }

  public class Builder(
    /** An identifier, CodeableConcept or canonical reference to the guidance that was requested. */
    public var module: Module,
    /**
     * The status of the response. If the evaluation is completed successfully, the status will
     * indicate success. However, in order to complete the evaluation, the engine may require more
     * information. In this case, the status will be data-required, and the response will contain a
     * description of the additional required information. If the evaluation completed successfully,
     * but the engine determines that a potentially more accurate response could be provided if more
     * data was available, the status will be data-requested, and the response will contain a
     * description of the additional requested information.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid. Note that as an event resource, the entered-in-error status
     * is used to provide a way for systems to mark incorrectly entered information without removing
     * the record. In addition, the status of a GuidanceResponse reflects the ability of the
     * delivering system to produce the guidance (i.e. the output of the rule engine or AI), not the
     * ability to deliver or display that guidance, nor of the acceptance of that guidance by the
     * user.
     */
    public var status: Enumeration<GuidanceResponseStatus>,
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
     * The identifier of the request associated with this response. If an identifier was given as
     * part of the request, it will be reproduced here to enable the requester to more easily
     * identify the response in a multi-request scenario.
     */
    public var requestIdentifier: Identifier.Builder? = null

    /**
     * Business identifiers assigned to this guidance response by the performer and/or other
     * systems. These identifiers remain constant as the resource is updated and propagates from
     * server to server.
     *
     * Note: This is a business identifier, not a resource identifier (see
     * [discussion](resource.html#identifiers)). It is best practice for the identifier to only
     * appear on a single resource instance, however business practices may occasionally dictate
     * that multiple resource instances with the same identifier can exist - possibly even with
     * different resource types. For example, multiple Patient and a Person resource instance might
     * share the same social insurance number.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * Descriptive topics related to the guidance. Topics provide a high-level categorization of the
     * guidance that can be useful for filtering and searching.
     *
     * When the guidance response was produced by an artifact that has a topic element, the topics
     * from the artifact may be added to the guidance response as appropriate.
     */
    public var topic: MutableList<CodeableConcept.Builder> = mutableListOf()

    /** The individual or set of individuals the action is being or was performed on. */
    public var subject: Reference.Builder? = null

    /**
     * The Encounter during which this guidance response was created or to which the creation of
     * this record is tightly associated.
     *
     * This will typically be the encounter the guidance response was created during, but some
     * guidance responses may be initiated prior to or after the official completion of an encounter
     * but still be tied to the context of the encounter (e.g. pre-admission lab tests).
     */
    public var encounter: Reference.Builder? = null

    /** Indicates when the guidance response was processed. */
    public var occurrenceDateTime: DateTime.Builder? = null

    /** Provides a reference to the device that performed the guidance. */
    public var performer: Reference.Builder? = null

    /** The principal physical location where the guidance response was performed. */
    public var location: Reference.Builder? = null

    /**
     * Describes the reason for the guidance response in coded or textual form, or Indicates the
     * reason the request was initiated. This is typically provided as a parameter to the evaluation
     * and echoed by the service, although for some use cases, such as subscription- or event-based
     * scenarios, it may provide an indication of the cause for the response.
     *
     * Although this reference can be used to point to any resource, it is typically expected to
     * refer to subject-specific data appropriate to the subject of the guidance. For example,
     * patient-based decision support would be expected to reference patient-level data. In
     * addition, implementations should provide as much detail as possible by using the
     * [Target element](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-targetElement.html)
     * and
     * [Target path](https://build.fhir.org/ig/HL7/fhir-extensions/StructureDefinition-targetPath.html)
     * extensions to indicate the specific elements relevant to providing the reason for the
     * guidance.
     */
    public var reason: MutableList<CodeableReference.Builder> = mutableListOf()

    /** Provides a mechanism to communicate additional information about the response. */
    public var note: MutableList<Annotation.Builder> = mutableListOf()

    /**
     * Messages resulting from the evaluation of the artifact or artifacts. As part of evaluating
     * the request, the engine may produce informational or warning messages. These messages will be
     * provided by this element.
     *
     * Note that the element is multiple cardinality to allow for the possibility of responses from
     * multiple steps in the processing to be provided directly, rather than having to collapse them
     * into a single OperationOutcome.
     */
    public var evaluationMessage: MutableList<Reference.Builder> = mutableListOf()

    /**
     * The parameters that were provided as input to the operation that provided the guidance
     * response. This is typically a reference to a contained Parameters resource.
     */
    public var inputParameters: Reference.Builder? = null

    /**
     * The output parameters of the evaluation, if any. Many modules will result in the return of
     * specific resources such as procedure or communication requests that are returned as part of
     * the operation result. However, modules may define specific outputs that would be returned as
     * the result of the evaluation, and these would be returned in this element.
     */
    public var outputParameters: Reference.Builder? = null

    /** An indicator of the urgency or importance of the guidance response. */
    public var indicator: CodeableConcept.Builder? = null

    /** The actions, if any, produced by the evaluation of the artifact. */
    public var result: MutableList<Reference.Builder> = mutableListOf()

    /**
     * If the evaluation could not be completed due to lack of information, or additional
     * information would potentially result in a more accurate response, this element will a
     * description of the data required in order to proceed with the evaluation. A subsequent
     * request to the service should include this data.
     */
    public var dataRequirement: MutableList<DataRequirement.Builder> = mutableListOf()

    override fun build(): GuidanceResponse =
      GuidanceResponse(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        requestIdentifier = requestIdentifier?.build(),
        identifier = identifier.buildList(),
        module = module,
        topic = topic.buildList(),
        status = status,
        subject = subject?.build(),
        encounter = encounter?.build(),
        occurrenceDateTime = occurrenceDateTime?.build(),
        performer = performer?.build(),
        location = location?.build(),
        reason = reason.buildList(),
        note = note.buildList(),
        evaluationMessage = evaluationMessage.buildList(),
        inputParameters = inputParameters?.build(),
        outputParameters = outputParameters?.build(),
        indicator = indicator?.build(),
        result = result.buildList(),
        dataRequirement = dataRequirement.buildList(),
      )
  }
}
