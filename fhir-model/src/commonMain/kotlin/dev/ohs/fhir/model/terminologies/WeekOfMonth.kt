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

/** The set of weeks in a month. */
public enum class WeekOfMonth(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  First("first", "http://hl7.org/fhir/week-of-month", "First"),
  Second("second", "http://hl7.org/fhir/week-of-month", "Second"),
  Third("third", "http://hl7.org/fhir/week-of-month", "Third"),
  Fourth("fourth", "http://hl7.org/fhir/week-of-month", "Fourth"),
  Last("last", "http://hl7.org/fhir/week-of-month", "Last");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): WeekOfMonth =
      when (code) {
        "first" -> First
        "second" -> Second
        "third" -> Third
        "fourth" -> Fourth
        "last" -> Last
        else -> throw IllegalArgumentException("Unknown code $code for enum WeekOfMonth")
      }
  }
}
