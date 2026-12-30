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

import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.VisionPrescription
import dev.ohs.fhir.model.terminologies.FinancialResourceStatusCodes
import dev.ohs.fhir.model.terminologies.RequestIntent
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [VisionPrescription] resource type. */
public object VisionPrescriptionSearchParams {
  public val datewritten: SearchParam<VisionPrescription, DateTime> =
    SearchParam(
      name = "datewritten",
      type = SearchParamType.Date,
      expression = "VisionPrescription.dateWritten",
      extractor = { resource -> listOf(resource.dateWritten) },
    )

  public val encounter: SearchParam<VisionPrescription, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "VisionPrescription.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val identifier: SearchParam<VisionPrescription, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "VisionPrescription.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val intent: SearchParam<VisionPrescription, Enumeration<RequestIntent>> =
    SearchParam(
      name = "intent",
      type = SearchParamType.Token,
      expression = "VisionPrescription.intent",
      extractor = { resource -> listOf(resource.intent) },
    )

  public val patient: SearchParam<VisionPrescription, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "VisionPrescription.patient",
      target = listOf(Patient::class),
      extractor = { resource -> listOf(resource.patient) },
    )

  public val prescriber: SearchParam<VisionPrescription, Reference> =
    SearchParam(
      name = "prescriber",
      type = SearchParamType.Reference,
      expression = "VisionPrescription.prescriber",
      target = listOf(PractitionerRole::class, Practitioner::class),
      extractor = { resource -> listOf(resource.prescriber) },
    )

  public val product: SearchParam<VisionPrescription, CodeableConcept> =
    SearchParam(
      name = "product",
      type = SearchParamType.Token,
      expression = "VisionPrescription.lensSpecification.product",
      extractor = { resource -> resource.lensSpecification.map { it.product } },
    )

  public val status: SearchParam<VisionPrescription, Enumeration<FinancialResourceStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "VisionPrescription.status",
      extractor = { resource -> listOf(resource.status) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<VisionPrescription, *>> = listOf()

  /**
   * Supported search parameters for the VisionPrescription resource type. Iterating `all` and
   * calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from
   * this list.
   */
  public val all: List<SearchParam<VisionPrescription, *>> =
    listOf(datewritten, encounter, identifier, intent, patient, prescriber, product, status)
}
