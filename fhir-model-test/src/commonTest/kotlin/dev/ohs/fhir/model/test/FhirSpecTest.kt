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

import dev.ohs.fhir.model.FhirSpec as CurrentFhirSpec
import dev.ohs.fhir.model.r4.FhirSpec as R4FhirSpec
import dev.ohs.fhir.model.r4b.FhirSpec as R4bFhirSpec
import dev.ohs.fhir.model.r5.FhirSpec as R5FhirSpec
import io.kotest.core.spec.style.FunSpec
import kotlin.test.assertEquals

class FhirSpecTest :
  FunSpec({
    test("FhirSpec.VERSION matches the core package version for each model") {
      assertEquals("6.0.0-snapshot1", CurrentFhirSpec.VERSION)
      assertEquals("4.0.1", R4FhirSpec.VERSION)
      assertEquals("4.3.0", R4bFhirSpec.VERSION)
      assertEquals("5.0.0", R5FhirSpec.VERSION)
    }
  })
