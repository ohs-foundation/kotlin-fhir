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

import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Period
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.terminologies.CareTeamStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [CareTeam] resource type. */
public object CareTeamSearchParams {
  public val category: SearchParam<CareTeam, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "CareTeam.category",
      extractor = { resource -> resource.category },
    )

  public val date: SearchParam<CareTeam, Period> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "CareTeam.period",
      extractor = { resource -> listOfNotNull(resource.period) },
    )

  public val identifier: SearchParam<CareTeam, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "CareTeam.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val name: SearchParam<CareTeam, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression =
        "CareTeam.name | CareTeam.extension('http://hl7.org/fhir/StructureDefinition/careteam-alias').value",
      extractor = { resource -> listOfNotNull(resource.name) },
    )

  public val participant: SearchParam<CareTeam, Reference> =
    SearchParam(
      name = "participant",
      type = SearchParamType.Reference,
      expression = "CareTeam.participant.member",
      target =
        listOf(
          HealthcareService::class,
          Organization::class,
          CareTeam::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Group::class,
          Patient::class,
        ),
      extractor = { resource -> resource.participant.mapNotNull { it.member } },
    )

  public val patient: SearchParam<CareTeam, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "CareTeam.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val status: SearchParam<CareTeam, Enumeration<CareTeamStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "CareTeam.status",
      extractor = { resource -> listOfNotNull(resource.status) },
    )

  public val subject: SearchParam<CareTeam, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "CareTeam.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<CareTeam, *>> = listOf()

  /**
   * Supported search parameters for the CareTeam resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<CareTeam, *>> =
    listOf(category, date, identifier, name, participant, patient, status, subject)
}
