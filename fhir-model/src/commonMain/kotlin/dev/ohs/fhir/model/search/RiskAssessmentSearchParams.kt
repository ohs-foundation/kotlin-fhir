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

import dev.ohs.fhir.model.CodeableConcept
import dev.ohs.fhir.model.Condition
import dev.ohs.fhir.model.DateTime
import dev.ohs.fhir.model.Decimal
import dev.ohs.fhir.model.Device
import dev.ohs.fhir.model.Encounter
import dev.ohs.fhir.model.Group
import dev.ohs.fhir.model.Identifier
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Practitioner
import dev.ohs.fhir.model.PractitionerRole
import dev.ohs.fhir.model.Reference
import dev.ohs.fhir.model.RelatedPerson
import dev.ohs.fhir.model.RiskAssessment
import dev.ohs.fhir.model.terminologies.SearchParamType
import kotlin.Any
import kotlin.Suppress
import kotlin.collections.List

/** Search parameters for the [RiskAssessment] resource type. */
public object RiskAssessmentSearchParams {
  public val condition: SearchParam<RiskAssessment, Reference> =
    SearchParam(
      name = "condition",
      type = SearchParamType.Reference,
      expression = "RiskAssessment.condition",
      target = listOf(Condition::class),
      extractor = { resource -> listOfNotNull(resource.condition) },
    )

  public val date: SearchParam<RiskAssessment, DateTime> =
    SearchParam(
      name = "date",
      type = SearchParamType.Date,
      expression = "(RiskAssessment.occurrence.ofType(dateTime))",
      extractor = { resource ->
        listOfNotNull((resource.occurrence as? RiskAssessment.Occurrence.DateTime)?.value)
      },
    )

  public val encounter: SearchParam<RiskAssessment, Reference> =
    SearchParam(
      name = "encounter",
      type = SearchParamType.Reference,
      expression = "RiskAssessment.encounter",
      target = listOf(Encounter::class),
      extractor = { resource -> listOfNotNull(resource.encounter) },
    )

  public val identifier: SearchParam<RiskAssessment, Identifier> =
    SearchParam(
      name = "identifier",
      type = SearchParamType.Token,
      expression = "RiskAssessment.identifier",
      extractor = { resource -> resource.identifier },
    )

  public val method: SearchParam<RiskAssessment, CodeableConcept> =
    SearchParam(
      name = "method",
      type = SearchParamType.Token,
      expression = "RiskAssessment.method",
      extractor = { resource -> listOfNotNull(resource.method) },
    )

  public val patient: SearchParam<RiskAssessment, Reference> =
    SearchParam(
      name = "patient",
      type = SearchParamType.Reference,
      expression = "RiskAssessment.subject.where(resolve() is Patient)",
      target = listOf(Patient::class),
      extractor = { resource ->
        listOf(resource.subject).filter { it.reference?.value?.contains("Patient/") == true }
      },
    )

  public val performer: SearchParam<RiskAssessment, Reference> =
    SearchParam(
      name = "performer",
      type = SearchParamType.Reference,
      expression = "RiskAssessment.performer",
      target =
        listOf(
          Device::class,
          RelatedPerson::class,
          PractitionerRole::class,
          Practitioner::class,
          Patient::class,
        ),
      extractor = { resource -> listOfNotNull(resource.performer) },
    )

  public val probability: SearchParam<RiskAssessment, Decimal> =
    SearchParam(
      name = "probability",
      type = SearchParamType.Number,
      expression = "RiskAssessment.prediction.probability.ofType(decimal)",
      extractor = { resource ->
        resource.prediction.mapNotNull {
          (it.probability as? RiskAssessment.Prediction.Probability.Decimal)?.value
        }
      },
    )

  public val probabilityQuantity: SearchParam<RiskAssessment, Any> =
    SearchParam(
      name = "probability-quantity",
      type = SearchParamType.Quantity,
      expression =
        "RiskAssessment.prediction.probability.ofType(Quantity) | RiskAssessment.prediction.probability.ofType(Range)",
      extractor = { resource ->
        buildList {
            addAll(
              resource.prediction.mapNotNull {
                (it.probability as? RiskAssessment.Prediction.Probability.Quantity)?.value
              }
            )
            addAll(
              resource.prediction.mapNotNull {
                (it.probability as? RiskAssessment.Prediction.Probability.Range)?.value
              }
            )
          }
          .distinct()
      },
    )

  public val risk: SearchParam<RiskAssessment, CodeableConcept> =
    SearchParam(
      name = "risk",
      type = SearchParamType.Token,
      expression = "RiskAssessment.prediction.qualitativeRisk",
      extractor = { resource -> resource.prediction.mapNotNull { it.qualitativeRisk } },
    )

  public val subject: SearchParam<RiskAssessment, Reference> =
    SearchParam(
      name = "subject",
      type = SearchParamType.Reference,
      expression = "RiskAssessment.subject",
      target = listOf(Group::class, Patient::class),
      extractor = { resource -> listOf(resource.subject) },
    )

  /**
   * Search parameters whose FHIRPath isn't supported yet. Calling `extractFrom` on any of these
   * throws `NotImplementedError`. Listed here so the unsupported set is visible at a glance, and
   * excluded from [all].
   */
  public val unsupported: List<SearchParam<RiskAssessment, *>> = listOf()

  /**
   * Supported search parameters for the RiskAssessment resource type. Iterating `all` and calling
   * `extractFrom` on each entry is safe; see [unsupported] for the parameters excluded from this
   * list.
   */
  public val all: List<SearchParam<RiskAssessment, *>> =
    listOf(
      condition,
      date,
      encounter,
      identifier,
      method,
      patient,
      performer,
      probability,
      probabilityQuantity,
      risk,
      subject,
    )
}
