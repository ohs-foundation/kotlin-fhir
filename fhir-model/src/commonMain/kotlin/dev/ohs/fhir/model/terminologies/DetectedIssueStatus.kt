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

/** Indicates the status of a detected issue */
public enum class DetectedIssueStatus(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Preliminary("preliminary", "http://hl7.org/fhir/observation-status", "Preliminary"),
  Final("final", "http://hl7.org/fhir/observation-status", "Final"),
  Entered_In_Error(
    "entered-in-error",
    "http://hl7.org/fhir/observation-status",
    "Entered in Error",
  ),
  Unknown("unknown", "http://hl7.org/fhir/observation-status", "Unknwon"),
  Mitigated("mitigated", "http://hl7.org/fhir/detectedissue-status", "Mitigated");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): DetectedIssueStatus =
      when (code) {
        "preliminary" -> Preliminary
        "final" -> Final
        "entered-in-error" -> Entered_In_Error
        "unknown" -> Unknown
        "mitigated" -> Mitigated
        else -> throw IllegalArgumentException("Unknown code $code for enum DetectedIssueStatus")
      }
  }
}
