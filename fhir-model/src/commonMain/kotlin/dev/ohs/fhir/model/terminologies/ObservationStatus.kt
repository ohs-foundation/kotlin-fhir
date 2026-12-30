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

/** Codes providing the status of an observation. */
public enum class ObservationStatus(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Registered("registered", "http://hl7.org/fhir/observation-status", "Registered"),
  In_Process("in-process", "http://hl7.org/fhir/observation-status", "In Process"),
  Specimen_In_Process(
    "specimen-in-process",
    "http://hl7.org/fhir/observation-status",
    "Specimen-in-Process",
  ),
  Preliminary("preliminary", "http://hl7.org/fhir/observation-status", "Preliminary"),
  Final("final", "http://hl7.org/fhir/observation-status", "Final"),
  Amended("amended", "http://hl7.org/fhir/observation-status", "Amended"),
  Corrected("corrected", "http://hl7.org/fhir/observation-status", "Corrected"),
  Appended("appended", "http://hl7.org/fhir/observation-status", "Appended"),
  Cancelled("cancelled", "http://hl7.org/fhir/observation-status", "Cancelled"),
  Entered_In_Error(
    "entered-in-error",
    "http://hl7.org/fhir/observation-status",
    "Entered in Error",
  ),
  Unknown("unknown", "http://hl7.org/fhir/observation-status", "Unknown"),
  Cannot_Be_Obtained(
    "cannot-be-obtained",
    "http://hl7.org/fhir/observation-status",
    "Cannot be obtained",
  );

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): ObservationStatus =
      when (code) {
        "registered" -> Registered
        "in-process" -> In_Process
        "specimen-in-process" -> Specimen_In_Process
        "preliminary" -> Preliminary
        "final" -> Final
        "amended" -> Amended
        "corrected" -> Corrected
        "appended" -> Appended
        "cancelled" -> Cancelled
        "entered-in-error" -> Entered_In_Error
        "unknown" -> Unknown
        "cannot-be-obtained" -> Cannot_Be_Obtained
        else -> throw IllegalArgumentException("Unknown code $code for enum ObservationStatus")
      }
  }
}
