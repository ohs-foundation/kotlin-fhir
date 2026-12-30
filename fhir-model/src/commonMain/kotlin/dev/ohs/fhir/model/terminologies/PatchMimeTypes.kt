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
 * This value set includes the possible codes from [BCP-13](http://tools.ietf.org/html/bcp13) that
 * are valid for Patch formats
 */
public enum class PatchMimeTypes(
  override val code: String,
  override val system: String,
  override val display: String?,
) : FhirEnum {
  Application_Fhir_Xml("application/fhir+xml", "urn:ietf:bcp:13", "application/fhir+xml"),
  Application_Fhir_Json("application/fhir+json", "urn:ietf:bcp:13", "application/fhir+json"),
  Application_Fhir_Turtle("application/fhir+turtle", "urn:ietf:bcp:13", "application/fhir+turtle"),
  Application_Json_Patch_Json(
    "application/json-patch+json",
    "urn:ietf:bcp:13",
    "application/json-patch+json",
  ),
  Application_Xml_Patch_Xml(
    "application/xml-patch+xml",
    "urn:ietf:bcp:13",
    "application/xml-patch+xml",
  );

  override fun toString(): String = code

  public companion object {
    public fun fromCode(code: String): PatchMimeTypes =
      when (code) {
        "application/fhir+xml" -> Application_Fhir_Xml
        "application/fhir+json" -> Application_Fhir_Json
        "application/fhir+turtle" -> Application_Fhir_Turtle
        "application/json-patch+json" -> Application_Json_Patch_Json
        "application/xml-patch+xml" -> Application_Xml_Patch_Xml
        else -> throw IllegalArgumentException("Unknown code $code for enum PatchMimeTypes")
      }
  }
}
