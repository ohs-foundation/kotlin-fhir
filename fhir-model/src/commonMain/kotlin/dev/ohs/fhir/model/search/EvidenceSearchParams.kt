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
import dev.ohs.fhir.model.Evidence
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Markdown
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.UsageContext
import dev.ohs.fhir.model.terminologies.PublicationStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Evidence] resource type. */
public object EvidenceSearchParams {
  public val context: SearchParam<Evidence, CodeableConcept> =
    SearchParam(
      name = "context",
      type = SearchParamType.Token,
      expression = "(Evidence.useContext.value.ofType(CodeableConcept))",
      extractor = { resource ->
        resource.useContext.mapNotNull {
          (it.`value` as? UsageContext.Value.CodeableConcept)?.value
        }
      },
    )

  public val contextQuantity: SearchParam<Evidence, Any> =
    SearchParam(
      name = "context-quantity",
      type = SearchParamType.Quantity,
      expression =
        "(Evidence.useContext.value.ofType(Quantity)) | (Evidence.useContext.value.ofType(Range))",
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

  public val contextType: SearchParam<Evidence, Coding> =
    SearchParam(
      name = "context-type",
      type = SearchParamType.Token,
      expression = "Evidence.useContext.code",
      extractor = { resource -> resource.useContext.map { it.code } },
    )

  public val contextTypeQuantity: SearchParam<Evidence, UsageContext> =
    SearchParam(
      name = "context-type-quantity",
      type = SearchParamType.Composite,
      expression = "Evidence.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val contextTypeValue: SearchParam<Evidence, UsageContext> =
    SearchParam(
      name = "context-type-value",
      type = SearchParamType.Composite,
      expression = "Evidence.useContext",
      extractor = { resource -> resource.useContext },
    )

  public val date: SearchParam<Evidence, DateTime> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "Evidence.date",
      extractor = { resource -> listOfNotNull(resource.date) },
    )

  public val description: SearchParam<Evidence, Markdown> =
    SearchParam(
      name = "description",
      type = SearchParamType.String,
      expression = "Evidence.description",
      extractor = { resource -> listOfNotNull(resource.description) },
    )

  public val experimental: SearchParam<Evidence, Boolean> =
    SearchParam(
      name = "experimental",
      type = SearchParamType.Token,
      expression = "Evidence.experimental",
      extractor = { resource -> listOfNotNull(resource.experimental) },
    )

  public val identifier: SearchParam<Evidence, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Evidence.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val publisher: SearchParam<Evidence, String> =
    SearchParam(
      name = "publisher",
      type = SearchParamType.String,
      expression = "Evidence.publisher",
      extractor = { resource -> listOfNotNull(resource.publisher) },
    )

  public val status: SearchParam<Evidence, Enumeration<PublicationStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Evidence.status",
      extractor = { resource -> listOfNotNull(resource.status) },
    )

  public val title: SearchParam<Evidence, String> =
    SearchParam(
      name = "title",
      type = SearchParamType.String,
      expression = "Evidence.title",
      extractor = { resource -> listOfNotNull(resource.title) },
    )

  public val url: SearchParam<Evidence, Uri> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "Evidence.url",
      extractor = { resource -> listOfNotNull(resource.url) },
    )

  public val version: SearchParam<Evidence, String> =
    SearchParam(
      name = "version",
      type = SearchParamType.Token,
      expression = "Evidence.version",
      extractor = { resource -> listOfNotNull(resource.version) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Evidence, *>> = listOf()

  /**
   * Supported search parameters for the Evidence resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Evidence, *>> =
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
      publisher,
      status,
      title,
      url,
      version,
    )
}
