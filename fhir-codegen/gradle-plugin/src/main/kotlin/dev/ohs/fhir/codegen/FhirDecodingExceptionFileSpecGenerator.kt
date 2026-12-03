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

package dev.ohs.fhir.codegen

import java.io.File

/** Emits `FhirDecodingException.kt`, the exception the generated serializers throw on decode. */
object FhirDecodingExceptionFileSpecGenerator {
  fun writeTo(outputDir: File, packageName: String) {
    val packagePath = packageName.replace('.', '/')
    val target = File(outputDir, "$packagePath/FhirDecodingException.kt")
    target.parentFile.mkdirs()
    target.writeText(
      """
@file:Suppress("RedundantVisibilityModifier")

package $packageName

import kotlin.String
import kotlin.Throwable
import kotlinx.serialization.SerializationException

/** Thrown when an element cannot be decoded; [path] is the JSON path of that element. */
public class FhirDecodingException
internal constructor(private val description: String?, cause: Throwable?) :
  SerializationException(description, cause) {
  private var pathFromRoot: String = ""

  /** The JSON path of the element that could not be decoded, such as `${'$'}.entry[1].resource.birthDate`. */
  public val path: String
    get() = "${'$'}" + pathFromRoot

  override val message: String
    get() = "${'$'}description at path: ${'$'}path"

  /** Puts [segment] (`.name` or `[index]`) in front of the path. */
  internal fun prepend(segment: String): FhirDecodingException {
    pathFromRoot = segment + pathFromRoot
    return this
  }
}
"""
        .trimStart()
    )
  }
}
