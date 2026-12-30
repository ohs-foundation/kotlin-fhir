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
import dev.ohs.fhir.model.Canonical
import dev.ohs.fhir.model.CapabilityStatement
import dev.ohs.fhir.model.CodeSystem
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.CompartmentDefinition
import dev.ohs.fhir.model.Composition
import dev.ohs.fhir.model.ConceptMap
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.DeviceDefinition
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.EventDefinition
import dev.ohs.fhir.model.Evidence
import dev.ohs.fhir.model.EvidenceVariable
import dev.ohs.fhir.model.ExampleScenario
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.GuidanceResponse
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.ImplementationGuide
import dev.ohs.fhir.model.Library
import dev.ohs.fhir.model.Measure
import dev.ohs.fhir.model.MessageDefinition
import dev.ohs.fhir.model.NamingSystem
import dev.ohs.fhir.model.ObservationDefinition
import dev.ohs.fhir.model.OperationDefinition
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.PlanDefinition
import dev.ohs.fhir.model.Questionnaire
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.Requirements
import dev.ohs.fhir.model.ResearchStudy
import dev.ohs.fhir.model.SearchParameter
import dev.ohs.fhir.model.SpecimenDefinition
import dev.ohs.fhir.model.StructureDefinition
import dev.ohs.fhir.model.SubscriptionTopic
import dev.ohs.fhir.model.TerminologyCapabilities
import dev.ohs.fhir.model.Uri
import dev.ohs.fhir.model.ValueSet
import dev.ohs.fhir.model.terminologies.GuidanceResponseStatus
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [GuidanceResponse] resource type. */
public object GuidanceResponseSearchParams {
  public val date: SearchParam<GuidanceResponse, DateTime> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "GuidanceResponse.occurrenceDateTime",
      extractor = { resource -> listOfNotNull(resource.occurrenceDateTime) },
    )

  public val identifier: SearchParam<GuidanceResponse, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "GuidanceResponse.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val moduleCode: SearchParam<GuidanceResponse, CodeableConcept> =
    SearchParam(
      name = "module-code",
      type = SearchParamType.Token,
      expression = "GuidanceResponse.module as CodeableConcept",
      extractor = { resource ->
        listOfNotNull((resource.module as? GuidanceResponse.Module.CodeableConcept)?.value)
      },
    )

  public val moduleReference: SearchParam<GuidanceResponse, Canonical> =
    SearchParam(
      name = "module-reference",
      type = SearchParamType.Reference,
      expression = "GuidanceResponse.module as canonical",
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
        listOfNotNull((resource.module as? GuidanceResponse.Module.Canonical)?.value)
      },
    )

  public val moduleUri: SearchParam<GuidanceResponse, Uri> =
    SearchParam(
      name = "module-uri",
      type = SearchParamType.Uri,
      expression = "GuidanceResponse.module as uri",
      extractor = { resource ->
        listOfNotNull((resource.module as? GuidanceResponse.Module.Uri)?.value)
      },
    )

  public val patient: SearchParam<GuidanceResponse, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "GuidanceResponse.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOfNotNull(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val request: SearchParam<GuidanceResponse, Identifier> =
    SearchParam(
      name = "request",
      type = SearchParamType.Token,
      expression = "GuidanceResponse.requestIdentifier",
      extractor = { resource -> listOfNotNull(resource.requestIdentifier) },
    )

  public val status: SearchParam<GuidanceResponse, Enumeration<GuidanceResponseStatus>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "GuidanceResponse.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<GuidanceResponse, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "GuidanceResponse.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource -> listOfNotNull(resource.subject) },
    )

  public val topic: SearchParam<GuidanceResponse, CodeableConcept> =
    SearchParam(
      name = "topic",
      type = SearchParamType.Token,
      expression = "GuidanceResponse.topic",
      extractor = { resource -> resource.topic },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<GuidanceResponse, *>> = listOf()

  /**
   * Supported search parameters for the GuidanceResponse resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<GuidanceResponse, *>> =
    listOf(
      date,
      identifier,
      moduleCode,
      moduleReference,
      moduleUri,
      patient,
      request,
      status,
      subject,
      topic,
    )
}
