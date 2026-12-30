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
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Instant
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.Schedule
import dev.ohs.fhir.model.Slot
import dev.ohs.fhir.model.terminologies.SearchParamType
import dev.ohs.fhir.model.terminologies.SlotStatus
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Slot] resource type. */
public object SlotSearchParams {
  public val appointmentType: SearchParam<Slot, CodeableConcept> =
    SearchParam(
      name = "appointment-type",
      type = SearchParamType.Token,
      expression = "Slot.appointmentType",
      extractor = { resource -> resource.appointmentType },
    )

  public val end: SearchParam<Slot, Instant> =
    SearchParam(
      name = "end",
      type = SearchParamType.Date,
      expression = "Slot.end",
      extractor = { resource -> listOf(resource.end) },
    )

  public val identifier: SearchParam<Slot, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Slot.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val schedule: SearchParam<Slot, Reference> =
    SearchParam(
      name = "schedule",
      type = SearchParamType.Reference,
      expression = "Slot.schedule",
      target = listOf(Schedule::class),
      extractor = { resource -> listOf(resource.schedule) },
    )

  public val serviceCategory: SearchParam<Slot, CodeableConcept> =
    SearchParam(
      name = "service-category",
      type = SearchParamType.Token,
      expression = "Slot.serviceCategory",
      extractor = { resource -> resource.serviceCategory },
    )

  public val serviceType: SearchParam<Slot, CodeableConcept> =
    SearchParam(
      name = "service-type",
      type = SearchParamType.Token,
      expression = "Slot.serviceType.concept",
      extractor = { resource -> resource.serviceType.mapNotNull { it.concept } },
    )

  public val serviceTypeReference: SearchParam<Slot, Reference> =
    SearchParam(
      name = "service-type-reference",
      type = SearchParamType.Reference,
      expression = "Slot.serviceType.reference",
      target = listOf(HealthcareService::class),
      extractor = { resource -> resource.serviceType.mapNotNull { it.reference } },
    )

  public val specialty: SearchParam<Slot, CodeableConcept> =
    SearchParam(
      name = "specialty",
      type = SearchParamType.Token,
      expression = "Slot.specialty",
      extractor = { resource -> resource.specialty },
    )

  public val start: SearchParam<Slot, Instant> =
    SearchParam(
      name = "start",
      type = SearchParamType.Date,
      expression = "Slot.start",
      extractor = { resource -> listOf(resource.start) },
    )

  public val status: SearchParam<Slot, Enumeration<SlotStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Slot.status",
      extractor = { resource -> listOf(resource.status) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Slot, *>> = listOf()

  /**
   * Supported search parameters for the Slot resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Slot, *>> =
    listOf(
      appointmentType,
      end,
      identifier,
      schedule,
      serviceCategory,
      serviceType,
      serviceTypeReference,
      specialty,
      start,
      status,
    )
}
