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

import dev.ohs.fhir.model.Claim
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.terminologies.FinancialResourceStatusCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import dev.ohs.fhir.model.terminologies.Use
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Claim] resource type. */
public object ClaimSearchParams {
  public val careTeam: SearchParam<Claim, Reference> =
    SearchParam(
      name = "care-team",
      type = SearchParamType.Reference,
      expression = "Claim.careTeam.provider",
      target = listOf(Organization::class, PractitionerRole::class, Practitioner::class),
      extractor = { resource -> resource.careTeam.map { it.provider } },
    )

  public val created: SearchParam<Claim, DateTime> =
    SearchParam(
      name = "created",
      type = SearchParamType.Date,
      expression = "Claim.created",
      extractor = { resource -> listOf(resource.created) },
    )

  public val detailUdi: SearchParam<Claim, Reference> =
    SearchParam(
      name = "detail-udi",
      type = SearchParamType.Reference,
      expression = "Claim.item.detail.udi",
      target = listOf(Device::class),
      extractor = { resource -> resource.item.flatMap { it.detail }.flatMap { it.udi } },
    )

  public val encounter: SearchParam<Claim, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "Claim.item.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> resource.item.flatMap { it.encounter } },
    )

  public val enterer: SearchParam<Claim, Reference> =
    SearchParam(
      name = "enterer",
      type = SearchParamType.Reference,
      expression = "Claim.enterer",
      target =
        listOf(RelatedPerson::class, PractitionerRole::class, Practitioner::class, Patient::class),
      extractor = { resource -> listOfNotNull(resource.enterer) },
    )

  public val facility: SearchParam<Claim, Reference> =
    SearchParam(
      name = "facility",
      type = SearchParamType.Reference,
      expression = "Claim.facility",
      target = listOf(Organization::class, Location::class),
      extractor = { resource -> listOfNotNull(resource.facility) },
    )

  public val group: SearchParam<Claim, Reference> =
    SearchParam(
      name = "group",
      type = SearchParamType.Reference,
      expression =
        "Claim.subject.where(resolve() is Group) | Claim.item.subject.where(resolve() is Group)",
      target = listOf(Group::class),
      extractor = { resource ->
        buildList {
            addAll(
              listOf(resource.subject).filter { it.reference?.value?.contains("Group/") == true }
            )
            addAll(
              resource.item
                .mapNotNull { it.subject }
                .filter { it.reference?.value?.contains("Group/") == true }
            )
          }
          .distinct()
      },
    )

  public val identifier: SearchParam<Claim, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Claim.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val insurer: SearchParam<Claim, Reference> =
    SearchParam(
      name = "insurer",
      type = SearchParamType.Reference,
      expression = "Claim.insurer",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.insurer) },
    )

  public val itemUdi: SearchParam<Claim, Reference> =
    SearchParam(
      name = "item-udi",
      type = SearchParamType.Reference,
      expression = "Claim.item.udi",
      target = listOf(Device::class),
      extractor = { resource -> resource.item.flatMap { it.udi } },
    )

  public val patient: SearchParam<Claim, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression =
        "Claim.subject.where(resolve() is Patient) | Claim.item.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        buildList {
            addAll(
              listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
            )
            addAll(
              resource.item
                .mapNotNull { it.subject }
                .filter { it.reference?.value?.contains("Patient/") == true }
            )
          }
          .distinct()
      },
    )

  public val payee: SearchParam<Claim, Reference> =
    SearchParam(
      name = "payee",
      type = SearchParamType.Reference,
      expression = "Claim.payee.party",
      target =
        listOf(
          Organization::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.payee?.party) },
    )

  public val priority: SearchParam<Claim, CodeableConcept> =
    SearchParam(
      name = "priority",
      type = SearchParamType.Token,
      expression = "Claim.priority",
      extractor = { resource -> listOfNotNull(resource.priority) },
    )

  public val procedureUdi: SearchParam<Claim, Reference> =
    SearchParam(
      name = "procedure-udi",
      type = SearchParamType.Reference,
      expression = "Claim.procedure.udi",
      target = listOf(Device::class),
      extractor = { resource -> resource.procedure.flatMap { it.udi } },
    )

  public val provider: SearchParam<Claim, Reference> =
    SearchParam(
      name = "provider",
      type = SearchParamType.Reference,
      expression = "Claim.provider",
      target = listOf(Organization::class, PractitionerRole::class, Practitioner::class),
      extractor = { resource -> listOfNotNull(resource.provider) },
    )

  public val status: SearchParam<Claim, Enumeration<FinancialResourceStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Claim.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subdetailUdi: SearchParam<Claim, Reference> =
    SearchParam(
      name = "subdetail-udi",
      type = SearchParamType.Reference,
      expression = "Claim.item.detail.subDetail.udi",
      target = listOf(Device::class),
      extractor = { resource ->
        resource.item.flatMap { it.detail }.flatMap { it.subDetail }.flatMap { it.udi }
      },
    )

  public val subject: SearchParam<Claim, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "Claim.subject | Claim.item.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource ->
        buildList {
            addAll(listOf(resource.subject))
            addAll(resource.item.mapNotNull { it.subject })
          }
          .distinct()
      },
    )

  public val use: SearchParam<Claim, Enumeration<Use>> =
    SearchParam(
      name = "use",
      type = SearchParamType.Token,
      expression = "Claim.use",
      extractor = { resource -> listOf(resource.use) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Claim, *>> = listOf()

  /**
   * Supported search parameters for the Claim resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Claim, *>> =
    listOf(
      careTeam,
      created,
      detailUdi,
      encounter,
      enterer,
      facility,
      group,
      identifier,
      insurer,
      itemUdi,
      patient,
      payee,
      priority,
      procedureUdi,
      provider,
      status,
      subdetailUdi,
      subject,
      use,
    )
}
