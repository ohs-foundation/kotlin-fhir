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
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.SubstanceDefinition
import dev.ohs.fhir.model.terminologies.MedicationStatusCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Medication] resource type. */
public object MedicationSearchParams {
  public val code: SearchParam<Medication, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "Medication.code",
      extractor = { resource -> listOfNotNull(resource.code) },
    )

  public val expirationDate: SearchParam<Medication, DateTime> =
    SearchParam(
      name = "expiration-date",
      type = SearchParamType.Date,
      expression = "Medication.instance.expirationDate",
      extractor = { resource -> listOfNotNull(resource.instance?.expirationDate) },
    )

  public val form: SearchParam<Medication, CodeableConcept> =
    SearchParam(
      name = "form",
      type = SearchParamType.Token,
      expression = "Medication.doseForm",
      extractor = { resource -> listOfNotNull(resource.doseForm) },
    )

  public val identifier: SearchParam<Medication, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Medication.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val ingredient: SearchParam<Medication, Reference> =
    SearchParam(
      name = "ingredient",
      type = SearchParamType.Reference,
      expression = "Medication.ingredient.item.reference",
      target = listOf(Substance::class, SubstanceDefinition::class, Medication::class),
      extractor = { resource -> resource.ingredient.map { it.item }.mapNotNull { it.reference } },
    )

  public val ingredientCode: SearchParam<Medication, CodeableConcept> =
    SearchParam(
      name = "ingredient-code",
      type = SearchParamType.Token,
      expression = "Medication.ingredient.item.concept",
      extractor = { resource -> resource.ingredient.map { it.item }.mapNotNull { it.concept } },
    )

  public val lotNumber: SearchParam<Medication, String> =
    SearchParam(
      name = "lot-number",
      type = SearchParamType.Token,
      expression = "Medication.instance.lotNumber",
      extractor = { resource -> listOfNotNull(resource.instance?.lotNumber) },
    )

  public val marketingauthorizationholder: SearchParam<Medication, Reference> =
    SearchParam(
      name = "marketingauthorizationholder",
      type = SearchParamType.Reference,
      expression = "Medication.marketingAuthorizationHolder",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.marketingAuthorizationHolder) },
    )

  public val serialNumber: SearchParam<Medication, Identifier> =
    SearchParam(
      name = "serial-number",
      type = SearchParamType.Token,
      expression = "Medication.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val status: SearchParam<Medication, Enumeration<MedicationStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Medication.status",
      extractor = { resource -> listOfNotNull(resource.status) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Medication, *>> = listOf()

  /**
   * Supported search parameters for the Medication resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Medication, *>> =
    listOf(
      code,
      expirationDate,
      form,
      identifier,
      ingredient,
      ingredientCode,
      lotNumber,
      marketingauthorizationholder,
      serialNumber,
      status,
    )
}
