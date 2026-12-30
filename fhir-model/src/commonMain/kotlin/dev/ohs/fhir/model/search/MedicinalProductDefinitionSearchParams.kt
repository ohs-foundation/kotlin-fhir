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

import dev.ohs.fhir.model.ActivityDefinition
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.DocumentReference
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.MedicinalProductDefinition
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.PlanDefinition
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Quantity
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [MedicinalProductDefinition] resource type. */
public object MedicinalProductDefinitionSearchParams {
  public val characteristic: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "characteristic",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.characteristic.value.ofType(CodeableConcept)",
      extractor = { resource ->
        resource.characteristic.mapNotNull {
          (it.`value` as? MedicinalProductDefinition.Characteristic.Value.CodeableConcept)?.value
        }
      },
    )

  public val characteristicDate: SearchParam<MedicinalProductDefinition, Date> =
    SearchParam(
      name = "characteristic-date",
      type = SearchParamType.Date,
      expression = "MedicinalProductDefinition.characteristic.value.ofType(date)",
      extractor = { resource ->
        resource.characteristic.mapNotNull {
          (it.`value` as? MedicinalProductDefinition.Characteristic.Value.Date)?.value
        }
      },
    )

  public val characteristicQuantity: SearchParam<MedicinalProductDefinition, Quantity> =
    SearchParam(
      name = "characteristic-quantity",
      type = SearchParamType.Quantity,
      expression = "MedicinalProductDefinition.characteristic.value.ofType(Quantity)",
      extractor = { resource ->
        resource.characteristic.mapNotNull {
          (it.`value` as? MedicinalProductDefinition.Characteristic.Value.Quantity)?.value
        }
      },
    )

  public val characteristicString: SearchParam<MedicinalProductDefinition, Markdown> =
    SearchParam(
      name = "characteristic-string",
      type = SearchParamType.String,
      expression = "MedicinalProductDefinition.characteristic.value.ofType(markdown)",
      extractor = { resource ->
        resource.characteristic.mapNotNull {
          (it.`value` as? MedicinalProductDefinition.Characteristic.Value.Markdown)?.value
        }
      },
    )

  public val characteristicType: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "characteristic-type",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.characteristic.type",
      extractor = { resource -> resource.characteristic.map { it.type } },
    )

  public val contact: SearchParam<MedicinalProductDefinition, Reference> =
    SearchParam(
      name = "contact",
      type = SearchParamType.Reference,
      expression = "MedicinalProductDefinition.contact.contact",
      target = listOf(Organization::class, PractitionerRole::class),
      extractor = { resource -> resource.contact.map { it.contact } },
    )

  public val domain: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "domain",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.domain",
      extractor = { resource -> listOfNotNull(resource.domain) },
    )

  public val identifier: SearchParam<MedicinalProductDefinition, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val ingredient: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "ingredient",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.ingredient",
      extractor = { resource -> resource.ingredient },
    )

  public val masterFile: SearchParam<MedicinalProductDefinition, Reference> =
    SearchParam(
      name = "master-file",
      type = SearchParamType.Reference,
      expression = "MedicinalProductDefinition.masterFile",
      target = listOf(DocumentReference::class),
      extractor = { resource -> resource.masterFile },
    )

  public val name: SearchParam<MedicinalProductDefinition, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "MedicinalProductDefinition.name.productName",
      extractor = { resource -> resource.name.map { it.productName } },
    )

  public val nameCountry: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "name-country",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.name.usage.country",
      extractor = { resource -> resource.name.flatMap { it.usage }.map { it.country } },
    )

  public val nameLanguage: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "name-language",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.name.usage.language",
      extractor = { resource -> resource.name.flatMap { it.usage }.mapNotNull { it.language } },
    )

  public val operationOrganization: SearchParam<MedicinalProductDefinition, Reference> =
    SearchParam(
      name = "operation-organization",
      type = SearchParamType.Reference,
      expression = "MedicinalProductDefinition.operation.organization",
      target = listOf(Organization::class),
      extractor = { resource -> resource.operation.flatMap { it.organization } },
    )

  public val operationOrganizationType:
    SearchParam<MedicinalProductDefinition, MedicinalProductDefinition.Operation> =
    SearchParam(
      name = "operation-organization-type",
      type = SearchParamType.Composite,
      expression = "MedicinalProductDefinition.operation",
      extractor = { resource -> resource.operation },
    )

  public val operationOrganizationTypeCode:
    SearchParam<MedicinalProductDefinition, MedicinalProductDefinition.Operation> =
    SearchParam(
      name = "operation-organization-type-code",
      type = SearchParamType.Composite,
      expression = "MedicinalProductDefinition.operation",
      extractor = { resource -> resource.operation },
    )

  public val operationType: SearchParam<MedicinalProductDefinition, Reference> =
    SearchParam(
      name = "operation-type",
      type = SearchParamType.Reference,
      expression = "MedicinalProductDefinition.operation.type.reference",
      target = listOf(ActivityDefinition::class, PlanDefinition::class),
      extractor = { resource ->
        resource.operation.mapNotNull { it.type }.mapNotNull { it.reference }
      },
    )

  public val operationTypeCode: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "operation-type-code",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.operation.type.concept",
      extractor = { resource ->
        resource.operation.mapNotNull { it.type }.mapNotNull { it.concept }
      },
    )

  public val productClassification: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "product-classification",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.classification",
      extractor = { resource -> resource.classification },
    )

  public val status: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.status",
      extractor = { resource -> listOfNotNull(resource.status) },
    )

  public val type: SearchParam<MedicinalProductDefinition, CodeableConcept> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "MedicinalProductDefinition.type",
      extractor = { resource -> listOfNotNull(resource.type) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<MedicinalProductDefinition, *>> = listOf()

  /**
   * Supported search parameters for the MedicinalProductDefinition resource type. Iterating `all`
   * and calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded
   * from this list.
   */
  public val all: List<SearchParam<MedicinalProductDefinition, *>> =
    listOf(
      characteristic,
      characteristicDate,
      characteristicQuantity,
      characteristicString,
      characteristicType,
      contact,
      domain,
      identifier,
      ingredient,
      masterFile,
      name,
      nameCountry,
      nameLanguage,
      operationOrganization,
      operationOrganizationType,
      operationOrganizationTypeCode,
      operationType,
      operationTypeCode,
      productClassification,
      status,
      type,
    )
}
