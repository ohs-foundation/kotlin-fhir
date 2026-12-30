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
import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Coding
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.SearchParameter
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.UsageContext
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [SearchParameter] resource type. */
public object SearchParameterSearchParams {
  public val base: SearchParam<SearchParameter, Uri> =
    SearchParam(
      name = "base",
      type = SearchParamType.Token,
      expression = "SearchParameter.base",
      extractor = { resource -> resource.base },
    )

  public val code: SearchParam<SearchParameter, Code> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "SearchParameter.code",
      extractor = { resource -> listOf(resource.code) },
    )

  public val component: SearchParam<SearchParameter, Canonical> =
    SearchParam(
      name = "component",
      type = SearchParamType.Reference,
      expression = "SearchParameter.component.definition",
      target = listOf(SearchParameter::class),
      extractor = { resource -> resource.component.map { it.definition } },
    )

  public val context: SearchParam<SearchParameter, CodeableConcept> =
    SearchParam(
      name = "context",
      type = SearchParamType.Token,
      expression = "(SearchParameter.useContext.value.ofType(CodeableConcept))",
      extractor = { resource ->
        resource.useContext.mapNotNull {
          (it.`value` as? UsageContext.Value.CodeableConcept)?.value
        }
      },
    )

  public val contextQuantity: SearchParam<SearchParameter, Any> =
    SearchParam(
      name = "context-quantity",
      type = SearchParamType.Quantity,
      expression =
        "(SearchParameter.useContext.value.ofType(Quantity)) | (SearchParameter.useContext.value.ofType(Range))",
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

  public val contextType: SearchParam<SearchParameter, Coding> =
    SearchParam(
      name = "context-type",
      type = SearchParamType.Token,
      expression = "SearchParameter.useContext.code",
      extractor = { resource -> resource.useContext.map { it.code } },
    )

  public val contextTypeQuantity: SearchParam<SearchParameter, UsageContext> =
    SearchParam(
      name = "context-type-quantity",
      type = SearchParamType.Composite,
      expression = "SearchParameter.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val contextTypeValue: SearchParam<SearchParameter, UsageContext> =
    SearchParam(
      name = "context-type-value",
      type = SearchParamType.Composite,
      expression = "SearchParameter.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val date: SearchParam<SearchParameter, DateTime> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "SearchParameter.date",
      extractor = { resource -> listOfNotNull(resource.date) },
    )

  public val derivedFrom: SearchParam<SearchParameter, Canonical> =
    SearchParam(
      name = "derived-from",
      type = SearchParamType.Reference,
      expression = "SearchParameter.derivedFrom",
      target = listOf(SearchParameter::class),
      extractor = { resource -> listOfNotNull(resource.derivedFrom) },
    )

  public val description: SearchParam<SearchParameter, Markdown> =
    SearchParam(
      name = "description",
      type = SearchParamType.String,
      expression = "SearchParameter.description",
      extractor = { resource -> listOf(resource.description) },
    )

  public val experimental: SearchParam<SearchParameter, Boolean> =
    SearchParam(
      name = "experimental",
      type = SearchParamType.Token,
      expression = "SearchParameter.experimental",
      extractor = { resource -> listOfNotNull(resource.experimental) },
    )

  public val identifier: SearchParam<SearchParameter, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "SearchParameter.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val jurisdiction: SearchParam<SearchParameter, CodeableConcept> =
    SearchParam(
      name = "jurisdiction",
      type = SearchParamType.Token,
      expression = "SearchParameter.jurisdiction",
      extractor = { resource -> resource.jurisdiction },
    )

  public val name: SearchParam<SearchParameter, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "SearchParameter.name",
      extractor = { resource -> listOf(resource.name) },
    )

  public val publisher: SearchParam<SearchParameter, String> =
    SearchParam(
      name = "publisher",
      type = SearchParamType.String,
      expression = "SearchParameter.publisher",
      extractor = { resource -> listOfNotNull(resource.publisher) },
    )

  public val status: SearchParam<SearchParameter, Enumeration<PublicationStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "SearchParameter.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val target: SearchParam<SearchParameter, Uri> =
    SearchParam(
      name = "target",
      type = SearchParamType.Token,
      expression = "SearchParameter.target",
      extractor = { resource -> resource.target },
    )

  public val type: SearchParam<SearchParameter, Enumeration<SearchParamType>> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "SearchParameter.type",
      extractor = { resource -> listOf(resource.type) },
    )

  public val url: SearchParam<SearchParameter, Uri> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "SearchParameter.url",
      extractor = { resource -> listOf(resource.url) },
    )

  public val version: SearchParam<SearchParameter, String> =
    SearchParam(
      name = "version",
      type = SearchParamType.Token,
      expression = "SearchParameter.version",
      extractor = { resource -> listOfNotNull(resource.version) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<SearchParameter, *>> = listOf()

  /**
   * Supported search parameters for the SearchParameter resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<SearchParameter, *>> =
    listOf(
      base,
      code,
      component,
      context,
      contextQuantity,
      contextType,
      contextTypeQuantity,
      contextTypeValue,
      date,
      derivedFrom,
      description,
      experimental,
      identifier,
      jurisdiction,
      name,
      publisher,
      status,
      target,
      type,
      url,
      version,
    )
}
