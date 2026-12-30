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
import dev.ohs.fhir.model.Boolean
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.MedicinalProductDefinition
import dev.ohs.fhir.model.NutritionProduct
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.Specimen
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Substance
import dev.ohs.fhir.model.SubstanceDefinition
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.terminologies.GroupMembershipBasis
import dev.ohs.fhir.model.terminologies.GroupType
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Group] resource type. */
public object GroupSearchParams {
  public val characteristic: SearchParam<Group, CodeableConcept> =
    SearchParam(
      name = "characteristic",
      type = SearchParamType.Token,
      expression = "Group.characteristic.code",
      extractor = { resource -> resource.characteristic.map { it.code } },
    )

  public val characteristicQuantity: SearchParam<Group, Group.Characteristic> =
    SearchParam(
      name = "characteristic-quantity",
      type = SearchParamType.Composite,
      expression = "Group.characteristic",
      extractor = { resource -> resource.characteristic },
    )

  public val characteristicReference: SearchParam<Group, Group.Characteristic> =
    SearchParam(
      name = "characteristic-reference",
      type = SearchParamType.Composite,
      expression = "Group.characteristic",
      extractor = { resource -> resource.characteristic },
    )

  public val characteristicValue: SearchParam<Group, Group.Characteristic> =
    SearchParam(
      name = "characteristic-value",
      type = SearchParamType.Composite,
      expression = "Group.characteristic",
      extractor = { resource -> resource.characteristic },
    )

  public val code: SearchParam<Group, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "Group.code",
      extractor = { resource -> listOfNotNull(resource.code) },
    )

  public val exclude: SearchParam<Group, Boolean> =
    SearchParam(
      name = "exclude",
      type = SearchParamType.Token,
      expression = "Group.characteristic.exclude",
      extractor = { resource -> resource.characteristic.map { it.exclude } },
    )

  public val experimental: SearchParam<Group, Boolean> =
    SearchParam(
      name = "experimental",
      type = SearchParamType.Token,
      expression = "Group.experimental",
      extractor = { resource -> listOfNotNull(resource.experimental) },
    )

  public val identifier: SearchParam<Group, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Group.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val managingEntity: SearchParam<Group, Reference> =
    SearchParam(
      name = "managing-entity",
      type = SearchParamType.Reference,
      expression = "Group.managingEntity",
      target =
        listOf(
          Organization::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
        ),
      extractor = { resource -> listOfNotNull(resource.managingEntity) },
    )

  public val member: SearchParam<Group, Reference> =
    SearchParam(
      name = "member",
      type = SearchParamType.Reference,
      expression = "Group.member.entity",
      target =
        listOf(
          CareTeam::class,
          Device::class,
          Organization::class,
          RelatedPerson::class,
          Group::class,
          Practitioner::class,
          BiologicallyDerivedProduct::class,
          Specimen::class,
          Substance::class,
          SubstanceDefinition::class,
          Location::class,
          MedicinalProductDefinition::class,
          HealthcareService::class,
          PractitionerRole::class,
          NutritionProduct::class,
          Patient::class,
          Medication::class,
        ),
      extractor = { resource -> resource.member.map { it.entity } },
    )

  public val membership: SearchParam<Group, Enumeration<GroupMembershipBasis>> =
    SearchParam(
      name = "membership",
      type = SearchParamType.Token,
      expression = "Group.membership",
      extractor = { resource -> listOfNotNull(resource.membership) },
    )

  public val name: SearchParam<Group, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "Group.name",
      extractor = { resource -> listOfNotNull(resource.name) },
    )

  public val quantity: SearchParam<Group, Any> =
    SearchParam(
      name = "quantity",
      type = SearchParamType.Quantity,
      expression =
        "(Group.characteristic.value.ofType(Quantity)) | (Group.characteristic.value.ofType(Range))",
      extractor = { resource ->
        buildList {
            addAll(
              resource.characteristic.mapNotNull {
                (it.`value` as? Group.Characteristic.Value.Quantity)?.value
              }
            )
            addAll(
              resource.characteristic.mapNotNull {
                (it.`value` as? Group.Characteristic.Value.Range)?.value
              }
            )
          }
          .distinct()
      },
    )

  public val status: SearchParam<Group, Enumeration<PublicationStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Group.status",
      extractor = { resource -> listOfNotNull(resource.status) },
    )

  public val type: SearchParam<Group, Enumeration<GroupType>> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "Group.type",
      extractor = { resource -> listOfNotNull(resource.type) },
    )

  public val url: SearchParam<Group, Uri> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "Group.url",
      extractor = { resource -> listOfNotNull(resource.url) },
    )

  public val `value`: SearchParam<Group, Any> =
    SearchParam(
      name = "value",
      type = SearchParamType.Token,
      expression =
        "(Group.characteristic.value.ofType(CodeableConcept)) | (Group.characteristic.value.ofType(boolean))",
      extractor = { resource ->
        buildList {
            addAll(
              resource.characteristic.mapNotNull {
                (it.`value` as? Group.Characteristic.Value.CodeableConcept)?.value
              }
            )
            addAll(
              resource.characteristic.mapNotNull {
                (it.`value` as? Group.Characteristic.Value.Boolean)?.value
              }
            )
          }
          .distinct()
      },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Group, *>> = listOf()

  /**
   * Supported search parameters for the Group resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Group, *>> =
    listOf(
      characteristic,
      characteristicQuantity,
      characteristicReference,
      characteristicValue,
      code,
      exclude,
      experimental,
      identifier,
      managingEntity,
      member,
      membership,
      name,
      quantity,
      status,
      type,
      url,
      `value`,
    )
}
