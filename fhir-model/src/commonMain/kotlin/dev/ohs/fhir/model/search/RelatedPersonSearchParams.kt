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

import dev.ohs.fhir.model.Address
import dev.ohs.fhir.model.Boolean
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.ContactPoint
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.HumanName
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.terminologies.AddressUse
import dev.ohs.fhir.model.terminologies.AdministrativeGender
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [RelatedPerson] resource type. */
public object RelatedPersonSearchParams {
  public val active: SearchParam<RelatedPerson, Boolean> =
    SearchParam(
      name = "active",
      type = SearchParamType.Token,
      expression = "RelatedPerson.active",
      extractor = { resource -> listOfNotNull(resource.active) },
    )

  public val address: SearchParam<RelatedPerson, Address> =
    SearchParam(
      name = "address",
      type = SearchParamType.String,
      expression = "RelatedPerson.address",
      extractor = { resource -> resource.address },
    )

  public val addressCity: SearchParam<RelatedPerson, String> =
    SearchParam(
      name = "address-city",
      type = SearchParamType.String,
      expression = "RelatedPerson.address.city",
      extractor = { resource -> resource.address.mapNotNull { it.city } },
    )

  public val addressCountry: SearchParam<RelatedPerson, String> =
    SearchParam(
      name = "address-country",
      type = SearchParamType.String,
      expression = "RelatedPerson.address.country",
      extractor = { resource -> resource.address.mapNotNull { it.country } },
    )

  public val addressPostalcode: SearchParam<RelatedPerson, String> =
    SearchParam(
      name = "address-postalcode",
      type = SearchParamType.String,
      expression = "RelatedPerson.address.postalCode",
      extractor = { resource -> resource.address.mapNotNull { it.postalCode } },
    )

  public val addressState: SearchParam<RelatedPerson, String> =
    SearchParam(
      name = "address-state",
      type = SearchParamType.String,
      expression = "RelatedPerson.address.state",
      extractor = { resource -> resource.address.mapNotNull { it.state } },
    )

  public val addressUse: SearchParam<RelatedPerson, Enumeration<AddressUse>> =
    SearchParam(
      name = "address-use",
      type = SearchParamType.Token,
      expression = "RelatedPerson.address.use",
      extractor = { resource -> resource.address.mapNotNull { it.use } },
    )

  public val birthdate: SearchParam<RelatedPerson, Date> =
    SearchParam(
      name = "birthdate",
      type = SearchParamType.Date,
      expression = "RelatedPerson.birthDate",
      extractor = { resource -> listOfNotNull(resource.birthDate) },
    )

  public val email: SearchParam<RelatedPerson, ContactPoint> =
    SearchParam(
      name = "email",
      type = SearchParamType.Token,
      expression = "RelatedPerson.telecom.where(system='email')",
      extractor = { resource ->
        resource.telecom.filter { it.system?.value?.toString() == "email" }
      },
    )

  public val family: SearchParam<RelatedPerson, String> =
    SearchParam(
      name = "family",
      type = SearchParamType.String,
      expression = "RelatedPerson.name.family",
      extractor = { resource -> resource.name.mapNotNull { it.family } },
    )

  public val gender: SearchParam<RelatedPerson, Enumeration<AdministrativeGender>> =
    SearchParam(
      name = "gender",
      type = SearchParamType.Token,
      expression = "RelatedPerson.gender",
      extractor = { resource -> listOfNotNull(resource.gender) },
    )

  public val given: SearchParam<RelatedPerson, String> =
    SearchParam(
      name = "given",
      type = SearchParamType.String,
      expression = "RelatedPerson.name.given",
      extractor = { resource -> resource.name.flatMap { it.given } },
    )

  public val identifier: SearchParam<RelatedPerson, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "RelatedPerson.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val name: SearchParam<RelatedPerson, HumanName> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "RelatedPerson.name",
      extractor = { resource -> resource.name },
    )

  public val patient: SearchParam<RelatedPerson, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "RelatedPerson.patient",
      target = listOf(Patient::class),
      extractor = { resource -> listOf(resource.patient) },
    )

  public val phone: SearchParam<RelatedPerson, ContactPoint> =
    SearchParam(
      name = "phone",
      type = SearchParamType.Token,
      expression = "RelatedPerson.telecom.where(system='phone')",
      extractor = { resource ->
        resource.telecom.filter { it.system?.value?.toString() == "phone" }
      },
    )

  public val phonetic: SearchParam<RelatedPerson, HumanName> =
    SearchParam(
      name = "phonetic",
      type = SearchParamType.String,
      expression = "RelatedPerson.name",
      extractor = { resource -> resource.name },
    )

  public val relationship: SearchParam<RelatedPerson, CodeableConcept> =
    SearchParam(
      name = "relationship",
      type = SearchParamType.Token,
      expression = "RelatedPerson.relationship",
      extractor = { resource -> resource.relationship },
    )

  public val role: SearchParam<RelatedPerson, CodeableConcept> =
    SearchParam(
      name = "role",
      type = SearchParamType.Token,
      expression = "RelatedPerson.role",
      extractor = { resource -> resource.role },
    )

  public val telecom: SearchParam<RelatedPerson, ContactPoint> =
    SearchParam(
      name = "telecom",
      type = SearchParamType.Token,
      expression = "RelatedPerson.telecom",
      extractor = { resource -> resource.telecom },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<RelatedPerson, *>> = listOf()

  /**
   * Supported search parameters for the RelatedPerson resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<RelatedPerson, *>> =
    listOf(
      active,
      address,
      addressCity,
      addressCountry,
      addressPostalcode,
      addressState,
      addressUse,
      birthdate,
      email,
      family,
      gender,
      given,
      identifier,
      name,
      patient,
      phone,
      phonetic,
      relationship,
      role,
      telecom,
    )
}
