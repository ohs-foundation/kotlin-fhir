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

import dev.ohs.fhir.model.BodyStructure
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.NotImplementedError
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [BodyStructure] resource type. */
public object BodyStructureSearchParams {
  public val excludedStructure: SearchParam<BodyStructure, Any> =
    SearchParam(
      name = "excluded-structure",
      type = SearchParamType.Token,
      expression = "BodyStructure.excludedStructure.structure",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'excluded-structure' has expression 'BodyStructure.excludedStructure.structure' which is not yet supported."
        )
      },
    )

  public val identifier: SearchParam<BodyStructure, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "BodyStructure.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val includedStructure: SearchParam<BodyStructure, CodeableConcept> =
    SearchParam(
      name = "included-structure",
      type = SearchParamType.Token,
      expression = "BodyStructure.includedStructure.structure",
      extractor = { resource -> resource.includedStructure.map { it.structure } },
    )

  public val morphology: SearchParam<BodyStructure, CodeableConcept> =
    SearchParam(
      name = "morphology",
      type = SearchParamType.Token,
      expression = "BodyStructure.includedStructure.morphology",
      extractor = { resource -> resource.includedStructure.flatMap { it.morphology } },
    )

  public val patient: SearchParam<BodyStructure, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "BodyStructure.patient",
      target = listOf(Patient::class),
      extractor = { resource -> listOfNotNull(resource.patient) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<BodyStructure, *>> = listOf(excludedStructure)

  /**
   * Supported search parameters for the BodyStructure resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<BodyStructure, *>> =
    listOf(identifier, includedStructure, morphology, patient)
}
