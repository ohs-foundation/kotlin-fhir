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

import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.CareTeam
import dev.ohs.fhir.model.Code
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Coding
import dev.ohs.fhir.model.ContactPoint
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.HealthcareService
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.Subscription
import dev.ohs.fhir.model.Url
import dev.ohs.fhir.model.terminologies.SearchParamType
import dev.ohs.fhir.model.terminologies.SubscriptionPayloadContent
import dev.ohs.fhir.model.terminologies.SubscriptionStatusCodes
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Subscription] resource type. */
public object SubscriptionSearchParams {
  public val contact: SearchParam<Subscription, ContactPoint> =
    SearchParam(
      name = "contact",
      type = SearchParamType.Token,
      expression = "Subscription.contact",
      extractor = { resource -> resource.contact },
    )

  public val contentLevel: SearchParam<Subscription, Enumeration<SubscriptionPayloadContent>> =
    SearchParam(
      name = "content-level",
      type = SearchParamType.Token,
      expression = "Subscription.content",
      extractor = { resource -> listOfNotNull(resource.content) },
    )

  public val filterEvent: SearchParam<Subscription, CodeableConcept> =
    SearchParam(
      name = "filter-event",
      type = SearchParamType.Token,
      expression = "Subscription.filterBy.event",
      extractor = { resource -> resource.filterBy.flatMap { it.event } },
    )

  public val filterValue: SearchParam<Subscription, String> =
    SearchParam(
      name = "filter-value",
      type = SearchParamType.String,
      expression = "Subscription.filterBy.value",
      extractor = { resource -> resource.filterBy.map { it.`value` } },
    )

  public val identifier: SearchParam<Subscription, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Subscription.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val name: SearchParam<Subscription, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "Subscription.name",
      extractor = { resource -> listOfNotNull(resource.name) },
    )

  public val owner: SearchParam<Subscription, Reference> =
    SearchParam(
      name = "owner",
      type = SearchParamType.Reference,
      expression = "Subscription.managingEntity",
      target =
        listOf(
          HealthcareService::class,
          CareTeam::class,
          Device::class,
          Organization::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Group::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.managingEntity) },
    )

  public val payload: SearchParam<Subscription, Code> =
    SearchParam(
      name = "payload",
      type = SearchParamType.Token,
      expression = "Subscription.contentType",
      extractor = { resource -> listOfNotNull(resource.contentType) },
    )

  public val status: SearchParam<Subscription, Enumeration<SubscriptionStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Subscription.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val topic: SearchParam<Subscription, Canonical> =
    SearchParam(
      name = "topic",
      type = SearchParamType.Uri,
      expression = "Subscription.topic",
      extractor = { resource -> listOf(resource.topic) },
    )

  public val type: SearchParam<Subscription, Coding> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "Subscription.channelType",
      extractor = { resource -> listOf(resource.channelType) },
    )

  public val url: SearchParam<Subscription, Url> =
    SearchParam(
      name = "url",
      type = SearchParamType.Uri,
      expression = "Subscription.endpoint",
      extractor = { resource -> listOfNotNull(resource.endpoint) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Subscription, *>> = listOf()

  /**
   * Supported search parameters for the Subscription resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Subscription, *>> =
    listOf(
      contact,
      contentLevel,
      filterEvent,
      filterValue,
      identifier,
      name,
      owner,
      payload,
      status,
      topic,
      type,
      url,
    )
}
