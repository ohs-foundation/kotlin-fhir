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

/** Codes that identify whether the goal has been accepted or not. */
public enum class GoalAcceptStatus(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Agree("agree", "http://hl7.org/fhir/goal-accept-status", "Agree"),
  Disagree("disagree", "http://hl7.org/fhir/goal-accept-status", "Disagree"),
  Pending("pending", "http://hl7.org/fhir/goal-accept-status", "Pending");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): GoalAcceptStatus =
      when (code) {
        "agree" -> Agree
        "disagree" -> Disagree
        "pending" -> Pending
        else -> throw IllegalArgumentException("Unknown code $code for enum GoalAcceptStatus")
      }
  }
}
