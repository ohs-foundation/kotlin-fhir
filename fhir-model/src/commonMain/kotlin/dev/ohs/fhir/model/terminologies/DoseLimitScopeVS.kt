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

/** Additional Binding Purpose */
public enum class DoseLimitScopeVS(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Dosage("dosage", "http://hl7.org/fhir/CodeSystem/dose-limit-scope", "Dosage"),
  Period("period", "http://hl7.org/fhir/CodeSystem/dose-limit-scope", "Period"),
  Administration(
    "administration",
    "http://hl7.org/fhir/CodeSystem/dose-limit-scope",
    "Administration",
  ),
  Lifetime("lifetime", "http://hl7.org/fhir/CodeSystem/dose-limit-scope", "Lifetime");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): DoseLimitScopeVS =
      when (code) {
        "dosage" -> Dosage
        "period" -> Period
        "administration" -> Administration
        "lifetime" -> Lifetime
        else -> throw IllegalArgumentException("Unknown code $code for enum DoseLimitScopeVS")
      }
  }
}
