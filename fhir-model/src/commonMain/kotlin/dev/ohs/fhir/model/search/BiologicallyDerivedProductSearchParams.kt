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
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Coding
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.ServiceRequest
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [BiologicallyDerivedProduct] resource type. */
public object BiologicallyDerivedProductSearchParams {
  public val biologicalSourceEvent: SearchParam<BiologicallyDerivedProduct, Identifier> =
    SearchParam(
      name = "biological-source-event",
      type = SearchParamType.Token,
      expression = "BiologicallyDerivedProduct.biologicalSourceEvent",
      extractor = { resource -> listOfNotNull(resource.biologicalSourceEvent) },
    )

  public val code: SearchParam<BiologicallyDerivedProduct, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "BiologicallyDerivedProduct.productCode",
      extractor = { resource -> listOfNotNull(resource.productCode) },
    )

  public val collector: SearchParam<BiologicallyDerivedProduct, Reference> =
    SearchParam(
      name = "collector",
      type = SearchParamType.Reference,
      expression = "BiologicallyDerivedProduct.collection.collector",
      target = listOf(PractitionerRole::class, Practitioner::class),
      extractor = { resource -> listOfNotNull(resource.collection?.collector) },
    )

  public val identifier: SearchParam<BiologicallyDerivedProduct, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "BiologicallyDerivedProduct.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val organization: SearchParam<BiologicallyDerivedProduct, Reference> =
    SearchParam(
      name = "organization",
      type = SearchParamType.Reference,
      expression = "BiologicallyDerivedProduct.collection.sourceOrganization",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.collection?.sourceOrganization) },
    )

  public val parent: SearchParam<BiologicallyDerivedProduct, Reference> =
    SearchParam(
      name = "parent",
      type = SearchParamType.Reference,
      expression = "BiologicallyDerivedProduct.parent",
      target = listOf(BiologicallyDerivedProduct::class),
      extractor = { resource -> resource.parent },
    )

  public val patient: SearchParam<BiologicallyDerivedProduct, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "BiologicallyDerivedProduct.collection.sourcePatient",
      target = listOf(Patient::class),
      extractor = { resource -> listOfNotNull(resource.collection?.sourcePatient) },
    )

  public val productCategory: SearchParam<BiologicallyDerivedProduct, CodeableConcept> =
    SearchParam(
      name = "product-category",
      type = SearchParamType.Token,
      expression = "BiologicallyDerivedProduct.productCategory",
      extractor = { resource -> resource.productCategory },
    )

  public val productStatus: SearchParam<BiologicallyDerivedProduct, Coding> =
    SearchParam(
      name = "product-status",
      type = SearchParamType.Token,
      expression = "BiologicallyDerivedProduct.productStatus",
      extractor = { resource -> listOfNotNull(resource.productStatus) },
    )

  public val request: SearchParam<BiologicallyDerivedProduct, Reference> =
    SearchParam(
      name = "request",
      type = SearchParamType.Reference,
      expression = "BiologicallyDerivedProduct.request",
      target = listOf(ServiceRequest::class),
      extractor = { resource -> resource.request },
    )

  public val serialNumber: SearchParam<BiologicallyDerivedProduct, Identifier> =
    SearchParam(
      name = "serial-number",
      type = SearchParamType.Token,
      expression = "BiologicallyDerivedProduct.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val therapyIdentifier: SearchParam<BiologicallyDerivedProduct, Identifier> =
    SearchParam(
      name = "therapy-identifier",
      type = SearchParamType.Token,
      expression = "BiologicallyDerivedProduct.therapyIdentifier",
      extractor = { resource -> resource.therapyIdentifier },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<BiologicallyDerivedProduct, *>> = listOf()

  /**
   * Supported search parameters for the BiologicallyDerivedProduct resource type. Iterating `all`
   * and calling `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded
   * from this list.
   */
  public val all: List<SearchParam<BiologicallyDerivedProduct, *>> =
    listOf(
      biologicalSourceEvent,
      code,
      collector,
      identifier,
      organization,
      parent,
      patient,
      productCategory,
      productStatus,
      request,
      serialNumber,
      therapyIdentifier,
    )
}
