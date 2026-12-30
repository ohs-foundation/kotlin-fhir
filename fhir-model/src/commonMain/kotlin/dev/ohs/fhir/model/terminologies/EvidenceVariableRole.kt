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

/** The role that the variable plays. */
public enum class EvidenceVariableRole(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Population("population", "http://hl7.org/fhir/variable-role", "Population"),
  Exposure("exposure", "http://hl7.org/fhir/variable-role", "Exposure"),
  Outcome("outcome", "http://hl7.org/fhir/variable-role", "Outcome"),
  Covariate("covariate", "http://hl7.org/fhir/variable-role", "Covariate");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): EvidenceVariableRole =
      when (code) {
        "population" -> Population
        "exposure" -> Exposure
        "outcome" -> Outcome
        "covariate" -> Covariate
        else -> throw IllegalArgumentException("Unknown code $code for enum EvidenceVariableRole")
      }
  }
}
