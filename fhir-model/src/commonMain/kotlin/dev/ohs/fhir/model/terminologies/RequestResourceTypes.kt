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

package dev.ohs.fhir.model.terminologies

import dev.ohs.fhir.model.FhirEnum
import kotlin.String

/** All Resource Types that represent request resources */
public enum class RequestResourceTypes(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Appointment("Appointment", "http://hl7.org/fhir/fhir-types", "Appointment"),
  CarePlan("CarePlan", "http://hl7.org/fhir/fhir-types", "CarePlan"),
  Claim("Claim", "http://hl7.org/fhir/fhir-types", "Claim"),
  CommunicationRequest(
    "CommunicationRequest",
    "http://hl7.org/fhir/fhir-types",
    "CommunicationRequest",
  ),
  CoverageEligibilityRequest(
    "CoverageEligibilityRequest",
    "http://hl7.org/fhir/fhir-types",
    "CoverageEligibilityRequest",
  ),
  DeviceRequest("DeviceRequest", "http://hl7.org/fhir/fhir-types", "DeviceRequest"),
  MedicationRequest("MedicationRequest", "http://hl7.org/fhir/fhir-types", "MedicationRequest"),
  NutritionOrder("NutritionOrder", "http://hl7.org/fhir/fhir-types", "NutritionOrder"),
  RequestOrchestration(
    "RequestOrchestration",
    "http://hl7.org/fhir/fhir-types",
    "RequestOrchestration",
  ),
  ServiceRequest("ServiceRequest", "http://hl7.org/fhir/fhir-types", "ServiceRequest"),
  Task("Task", "http://hl7.org/fhir/fhir-types", "Task"),
  VisionPrescription("VisionPrescription", "http://hl7.org/fhir/fhir-types", "VisionPrescription");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): RequestResourceTypes =
      when (code) {
        "Appointment" -> Appointment
        "CarePlan" -> CarePlan
        "Claim" -> Claim
        "CommunicationRequest" -> CommunicationRequest
        "CoverageEligibilityRequest" -> CoverageEligibilityRequest
        "DeviceRequest" -> DeviceRequest
        "MedicationRequest" -> MedicationRequest
        "NutritionOrder" -> NutritionOrder
        "RequestOrchestration" -> RequestOrchestration
        "ServiceRequest" -> ServiceRequest
        "Task" -> Task
        "VisionPrescription" -> VisionPrescription
        else -> throw IllegalArgumentException("Unknown code $code for enum RequestResourceTypes")
      }
  }
}
