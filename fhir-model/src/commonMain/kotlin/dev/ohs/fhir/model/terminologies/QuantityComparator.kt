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

/** How the Quantity should be understood and represented. */
public enum class QuantityComparator(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  LessThan("<", "http://hl7.org/fhir/quantity-comparator", "Less than"),
  LessThanOrEqualTo("<=", "http://hl7.org/fhir/quantity-comparator", "Less or Equal to"),
  GreaterThanOrEqualTo(">=", "http://hl7.org/fhir/quantity-comparator", "Greater or Equal to"),
  GreaterThan(">", "http://hl7.org/fhir/quantity-comparator", "Greater than"),
  Approximately("~", "http://hl7.org/fhir/quantity-comparator", "Approximately"),
  Ad("ad", "http://hl7.org/fhir/quantity-comparator", "Sufficient to achieve this total quantity");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): QuantityComparator =
      when (code) {
        "<" -> LessThan
        "<=" -> LessThanOrEqualTo
        ">=" -> GreaterThanOrEqualTo
        ">" -> GreaterThan
        "~" -> Approximately
        "ad" -> Ad
        else -> throw IllegalArgumentException("Unknown code $code for enum QuantityComparator")
      }
  }
}
