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
import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.DeviceAlert
import dev.ohs.fhir.model.DeviceMetric
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Enumeration
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Location
import dev.ohs.fhir.model.Medication
import dev.ohs.fhir.model.NutritionProduct
import dev.ohs.fhir.model.Observation
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Period
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Procedure
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.Specimen
import dev.ohs.fhir.model.terminologies.DeviceAlertStatusCodes
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [DeviceAlert] resource type. */
public object DeviceAlertSearchParams {
  public val acknowledged: SearchParam<DeviceAlert, Boolean> =
    SearchParam(
      name = "acknowledged",
      type = SearchParamType.Token,
      expression = "DeviceAlert.acknowledged",
      extractor = { resource -> listOfNotNull(resource.acknowledged) },
    )

  public val acknowledgedBy: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "acknowledged-by",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.acknowledgedBy",
      target =
        listOf(
          Device::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.acknowledgedBy) },
    )

  public val annunciatorConcept: SearchParam<DeviceAlert, CodeableConcept> =
    SearchParam(
      name = "annunciator-concept",
      type = SearchParamType.Token,
      expression = "DeviceAlert.signal.annunciator.concept",
      extractor = { resource ->
        resource.signal.mapNotNull { it.annunciator }.mapNotNull { it.concept }
      },
    )

  public val annunciatorDevice: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "annunciator-device",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.signal.annunciator.reference",
      target = listOf(Device::class),
      extractor = { resource ->
        resource.signal.mapNotNull { it.annunciator }.mapNotNull { it.reference }
      },
    )

  public val category: SearchParam<DeviceAlert, CodeableConcept> =
    SearchParam(
      name = "category",
      type = SearchParamType.Token,
      expression = "DeviceAlert.category",
      extractor = { resource -> resource.category },
    )

  public val code: SearchParam<DeviceAlert, CodeableConcept> =
    SearchParam(
      name = "code",
      type = SearchParamType.Token,
      expression = "DeviceAlert.code",
      extractor = { resource -> listOf(resource.code) },
    )

  public val derivedFrom: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "derived-from",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.derivedFrom.observation",
      target = listOf(Observation::class),
      extractor = { resource -> resource.derivedFrom.map { it.observation } },
    )

  public val device: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "device",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.device",
      target = listOf(Device::class, DeviceMetric::class),
      extractor = { resource -> listOfNotNull(resource.device) },
    )

  public val encounter: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val identifier: SearchParam<DeviceAlert, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "DeviceAlert.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val location: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "location",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.location",
      target = listOf(Location::class),
      extractor = { resource -> listOfNotNull(resource.location) },
    )

  public val manifestation: SearchParam<DeviceAlert, CodeableConcept> =
    SearchParam(
      name = "manifestation",
      type = SearchParamType.Token,
      expression = "DeviceAlert.signal.manifestation",
      extractor = { resource -> resource.signal.mapNotNull { it.manifestation } },
    )

  public val occurrence: SearchParam<DeviceAlert, Period> =
    SearchParam(
      name = "occurrence",
      type = SearchParamType.Date,
      expression = "DeviceAlert.occurrence",
      extractor = { resource -> listOf(resource.occurrence) },
    )

  public val patient: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val priority: SearchParam<DeviceAlert, CodeableConcept> =
    SearchParam(
      name = "priority",
      type = SearchParamType.Token,
      expression = "DeviceAlert.priority",
      extractor = { resource -> listOfNotNull(resource.priority) },
    )

  public val procedure: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "procedure",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.procedure",
      target = listOf(Procedure::class),
      extractor = { resource -> resource.procedure },
    )

  public val signalIdentifier: SearchParam<DeviceAlert, Identifier> =
    SearchParam(
      name = "signal-identifier",
      type = SearchParamType.Token,
      expression = "DeviceAlert.signal.identifier",
      extractor = { resource -> resource.signal.flatMap { it.identifier } },
    )

  public val signalPeriod: SearchParam<DeviceAlert, Period> =
    SearchParam(
      name = "signal-period",
      type = SearchParamType.Date,
      expression = "DeviceAlert.signal.period",
      extractor = { resource -> resource.signal.mapNotNull { it.period } },
    )

  public val signalPresence: SearchParam<DeviceAlert, CodeableConcept> =
    SearchParam(
      name = "signal-presence",
      type = SearchParamType.Token,
      expression = "DeviceAlert.signal.presence",
      extractor = { resource -> resource.signal.mapNotNull { it.presence } },
    )

  public val status: SearchParam<DeviceAlert, Enumeration<DeviceAlertStatusCodes>> =
    SearchParam(
      name = "status",
      type = SearchParamType.Token,
      expression = "DeviceAlert.status",
      extractor = { resource -> listOf(resource.status) },
    )

  public val subject: SearchParam<DeviceAlert, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "DeviceAlert.subject",
      target =
        listOf(
          Device::class,
          NutritionProduct::class,
          BiologicallyDerivedProduct::class,
          Group::class,
          Specimen::class,
          Location::class,
          Patient::class,
          Medication::class,
        ),
      extractor = { resource -> listOf(resource.subject) },
    )

  public val type: SearchParam<DeviceAlert, CodeableConcept> =
    SearchParam(
      name = "type",
      type = SearchParamType.Token,
      expression = "DeviceAlert.type",
      extractor = { resource -> listOfNotNull(resource.type) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<DeviceAlert, *>> = listOf()

  /**
   * Supported search parameters for the DeviceAlert resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<DeviceAlert, *>> =
    listOf(
      acknowledged,
      acknowledgedBy,
      annunciatorConcept,
      annunciatorDevice,
      category,
      code,
      derivedFrom,
      device,
      encounter,
      identifier,
      location,
      manifestation,
      occurrence,
      patient,
      priority,
      procedure,
      signalIdentifier,
      signalPeriod,
      signalPresence,
      status,
      subject,
      type,
    )
}
