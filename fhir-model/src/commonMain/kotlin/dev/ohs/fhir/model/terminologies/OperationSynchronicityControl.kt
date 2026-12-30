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

/**
 * Indicates that an operation must always be handled as synchronous or asynchronous, or that the
 * server must provide both, and clients can choose
 */
public enum class OperationSynchronicityControl(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Synchronous("synchronous", "http://hl7.org/fhir/synchronicity-control", "Synchronous"),
  Asynchronous("asynchronous", "http://hl7.org/fhir/synchronicity-control", "Asynchronous"),
  Either("either", "http://hl7.org/fhir/synchronicity-control", "System");

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): OperationSynchronicityControl =
      when (code) {
        "synchronous" -> Synchronous
        "asynchronous" -> Asynchronous
        "either" -> Either
        else ->
          throw IllegalArgumentException(
            "Unknown code $code for enum OperationSynchronicityControl"
          )
      }
  }
}
