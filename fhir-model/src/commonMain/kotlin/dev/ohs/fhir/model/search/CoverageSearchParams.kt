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
import dev.ohs.fhir.model.Coverage
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Period
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.terminologies.FinancialResourceStatusCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Coverage] resource type. */
public object CoverageSearchParams {
  public val beneficiary: SearchParam<Coverage, Reference> =
    SearchParam(
      name = "beneficiary",
      type = SearchParamType.Reference,
      expression = "Coverage.beneficiary",
      target = listOf(Patient::class),
      extractor = { resource -> listOf(resource.beneficiary) },
    )

  public val classType: SearchParam<Coverage, CodeableConcept> =
    SearchParam(
      name = "class-type",
      type = SearchParamType.Token,
      expression = "Coverage.class.type",
      extractor = { resource -> resource.`class`.map { it.type } },
    )

  public val classValue: SearchParam<Coverage, Identifier> =
    SearchParam(
      name = "class-value",
      type = SearchParamType.Token,
      expression = "Coverage.class.value",
      extractor = { resource -> resource.`class`.mapNotNull { it.`value` } },
    )

  public val dependent: SearchParam<Coverage, String> =
    SearchParam(
      name = "dependent",
      type = SearchParamType.String,
      expression = "Coverage.dependent",
      extractor = { resource -> listOfNotNull(resource.dependent) },
    )

  public val identifier: SearchParam<Coverage, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Coverage.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val insurer: SearchParam<Coverage, Reference> =
    SearchParam(
      name = "insurer",
      type = SearchParamType.Reference,
      expression = "Coverage.insurer",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.insurer) },
    )

  public val patient: SearchParam<Coverage, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "Coverage.beneficiary",
      target = listOf(Patient::class),
      extractor = { resource -> listOf(resource.beneficiary) },
    )

  public val paymentbyParty: SearchParam<Coverage, Reference> =
    SearchParam(
      name = "paymentby-party",
      type = SearchParamType.Reference,
      expression = "Coverage.paymentBy.party",
      target = listOf(Organization::class, RelatedPerson::class, Patient::class),
      extractor = { resource -> resource.paymentBy.map { it.party } },
    )

  public val period: SearchParam<Coverage, Period> =
    SearchParam(
      name = "period",
      type = SearchParamType.Date,
      expression = "Coverage.period",
      extractor = { resource -> listOfNotNull(resource.period) },
    )

  public val policyHolder: SearchParam<Coverage, Reference> =
    SearchParam(
      name = "policy-holder",
      type = SearchParamType.Reference,
      expression = "Coverage.policyHolder",
      target = listOf(Organization::class, RelatedPerson::class, Patient::class),
      extractor = { resource -> listOfNotNull(resource.policyHolder) },
    )

  public val status: SearchParam<Coverage, Enumeration<FinancialResourceStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Coverage.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subscriber: SearchParam<Coverage, Reference> =
    SearchParam(
      name = "subscriber",
      type = SearchParamType.Reference,
      expression = "Coverage.subscriber",
      target = listOf(RelatedPerson::class, Patient::class),
      extractor = { resource -> listOfNotNull(resource.subscriber) },
    )

  public val subscriberid: SearchParam<Coverage, Identifier> =
    SearchParam(
      name = "subscriberid",
      type = SearchParamType.Token,
      expression = "Coverage.subscriberId",
      extractor = { resource -> resource.subscriberId },
    )

  public val type: SearchParam<Coverage, CodeableConcept> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "Coverage.type",
      extractor = { resource -> listOfNotNull(resource.type) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Coverage, *>> = listOf()

  /**
   * Supported search parameters for the Coverage resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Coverage, *>> =
    listOf(
      beneficiary,
      classType,
      classValue,
      dependent,
      identifier,
      insurer,
      patient,
      paymentbyParty,
      period,
      policyHolder,
      status,
      subscriber,
      subscriberid,
      type,
    )
}
