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

import dev.ohs.fhir.model.Boolean
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Coding
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.EvidenceVariable
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.UsageContext
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.NotImplementedError
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [EvidenceVariable] resource type. */
public object EvidenceVariableSearchParams {
  public val context: SearchParam<EvidenceVariable, CodeableConcept> =
    SearchParam(
      name = "context",
      type = SearchParamType.Token,
      expression = "(EvidenceVariable.useContext.value.ofType(CodeableConcept))",
      extractor = { resource ->
        resource.useContext.mapNotNull {
          (it.`value` as? UsageContext.Value.CodeableConcept)?.value
        }
      },
    )

  public val contextQuantity: SearchParam<EvidenceVariable, Any> =
    SearchParam(
      name = "context-quantity",
      type = SearchParamType.Quantity,
      expression =
        "(EvidenceVariable.useContext.value.ofType(Quantity)) | (EvidenceVariable.useContext.value.ofType(Range))",
      extractor = { resource ->
        buildList {
            addAll(
              resource.useContext.mapNotNull { (it.`value` as? UsageContext.Value.Quantity)?.value }
            )
            addAll(
              resource.useContext.mapNotNull { (it.`value` as? UsageContext.Value.Range)?.value }
            )
          }
          .distinct()
      },
    )

  public val contextType: SearchParam<EvidenceVariable, Coding> =
    SearchParam(
      name = "context-type",
      type = SearchParamType.Token,
      expression = "EvidenceVariable.useContext.code",
      extractor = { resource -> resource.useContext.map { it.code } },
    )

  public val contextTypeQuantity: SearchParam<EvidenceVariable, UsageContext> =
    SearchParam(
      name = "context-type-quantity",
      type = SearchParamType.Composite,
      expression = "EvidenceVariable.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val contextTypeValue: SearchParam<EvidenceVariable, UsageContext> =
    SearchParam(
      name = "context-type-value",
      type = SearchParamType.Composite,
      expression = "EvidenceVariable.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val date: SearchParam<EvidenceVariable, DateTime> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "EvidenceVariable.date",
      extractor = { resource -> listOfNotNull(resource.date) },
    )

  public val description: SearchParam<EvidenceVariable, Markdown> =
    SearchParam(
      name = "description",
      type = SearchParamType.String,
      expression = "EvidenceVariable.description",
      extractor = { resource -> listOfNotNull(resource.description) },
    )

  public val experimental: SearchParam<EvidenceVariable, Boolean> =
    SearchParam(
      name = "experimental",
      type = SearchParamType.Token,
      expression = "EvidenceVariable.experimental",
      extractor = { resource -> listOfNotNull(resource.experimental) },
    )

  public val identifier: SearchParam<EvidenceVariable, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "EvidenceVariable.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val name: SearchParam<EvidenceVariable, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "EvidenceVariable.name",
      extractor = { resource -> listOfNotNull(resource.name) },
    )

  public val publisher: SearchParam<EvidenceVariable, String> =
    SearchParam(
      name = "publisher",
      type = SearchParamType.String,
      expression = "EvidenceVariable.publisher",
      extractor = { resource -> listOfNotNull(resource.publisher) },
    )

  public val status: SearchParam<EvidenceVariable, Enumeration<PublicationStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "EvidenceVariable.status",
      extractor = { resource -> listOfNotNull(resource.status) },
    )

  public val title: SearchParam<EvidenceVariable, String> =
    SearchParam(
      name = "title",
      type = SearchParamType.String,
      expression = "EvidenceVariable.title",
      extractor = { resource -> listOfNotNull(resource.title) },
    )

  public val topic: SearchParam<EvidenceVariable, Any> =
    SearchParam(
      name = "topic",
      type = SearchParamType.Token,
      expression =
        "ActivityDefinition.topic | CodeSystem.topic | ConceptMap.topic | EventDefinition.topic | Library.topic | Measure.topic | NamingSystem.topic | PlanDefinition.topic | ValueSet.topic",
      extractor = {
        throw NotImplementedError(
          "Search parameter 'topic' has expression 'ActivityDefinition.topic | CodeSystem.topic | ConceptMap.topic | EventDefinition.topic | Library.topic | Measure.topic | NamingSystem.topic | PlanDefinition.topic | ValueSet.topic' which is not yet supported."
        )
      },
    )

  public val url: SearchParam<EvidenceVariable, Uri> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "EvidenceVariable.url",
      extractor = { resource -> listOfNotNull(resource.url) },
    )

  public val version: SearchParam<EvidenceVariable, String> =
    SearchParam(
      name = "version",
      type = SearchParamType.Token,
      expression = "EvidenceVariable.version",
      extractor = { resource -> listOfNotNull(resource.version) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<EvidenceVariable, *>> = listOf(topic)

  /**
   * Supported search parameters for the EvidenceVariable resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<EvidenceVariable, *>> =
    listOf(
      context,
      contextQuantity,
      contextType,
      contextTypeQuantity,
      contextTypeValue,
      date,
      description,
      experimental,
      identifier,
      name,
      publisher,
      status,
      title,
      url,
      version,
    )
}
