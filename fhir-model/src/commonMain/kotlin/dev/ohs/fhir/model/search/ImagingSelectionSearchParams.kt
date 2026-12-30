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

import dev.ohs.fhir.model.Appointment
import dev.ohs.fhir.model.BodyStructure
import dev.ohs.fhir.model.CarePlan
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DocumentReference
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Id
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.ImagingSelection
import dev.ohs.fhir.model.ImagingStudy
import dev.ohs.fhir.model.Instant
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.Specimen
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.Task
import dev.ohs.fhir.model.terminologies.ImagingSelectionStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [ImagingSelection] resource type. */
public object ImagingSelectionSearchParams {
  public val basedOn: SearchParam<ImagingSelection, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "ImagingSelection.basedOn",
      target = listOf(Appointment::class, ServiceRequest::class, CarePlan::class, Task::class),
      extractor = { resource -> resource.basedOn },
    )

  public val bodySite: SearchParam<ImagingSelection, CodeableConcept> =
    SearchParam(
      name = "body-site",
      type = SearchParamType.Token,
      expression = "ImagingSelection.bodySite.concept",
      extractor = { resource -> resource.bodySite.mapNotNull { it.concept } },
    )

  public val bodyStructure: SearchParam<ImagingSelection, Reference> =
    SearchParam(
      name = "body-structure",
      type = SearchParamType.Reference,
      expression = "ImagingSelection.bodySite.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource -> resource.bodySite.mapNotNull { it.reference } },
    )

  public val category: SearchParam<ImagingSelection, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "ImagingSelection.category",
      extractor = { resource -> resource.category },
    )

  public val code: SearchParam<ImagingSelection, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "ImagingSelection.code",
      extractor = { resource -> listOf(resource.code) },
    )

  public val derivedFrom: SearchParam<ImagingSelection, Reference> =
    SearchParam(
      name = "derived-from",
      type = SearchParamType.Reference,
      expression = "ImagingSelection.derivedFrom",
      target = listOf(ImagingStudy::class, DocumentReference::class),
      extractor = { resource -> listOfNotNull(resource.derivedFrom) },
    )

  public val identifier: SearchParam<ImagingSelection, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "ImagingSelection.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val issued: SearchParam<ImagingSelection, Instant> =
    SearchParam(
      name = "issued",
      type = SearchParamType.Date,
      expression = "ImagingSelection.issued",
      extractor = { resource -> listOfNotNull(resource.issued) },
    )

  public val modality: SearchParam<ImagingSelection, CodeableConcept> =
    SearchParam(
      name = "modality",
      type = SearchParamType.Token,
      expression = "ImagingSelection.modality",
      extractor = { resource -> listOfNotNull(resource.modality) },
    )

  public val patient: SearchParam<ImagingSelection, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "ImagingSelection.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val status: SearchParam<ImagingSelection, Enumeration<ImagingSelectionStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "ImagingSelection.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val studyUid: SearchParam<ImagingSelection, Id> =
    SearchParam(
      name = "study-uid",
      type = SearchParamType.Token,
      expression = "ImagingSelection.studyUid",
      extractor = { resource -> listOfNotNull(resource.studyUid) },
    )

  public val subject: SearchParam<ImagingSelection, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "ImagingSelection.subject",
      target =
        listOf(
          Device::class,
          Procedure::class,
          Group::class,
          Practitioner::class,
          Specimen::class,
          Substance::class,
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
  public val unsupported: List<SearchParam<ImagingSelection, *>> = listOf()

  /**
   * Supported search parameters for the ImagingSelection resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<ImagingSelection, *>> =
    listOf(
      basedOn,
      bodySite,
      bodyStructure,
      category,
      code,
      derivedFrom,
      identifier,
      issued,
      modality,
      patient,
      status,
      studyUid,
      subject,
    )
}
