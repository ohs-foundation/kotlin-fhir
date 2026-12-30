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
import dev.ohs.fhir.model.ClaimResponse
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.terminologies.ClaimProcessingCodes
import dev.ohs.fhir.model.terminologies.FinancialResourceStatusCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import dev.ohs.fhir.model.terminologies.Use
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [ClaimResponse] resource type. */
public object ClaimResponseSearchParams {
  public val created: SearchParam<ClaimResponse, DateTime> =
    SearchParam(
      name = "created",
      type = SearchParamType.Date,
      expression = "ClaimResponse.created",
      extractor = { resource -> listOf(resource.created) },
    )

  public val disposition: SearchParam<ClaimResponse, String> =
    SearchParam(
      name = "disposition",
      type = SearchParamType.String,
      expression = "ClaimResponse.disposition",
      extractor = { resource -> listOfNotNull(resource.disposition) },
    )

  public val group: SearchParam<ClaimResponse, Reference> =
    SearchParam(
      name = "group",
      type = SearchParamType.Reference,
      expression =
        "ClaimResponse.subject.where(resolve() is Group) | ClaimResponse.addItem.subject.where(resolve() is Group)",
      target = listOf(Group::class),
      extractor = { resource ->
        buildList {
            addAll(
              listOf(resource.subject).filter { it.reference?.value?.contains("Group/") == true }
            )
            addAll(
              resource.addItem
                .mapNotNull { it.subject }
                .filter { it.reference?.value?.contains("Group/") == true }
            )
          }
          .distinct()
      },
    )

  public val identifier: SearchParam<ClaimResponse, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "ClaimResponse.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val insurer: SearchParam<ClaimResponse, Reference> =
    SearchParam(
      name = "insurer",
      type = SearchParamType.Reference,
      expression = "ClaimResponse.insurer",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.insurer) },
    )

  public val outcome: SearchParam<ClaimResponse, Enumeration<ClaimProcessingCodes>> =
    SearchParam(
      name = "outcome",
      type = SearchParamType.Token,
      expression = "ClaimResponse.outcome",
      extractor = { resource -> listOf(resource.outcome) },
    )

  public val patient: SearchParam<ClaimResponse, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression =
        "ClaimResponse.subject.where(resolve() is Patient) | ClaimResponse.addItem.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        buildList {
            addAll(
              listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
            )
            addAll(
              resource.addItem
                .mapNotNull { it.subject }
                .filter { it.reference?.value?.contains("Patient/") == true }
            )
          }
          .distinct()
      },
    )

  public val paymentDate: SearchParam<ClaimResponse, Date> =
    SearchParam(
      name = "payment-date",
      type = SearchParamType.Date,
      expression = "ClaimResponse.payment.date",
      extractor = { resource -> listOfNotNull(resource.payment?.date) },
    )

  public val request: SearchParam<ClaimResponse, Reference> =
    SearchParam(
      name = "request",
      type = SearchParamType.Reference,
      expression = "ClaimResponse.request",
      target = listOf(Claim::class),
      extractor = { resource -> listOfNotNull(resource.request) },
    )

  public val requestor: SearchParam<ClaimResponse, Reference> =
    SearchParam(
      name = "requestor",
      type = SearchParamType.Reference,
      expression = "ClaimResponse.requestor",
      target = listOf(Organization::class, PractitionerRole::class, Practitioner::class),
      extractor = { resource -> listOfNotNull(resource.requestor) },
    )

  public val status: SearchParam<ClaimResponse, Enumeration<FinancialResourceStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "ClaimResponse.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<ClaimResponse, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "ClaimResponse.subject | ClaimResponse.addItem.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource ->
        buildList {
            addAll(listOf(resource.subject))
            addAll(resource.addItem.mapNotNull { it.subject })
          }
          .distinct()
      },
    )

  public val use: SearchParam<ClaimResponse, Enumeration<Use>> =
    SearchParam(
      name = "use",
      type = SearchParamType.Token,
      expression = "ClaimResponse.use",
      extractor = { resource -> listOf(resource.use) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<ClaimResponse, *>> = listOf()

  /**
   * Supported search parameters for the ClaimResponse resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<ClaimResponse, *>> =
    listOf(
      created,
      disposition,
      group,
      identifier,
      insurer,
      outcome,
      patient,
      paymentDate,
      request,
      requestor,
      status,
      subject,
      use,
    )
}
