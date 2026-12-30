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

import dev.ohs.fhir.model.BiologicallyDerivedProduct
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DeviceAssociation
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.NutritionProduct
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Period
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.Specimen
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.terminologies.DeviceAssociationStatusCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [DeviceAssociation] resource type. */
public object DeviceAssociationSearchParams {
  public val date: SearchParam<DeviceAssociation, Period> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "DeviceAssociation.period",
      extractor = { resource -> listOfNotNull(resource.period) },
    )

  public val device: SearchParam<DeviceAssociation, Reference> =
    SearchParam(
      name = "device",
      type = SearchParamType.Reference,
      expression = "DeviceAssociation.device",
      target = listOf(Device::class),
      extractor = { resource -> listOf(resource.device) },
    )

  public val focus: SearchParam<DeviceAssociation, Reference> =
    SearchParam(
      name = "focus",
      type = SearchParamType.Reference,
      expression = "DeviceAssociation.focus",
      target =
        listOf(
          CareTeam::class,
          Device::class,
          Organization::class,
          RelatedPerson::class,
          BiologicallyDerivedProduct::class,
          Group::class,
          Practitioner::class,
          Specimen::class,
          Substance::class,
          Location::class,
          NutritionProduct::class,
          PractitionerRole::class,
          Medication::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.focus) },
    )

  public val identifier: SearchParam<DeviceAssociation, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "DeviceAssociation.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val patient: SearchParam<DeviceAssociation, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "DeviceAssociation.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val relationship: SearchParam<DeviceAssociation, CodeableConcept> =
    SearchParam(
      name = "relationship",
      type = SearchParamType.Token,
      expression = "DeviceAssociation.relationship",
      extractor = { resource -> listOf(resource.relationship) },
    )

  public val status: SearchParam<DeviceAssociation, Enumeration<DeviceAssociationStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "DeviceAssociation.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<DeviceAssociation, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "DeviceAssociation.subject",
      target =
        listOf(
          CareTeam::class,
          Device::class,
          Organization::class,
          BiologicallyDerivedProduct::class,
          Group::class,
          Practitioner::class,
          Specimen::class,
          Substance::class,
          Location::class,
          NutritionProduct::class,
          PractitionerRole::class,
          Medication::class,
          Patient::class,
        ),
      extractor = { resource -> listOf(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<DeviceAssociation, *>> = listOf()

  /**
   * Supported search parameters for the DeviceAssociation resource type. Iterating `all` and
   * calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from
   * this list.
   */
  public val all: List<SearchParam<DeviceAssociation, *>> =
    listOf(date, device, focus, identifier, patient, relationship, status, subject)
}
