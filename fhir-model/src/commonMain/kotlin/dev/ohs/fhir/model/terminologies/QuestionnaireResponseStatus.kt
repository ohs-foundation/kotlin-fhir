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

/** Lifecycle status of the questionnaire response. */
public enum class QuestionnaireResponseStatus(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  In_Progress("in-progress", "http://hl7.org/fhir/questionnaire-answers-status", "In Progress"),
  Completed("completed", "http://hl7.org/fhir/questionnaire-answers-status", "Completed"),
  Amended("amended", "http://hl7.org/fhir/questionnaire-answers-status", "Amended"),
  Entered_In_Error(
    "entered-in-error",
    "http://hl7.org/fhir/questionnaire-answers-status",
    "Entered in Error",
  ),
  Stopped("stopped", "http://hl7.org/fhir/questionnaire-answers-status", "Stopped"),
  Unknown("unknown", "http://hl7.org/fhir/questionnaire-answers-status", "Unknown");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): QuestionnaireResponseStatus =
      when (code) {
        "in-progress" -> In_Progress
        "completed" -> Completed
        "amended" -> Amended
        "entered-in-error" -> Entered_In_Error
        "stopped" -> Stopped
        "unknown" -> Unknown
        else ->
          throw IllegalArgumentException("Unknown code $code for enum QuestionnaireResponseStatus")
      }
  }
}
