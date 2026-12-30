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

/** Logical grouping of characteristics for the Group Resource. */
public enum class GroupCharacteristicCombination(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  All_Of("all-of", "http://hl7.org/fhir/group-characteristic-combination", "All of"),
  Any_Of("any-of", "http://hl7.org/fhir/group-characteristic-combination", "Any of"),
  At_Least("at-least", "http://hl7.org/fhir/group-characteristic-combination", "At least"),
  At_Most("at-most", "http://hl7.org/fhir/group-characteristic-combination", "At most"),
  Except_Subset(
    "except-subset",
    "http://hl7.org/fhir/group-characteristic-combination",
    "Except subset",
  );

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): GroupCharacteristicCombination =
      when (code) {
        "all-of" -> All_Of
        "any-of" -> Any_Of
        "at-least" -> At_Least
        "at-most" -> At_Most
        "except-subset" -> Except_Subset
        else ->
          throw IllegalArgumentException(
            "Unknown code $code for enum GroupCharacteristicCombination"
          )
      }
  }
}
