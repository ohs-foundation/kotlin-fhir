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

/** The free/busy status of the slot. */
public enum class SlotStatus(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Busy("busy", "http://hl7.org/fhir/slotstatus", "Busy"),
  Free("free", "http://hl7.org/fhir/slotstatus", "Free"),
  Busy_Unavailable("busy-unavailable", "http://hl7.org/fhir/slotstatus", "Busy (Unavailable)"),
  Busy_Tentative("busy-tentative", "http://hl7.org/fhir/slotstatus", "Busy (Tentative)"),
  Entered_In_Error("entered-in-error", "http://hl7.org/fhir/slotstatus", "Entered in error"),
  Unknown("unknown", "http://hl7.org/fhir/slotstatus", "Unknown");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): SlotStatus =
      when (code) {
        "busy" -> Busy
        "free" -> Free
        "busy-unavailable" -> Busy_Unavailable
        "busy-tentative" -> Busy_Tentative
        "entered-in-error" -> Entered_In_Error
        "unknown" -> Unknown
        else -> throw IllegalArgumentException("Unknown code $code for enum SlotStatus")
      }
  }
}
