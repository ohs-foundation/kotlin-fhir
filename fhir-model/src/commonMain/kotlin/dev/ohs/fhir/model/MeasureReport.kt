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

import dev.ohs.fhir.model.serializers.MeasureReportGroupPopulationSerializer
import dev.ohs.fhir.model.serializers.MeasureReportGroupSerializer
import dev.ohs.fhir.model.serializers.MeasureReportGroupStratifierSerializer
import dev.ohs.fhir.model.serializers.MeasureReportGroupStratifierStratumComponentSerializer
import dev.ohs.fhir.model.serializers.MeasureReportGroupStratifierStratumPopulationSerializer
import dev.ohs.fhir.model.serializers.MeasureReportGroupStratifierStratumSerializer
import dev.ohs.fhir.model.serializers.MeasureReportSerializer
import dev.ohs.fhir.model.terminologies.MeasureReportStatus
import dev.ohs.fhir.model.terminologies.MeasureReportType
import dev.ohs.fhir.model.terminologies.SubmitDataUpdateType
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The MeasureReport resource contains the results of the calculation of a measure; and optionally a
 * reference to the resources involved in that calculation.
 */
@Serializable(with = MeasureReportSerializer::class)
@SerialName("MeasureReport")
public data class MeasureReport(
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
   * A formal identifier that is used to identify this MeasureReport when it is represented in other
   * formats or referenced in a specification, model, design or an instance.
   */
  public val identifier: List<Identifier> = listOf(),
  /**
   * The category of measure report instance this is such as Data Exchange for Quality Measures
   * (DEQM), Risk Adjustment, or Value-Based Performance.
   */
  public val category: CodeableConcept? = null,
  /**
   * A reference to an OperationOutcome that contains any information, warning, and/or error
   * messages that were generated while processing an operation such as $evaluate.
   *
   * Operation processing often generates information, warning, or error messages that don't
   * necessarily stop processing (so would not result in an OperationOutcome as the overall result
   * of the operation) but still need to be communicated as part of the result. This element allows
   * for these messages to be included as a reference to an OperationOutcome resource (typically
   * included as a contained resource in the result of the operation).
   */
  public val messages: Reference? = null,
  /**
   * The MeasureReport status. No data will be available until the MeasureReport status is complete.
   * Pending means the report is in progress and in the future should lead to a complete report or
   * an error report. Systems that do not know the status of the measure report should use a status
   * of "error" and a message that explains that the status is unknown.
   *
   * This element is labeled as a modifier because the status contains codes that mark the resource
   * as not currently valid.
   */
  public val status: Enumeration<MeasureReportStatus>,
  /**
   * The type of measure report. This may be an individual report, which provides the score for the
   * measure for an individual member of the population; a subject-listing, which returns the list
   * of members that meet the various criteria in the measure; a summary report, which returns a
   * population count for each of the criteria in the measure; or a data-collection, which enables
   * the MeasureReport to be used to exchange the data-of-interest for a quality measure. The code
   * "other" should be used if the report type is known, but it is not one of the enumerated report
   * types. When "other" is used, an extension SHOULD be added to provide information on the type of
   * measure report. The code "other" SHOULD NOT be used if the report type is unknown or undefined.
   *
   * Data-exchange reports are used only to communicate data-of-interest for a measure. They do not
   * necessarily include all the data for a particular subject or population, but they may.
   */
  public val type: Enumeration<MeasureReportType>? = null,
  /**
   * Indicates whether the data submitted in a data-exchange report represents a snapshot or
   * incremental update. A snapshot update replaces all previously submitted data for the receiver,
   * whereas an incremental update represents only updated and/or changed data and should be applied
   * as a differential update to the existing submitted data for the receiver.
   *
   * This element only applies to Data-collection reports used to communicate the data-of-interest
   * for a measure
   */
  public val dataUpdateType: Enumeration<SubmitDataUpdateType>? = null,
  /** A reference to the Measure that was calculated to produce this report. */
  public val measure: Canonical? = null,
  /** Optional subject identifying the individual or individuals the report is for. */
  public val subject: Reference? = null,
  /** The date this measure report was generated. */
  public val date: DateTime? = null,
  /** The individual or organization that is reporting the data. */
  public val reporter: Reference? = null,
  /**
   * A reference to the vendor who queried the data, calculated results and/or generated the report.
   * The ‘reporting vendor’ is intended to represent the submitting entity when it is not the same
   * as the reporting entity. This extension is used when the Receiver is interested in getting
   * vendor information in the report.
   */
  public val reportingVendor: Reference? = null,
  /** A reference to the location for which the data is being reported. */
  public val location: List<Reference> = listOf(),
  /** The reporting period for which the report was calculated. */
  public val period: Period,
  /**
   * A reference to a Parameters resource (typically represented using a contained resource) that
   * represents any input parameters that were provided to the operation that generated the report.
   * If the input parameter includes stratifiers, then the MeasureReport SHALL include the input
   * parameters.
   *
   * Whenever an operation returns a MeasureReport, the IN parameters from that operation can be
   * returned to the caller of the operation using MeasureReport.inputParameters. Operations include
   * but are not limited to $evaluate-measure, $care-gaps, $data-requirements, and $collect-data.
   * The inputParameters can also be used in a MeasureReport used to define a test case (i.e., not
   * as a result of an operation).
   */
  public val inputParameters: Reference? = null,
  /**
   * The results of the calculation, one for each population group in the measure. A MeasureReport
   * SHALL have a group element corresponding to each group element defined in the Measure being
   * reported.
   */
  public val group: List<Group> = listOf(),
  /**
   * A reference to a Resource that represents additional information collected for the report. If
   * the value of the supplemental data is not a Resource (i.e. evaluating the supplementalData
   * expression for this case in the measure results in a value that is not a FHIR Resource), it is
   * reported as a reference to a contained Observation resource.
   *
   * For individual measure reports, the supplementalData elements represent the direct result of
   * evaluating the supplementalData expression for the subject of the report. For summary reports,
   * supplementalData is reported as references to contained Observation resources that represent
   * the number of times each value appeared as a supplementalData result for members of the
   * population.
   */
  public val supplementalData: List<Reference> = listOf(),
  /**
   * Evaluated resources are used to capture what data was involved in the calculation of a measure.
   * This usage is only allowed for individual reports to ensure that the size of the MeasureReport
   * resource is bounded.
   *
   * Evaluated resources are only reported for individual reports.
   */
  public val evaluatedResource: List<Reference> = listOf(),
) : DomainResource() {
  override fun toBuilder(): Builder {
    val builder =
      Builder(
        status,
        period.toBuilder(),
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
    builder.category = category?.toBuilder()
    builder.messages = messages?.toBuilder()
    builder.type = type
    builder.dataUpdateType = dataUpdateType
    builder.measure = measure?.toBuilder()
    builder.subject = subject?.toBuilder()
    builder.date = date?.toBuilder()
    builder.reporter = reporter?.toBuilder()
    builder.reportingVendor = reportingVendor?.toBuilder()
    builder.location = location.toBuilderList()
    builder.inputParameters = inputParameters?.toBuilder()
    builder.group = group.toBuilderList()
    builder.supplementalData = supplementalData.toBuilderList()
    builder.evaluatedResource = evaluatedResource.toBuilderList()
    return builder
  }

  /**
   * The results of the calculation, one for each population group in the measure. A MeasureReport
   * SHALL have a group element corresponding to each group element defined in the Measure being
   * reported.
   */
  @Serializable(with = MeasureReportGroupSerializer::class)
  public data class Group(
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
     * The group from the Measure that corresponds to this group in the MeasureReport resource. This
     * element SHALL be populated based on the corresponding element in the Measure being reported.
     *
     * Note that in previous versions of FHIR, the id element was used to determine corresponding
     * groups between Measure and MeasureReport. Systems MAY support this for
     * backwards-compatibility.
     */
    public val linkId: String? = null,
    /** Indicates the title for of the group. */
    public val title: String? = null,
    /** The date the Measure Report was calculated. */
    public val calculatedDate: DateTime? = null,
    /**
     * The meaning of the population group as defined in the measure definition. This element SHALL
     * be populated with at least the codings in the code of the corresponding group in the Measure
     * being reported.
     */
    public val code: CodeableConcept? = null,
    /**
     * The human readable description of this population group. This element SHOULD be populated
     * based on the description of the corresponding group in the Measure being reported.
     */
    public val description: Markdown? = null,
    /**
     * Indicates whether the measure is used to examine a process, an outcome over time, a
     * patient-reported outcome, or a structure measure such as utilization.
     */
    public val type: CodeableConcept? = null,
    /** Optional subject identifying the individual or individuals the report is for. */
    public val subject: Reference? = null,
    /**
     * Indicates how the calculation is performed for the measure, including proportion, ratio,
     * continuous-variable, and cohort. The value set is extensible, allowing additional measure
     * scoring types to be represented. It is expected to be the same as the scoring element on the
     * referenced Measure.
     */
    public val scoring: CodeableConcept? = null,
    /**
     * If this is a composite measure, the scoring method used to combine the component measures to
     * determine the composite score.
     */
    public val compositeScoring: CodeableConcept? = null,
    /**
     * Whether improvement in the measure is noted by an increase or decrease in the measure score.
     * Exercise caution when using any values besides increase or decrease for improvementNotation.
     *
     * This element is typically defined by the measure, but reproduced here to ensure the measure
     * score can be interpreted. The element is labeled as a modifier because it changes the
     * interpretation of the reported measure score. Note also that a MeasureReport instance
     * includes the improvementNotation as defined by the Measure being reported. It is duplicated
     * in the MeasureReport because it is a critical aspect of interpreting the measure score but it
     * is not intended to reflect whether the measure report is an increase or decrease. It helps
     * interpret if the measure score is an increase or decrease, I.e., moving in the direction of
     * the desired outcome. This element SHALL be populated based on the improvementNotation element
     * of the corresponding group in the Measure being reported.
     */
    public val improvementNotation: CodeableConcept? = null,
    /**
     * Narrative text to explain the improvement notation and how to interpret it.
     *
     * This element allows explanation to the improvementNotation be provided. In some cases,
     * additional guidance is required to clearly communicate measure intent around improvement
     * notation. For example, a measure looking at Ceasarean-section births may have an improvement
     * notation of “decrease”, but it is critical to be able to communicate that a measure score of
     * 0 is not the intent.
     */
    public val improvementNotationGuidance: Markdown? = null,
    /**
     * The populations that make up the population group, one for each type of population
     * appropriate for the measure. Each group in the MeasureReport SHALL have populations as
     * defined in the corresponding group of the Measure being reported.
     */
    public val population: List<Population> = listOf(),
    /**
     * The measure score for this population group, calculated as appropriate for the measure type
     * and scoring method, and based on the contents of the populations defined in the group.
     */
    public val measureScore: MeasureScore? = null,
    /**
     * The stratification results for this measure group, calculated as defined by the stratifier
     * element of the measure being reported. Each group in the MeasureReport SHALL have stratifiers
     * as defined in the corresponding group of the Measure being reported.
     */
    public val stratifier: List<Stratifier> = listOf(),
  ) : BackboneElement(), FhirBuildable {
    override fun toBuilder(): Builder {
      val builder = Builder()
      builder.id = id
      builder.extension = extension.toBuilderList()
      builder.modifierExtension = modifierExtension.toBuilderList()
      builder.linkId = linkId?.toBuilder()
      builder.title = title?.toBuilder()
      builder.calculatedDate = calculatedDate?.toBuilder()
      builder.code = code?.toBuilder()
      builder.description = description?.toBuilder()
      builder.type = type?.toBuilder()
      builder.subject = subject?.toBuilder()
      builder.scoring = scoring?.toBuilder()
      builder.compositeScoring = compositeScoring?.toBuilder()
      builder.improvementNotation = improvementNotation?.toBuilder()
      builder.improvementNotationGuidance = improvementNotationGuidance?.toBuilder()
      builder.population = population.toBuilderList()
      builder.measureScore = measureScore
      builder.stratifier = stratifier.toBuilderList()
      return builder
    }

    /**
     * The populations that make up the population group, one for each type of population
     * appropriate for the measure. Each group in the MeasureReport SHALL have populations as
     * defined in the corresponding group of the Measure being reported.
     */
    @Serializable(with = MeasureReportGroupPopulationSerializer::class)
    public data class Population(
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
       * The population from the Measure that corresponds to this population in the MeasureReport
       * resource. This element SHALL be populated based on the corresponding element in the Measure
       * being reported.
       *
       * Note that in previous versions of FHIR, the id element was used to determine corresponding
       * populations between Measure and MeasureReport. Systems MAY support this for
       * backwards-compatibility.
       */
      public val linkId: String? = null,
      /** Indicates the title for of the group's population. */
      public val title: String? = null,
      /**
       * The type of the population. This element SHALL be populated with at least the codings in
       * the code element of the corresponding population in the Measure group being reported.
       */
      public val code: CodeableConcept? = null,
      /**
       * The human readable description of this population criteria. This element SHOULD be
       * populated based on the description element of the corresponding population in the Measure
       * group being reported.
       */
      public val description: Markdown? = null,
      /** The number of members of the population. */
      public val count: Integer? = null,
      /**
       * The number of members of the population, specified as a quantity to support identifying
       * units, as well as to support some composite measure calculation use cases where the
       * resulting count of the population is a decimal value.
       */
      public val countQuantity: Quantity? = null,
      /**
       * This element refers to a List of individual level MeasureReport resources, one for each
       * subject in this population.
       */
      public val subjectResults: Reference? = null,
      /**
       * A reference to an individual level MeasureReport resource for a member of the population.
       *
       * This element SHALL NOT be used with subjectResults. Either systems provide results as a
       * List of MeasureReport, or as references to individual MeasureReports. Note that using this
       * element introduces a constraint on the size of the subject-list MeasureReport;
       * implementations would be free to return a TOO-COSTLY response if a request is made for a
       * subject-list report with too many subjects.
       */
      public val subjectReport: List<Reference> = listOf(),
      /**
       * Optional Group identifying the individuals that make up the population.
       *
       * Note that this element can only be used for summary and subject-list reports where the
       * basis is of the same type as the populations (e.g. a Patient-based measure, rather than an
       * Encounter-based measure). In addition, the referenced Group resource SHALL be an actual (as
       * opposed to a definitional) group.
       */
      public val subjects: Reference? = null,
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.linkId = linkId?.toBuilder()
        builder.title = title?.toBuilder()
        builder.code = code?.toBuilder()
        builder.description = description?.toBuilder()
        builder.count = count?.toBuilder()
        builder.countQuantity = countQuantity?.toBuilder()
        builder.subjectResults = subjectResults?.toBuilder()
        builder.subjectReport = subjectReport.toBuilderList()
        builder.subjects = subjects?.toBuilder()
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
         * The population from the Measure that corresponds to this population in the MeasureReport
         * resource. This element SHALL be populated based on the corresponding element in the
         * Measure being reported.
         *
         * Note that in previous versions of FHIR, the id element was used to determine
         * corresponding populations between Measure and MeasureReport. Systems MAY support this for
         * backwards-compatibility.
         */
        public var linkId: String.Builder? = null

        /** Indicates the title for of the group's population. */
        public var title: String.Builder? = null

        /**
         * The type of the population. This element SHALL be populated with at least the codings in
         * the code element of the corresponding population in the Measure group being reported.
         */
        public var code: CodeableConcept.Builder? = null

        /**
         * The human readable description of this population criteria. This element SHOULD be
         * populated based on the description element of the corresponding population in the Measure
         * group being reported.
         */
        public var description: Markdown.Builder? = null

        /** The number of members of the population. */
        public var count: Integer.Builder? = null

        /**
         * The number of members of the population, specified as a quantity to support identifying
         * units, as well as to support some composite measure calculation use cases where the
         * resulting count of the population is a decimal value.
         */
        public var countQuantity: Quantity.Builder? = null

        /**
         * This element refers to a List of individual level MeasureReport resources, one for each
         * subject in this population.
         */
        public var subjectResults: Reference.Builder? = null

        /**
         * A reference to an individual level MeasureReport resource for a member of the population.
         *
         * This element SHALL NOT be used with subjectResults. Either systems provide results as a
         * List of MeasureReport, or as references to individual MeasureReports. Note that using
         * this element introduces a constraint on the size of the subject-list MeasureReport;
         * implementations would be free to return a TOO-COSTLY response if a request is made for a
         * subject-list report with too many subjects.
         */
        public var subjectReport: MutableList<Reference.Builder> = mutableListOf()

        /**
         * Optional Group identifying the individuals that make up the population.
         *
         * Note that this element can only be used for summary and subject-list reports where the
         * basis is of the same type as the populations (e.g. a Patient-based measure, rather than
         * an Encounter-based measure). In addition, the referenced Group resource SHALL be an
         * actual (as opposed to a definitional) group.
         */
        public var subjects: Reference.Builder? = null

        override fun build(): Population =
          Population(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            linkId = linkId?.build(),
            title = title?.build(),
            code = code?.build(),
            description = description?.build(),
            count = count?.build(),
            countQuantity = countQuantity?.build(),
            subjectResults = subjectResults?.build(),
            subjectReport = subjectReport.buildList(),
            subjects = subjects?.build(),
          )
      }
    }

    /**
     * The stratification results for this measure group, calculated as defined by the stratifier
     * element of the measure being reported. Each group in the MeasureReport SHALL have stratifiers
     * as defined in the corresponding group of the Measure being reported.
     */
    @Serializable(with = MeasureReportGroupStratifierSerializer::class)
    public data class Stratifier(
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
       * The stratifier from the Measure that corresponds to this stratifier in the MeasureReport
       * resource. This element SHALL be populated based on the corresponding element in the Measure
       * being reported.
       *
       * Note that in previous versions of FHIR, the id element was used to determine corresponding
       * stratifiers between Measure and MeasureReport. Systems MAY support this as well as linkId
       * for backwards-compatibility.
       */
      public val linkId: String? = null,
      /** Indicates the title for of the group's stratifier. */
      public val title: String? = null,
      /**
       * The meaning of this stratifier, as defined in the measure definition. This element SHALL be
       * populated with at least the codings in the code element of the corresponding stratifier in
       * the Measure group being reported.
       */
      public val code: CodeableConcept? = null,
      /**
       * The human readable description of this stratifier criteria. This element SHOULD be
       * populated with the description element of the corresponding stratifier in the Measure group
       * being reported.
       */
      public val description: Markdown? = null,
      /**
       * This element contains the results for a single stratum within the stratifier. For example,
       * when stratifying on administrative gender, there will be four strata, one for each possible
       * gender value.
       */
      public val stratum: List<Stratum> = listOf(),
    ) : BackboneElement(), FhirBuildable {
      override fun toBuilder(): Builder {
        val builder = Builder()
        builder.id = id
        builder.extension = extension.toBuilderList()
        builder.modifierExtension = modifierExtension.toBuilderList()
        builder.linkId = linkId?.toBuilder()
        builder.title = title?.toBuilder()
        builder.code = code?.toBuilder()
        builder.description = description?.toBuilder()
        builder.stratum = stratum.toBuilderList()
        return builder
      }

      /**
       * This element contains the results for a single stratum within the stratifier. For example,
       * when stratifying on administrative gender, there will be four strata, one for each possible
       * gender value.
       */
      @Serializable(with = MeasureReportGroupStratifierStratumSerializer::class)
      public data class Stratum(
        /**
         * Unique id for the element within a resource (for internal references). This may be any
         * string value that does not contain spaces.
         */
        override val id: kotlin.String? = null,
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
        override val extension: List<Extension> = listOf(),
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
        override val modifierExtension: List<Extension> = listOf(),
        /**
         * The value for this stratum, expressed as a CodeableConcept. When defining stratifiers on
         * complex values, the value must be rendered such that the value for each stratum within
         * the stratifier is unique.
         *
         * Note that the string choice for stratum values should only be used when the data would
         * not typically be coded; use CodeableConcept for data that would typically be coded, but a
         * code is not known.
         */
        public val `value`: Value? = null,
        /** A stratifier component value. */
        public val component: List<Component> = listOf(),
        /**
         * The populations that make up the stratum, one for each type of population appropriate to
         * the measure. For each stratifier, systems MAY provide population breakdowns in addition
         * to the stratified scores.
         */
        public val population: List<Population> = listOf(),
        /**
         * The measure score for this stratum, calculated as appropriate for the measure type and
         * scoring method, and based on only the members of this stratum.
         */
        public val measureScore: MeasureScore? = null,
      ) : BackboneElement(), FhirBuildable {
        override fun toBuilder(): Builder {
          val builder = Builder()
          builder.id = id
          builder.extension = extension.toBuilderList()
          builder.modifierExtension = modifierExtension.toBuilderList()
          builder.`value` = `value`
          builder.component = component.toBuilderList()
          builder.population = population.toBuilderList()
          builder.measureScore = measureScore
          return builder
        }

        /** A stratifier component value. */
        @Serializable(with = MeasureReportGroupStratifierStratumComponentSerializer::class)
        public data class Component(
          /**
           * Unique id for the element within a resource (for internal references). This may be any
           * string value that does not contain spaces.
           */
          override val id: kotlin.String? = null,
          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element. To make the use of extensions safe and managable, there is a
           * strict set of governance applied to the definition and use of extensions. Though any
           * implementer can define an extension, there is a set of requirements that SHALL be met
           * as part of the definition of the extension.
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          override val extension: List<Extension> = listOf(),
          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element and that modifies the understanding of the element in which
           * it is contained and/or the understanding of the containing element's descendants.
           * Usually modifier elements provide negation or qualification. To make the use of
           * extensions safe and managable, there is a strict set of governance applied to the
           * definition and use of extensions. Though any implementer can define an extension, there
           * is a set of requirements that SHALL be met as part of the definition of the extension.
           * Applications processing a resource are required to check for modifier extensions.
           *
           * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
           * DomainResource (including cannot change the meaning of modifierExtension itself).
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          override val modifierExtension: List<Extension> = listOf(),
          /**
           * The stratifier component from the Measure that corresponds to this stratifier component
           * in the MeasureReport resource. This element SHALL be populated based on the
           * corresponding element in the Measure being reported.
           */
          public val linkId: String? = null,
          /**
           * The code for the stratum component value. This element SHALL be populated with at least
           * the codings in the code element of the corresponding component of the stratifier being
           * reported.
           */
          public val code: CodeableConcept,
          /**
           * The human readable description of this stratifier criteria component. This element MAY
           * be populated with the description of the corresponding component of the stratifier
           * being reported.
           */
          public val description: Markdown? = null,
          /**
           * The stratum component value.
           *
           * Note that the string choice for stratum values should only be used when the data would
           * not typically be coded; use CodeableConcept for data that would typically be coded, but
           * a code is not known.
           */
          public val `value`: Value,
        ) : BackboneElement(), FhirBuildable {
          override fun toBuilder(): Builder {
            val builder =
              Builder(
                code.toBuilder(),
                `value`,
              )
            builder.id = id
            builder.extension = extension.toBuilderList()
            builder.modifierExtension = modifierExtension.toBuilderList()
            builder.linkId = linkId?.toBuilder()
            builder.description = description?.toBuilder()
            return builder
          }

          public sealed interface Value : FhirChoice {
            public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

            public fun asBoolean(): Boolean? = this as? Boolean

            public fun asPeriod(): Period? = this as? Period

            public fun asQuantity(): Quantity? = this as? Quantity

            public fun asRange(): Range? = this as? Range

            public fun asReference(): Reference? = this as? Reference

            public fun asString(): String? = this as? String

            public data class CodeableConcept(
              override val `value`: dev.ohs.fhir.model.CodeableConcept
            ) : Value

            public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

            public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

            public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

            public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

            public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

            public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

            public companion object {
              internal fun from(
                codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
                booleanValue: dev.ohs.fhir.model.Boolean?,
                periodValue: dev.ohs.fhir.model.Period?,
                quantityValue: dev.ohs.fhir.model.Quantity?,
                rangeValue: dev.ohs.fhir.model.Range?,
                referenceValue: dev.ohs.fhir.model.Reference?,
                stringValue: dev.ohs.fhir.model.String?,
              ): Value? {
                if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
                if (booleanValue != null) return Boolean(booleanValue)
                if (periodValue != null) return Period(periodValue)
                if (quantityValue != null) return Quantity(quantityValue)
                if (rangeValue != null) return Range(rangeValue)
                if (referenceValue != null) return Reference(referenceValue)
                if (stringValue != null) return String(stringValue)
                return null
              }
            }
          }

          public class Builder(
            /**
             * The code for the stratum component value. This element SHALL be populated with at
             * least the codings in the code element of the corresponding component of the
             * stratifier being reported.
             */
            public var code: CodeableConcept.Builder,
            /**
             * The stratum component value.
             *
             * Note that the string choice for stratum values should only be used when the data
             * would not typically be coded; use CodeableConcept for data that would typically be
             * coded, but a code is not known.
             */
            public var `value`: Value,
          ) : FhirBuilder {
            /**
             * Unique id for the element within a resource (for internal references). This may be
             * any string value that does not contain spaces.
             */
            public var id: kotlin.String? = null

            /**
             * May be used to represent additional information that is not part of the basic
             * definition of the element. To make the use of extensions safe and managable, there is
             * a strict set of governance applied to the definition and use of extensions. Though
             * any implementer can define an extension, there is a set of requirements that SHALL be
             * met as part of the definition of the extension.
             *
             * There can be no stigma associated with the use of extensions by any application,
             * project, or standard - regardless of the institution or jurisdiction that uses or
             * defines the extensions. The use of extensions is what allows the FHIR specification
             * to retain a core level of simplicity for everyone.
             */
            public var extension: MutableList<Extension.Builder> = mutableListOf()

            /**
             * May be used to represent additional information that is not part of the basic
             * definition of the element and that modifies the understanding of the element in which
             * it is contained and/or the understanding of the containing element's descendants.
             * Usually modifier elements provide negation or qualification. To make the use of
             * extensions safe and managable, there is a strict set of governance applied to the
             * definition and use of extensions. Though any implementer can define an extension,
             * there is a set of requirements that SHALL be met as part of the definition of the
             * extension. Applications processing a resource are required to check for modifier
             * extensions.
             *
             * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
             * DomainResource (including cannot change the meaning of modifierExtension itself).
             *
             * There can be no stigma associated with the use of extensions by any application,
             * project, or standard - regardless of the institution or jurisdiction that uses or
             * defines the extensions. The use of extensions is what allows the FHIR specification
             * to retain a core level of simplicity for everyone.
             */
            public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

            /**
             * The stratifier component from the Measure that corresponds to this stratifier
             * component in the MeasureReport resource. This element SHALL be populated based on the
             * corresponding element in the Measure being reported.
             */
            public var linkId: String.Builder? = null

            /**
             * The human readable description of this stratifier criteria component. This element
             * MAY be populated with the description of the corresponding component of the
             * stratifier being reported.
             */
            public var description: Markdown.Builder? = null

            override fun build(): Component =
              Component(
                id = id,
                extension = extension.buildList(),
                modifierExtension = modifierExtension.buildList(),
                linkId = linkId?.build(),
                code = code.build(),
                description = description?.build(),
                `value` = `value`,
              )
          }
        }

        /**
         * The populations that make up the stratum, one for each type of population appropriate to
         * the measure. For each stratifier, systems MAY provide population breakdowns in addition
         * to the stratified scores.
         */
        @Serializable(with = MeasureReportGroupStratifierStratumPopulationSerializer::class)
        public data class Population(
          /**
           * Unique id for the element within a resource (for internal references). This may be any
           * string value that does not contain spaces.
           */
          override val id: kotlin.String? = null,
          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element. To make the use of extensions safe and managable, there is a
           * strict set of governance applied to the definition and use of extensions. Though any
           * implementer can define an extension, there is a set of requirements that SHALL be met
           * as part of the definition of the extension.
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          override val extension: List<Extension> = listOf(),
          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element and that modifies the understanding of the element in which
           * it is contained and/or the understanding of the containing element's descendants.
           * Usually modifier elements provide negation or qualification. To make the use of
           * extensions safe and managable, there is a strict set of governance applied to the
           * definition and use of extensions. Though any implementer can define an extension, there
           * is a set of requirements that SHALL be met as part of the definition of the extension.
           * Applications processing a resource are required to check for modifier extensions.
           *
           * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
           * DomainResource (including cannot change the meaning of modifierExtension itself).
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          override val modifierExtension: List<Extension> = listOf(),
          /**
           * The population from the Measure that corresponds to this population in the
           * MeasureReport resource. This element SHALL be populated with the linkId corresponding
           * to the population being reported.
           */
          public val linkId: String? = null,
          /**
           * The type of the population. This element SHALL be populated with at least the codings
           * in the code element of the corresponding population being reported.
           */
          public val code: CodeableConcept? = null,
          /** The number of members of the population in this stratum. */
          public val count: Integer? = null,
          /**
           * The number of members of the population in this stratum, specified as a quantity to
           * support identifying units, as well as to support some composite measure calculation use
           * cases where the resulting count of the population is a decimal value.
           */
          public val countQuantity: Quantity? = null,
          /**
           * This element refers to a List of individual level MeasureReport resources, one for each
           * subject in this population in this stratum.
           */
          public val subjectResults: Reference? = null,
          /**
           * A reference to an individual level MeasureReport resource for a member of the
           * population.
           *
           * This element SHALL NOT be used in with subjectResults, either systems provide results
           * as a List of MeasureReport, or as references to individual MeasureReports. Note that
           * using this element introduces a constraint on the size of the subject-list
           * MeasureReport; implementations would be free to return a TOO-COSTLY response if a
           * request is made for a subject-list report with too many subjects.
           */
          public val subjectReport: List<Reference> = listOf(),
          /**
           * Optional Group identifying the individuals that make up the population.
           *
           * Note that this element can only be used for summary and subject-list reports where the
           * basis is of the same type as the populations (e.g. a Patient-based measure, rather than
           * an Encounter-based measure). In addition, the referenced Group SHALL be an actual (as
           * opposed to a definitional) group.
           */
          public val subjects: Reference? = null,
        ) : BackboneElement(), FhirBuildable {
          override fun toBuilder(): Builder {
            val builder = Builder()
            builder.id = id
            builder.extension = extension.toBuilderList()
            builder.modifierExtension = modifierExtension.toBuilderList()
            builder.linkId = linkId?.toBuilder()
            builder.code = code?.toBuilder()
            builder.count = count?.toBuilder()
            builder.countQuantity = countQuantity?.toBuilder()
            builder.subjectResults = subjectResults?.toBuilder()
            builder.subjectReport = subjectReport.toBuilderList()
            builder.subjects = subjects?.toBuilder()
            return builder
          }

          public class Builder() : FhirBuilder {
            /**
             * Unique id for the element within a resource (for internal references). This may be
             * any string value that does not contain spaces.
             */
            public var id: kotlin.String? = null

            /**
             * May be used to represent additional information that is not part of the basic
             * definition of the element. To make the use of extensions safe and managable, there is
             * a strict set of governance applied to the definition and use of extensions. Though
             * any implementer can define an extension, there is a set of requirements that SHALL be
             * met as part of the definition of the extension.
             *
             * There can be no stigma associated with the use of extensions by any application,
             * project, or standard - regardless of the institution or jurisdiction that uses or
             * defines the extensions. The use of extensions is what allows the FHIR specification
             * to retain a core level of simplicity for everyone.
             */
            public var extension: MutableList<Extension.Builder> = mutableListOf()

            /**
             * May be used to represent additional information that is not part of the basic
             * definition of the element and that modifies the understanding of the element in which
             * it is contained and/or the understanding of the containing element's descendants.
             * Usually modifier elements provide negation or qualification. To make the use of
             * extensions safe and managable, there is a strict set of governance applied to the
             * definition and use of extensions. Though any implementer can define an extension,
             * there is a set of requirements that SHALL be met as part of the definition of the
             * extension. Applications processing a resource are required to check for modifier
             * extensions.
             *
             * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
             * DomainResource (including cannot change the meaning of modifierExtension itself).
             *
             * There can be no stigma associated with the use of extensions by any application,
             * project, or standard - regardless of the institution or jurisdiction that uses or
             * defines the extensions. The use of extensions is what allows the FHIR specification
             * to retain a core level of simplicity for everyone.
             */
            public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

            /**
             * The population from the Measure that corresponds to this population in the
             * MeasureReport resource. This element SHALL be populated with the linkId corresponding
             * to the population being reported.
             */
            public var linkId: String.Builder? = null

            /**
             * The type of the population. This element SHALL be populated with at least the codings
             * in the code element of the corresponding population being reported.
             */
            public var code: CodeableConcept.Builder? = null

            /** The number of members of the population in this stratum. */
            public var count: Integer.Builder? = null

            /**
             * The number of members of the population in this stratum, specified as a quantity to
             * support identifying units, as well as to support some composite measure calculation
             * use cases where the resulting count of the population is a decimal value.
             */
            public var countQuantity: Quantity.Builder? = null

            /**
             * This element refers to a List of individual level MeasureReport resources, one for
             * each subject in this population in this stratum.
             */
            public var subjectResults: Reference.Builder? = null

            /**
             * A reference to an individual level MeasureReport resource for a member of the
             * population.
             *
             * This element SHALL NOT be used in with subjectResults, either systems provide results
             * as a List of MeasureReport, or as references to individual MeasureReports. Note that
             * using this element introduces a constraint on the size of the subject-list
             * MeasureReport; implementations would be free to return a TOO-COSTLY response if a
             * request is made for a subject-list report with too many subjects.
             */
            public var subjectReport: MutableList<Reference.Builder> = mutableListOf()

            /**
             * Optional Group identifying the individuals that make up the population.
             *
             * Note that this element can only be used for summary and subject-list reports where
             * the basis is of the same type as the populations (e.g. a Patient-based measure,
             * rather than an Encounter-based measure). In addition, the referenced Group SHALL be
             * an actual (as opposed to a definitional) group.
             */
            public var subjects: Reference.Builder? = null

            override fun build(): Population =
              Population(
                id = id,
                extension = extension.buildList(),
                modifierExtension = modifierExtension.buildList(),
                linkId = linkId?.build(),
                code = code?.build(),
                count = count?.build(),
                countQuantity = countQuantity?.build(),
                subjectResults = subjectResults?.build(),
                subjectReport = subjectReport.buildList(),
                subjects = subjects?.build(),
              )
          }
        }

        public sealed interface Value : FhirChoice {
          public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

          public fun asBoolean(): Boolean? = this as? Boolean

          public fun asPeriod(): Period? = this as? Period

          public fun asQuantity(): Quantity? = this as? Quantity

          public fun asRange(): Range? = this as? Range

          public fun asReference(): Reference? = this as? Reference

          public fun asString(): String? = this as? String

          public data class CodeableConcept(
            override val `value`: dev.ohs.fhir.model.CodeableConcept
          ) : Value

          public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : Value

          public data class Period(override val `value`: dev.ohs.fhir.model.Period) : Value

          public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : Value

          public data class Range(override val `value`: dev.ohs.fhir.model.Range) : Value

          public data class Reference(override val `value`: dev.ohs.fhir.model.Reference) : Value

          public data class String(override val `value`: dev.ohs.fhir.model.String) : Value

          public companion object {
            internal fun from(
              codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
              booleanValue: dev.ohs.fhir.model.Boolean?,
              periodValue: dev.ohs.fhir.model.Period?,
              quantityValue: dev.ohs.fhir.model.Quantity?,
              rangeValue: dev.ohs.fhir.model.Range?,
              referenceValue: dev.ohs.fhir.model.Reference?,
              stringValue: dev.ohs.fhir.model.String?,
            ): Value? {
              if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
              if (booleanValue != null) return Boolean(booleanValue)
              if (periodValue != null) return Period(periodValue)
              if (quantityValue != null) return Quantity(quantityValue)
              if (rangeValue != null) return Range(rangeValue)
              if (referenceValue != null) return Reference(referenceValue)
              if (stringValue != null) return String(stringValue)
              return null
            }
          }
        }

        public sealed interface MeasureScore : FhirChoice {
          public fun asQuantity(): Quantity? = this as? Quantity

          public fun asDateTime(): DateTime? = this as? DateTime

          public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

          public fun asPeriod(): Period? = this as? Period

          public fun asRange(): Range? = this as? Range

          public fun asDuration(): Duration? = this as? Duration

          public fun asBoolean(): Boolean? = this as? Boolean

          public fun asRatio(): Ratio? = this as? Ratio

          public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) :
            MeasureScore

          public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) :
            MeasureScore

          public data class CodeableConcept(
            override val `value`: dev.ohs.fhir.model.CodeableConcept
          ) : MeasureScore

          public data class Period(override val `value`: dev.ohs.fhir.model.Period) : MeasureScore

          public data class Range(override val `value`: dev.ohs.fhir.model.Range) : MeasureScore

          public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) :
            MeasureScore

          public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : MeasureScore

          public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : MeasureScore

          public companion object {
            internal fun from(
              quantityValue: dev.ohs.fhir.model.Quantity?,
              dateTimeValue: dev.ohs.fhir.model.DateTime?,
              codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
              periodValue: dev.ohs.fhir.model.Period?,
              rangeValue: dev.ohs.fhir.model.Range?,
              durationValue: dev.ohs.fhir.model.Duration?,
              booleanValue: dev.ohs.fhir.model.Boolean?,
              ratioValue: dev.ohs.fhir.model.Ratio?,
            ): MeasureScore? {
              if (quantityValue != null) return Quantity(quantityValue)
              if (dateTimeValue != null) return DateTime(dateTimeValue)
              if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
              if (periodValue != null) return Period(periodValue)
              if (rangeValue != null) return Range(rangeValue)
              if (durationValue != null) return Duration(durationValue)
              if (booleanValue != null) return Boolean(booleanValue)
              if (ratioValue != null) return Ratio(ratioValue)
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
           * May be used to represent additional information that is not part of the basic
           * definition of the element. To make the use of extensions safe and managable, there is a
           * strict set of governance applied to the definition and use of extensions. Though any
           * implementer can define an extension, there is a set of requirements that SHALL be met
           * as part of the definition of the extension.
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var extension: MutableList<Extension.Builder> = mutableListOf()

          /**
           * May be used to represent additional information that is not part of the basic
           * definition of the element and that modifies the understanding of the element in which
           * it is contained and/or the understanding of the containing element's descendants.
           * Usually modifier elements provide negation or qualification. To make the use of
           * extensions safe and managable, there is a strict set of governance applied to the
           * definition and use of extensions. Though any implementer can define an extension, there
           * is a set of requirements that SHALL be met as part of the definition of the extension.
           * Applications processing a resource are required to check for modifier extensions.
           *
           * Modifier extensions SHALL NOT change the meaning of any elements on Resource or
           * DomainResource (including cannot change the meaning of modifierExtension itself).
           *
           * There can be no stigma associated with the use of extensions by any application,
           * project, or standard - regardless of the institution or jurisdiction that uses or
           * defines the extensions. The use of extensions is what allows the FHIR specification to
           * retain a core level of simplicity for everyone.
           */
          public var modifierExtension: MutableList<Extension.Builder> = mutableListOf()

          /**
           * The value for this stratum, expressed as a CodeableConcept. When defining stratifiers
           * on complex values, the value must be rendered such that the value for each stratum
           * within the stratifier is unique.
           *
           * Note that the string choice for stratum values should only be used when the data would
           * not typically be coded; use CodeableConcept for data that would typically be coded, but
           * a code is not known.
           */
          public var `value`: Value? = null

          /** A stratifier component value. */
          public var component: MutableList<Component.Builder> = mutableListOf()

          /**
           * The populations that make up the stratum, one for each type of population appropriate
           * to the measure. For each stratifier, systems MAY provide population breakdowns in
           * addition to the stratified scores.
           */
          public var population: MutableList<Population.Builder> = mutableListOf()

          /**
           * The measure score for this stratum, calculated as appropriate for the measure type and
           * scoring method, and based on only the members of this stratum.
           */
          public var measureScore: MeasureScore? = null

          override fun build(): Stratum =
            Stratum(
              id = id,
              extension = extension.buildList(),
              modifierExtension = modifierExtension.buildList(),
              `value` = `value`,
              component = component.buildList(),
              population = population.buildList(),
              measureScore = measureScore,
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
         * The stratifier from the Measure that corresponds to this stratifier in the MeasureReport
         * resource. This element SHALL be populated based on the corresponding element in the
         * Measure being reported.
         *
         * Note that in previous versions of FHIR, the id element was used to determine
         * corresponding stratifiers between Measure and MeasureReport. Systems MAY support this as
         * well as linkId for backwards-compatibility.
         */
        public var linkId: String.Builder? = null

        /** Indicates the title for of the group's stratifier. */
        public var title: String.Builder? = null

        /**
         * The meaning of this stratifier, as defined in the measure definition. This element SHALL
         * be populated with at least the codings in the code element of the corresponding
         * stratifier in the Measure group being reported.
         */
        public var code: CodeableConcept.Builder? = null

        /**
         * The human readable description of this stratifier criteria. This element SHOULD be
         * populated with the description element of the corresponding stratifier in the Measure
         * group being reported.
         */
        public var description: Markdown.Builder? = null

        /**
         * This element contains the results for a single stratum within the stratifier. For
         * example, when stratifying on administrative gender, there will be four strata, one for
         * each possible gender value.
         */
        public var stratum: MutableList<Stratum.Builder> = mutableListOf()

        override fun build(): Stratifier =
          Stratifier(
            id = id,
            extension = extension.buildList(),
            modifierExtension = modifierExtension.buildList(),
            linkId = linkId?.build(),
            title = title?.build(),
            code = code?.build(),
            description = description?.build(),
            stratum = stratum.buildList(),
          )
      }
    }

    public sealed interface MeasureScore : FhirChoice {
      public fun asQuantity(): Quantity? = this as? Quantity

      public fun asDateTime(): DateTime? = this as? DateTime

      public fun asCodeableConcept(): CodeableConcept? = this as? CodeableConcept

      public fun asPeriod(): Period? = this as? Period

      public fun asRange(): Range? = this as? Range

      public fun asDuration(): Duration? = this as? Duration

      public fun asBoolean(): Boolean? = this as? Boolean

      public fun asRatio(): Ratio? = this as? Ratio

      public data class Quantity(override val `value`: dev.ohs.fhir.model.Quantity) : MeasureScore

      public data class DateTime(override val `value`: dev.ohs.fhir.model.DateTime) : MeasureScore

      public data class CodeableConcept(override val `value`: dev.ohs.fhir.model.CodeableConcept) :
        MeasureScore

      public data class Period(override val `value`: dev.ohs.fhir.model.Period) : MeasureScore

      public data class Range(override val `value`: dev.ohs.fhir.model.Range) : MeasureScore

      public data class Duration(override val `value`: dev.ohs.fhir.model.Duration) : MeasureScore

      public data class Boolean(override val `value`: dev.ohs.fhir.model.Boolean) : MeasureScore

      public data class Ratio(override val `value`: dev.ohs.fhir.model.Ratio) : MeasureScore

      public companion object {
        internal fun from(
          quantityValue: dev.ohs.fhir.model.Quantity?,
          dateTimeValue: dev.ohs.fhir.model.DateTime?,
          codeableConceptValue: dev.ohs.fhir.model.CodeableConcept?,
          periodValue: dev.ohs.fhir.model.Period?,
          rangeValue: dev.ohs.fhir.model.Range?,
          durationValue: dev.ohs.fhir.model.Duration?,
          booleanValue: dev.ohs.fhir.model.Boolean?,
          ratioValue: dev.ohs.fhir.model.Ratio?,
        ): MeasureScore? {
          if (quantityValue != null) return Quantity(quantityValue)
          if (dateTimeValue != null) return DateTime(dateTimeValue)
          if (codeableConceptValue != null) return CodeableConcept(codeableConceptValue)
          if (periodValue != null) return Period(periodValue)
          if (rangeValue != null) return Range(rangeValue)
          if (durationValue != null) return Duration(durationValue)
          if (booleanValue != null) return Boolean(booleanValue)
          if (ratioValue != null) return Ratio(ratioValue)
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
       * The group from the Measure that corresponds to this group in the MeasureReport resource.
       * This element SHALL be populated based on the corresponding element in the Measure being
       * reported.
       *
       * Note that in previous versions of FHIR, the id element was used to determine corresponding
       * groups between Measure and MeasureReport. Systems MAY support this for
       * backwards-compatibility.
       */
      public var linkId: String.Builder? = null

      /** Indicates the title for of the group. */
      public var title: String.Builder? = null

      /** The date the Measure Report was calculated. */
      public var calculatedDate: DateTime.Builder? = null

      /**
       * The meaning of the population group as defined in the measure definition. This element
       * SHALL be populated with at least the codings in the code of the corresponding group in the
       * Measure being reported.
       */
      public var code: CodeableConcept.Builder? = null

      /**
       * The human readable description of this population group. This element SHOULD be populated
       * based on the description of the corresponding group in the Measure being reported.
       */
      public var description: Markdown.Builder? = null

      /**
       * Indicates whether the measure is used to examine a process, an outcome over time, a
       * patient-reported outcome, or a structure measure such as utilization.
       */
      public var type: CodeableConcept.Builder? = null

      /** Optional subject identifying the individual or individuals the report is for. */
      public var subject: Reference.Builder? = null

      /**
       * Indicates how the calculation is performed for the measure, including proportion, ratio,
       * continuous-variable, and cohort. The value set is extensible, allowing additional measure
       * scoring types to be represented. It is expected to be the same as the scoring element on
       * the referenced Measure.
       */
      public var scoring: CodeableConcept.Builder? = null

      /**
       * If this is a composite measure, the scoring method used to combine the component measures
       * to determine the composite score.
       */
      public var compositeScoring: CodeableConcept.Builder? = null

      /**
       * Whether improvement in the measure is noted by an increase or decrease in the measure
       * score. Exercise caution when using any values besides increase or decrease for
       * improvementNotation.
       *
       * This element is typically defined by the measure, but reproduced here to ensure the measure
       * score can be interpreted. The element is labeled as a modifier because it changes the
       * interpretation of the reported measure score. Note also that a MeasureReport instance
       * includes the improvementNotation as defined by the Measure being reported. It is duplicated
       * in the MeasureReport because it is a critical aspect of interpreting the measure score but
       * it is not intended to reflect whether the measure report is an increase or decrease. It
       * helps interpret if the measure score is an increase or decrease, I.e., moving in the
       * direction of the desired outcome. This element SHALL be populated based on the
       * improvementNotation element of the corresponding group in the Measure being reported.
       */
      public var improvementNotation: CodeableConcept.Builder? = null

      /**
       * Narrative text to explain the improvement notation and how to interpret it.
       *
       * This element allows explanation to the improvementNotation be provided. In some cases,
       * additional guidance is required to clearly communicate measure intent around improvement
       * notation. For example, a measure looking at Ceasarean-section births may have an
       * improvement notation of “decrease”, but it is critical to be able to communicate that a
       * measure score of 0 is not the intent.
       */
      public var improvementNotationGuidance: Markdown.Builder? = null

      /**
       * The populations that make up the population group, one for each type of population
       * appropriate for the measure. Each group in the MeasureReport SHALL have populations as
       * defined in the corresponding group of the Measure being reported.
       */
      public var population: MutableList<Population.Builder> = mutableListOf()

      /**
       * The measure score for this population group, calculated as appropriate for the measure type
       * and scoring method, and based on the contents of the populations defined in the group.
       */
      public var measureScore: MeasureScore? = null

      /**
       * The stratification results for this measure group, calculated as defined by the stratifier
       * element of the measure being reported. Each group in the MeasureReport SHALL have
       * stratifiers as defined in the corresponding group of the Measure being reported.
       */
      public var stratifier: MutableList<Stratifier.Builder> = mutableListOf()

      override fun build(): Group =
        Group(
          id = id,
          extension = extension.buildList(),
          modifierExtension = modifierExtension.buildList(),
          linkId = linkId?.build(),
          title = title?.build(),
          calculatedDate = calculatedDate?.build(),
          code = code?.build(),
          description = description?.build(),
          type = type?.build(),
          subject = subject?.build(),
          scoring = scoring?.build(),
          compositeScoring = compositeScoring?.build(),
          improvementNotation = improvementNotation?.build(),
          improvementNotationGuidance = improvementNotationGuidance?.build(),
          population = population.buildList(),
          measureScore = measureScore,
          stratifier = stratifier.buildList(),
        )
    }
  }

  public class Builder(
    /**
     * The MeasureReport status. No data will be available until the MeasureReport status is
     * complete. Pending means the report is in progress and in the future should lead to a complete
     * report or an error report. Systems that do not know the status of the measure report should
     * use a status of "error" and a message that explains that the status is unknown.
     *
     * This element is labeled as a modifier because the status contains codes that mark the
     * resource as not currently valid.
     */
    public var status: Enumeration<MeasureReportStatus>,
    /** The reporting period for which the report was calculated. */
    public var period: Period.Builder,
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
     * A formal identifier that is used to identify this MeasureReport when it is represented in
     * other formats or referenced in a specification, model, design or an instance.
     */
    public var identifier: MutableList<Identifier.Builder> = mutableListOf()

    /**
     * The category of measure report instance this is such as Data Exchange for Quality Measures
     * (DEQM), Risk Adjustment, or Value-Based Performance.
     */
    public var category: CodeableConcept.Builder? = null

    /**
     * A reference to an OperationOutcome that contains any information, warning, and/or error
     * messages that were generated while processing an operation such as $evaluate.
     *
     * Operation processing often generates information, warning, or error messages that don't
     * necessarily stop processing (so would not result in an OperationOutcome as the overall result
     * of the operation) but still need to be communicated as part of the result. This element
     * allows for these messages to be included as a reference to an OperationOutcome resource
     * (typically included as a contained resource in the result of the operation).
     */
    public var messages: Reference.Builder? = null

    /**
     * The type of measure report. This may be an individual report, which provides the score for
     * the measure for an individual member of the population; a subject-listing, which returns the
     * list of members that meet the various criteria in the measure; a summary report, which
     * returns a population count for each of the criteria in the measure; or a data-collection,
     * which enables the MeasureReport to be used to exchange the data-of-interest for a quality
     * measure. The code "other" should be used if the report type is known, but it is not one of
     * the enumerated report types. When "other" is used, an extension SHOULD be added to provide
     * information on the type of measure report. The code "other" SHOULD NOT be used if the report
     * type is unknown or undefined.
     *
     * Data-exchange reports are used only to communicate data-of-interest for a measure. They do
     * not necessarily include all the data for a particular subject or population, but they may.
     */
    public var type: Enumeration<MeasureReportType>? = null

    /**
     * Indicates whether the data submitted in a data-exchange report represents a snapshot or
     * incremental update. A snapshot update replaces all previously submitted data for the
     * receiver, whereas an incremental update represents only updated and/or changed data and
     * should be applied as a differential update to the existing submitted data for the receiver.
     *
     * This element only applies to Data-collection reports used to communicate the data-of-interest
     * for a measure
     */
    public var dataUpdateType: Enumeration<SubmitDataUpdateType>? = null

    /** A reference to the Measure that was calculated to produce this report. */
    public var measure: Canonical.Builder? = null

    /** Optional subject identifying the individual or individuals the report is for. */
    public var subject: Reference.Builder? = null

    /** The date this measure report was generated. */
    public var date: DateTime.Builder? = null

    /** The individual or organization that is reporting the data. */
    public var reporter: Reference.Builder? = null

    /**
     * A reference to the vendor who queried the data, calculated results and/or generated the
     * report. The ‘reporting vendor’ is intended to represent the submitting entity when it is not
     * the same as the reporting entity. This extension is used when the Receiver is interested in
     * getting vendor information in the report.
     */
    public var reportingVendor: Reference.Builder? = null

    /** A reference to the location for which the data is being reported. */
    public var location: MutableList<Reference.Builder> = mutableListOf()

    /**
     * A reference to a Parameters resource (typically represented using a contained resource) that
     * represents any input parameters that were provided to the operation that generated the
     * report. If the input parameter includes stratifiers, then the MeasureReport SHALL include the
     * input parameters.
     *
     * Whenever an operation returns a MeasureReport, the IN parameters from that operation can be
     * returned to the caller of the operation using MeasureReport.inputParameters. Operations
     * include but are not limited to $evaluate-measure, $care-gaps, $data-requirements, and
     * $collect-data. The inputParameters can also be used in a MeasureReport used to define a test
     * case (i.e., not as a result of an operation).
     */
    public var inputParameters: Reference.Builder? = null

    /**
     * The results of the calculation, one for each population group in the measure. A MeasureReport
     * SHALL have a group element corresponding to each group element defined in the Measure being
     * reported.
     */
    public var group: MutableList<Group.Builder> = mutableListOf()

    /**
     * A reference to a Resource that represents additional information collected for the report. If
     * the value of the supplemental data is not a Resource (i.e. evaluating the supplementalData
     * expression for this case in the measure results in a value that is not a FHIR Resource), it
     * is reported as a reference to a contained Observation resource.
     *
     * For individual measure reports, the supplementalData elements represent the direct result of
     * evaluating the supplementalData expression for the subject of the report. For summary
     * reports, supplementalData is reported as references to contained Observation resources that
     * represent the number of times each value appeared as a supplementalData result for members of
     * the population.
     */
    public var supplementalData: MutableList<Reference.Builder> = mutableListOf()

    /**
     * Evaluated resources are used to capture what data was involved in the calculation of a
     * measure. This usage is only allowed for individual reports to ensure that the size of the
     * MeasureReport resource is bounded.
     *
     * Evaluated resources are only reported for individual reports.
     */
    public var evaluatedResource: MutableList<Reference.Builder> = mutableListOf()

    override fun build(): MeasureReport =
      MeasureReport(
        id = id,
        meta = meta?.build(),
        implicitRules = implicitRules?.build(),
        language = language?.build(),
        text = text?.build(),
        contained = contained.buildList(),
        extension = extension.buildList(),
        modifierExtension = modifierExtension.buildList(),
        identifier = identifier.buildList(),
        category = category?.build(),
        messages = messages?.build(),
        status = status,
        type = type,
        dataUpdateType = dataUpdateType,
        measure = measure?.build(),
        subject = subject?.build(),
        date = date?.build(),
        reporter = reporter?.build(),
        reportingVendor = reportingVendor?.build(),
        location = location.buildList(),
        period = period.build(),
        inputParameters = inputParameters?.build(),
        group = group.buildList(),
        supplementalData = supplementalData.buildList(),
        evaluatedResource = evaluatedResource.buildList(),
      )
  }
}
