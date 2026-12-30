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

/** How a server supports global language packs */
public enum class GlobalLangPackSupportVS(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Not_Supported("not-supported", "http://hl7.org/fhir/global-langpack-support", "Not Supported"),
  Explicit(
    "explicit",
    "http://hl7.org/fhir/global-langpack-support",
    "Language Packs Supported by request",
  ),
  Implicit(
    "implicit",
    "http://hl7.org/fhir/global-langpack-support",
    "Global Language Packs Supported",
  );

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): GlobalLangPackSupportVS =
      when (code) {
        "not-supported" -> Not_Supported
        "explicit" -> Explicit
        "implicit" -> Implicit
        else ->
          throw IllegalArgumentException("Unknown code $code for enum GlobalLangPackSupportVS")
      }
  }
}
