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

package dev.ohs.fhir.model.search

import dev.ohs.fhir.model.BiologicallyDerivedProduct
import dev.ohs.fhir.model.CarePlan
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Condition
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DiagnosticReport
import dev.ohs.fhir.model.DocumentReference
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.ImagingStudy
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.MedicationRequest
import dev.ohs.fhir.model.NutritionOrder
import dev.ohs.fhir.model.Observation
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.Specimen
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.terminologies.DiagnosticReportStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [DiagnosticReport] resource type. */
public object DiagnosticReportSearchParams {
  public val basedOn: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.basedOn",
      target =
        listOf(
          ServiceRequest::class,
          CarePlan::class,
          MedicationRequest::class,
          NutritionOrder::class,
        ),
      extractor = { resource -> resource.basedOn },
    )

  public val category: SearchParam<DiagnosticReport, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "DiagnosticReport.category",
      extractor = { resource -> resource.category },
    )

  public val code: SearchParam<DiagnosticReport, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "DiagnosticReport.code",
      extractor = { resource -> listOf(resource.code) },
    )

  public val conclusioncodeCode: SearchParam<DiagnosticReport, CodeableConcept> =
    SearchParam(
      name = "conclusioncode-code",
      type = SearchParamType.Token,
      expression = "DiagnosticReport.conclusionCode.concept",
      extractor = { resource -> resource.conclusionCode.mapNotNull { it.concept } },
    )

  public val conclusioncodeReference: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "conclusioncode-reference",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.conclusionCode.reference",
      target = listOf(Observation::class, Condition::class),
      extractor = { resource -> resource.conclusionCode.mapNotNull { it.reference } },
    )

  public val date: SearchParam<DiagnosticReport, Any> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression =
        "DiagnosticReport.effective.ofType(dateTime) | DiagnosticReport.effective.ofType(Period)",
      extractor = { resource ->
        buildList {
            addAll(
              listOfNotNull((resource.effective as? DiagnosticReport.Effective.DateTime)?.value)
            )
            addAll(listOfNotNull((resource.effective as? DiagnosticReport.Effective.Period)?.value))
          }
          .distinct()
      },
    )

  public val encounter: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val identifier: SearchParam<DiagnosticReport, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "DiagnosticReport.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val issued: SearchParam<DiagnosticReport, DateTime> =
    SearchParam(
      name = "issued",
      type = SearchParamType.Date,
      expression = "DiagnosticReport.issued",
      extractor = { resource -> listOfNotNull(resource.issued) },
    )

  public val media: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "media",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.media.link",
      target = listOf(DocumentReference::class),
      extractor = { resource -> resource.media.map { it.link } },
    )

  public val patient: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val performer: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "performer",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.performer",
      target =
        listOf(
          HealthcareService::class,
          Organization::class,
          CareTeam::class,
          Device::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> resource.performer },
    )

  public val procedure: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "procedure",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.procedure",
      target = listOf(Procedure::class),
      extractor = { resource -> resource.procedure },
    )

  public val result: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "result",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.result",
      target = listOf(Observation::class),
      extractor = { resource -> resource.result },
    )

  public val resultsInterpreter: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "results-interpreter",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.resultsInterpreter",
      target =
        listOf(
          Organization::class,
          CareTeam::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> resource.resultsInterpreter },
    )

  public val specimen: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "specimen",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.specimen",
      target = listOf(Specimen::class),
      extractor = { resource -> resource.specimen },
    )

  public val status: SearchParam<DiagnosticReport, Enumeration<DiagnosticReportStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "DiagnosticReport.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val study: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "study",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.study",
      target = listOf(ImagingStudy::class),
      extractor = { resource -> resource.study },
    )

  public val subject: SearchParam<DiagnosticReport, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "DiagnosticReport.subject",
      target =
        listOf(
          Device::class,
          Organization::class,
          Group::class,
          Practitioner::class,
          BiologicallyDerivedProduct::class,
          Substance::class,
          Location::class,
          Patient::class,
          Medication::class,
        ),
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<DiagnosticReport, *>> = listOf()

  /**
   * Supported search parameters for the DiagnosticReport resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<DiagnosticReport, *>> =
    listOf(
      basedOn,
      category,
      code,
      conclusioncodeCode,
      conclusioncodeReference,
      date,
      encounter,
      identifier,
      issued,
      media,
      patient,
      performer,
      procedure,
      result,
      resultsInterpreter,
      specimen,
      status,
      study,
      subject,
    )
}
