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
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Condition
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DiagnosticReport
import dev.ohs.fhir.model.DocumentReference
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Endpoint
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Id
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.ImagingStudy
import dev.ohs.fhir.model.Observation
import dev.ohs.fhir.model.Oid
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.Task
import dev.ohs.fhir.model.terminologies.ImagingStudyStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [ImagingStudy] resource type. */
public object ImagingStudySearchParams {
  public val basedOn: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "based-on",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.basedOn",
      target = listOf(Appointment::class, ServiceRequest::class, CarePlan::class, Task::class),
      extractor = { resource -> resource.basedOn },
    )

  public val bodySite: SearchParam<ImagingStudy, CodeableConcept> =
    SearchParam(
      name = "body-site",
      type = SearchParamType.Token,
      expression = "ImagingStudy.series.bodySite.concept",
      extractor = { resource -> resource.series.flatMap { it.bodySite }.mapNotNull { it.concept } },
    )

  public val bodyStructure: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "body-structure",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.series.bodySite.reference",
      target = listOf(BodyStructure::class),
      extractor = { resource ->
        resource.series.flatMap { it.bodySite }.mapNotNull { it.reference }
      },
    )

  public val dicomClass: SearchParam<ImagingStudy, Oid> =
    SearchParam(
      name = "dicom-class",
      type = SearchParamType.Uri,
      expression = "ImagingStudy.series.instance.sopClass",
      extractor = { resource -> resource.series.flatMap { it.instance }.map { it.sopClass } },
    )

  public val encounter: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val endpoint: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "endpoint",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.endpoint | ImagingStudy.series.endpoint",
      target = listOf(Endpoint::class),
      extractor = { resource ->
        buildList {
            addAll(resource.endpoint)
            addAll(resource.series.flatMap { it.endpoint })
          }
          .distinct()
      },
    )

  public val identifier: SearchParam<ImagingStudy, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "ImagingStudy.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val instance: SearchParam<ImagingStudy, Id> =
    SearchParam(
      name = "instance",
      type = SearchParamType.Token,
      expression = "ImagingStudy.series.instance.uid",
      extractor = { resource -> resource.series.flatMap { it.instance }.map { it.uid } },
    )

  public val modality: SearchParam<ImagingStudy, CodeableConcept> =
    SearchParam(
      name = "modality",
      type = SearchParamType.Token,
      expression = "ImagingStudy.series.modality",
      extractor = { resource -> resource.series.map { it.modality } },
    )

  public val patient: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val performer: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "performer",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.series.performer.actor",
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
      extractor = { resource -> resource.series.flatMap { it.performer }.map { it.actor } },
    )

  public val procedure: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "procedure",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.procedure",
      target = listOf(Procedure::class),
      extractor = { resource -> resource.procedure },
    )

  public val reasonConcept: SearchParam<ImagingStudy, CodeableConcept> =
    SearchParam(
      name = "reason-concept",
      type = SearchParamType.Token,
      expression = "ImagingStudy.reason.concept",
      extractor = { resource -> resource.reason.mapNotNull { it.concept } },
    )

  public val reasonReference: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "reason-reference",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.reason.reference",
      target =
        listOf(
          DocumentReference::class,
          Observation::class,
          DiagnosticReport::class,
          Condition::class,
        ),
      extractor = { resource -> resource.reason.mapNotNull { it.reference } },
    )

  public val referrer: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "referrer",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.referrer",
      target = listOf(PractitionerRole::class, Practitioner::class),
      extractor = { resource -> listOfNotNull(resource.referrer) },
    )

  public val series: SearchParam<ImagingStudy, Id> =
    SearchParam(
      name = "series",
      type = SearchParamType.Token,
      expression = "ImagingStudy.series.uid",
      extractor = { resource -> resource.series.map { it.uid } },
    )

  public val started: SearchParam<ImagingStudy, DateTime> =
    SearchParam(
      name = "started",
      type = SearchParamType.Date,
      expression = "ImagingStudy.started",
      extractor = { resource -> listOfNotNull(resource.started) },
    )

  public val status: SearchParam<ImagingStudy, Enumeration<ImagingStudyStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "ImagingStudy.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<ImagingStudy, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "ImagingStudy.subject",
      target = listOf(Device::class, Group::class, Patient::class),
      extractor = { resource -> listOf(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<ImagingStudy, *>> = listOf()

  /**
   * Supported search parameters for the ImagingStudy resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<ImagingStudy, *>> =
    listOf(
      basedOn,
      bodySite,
      bodyStructure,
      dicomClass,
      encounter,
      endpoint,
      identifier,
      instance,
      modality,
      patient,
      performer,
      procedure,
      reasonConcept,
      reasonReference,
      referrer,
      series,
      started,
      status,
      subject,
    )
}
