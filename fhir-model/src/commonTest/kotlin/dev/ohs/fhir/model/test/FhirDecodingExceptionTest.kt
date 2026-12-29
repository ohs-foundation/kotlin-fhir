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

package dev.ohs.fhir.model.test

import dev.ohs.fhir.model.r4.FhirDecodingException as R4FhirDecodingException
import dev.ohs.fhir.model.r4.Patient as R4Patient
import dev.ohs.fhir.model.r4.Resource as R4Resource
import dev.ohs.fhir.model.r4b.FhirDecodingException as R4bFhirDecodingException
import dev.ohs.fhir.model.r4b.Patient as R4bPatient
import dev.ohs.fhir.model.r4b.Resource as R4bResource
import dev.ohs.fhir.model.r5.FhirDecodingException as R5FhirDecodingException
import dev.ohs.fhir.model.r5.Patient as R5Patient
import dev.ohs.fhir.model.r5.Resource as R5Resource
import io.kotest.core.spec.style.FunSpec
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.protobuf.ProtoBuf
import kotlinx.serialization.serializer

/** Tests the path and the message of `FhirDecodingException`. */
@OptIn(ExperimentalSerializationApi::class)
class FhirDecodingExceptionTest :
  FunSpec({
    fun patient(
      element: String,
      keysBeforeElement: String = """"resourceType":"Patient","id":"p1"""",
    ) = """{$keysBeforeElement,$element}"""

    fun contained(resource: String) =
      """{"resourceType":"Basic","code":{"text":"c"},"contained":[$resource]}"""

    fun bundle(
      resource: String,
      keysBeforeEntry: String = """"resourceType":"Bundle","type":"collection"""",
    ) =
      """{$keysBeforeEntry,"entry":[{"resource":{"resourceType":"Patient","id":"ok"}},{"resource":$resource}]}"""

    fun serviceRequest(timing: String) =
      """{"resourceType":"ServiceRequest","status":"active","intent":"order","subject":{"reference":"Patient/p1"},"occurrenceTiming":$timing}"""

    val birthDateWithTime = """"birthDate":"2000-01-02T10:00:00Z""""
    val unknownGender = """"gender":"invalid""""
    val narrativeWithoutStatus =
      """"text":{"div":"<div xmlns=\"http://www.w3.org/1999/xhtml\">x</div>"}"""

    fun <TResource : Any, TPatient : TResource> fhirDecodingExceptionTestSuite(
      fhirVersion: String,
      resourceSerializer: KSerializer<TResource>,
      patientSerializer: KSerializer<TPatient>,
      pathOf: (Throwable) -> String?,
    ) {
      fun failure(json: String): SerializationException =
        assertFailsWith<SerializationException> {
          testJson.decodeFromString(resourceSerializer, json)
        }

      fun pathOfFailure(json: String): String? = pathOf(failure(json))

      context("$fhirVersion path of the element") {
        test("invalid primitive value") {
          val exception = failure(patient(birthDateWithTime))
          assertEquals("$.birthDate", pathOf(exception))
          assertEquals(
            "Invalid string value: 2000-01-02T10:00:00Z at path: $.birthDate",
            exception.message,
          )
          assertIs<IllegalStateException>(exception.cause)
        }

        test("unknown code") {
          val exception = failure(patient(unknownGender))
          assertEquals("$.gender", pathOf(exception))
          assertEquals(
            "Unknown code invalid for enum AdministrativeGender at path: $.gender",
            exception.message,
          )
          assertIs<IllegalArgumentException>(exception.cause)
        }

        test("missing required property") {
          val exception = failure(patient(narrativeWithoutStatus))
          assertEquals("$.text.status", pathOf(exception))
          assertEquals(
            "Missing required property 'status' on Narrative at path: $.text.status",
            exception.message,
          )
          assertNull(exception.cause)
        }

        test("choice type") {
          assertEquals(
            "$.deceasedDateTime",
            pathOfFailure(patient(""""deceasedDateTime":"yesterday"""")),
          )
        }

        test("decimal") {
          val exception =
            failure(
              """{"resourceType":"Observation","status":"final","code":{"text":"c"},"valueQuantity":{"value":"abc"}}"""
            )
          assertEquals("$.valueQuantity.value", pathOf(exception))
        }

        test("extension of a primitive") {
          assertEquals(
            "$._birthDate.extension[0].valueDate",
            pathOfFailure(
              patient(
                """"_birthDate":{"extension":[{"url":"http://example.org/e","valueDate":"x"}]}"""
              )
            ),
          )
        }

        test("resource-type-specific serializer") {
          val exception =
            assertFailsWith<SerializationException> {
              testJson.decodeFromString(patientSerializer, patient(birthDateWithTime))
            }
          assertEquals("$.birthDate", pathOf(exception))
        }
      }

      context("$fhirVersion path through lists") {
        test("entry of a list of complex elements") {
          assertEquals(
            "$.identifier[2].use",
            pathOfFailure(
              patient(""""identifier":[{"value":"1"},{"value":"2"},{"use":"nope","value":"3"}]""")
            ),
          )
        }

        test("list inside a list") {
          assertEquals(
            "$.contact[1].telecom[2].period.start",
            pathOfFailure(
              patient(
                """"contact":[{"name":{"family":"A"}},{"telecom":[{"value":"1"},{"value":"2"},{"period":{"start":"x"}}]}]"""
              )
            ),
          )
        }

        test("entry of a repeating dateTime") {
          assertEquals(
            "$.occurrenceTiming.event[1]",
            pathOfFailure(serviceRequest("""{"event":["2020-01-01","x"]}""")),
          )
        }

        test("entry of a repeating time") {
          assertEquals(
            "$.occurrenceTiming.repeat.timeOfDay[1]",
            pathOfFailure(serviceRequest("""{"repeat":{"timeOfDay":["08:00:00","x"]}}""")),
          )
        }

        test("entry of a repeating code") {
          val exception =
            failure(
              """{"resourceType":"SearchParameter","url":"http://example.org/sp","name":"x","status":"draft","description":"x","code":"x","base":["Patient","Nope"],"type":"token"}"""
            )
          assertEquals("$.base[1]", pathOf(exception))
          assertTrue(exception.message!!.startsWith("Unknown code Nope for enum "))
        }
      }

      context("$fhirVersion path through resources") {
        for ((name, element, pathInPatient) in
          listOf(
            Triple("invalid primitive value", birthDateWithTime, "birthDate"),
            Triple("unknown code", unknownGender, "gender"),
            Triple("missing required property", narrativeWithoutStatus, "text.status"),
          )) {
          test("$name in a contained resource") {
            assertEquals(
              "$.contained[0].$pathInPatient",
              pathOfFailure(contained(patient(element))),
            )
          }

          test("$name in a Bundle entry") {
            assertEquals(
              "$.entry[1].resource.$pathInPatient",
              pathOfFailure(bundle(patient(element))),
            )
          }

          test("$name in a Bundle entry whose resourceType is not its first key") {
            assertEquals(
              "$.entry[1].resource.$pathInPatient",
              pathOfFailure(bundle(patient(element, """"id":"p1","resourceType":"Patient""""))),
            )
          }

          test("$name in a Bundle whose resourceType is not its first key") {
            assertEquals(
              "$.entry[1].resource.$pathInPatient",
              pathOfFailure(
                bundle(patient(element), """"type":"collection","resourceType":"Bundle"""")
              ),
            )
          }

          test("$name in a Bundle decoded from a JsonElement") {
            val exception =
              assertFailsWith<SerializationException> {
                testJson.decodeFromJsonElement(
                  resourceSerializer,
                  testJson.parseToJsonElement(bundle(patient(element))),
                )
              }
            assertEquals("$.entry[1].resource.$pathInPatient", pathOf(exception))
          }
        }
      }

      context("$fhirVersion other exceptions and formats") {
        test("unknown key is not a FhirDecodingException") {
          val exception = failure(bundle(patient(""""notAnElement":true""")))
          assertNull(pathOf(exception))
          assertTrue(exception.message!!.contains("unknown key 'notAnElement'"))
        }

        test("lists round-trip through ProtoBuf") {
          val original =
            testJson.decodeFromString(
              resourceSerializer,
              bundle(
                patient(
                  """"identifier":[{"value":"1"},{"value":"2"}],"name":[{"given":["Ann","Bea"]},{"family":"C"}]"""
                )
              ),
            )
          val proto = ProtoBuf {}
          assertEquals(
            original,
            proto.decodeFromByteArray(
              resourceSerializer,
              proto.encodeToByteArray(resourceSerializer, original),
            ),
          )
        }
      }
    }

    fhirDecodingExceptionTestSuite("R4", serializer<R4Resource>(), R4Patient.serializer()) {
      (it as? R4FhirDecodingException)?.path
    }
    fhirDecodingExceptionTestSuite("R4B", serializer<R4bResource>(), R4bPatient.serializer()) {
      (it as? R4bFhirDecodingException)?.path
    }
    fhirDecodingExceptionTestSuite("R5", serializer<R5Resource>(), R5Patient.serializer()) {
      (it as? R5FhirDecodingException)?.path
    }
  })
