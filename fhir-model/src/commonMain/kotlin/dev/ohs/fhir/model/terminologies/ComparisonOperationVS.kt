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
public enum class ComparisonOperationVS(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Eq("eq", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Equals"),
  Ne("ne", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Not Equals"),
  In("in", "http://hl7.org/fhir/CodeSystem/comparison-operation", "In"),
  Nin("nin", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Not In"),
  Gt("gt", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Greater Than"),
  Lt("lt", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Less Than"),
  Ge("ge", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Greater or Equals"),
  Le("le", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Less of Equal"),
  Sa("sa", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Starts After"),
  Eb("eb", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Ends Before"),
  Ap("ap", "http://hl7.org/fhir/CodeSystem/comparison-operation", "Approximately");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): ComparisonOperationVS =
      when (code) {
        "eq" -> Eq
        "ne" -> Ne
        "in" -> In
        "nin" -> Nin
        "gt" -> Gt
        "lt" -> Lt
        "ge" -> Ge
        "le" -> Le
        "sa" -> Sa
        "eb" -> Eb
        "ap" -> Ap
        else -> throw IllegalArgumentException("Unknown code $code for enum ComparisonOperationVS")
      }
  }
}
