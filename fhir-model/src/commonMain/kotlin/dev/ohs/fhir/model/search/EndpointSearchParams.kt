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
import dev.ohs.fhir.model.ActorDefinition
import dev.ohs.fhir.model.CapabilityStatement
import dev.ohs.fhir.model.CodeSystem
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CompartmentDefinition
import dev.ohs.fhir.model.Composition
import dev.ohs.fhir.model.ConceptMap
import dev.ohs.fhir.model.DeviceDefinition
import dev.ohs.fhir.model.Endpoint
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.EventDefinition
import dev.ohs.fhir.model.Evidence
import dev.ohs.fhir.model.EvidenceVariable
import dev.ohs.fhir.model.ExampleScenario
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.ImplementationGuide
import dev.ohs.fhir.model.Library
import dev.ohs.fhir.model.Measure
import dev.ohs.fhir.model.MessageDefinition
import dev.ohs.fhir.model.NamingSystem
import dev.ohs.fhir.model.ObservationDefinition
import dev.ohs.fhir.model.OperationDefinition
import dev.ohs.fhir.model.Organization
import dev.ohs.fhir.model.PlanDefinition
import dev.ohs.fhir.model.Questionnaire
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.Requirements
import dev.ohs.fhir.model.ResearchStudy
import dev.ohs.fhir.model.SearchParameter
import dev.ohs.fhir.model.SpecimenDefinition
import dev.ohs.fhir.model.String
import dev.ohs.fhir.model.StructureDefinition
import dev.ohs.fhir.model.SubscriptionTopic
import dev.ohs.fhir.model.TerminologyCapabilities
import dev.ohs.fhir.model.ValueSet
import dev.ohs.fhir.model.terminologies.EndpointStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [Endpoint] resource type. */
public object EndpointSearchParams {
  public val connectionType: SearchParam<Endpoint, CodeableConcept> =
    SearchParam(
      name = "connection-type",
      type = SearchParamType.Token,
      expression = "Endpoint.connectionType",
      extractor = { resource -> resource.connectionType },
    )

  public val identifier: SearchParam<Endpoint, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "Endpoint.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val name: SearchParam<Endpoint, String> =
    SearchParam(
      name = "name",
      type = SearchParamType.String,
      expression = "Endpoint.name",
      extractor = { resource -> listOfNotNull(resource.name) },
    )

  public val organization: SearchParam<Endpoint, Reference> =
    SearchParam(
      name = "organization",
      type = SearchParamType.Reference,
      expression = "Endpoint.managingOrganization",
      target = listOf(Organization::class),
      extractor = { resource -> listOfNotNull(resource.managingOrganization) },
    )

  public val payloadProfile: SearchParam<Endpoint, Any> =
    SearchParam(
      name = "payload-profile",
      type = SearchParamType.Reference,
      expression = "Endpoint.payload.profileCanonical | Endpoint.payload.profileUri",
      target =
        listOf(
          ActivityDefinition::class,
          ActorDefinition::class,
          CapabilityStatement::class,
          CodeSystem::class,
          CompartmentDefinition::class,
          Composition::class,
          ConceptMap::class,
          DeviceDefinition::class,
          EventDefinition::class,
          Evidence::class,
          EvidenceVariable::class,
          ExampleScenario::class,
          Group::class,
          ImplementationGuide::class,
          Library::class,
          Measure::class,
          MessageDefinition::class,
          NamingSystem::class,
          ObservationDefinition::class,
          OperationDefinition::class,
          PlanDefinition::class,
          Questionnaire::class,
          Requirements::class,
          ResearchStudy::class,
          SearchParameter::class,
          SpecimenDefinition::class,
          StructureDefinition::class,
          SubscriptionTopic::class,
          TerminologyCapabilities::class,
          ValueSet::class,
        ),
      extractor = { resource ->
        buildList {
            addAll(resource.payload.flatMap { it.profileCanonical })
            addAll(resource.payload.flatMap { it.profileUri })
          }
          .distinct()
      },
    )

  public val payloadType: SearchParam<Endpoint, CodeableConcept> =
    SearchParam(
      name = "payload-type",
      type = SearchParamType.Token,
      expression = "Endpoint.payload.type",
      extractor = { resource -> resource.payload.flatMap { it.type } },
    )

  public val status: SearchParam<Endpoint, Enumeration<EndpointStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "Endpoint.status",
      extractor = { resource -> listOf(resource.status) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<Endpoint, *>> = listOf()

  /**
   * Supported search parameters for the Endpoint resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<Endpoint, *>> =
    listOf(connectionType, identifier, name, organization, payloadProfile, payloadType, status)
}
