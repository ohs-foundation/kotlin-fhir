# Kotlin FHIR

[![tests](https://github.com/ohs-foundation/kotlin-fhir/actions/workflows/run-tests.yml/badge.svg)](https://github.com/ohs-foundation/kotlin-fhir/actions/workflows/run-tests.yml)
[![codegen](https://github.com/ohs-foundation/kotlin-fhir/actions/workflows/verify-codegen.yml/badge.svg)](https://github.com/ohs-foundation/kotlin-fhir/actions/workflows/verify-codegen.yml)
[![fhir-model (Current)](https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model?color=blue&label=fhir-model)](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model)
[![FHIR R4](https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4?color=green&label=fhir-model-r4)](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4)
[![FHIR R4B](https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b?color=orange&label=fhir-model-r4b)](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b)
[![FHIR R5](https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5?color=purple&label=fhir-model-r5)](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5)
[![License](https://img.shields.io/badge/License-Apache_2.0-lightgrey.svg)](https://opensource.org/licenses/Apache-2.0)

Kotlin FHIR is a lean and fast implementation of the
[HL7® FHIR®](https://www.hl7.org/fhir/overview.html) data model on
[Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html).

## Key features

* Lightweight & fast with a small footprint and zero bloat[^bloat]
* Clean & modern Kotlin code with minimalistic class definitions
* Code generation[^generation] from FHIR specifications for completeness and maintainability
* JSON serialization[^serialization], no [XML](https://build.fhir.org/xml.html) or
  [Turtle](https://build.fhir.org/rdf.html) dependencies
* Multiplatform support across Mobile (Android, iOS), Server & Desktop (JVM, macOS, Linux), and Web
  (JavaScript, WebAssembly)
* A [current FHIR model](#fhir-versions) (`fhir-model`) that tracks the latest FHIR version without
  the FHIR version in its package name, plus models for specific FHIR versions (R4, R4B, R5)

[^bloat]: No dependencies on logging, XML, or networking libraries or any platform-specific
dependencies. Only essential Kotlin Multiplatform dependencies are included, e.g.,
[`kotlinx.serialization`](https://github.com/Kotlin/kotlinx.serialization),
[`kotlinx.datetime`](https://github.com/Kotlin/kotlinx-datetime), and
[Kotlin Multiplatform BigNum](https://github.com/ionspin/kotlin-multiplatform-bignum).

[^generation]: Using [KotlinPoet](https://square.github.io/kotlinpoet/).

[^serialization]: It is also possible to serialize to other formats
[`kotlinx.serialization`](https://github.com/Kotlin/kotlinx.serialization) supports, such as
[protocol buffers](https://protobuf.dev/). However, there is no XML or Turtle support.

## Supported platforms

The library supports the following
[target platforms](https://kotlinlang.org/docs/multiplatform-dsl-reference.html#targets):

| Target platform                    | Gradle target | Artifact suffix | Support |
|:-----------------------------------|:--------------|:----------------|:-------:|
| Kotlin/JVM                         | `jvm`         | `-jvm`          |   ✅    |
| Kotlin/Wasm (JS)                   | `wasmJs`      | `-wasm-js`      |   ✅    |
| Kotlin/Wasm (WASI)                 | `wasmWasi`    | `-wasm-wasi`    |   ✅    |
| Kotlin/JS                          | `js`          | `-js`           |   ✅    |
| Android applications and libraries | `android`     | `-android`      |   ✅    |

The library also supports the following
[Kotlin/Native targets](https://kotlinlang.org/docs/native-target-support.html):

| Target platform      | Gradle target       | Artifact suffix      | Tier | Support |
|:---------------------|:--------------------|:---------------------|:-----|:--------|
| macOS (ARM64)        | `macosArm64`        | `-macosarm64`        | 1    | ✅       |
| iOS Simulator        | `iosSimulatorArm64` | `-iossimulatorarm64` | 1    | ✅       |
| iOS Device           | `iosArm64`          | `-iosarm64`          | 1    | ✅       |
| Linux (x64)          | `linuxX64`          | `-linuxx64`          | 2    | ✅       |
| Linux (ARM64)        | `linuxArm64`        | `-linuxarm64`        | 2    | ✅       |

<details>
<summary><b>View Target Platform Artifact Matrix</b></summary>
<br/>

Each library artifact is published with platform-specific variants. The table below shows the Maven Central release status for every artifact–platform combination:

| Platform                  | `fhir-model`<br/>(Current: R6)                                                                                                                                                                                                                                                 | `fhir-model-r4`                                                                                                                                                                                                                                                                           | `fhir-model-r4b`                                                                                                                                                                                                                                                                               | `fhir-model-r5`                                                                                                                                                                                                                                                                            |
|:--------------------------|:-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Root (KMP)**            | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model?color=blue&label=fhir-model" alt="fhir-model" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model)                                                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4?color=green&label=fhir-model-r4" alt="fhir-model-r4" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4)                                                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b?color=orange&label=fhir-model-r4b" alt="fhir-model-r4b" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b)                                                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5?color=purple&label=fhir-model-r5" alt="fhir-model-r5" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5)                                                                         |
| **JVM**                   | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-jvm?color=blue&label=fhir-model-jvm" alt="fhir-model-jvm" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-jvm)                                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-jvm?color=green&label=fhir-model-r4-jvm" alt="fhir-model-r4-jvm" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-jvm)                                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-jvm?color=orange&label=fhir-model-r4b-jvm" alt="fhir-model-r4b-jvm" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-jvm)                                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-jvm?color=purple&label=fhir-model-r5-jvm" alt="fhir-model-r5-jvm" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-jvm)                                                         |
| **Wasm-JS**               | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-wasm-js?color=blue&label=fhir-model-wasm-js" alt="fhir-model-wasm-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-wasm-js)                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-wasm-js?color=green&label=fhir-model-r4-wasm-js" alt="fhir-model-r4-wasm-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-wasm-js)                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-wasm-js?color=orange&label=fhir-model-r4b-wasm-js" alt="fhir-model-r4b-wasm-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-wasm-js)                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-wasm-js?color=purple&label=fhir-model-r5-wasm-js" alt="fhir-model-r5-wasm-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-wasm-js)                                         |
| **Wasm-Wasi**             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-wasm-wasi?color=blue&label=fhir-model-wasm-wasi" alt="fhir-model-wasm-wasi" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-wasm-wasi)                                 | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-wasm-wasi?color=green&label=fhir-model-r4-wasm-wasi" alt="fhir-model-r4-wasm-wasi" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-wasm-wasi)                                 | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-wasm-wasi?color=orange&label=fhir-model-r4b-wasm-wasi" alt="fhir-model-r4b-wasm-wasi" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-wasm-wasi)                                 | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-wasm-wasi?color=purple&label=fhir-model-r5-wasm-wasi" alt="fhir-model-r5-wasm-wasi" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-wasm-wasi)                                 |
| **JS**                    | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-js?color=blue&label=fhir-model-js" alt="fhir-model-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-js)                                                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-js?color=green&label=fhir-model-r4-js" alt="fhir-model-r4-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-js)                                                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-js?color=orange&label=fhir-model-r4b-js" alt="fhir-model-r4b-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-js)                                                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-js?color=purple&label=fhir-model-r5-js" alt="fhir-model-r5-js" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-js)                                                             |
| **Android**               | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-android?color=blue&label=fhir-model-android" alt="fhir-model-android" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-android)                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-android?color=green&label=fhir-model-r4-android" alt="fhir-model-r4-android" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-android)                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-android?color=orange&label=fhir-model-r4b-android" alt="fhir-model-r4b-android" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-android)                                         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-android?color=purple&label=fhir-model-r5-android" alt="fhir-model-r5-android" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-android)                                         |
| **macOS (ARM64)**         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-macosarm64?color=blue&label=fhir-model-macosarm64" alt="fhir-model-macosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-macosarm64)                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-macosarm64?color=green&label=fhir-model-r4-macosarm64" alt="fhir-model-r4-macosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-macosarm64)                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-macosarm64?color=orange&label=fhir-model-r4b-macosarm64" alt="fhir-model-r4b-macosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-macosarm64)                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-macosarm64?color=purple&label=fhir-model-r5-macosarm64" alt="fhir-model-r5-macosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-macosarm64)                             |
| **iOS Simulator (ARM64)** | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-iossimulatorarm64?color=blue&label=fhir-model-iossimulatorarm64" alt="fhir-model-iossimulatorarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-iossimulatorarm64) | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-iossimulatorarm64?color=green&label=fhir-model-r4-iossimulatorarm64" alt="fhir-model-r4-iossimulatorarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-iossimulatorarm64) | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-iossimulatorarm64?color=orange&label=fhir-model-r4b-iossimulatorarm64" alt="fhir-model-r4b-iossimulatorarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-iossimulatorarm64) | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-iossimulatorarm64?color=purple&label=fhir-model-r5-iossimulatorarm64" alt="fhir-model-r5-iossimulatorarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-iossimulatorarm64) |
| **iOS Device (ARM64)**    | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-iosarm64?color=blue&label=fhir-model-iosarm64" alt="fhir-model-iosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-iosarm64)                                     | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-iosarm64?color=green&label=fhir-model-r4-iosarm64" alt="fhir-model-r4-iosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-iosarm64)                                     | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-iosarm64?color=orange&label=fhir-model-r4b-iosarm64" alt="fhir-model-r4b-iosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-iosarm64)                                     | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-iosarm64?color=purple&label=fhir-model-r5-iosarm64" alt="fhir-model-r5-iosarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-iosarm64)                                     |
| **Linux (x64)**           | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-linuxx64?color=blue&label=fhir-model-linuxx64" alt="fhir-model-linuxx64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-linuxx64)                                     | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-linuxx64?color=green&label=fhir-model-r4-linuxx64" alt="fhir-model-r4-linuxx64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-linuxx64)                                     | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-linuxx64?color=orange&label=fhir-model-r4b-linuxx64" alt="fhir-model-r4b-linuxx64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-linuxx64)                                     | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-linuxx64?color=purple&label=fhir-model-r5-linuxx64" alt="fhir-model-r5-linuxx64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-linuxx64)                                     |
| **Linux (ARM64)**         | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-linuxarm64?color=blue&label=fhir-model-linuxarm64" alt="fhir-model-linuxarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-linuxarm64)                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4-linuxarm64?color=green&label=fhir-model-r4-linuxarm64" alt="fhir-model-r4-linuxarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4-linuxarm64)                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r4b-linuxarm64?color=orange&label=fhir-model-r4b-linuxarm64" alt="fhir-model-r4b-linuxarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r4b-linuxarm64)                             | [<img src="https://img.shields.io/maven-central/v/dev.ohs.fhir/fhir-model-r5-linuxarm64?color=purple&label=fhir-model-r5-linuxarm64" alt="fhir-model-r5-linuxarm64" height="20">](https://central.sonatype.com/artifact/dev.ohs.fhir/fhir-model-r5-linuxarm64)                             |

</details>

## FHIR versions

The library is published as several artifacts. Each artifact contains the FHIR data model generated
from one FHIR release:

| Artifact         | Generated from                         | Package                  | Example class                    |
|:-----------------|:---------------------------------------|:-------------------------|:---------------------------------|
| `fhir-model`     | Latest: R6 `6.0.0-snapshot1` (draft)   | `dev.ohs.fhir.model`     | `dev.ohs.fhir.model.Patient`     |
| `fhir-model-r5`  | R5 `5.0.0`                             | `dev.ohs.fhir.model.r5`  | `dev.ohs.fhir.model.r5.Patient`  |
| `fhir-model-r4b` | R4B `4.3.0`                            | `dev.ohs.fhir.model.r4b` | `dev.ohs.fhir.model.r4b.Patient` |
| `fhir-model-r4`  | R4 `4.0.1`                             | `dev.ohs.fhir.model.r4`  | `dev.ohs.fhir.model.r4.Patient`  |

### The current FHIR model (`fhir-model`)

`fhir-model` always tracks the **latest FHIR version** supported by the library (currently FHIR R6,
`6.0.0-snapshot1`), generated into the package `dev.ohs.fhir.model` with no FHIR version in the
package name. Code written against it, such as

```kotlin
import dev.ohs.fhir.model.Patient
```

refers to FHIR itself rather than to a particular FHIR release. Moving to a newer FHIR release is a
matter of upgrading the library rather than rewriting imports; where FHIR has changed between
releases, the compiler points out the code that needs to be updated.

Every model package exposes the FHIR specification version it was generated from via
`FhirSpec.VERSION` (for example, `dev.ohs.fhir.model.FhirSpec.VERSION` is `"6.0.0-snapshot1"`).

> [!WARNING]
> FHIR R6 has not been published yet. The current FHIR model is generated from the
> `6.0.0-snapshot1` draft, so it may change in later releases of this library as R6 is finalized.

### Version-specific models (`fhir-model-r4`, `fhir-model-r4b`, `fhir-model-r5`)

Each version-specific artifact contains the data model of a single FHIR release, with the FHIR
version in its package name (e.g. `dev.ohs.fhir.model.r4.Patient`). These models never move to a
different FHIR release.

### Choosing an artifact

- Use **`fhir-model`** if you want your code to follow the latest FHIR release (currently the R6
  draft).
- Use a **version-specific artifact** if you exchange data with systems that use that FHIR version,
  e.g. an R4 server.
- Artifacts can be used together, because their packages are different. For example, an app can
  depend on both `fhir-model` and `fhir-model-r4`. The library does not convert resources between
  FHIR versions.

### Library versions and FHIR releases

The library's version number follows [semantic versioning](https://semver.org/) of the library's
own API and is independent of FHIR version numbers. Moving `fhir-model` to a new FHIR release (for
example, from R6 to R7) changes the API, so it only happens in a new **major** version of the
library. The table below shows which FHIR release `fhir-model` is generated from in each major
version of the library.

| Library version | `fhir-model`                                                         |
|:----------------|:---------------------------------------------------------------------|
| `2.x`           | Current FHIR model, generated from R6 (`6.0.0-snapshot1`)            |
| `1.x`           | R4, R4B, and R5 combined (the contents of `fhir-model-r4`, `-r4b`, `-r5`) |

### Migrating from 1.x

In 1.x, `fhir-model` combined the R4, R4B, and R5 models. In 2.0.0, `fhir-model` contains only the
current FHIR model, and the R4, R4B, and R5 models are only available in their own artifacts. Their
packages and classes are unchanged.

If you depend on `fhir-model` 1.x, pick one of the following when upgrading to 2.0.0:

- **To keep using a specific FHIR version**, replace `fhir-model` with the artifact for each FHIR
  version you use. No code changes are needed:

  ```kotlin
  // Before
  implementation("dev.ohs.fhir:fhir-model:1.0.0")

  // After, e.g. for R4
  implementation("dev.ohs.fhir:fhir-model-r4:2.0.0")
  ```

- **To move to the current FHIR model**, upgrade `fhir-model` to 2.0.0, remove the version segment
  from imports (e.g. `dev.ohs.fhir.model.r4.Patient` becomes `dev.ohs.fhir.model.Patient`), and fix
  any compilation errors caused by differences between the FHIR versions.

If you already depend on `fhir-model-r4`, `fhir-model-r4b`, or `fhir-model-r5`, upgrade the version
number only.

## Data model

### Mapping FHIR primitive data types to Kotlin

In FHIR, primitive data types (e.g. in [R4](https://hl7.org/fhir/R4/datatypes.html)) are defined
using StructureDefinitions. For instance, the `date` type is defined in
`StructureDefinition-date.json`. While primitive, these types may include an `id` and `extension`s,
preventing direct mapping to Kotlin's primitive types. To resolve this issue, the library generates
a distinct Kotlin class for each FHIR primitive data type, for example, the `Date` class in
`Date.kt` file for the `date` type.

However, the actual values within these FHIR primitive data types defined using FHIRPath types (e.g.
the `integer.value` element in `StructureDefinition-integer.json` has the FHIRPath type
`System.Integer`) still need to be mapped to Kotlin types in the generated code. The mapping is as
follows:

| FHIRPath type <img src="images/fhir.png" alt="fhir" style="height: 1em"/> | Kotlin data model type <img src="images/kotlin.png" alt="kotlin" style="height: 1em"/> | Kotlin wire type <img src="images/kotlin.png" alt="kotlin" style="height: 1em"/> |
|---------------------------------------------------------------------------|----------------------------------------------------------------------------------------|----------------------------------------------------------------------------------|
| System.Boolean                                                            | kotlin.Boolean                                                                         | kotlin.Boolean                                                                   |
| System.String                                                             | kotlin.String                                                                          | kotlin.String                                                                    |
| System.Integer                                                            | kotlin.Int                                                                             | kotlin.Int                                                                       |
| System.Long                                                               | kotlin.Long                                                                            | kotlin.String                                                                    |
| System.Decimal                                                            | FhirDecimal                                                                            | FhirDecimal                                                                      |
| System.Date                                                               | FhirDate                                                                               | kotlin.String                                                                    |
| System.Time                                                               | kotlinx.datetime.LocalTime                                                             | kotlinx.datetime.LocalTime                                                       |
| System.DateTime                                                           | FhirDateTime                                                                           | kotlin.String                                                                    |

> [!NOTE]
> The `System.Decimal` type is mapped to `FhirDecimal`, which wraps the
> [Kotlin Multiplatform BigNum](https://github.com/ionspin/kotlin-multiplatform-bignum) library's
> `BigDecimal` for safe arithmetic calculations and the original string representation for
> preserving precision as required by the FHIR specification. See the notes section in
> [Datatypes](https://hl7.org/fhir/datatypes.html).

> [!NOTE]
> The `System.Date` and `System.DateTime` types are mapped to sealed interfaces
> `FhirDate` and `FhirDateTime` specifically generated to handle partial dates in FHIR. They are
> implemented using `LocalDate`, `LocalDateTime` and `UtcOffset` classes in the `kotlinx-datetime`
> library.

Since all FHIR data types are defined using FHIRPath types in their StructureDefinitions, mapping
FHIRPath types to Kotlin effectively covers all FHIR data types. For brevity, the full FHIR data
type mapping to Kotlin is omitted here.

> [!NOTE]
> The only exceptions are `positiveInt` and `unsignedInt`, which are mapped to `kotlin.Int` in the
> generated code despite the FHIRPath `System.String` type in the FHIR specification.

### Mapping FHIR ValueSets to Kotlin

Kotlin enums classes are only generated for `ValueSet`s that are explicitly referenced by elements
in the FHIR data model via [binding](https://hl7.org/fhir/R5/terminologies.html#binding).
Unreferenced value sets are excluded from code generation.

The generated enum classes implement the `FhirEnum` interface, with enum constants derived
from the `code` property of expanded `CodeSystem` concepts in the
[expansion packages](https://github.com/ohs-foundation/kotlin-fhir/tree/main/third_party/).

As with other [primitive data types](#mapping-fhir-primitive-data-types-to-kotlin), wrapper classes
are generated to hold the element's `id` and `extension`s alongside the enum value (`T : FhirEnum`):

| FHIR concept <img src="images/fhir.png" alt="fhir" style="height: 1em"/>      | Kotlin concept <img src="images/kotlin.png" alt="kotlin" style="height: 1em"/>           |
|-------------------------------------------------------------------------------|------------------------------------------------------------------------------------------|
| Bound `ValueSet` (e.g. `administrative-gender`)                               | `enum class` implementing `FhirEnum` (e.g. `AdministrativeGender`)                       |
| Element with `required` binding (e.g. `Patient.gender`)                       | `Enumeration<T : FhirEnum>` (e.g. `Enumeration<AdministrativeGender>`)                   |
| Element with `extensible` or `preferred` binding (e.g. `Expression.language`) | `ExtensibleEnumeration<T : FhirEnum>` (e.g. `ExtensibleEnumeration<ExpressionLanguage>`) |

How an element is typed depends on its
[binding strength](https://hl7.org/fhir/R5/terminologies.html#strength):

- **`required` binding**: instances may only carry codes from the value set, so the element is
  typed `Enumeration<T>` (e.g. `Patient.gender` is `Enumeration<AdministrativeGender>`). Deserialization
  enforces that the code belongs to the bound value set. (See [exceptions](docs/enum-generation.md#required-bindings-generated-as-extensible).)
- **`extensible` and `preferred` bindings**: instances may carry codes outside the value set, so
  the element is typed as `ExtensibleEnumeration<T>` (e.g. `Expression.language`), a sealed interface
  representing either a `Predefined(value: T)` enum constant or a `Custom(code: String)` outside the
  value set.
- **`example` bindings** (and bindings without expansions): instances are free to use any code, so
  the element is typed as the open `Code` primitive.

All generated enum classes are placed in the `terminologies` subpackage of each model (e.g.
`dev.ohs.fhir.model.terminologies.AdministrativeGender` in the current FHIR model, and
`dev.ohs.fhir.model.r4.terminologies.AdministrativeGender` in R4).

Enum constant names are derived from the codes defined in the `ValueSet` expansions. To comply with
Kotlin naming conventions, codes are normalized into PascalCase valid identifiers (handling special
characters, numeric prefixes, and FHIR URLs).

For the complete list of naming transformation rules and excluded value sets, see
[Enum Generation](docs/enum-generation.md).

### Mapping FHIR data structure to Kotlin

Similarly, for more complex data structures in FHIR such as complex data types and FHIR resources,
the library maps each StructureDefinition JSON file to a dedicated Kotlin `.kt` file, each
containing a Kotlin data class representing the StructureDefinition. BackboneElements in FHIR are
represented as nested data classes since they are never reused outside the StructureDefinition. For
each occurrence of a choice type (e.g. in [R4](https://hl7.org/fhir/R4/formats.html#choice)), a
single sealed interface implementing `FhirChoice` is generated with a subclass for each type.

| FHIR concept <img src="images/fhir.png" alt="fhir" style="height: 1em"/> | Kotlin concept <img src="images/kotlin.png" alt="kotlin" style="height: 1em"/>                                                                           |
|--------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|
| StructureDefinition JSON file (e.g. `StructureDefinition-Patient.json`)  | Kotlin .kt file (e.g. `Patient.kt`)                                                                                                                      |
| StructureDefinition (e.g. `Patient`)                                     | Kotlin data class (e.g. `data class Patient`)                                                                                                            |
| BackboneElement (e.g. `Patient.contact`)                                 | Nested Kotlin data class (e.g. `data class Contact` nested under `Patient`)                                                                              |
| Choice of data types (e.g. `Patient.deceased[x]`)                        | Sealed interface implementing `FhirChoice` (e.g. `sealed interface Deceased : FhirChoice` nested under `Patient` with subtypes `Boolean` and `DateTime`) |

The generated FHIR resource classes are Kotlin
[data classes](https://kotlinlang.org/docs/data-classes.html). They are compact and readable, with
automatically generated methods: `equals()`/`hashCode()`, `toString()`, `componentN()` functions,
and `copy()`.

The use of sealed interfaces for choice of data types, combined with
Kotlin's [smart casts](https://kotlinlang.org/docs/typecasts.html#smart-casts), eliminates
boilerplate type checks and makes code cleaner, more type-safe, and easier to write. This is
particularly true when used in `when` statements:

```kotlin
when (val multipleBirth = patient.multipleBirth) {
    is Patient.MultipleBirth.Boolean -> {
        // Smart cast to Boolean
        println("Whether patient is part of a multiple birth: ${multipleBirth.value.value}")
    }

    is Patient.MultipleBirth.Integer -> {
        // Smart cast to Integer
        println("Birth order: ${multipleBirth.value.value}")
    }

    null -> {
        // Do nothing
    }
}
```

Each choice sealed interface also provides `as<Type>()` convenience methods (e.g.
`patient.multipleBirth?.asInteger()?.value`) when only a specific choice variant is needed, as well
as `value: Any` via `FhirChoice` for uniform access to the unwrapped value.

The generated classes reflect the inheritance hierarchy defined by FHIR. For example, `Patient`
inherits from `DomainResource`, which inherits from `Resource`.

> [!NOTE]
> FHIR [patterns](https://hl7.org/fhir/patterns.html) (such as `Event`, `Request`, and `Definition`)
> are excluded from code generation because the specification permits conforming resources to alter
> element names, types, cardinalities, and value sets. For example, in the `Event` pattern, the
> occurrence time element is named `effective[x]` in `Observation` but `performed[x]` in
> `Procedure`, and each resource defines its own distinct status value set. These structural
> discrepancies make interface inheritance impractical in Kotlin.

### Mapping FHIR search parameters to Kotlin

In FHIR, search parameters define how resources can be queried (e.g. in
[R4](https://hl7.org/fhir/R4/searchparameter.html)).

The library represents each search parameter as an instance of `SearchParam<R, T>`, where `R` is the
resource type and `T` is the extracted value type. The `SearchParam` class carries metadata for the
parameter (such as its `name`, `type`, and FHIRPath `expression`) alongside a strongly typed
`extractFrom()` function to extract values directly from a resource.

These search parameters are organized by resource type into generated `{Resource}SearchParams`
objects (e.g. `PatientSearchParams`) in the `search` subpackage of each model (e.g.
`dev.ohs.fhir.model.search` in the current FHIR model, and `dev.ohs.fhir.model.r4.search` in R4).

During code generation, the library parses each search parameter's FHIRPath expression against the
resource model to resolve property paths, choice-type casts, and filters. It then generates the
`extractFrom()` function as native Kotlin code without relying on a runtime FHIRPath engine. When
an expression uses a pattern that is not yet supported by the code generator, `extractFrom()` throws
a `NotImplementedError`.

To safely distinguish between them, each `{Resource}SearchParams` object provides two lists: `all`,
containing all search parameters with supported extraction, and `unsupported`, containing those
whose extraction is not yet implemented.

For a complete list of supported and unsupported FHIRPath patterns, see
[Search Parameter Patterns](docs/search-parameter-patterns.md).

## Serialization and deserialization

The [Kotlin serialization](https://github.com/Kotlin/kotlinx.serialization) library is used for JSON
serialization and deserialization. All generated FHIR resource classes are marked with the
`@Serializable` annotation.

A particular challenge in the serialization/deserialization process is that FHIR primitive data
types are represented by two JSON properties (e.g.
in [R4](https://hl7.org/fhir/R4/json.html#primitive)). As a result, the Kotlin data class of any
FHIR resource or element containing primitive data types cannot be directly mapped to JSON.

To address this, the library generates a custom `KSerializer` for each FHIR type (e.g.
`PatientSerializer`). Each serializer defines a `SerialDescriptor` that maps both primitive values
and their companion extension properties (e.g. `gender` and `_gender`) to separate properties in
JSON, and combines them into a single property on the Kotlin data class during deserialization.

Choice types (e.g. `Patient.multipleBirth`) are handled in the same way. Because a choice element
can appear in JSON under different type-specific property names (`multipleBirthBoolean`,
`_multipleBirthBoolean`, `multipleBirthInteger`, `_multipleBirthInteger`, etc.), the serializer
includes all possible variants in its descriptor and constructs the corresponding sealed interface
instance (e.g. `Patient.MultipleBirth`) from whichever property is present in the JSON object.
Handling choice types directly in the serializer also avoids hitting the
[JVM constructor argument limit](https://docs.oracle.com/javase/specs/jvms/se19/html/jvms-4.html#jvms-4.3.3)
caused by FHIR elements with many possible types (e.g.
[ElementDefinition.pattern](https://www.hl7.org/fhir/R4B/elementdefinition-definitions.html#ElementDefinition.pattern_x_)).

Another challenge is supporting both static and dynamic (polymorphic) resource types. Callers may
serialize or deserialize a resource using its concrete class when the type is known at compile time
(e.g. `json.decodeFromString<Patient>(jsonString)`), or using the abstract `Resource` base class
when the type is only known at runtime (e.g. `json.decodeFromString<Resource>(jsonString)` for an
arbitrary server response or `Bundle` entry).

FHIR requires every resource JSON object to include a `"resourceType"` property. However,
`kotlinx.serialization` only reads and writes `"resourceType"` automatically when serializing or
deserializing through the abstract `Resource` base class, and omits it when working with a concrete
class like `Patient` directly.

To support both cases without duplicating serializer logic:

- When serializing or deserializing a **concrete resource class** (e.g. `Patient`),
  `PatientSerializer` includes `"resourceType"` in its descriptor and reads or writes both
  `"resourceType"` and the resource's properties directly.
- When serializing or deserializing the **abstract `Resource` class**,
  `ResourcePolymorphicSerializer` handles `"resourceType"` to determine the concrete resource
  subtype at runtime, and delegates the remaining properties to a
  `FhirResourcePolymorphicSerializer` wrapper around `PatientSerializer`. This wrapper reuses
  `PatientSerializer` to read and write all resource properties while omitting `"resourceType"` from
  its descriptor so the property is not processed twice.

```mermaid
graph TB
    A["Patient / JSON"] -->|"Static type (Patient)"| PS["PatientSerializer<br/>(handles resourceType + fields)"]
    A -->|"Dynamic type (Resource)"| RPS["ResourcePolymorphicSerializer<br/>(handles resourceType)"]
    RPS --> PPS["FhirResourcePolymorphicSerializer(PatientSerializer)<br/>(reuses PatientSerializer for fields, omits resourceType)"]
    PS --> O["JSON / Patient"]
    PPS --> O
```

*Figure 1: Static and dynamic resource serialization*

The following diagram illustrates the deserialization of a `Patient` JSON object into a `Patient`
instance. The serialization process is the reverse.

```mermaid
graph LR
    A["**Patient JSON**
    {
    #nbsp;#nbsp;resourceType: #quot;Patient#quot;,
    #nbsp;#nbsp;gender: ...,
    #nbsp;#nbsp;_gender: ...,
    #nbsp;#nbsp;deceasedBoolean: ...,
    #nbsp;#nbsp;deceasedDateTime: ...,
    #nbsp;#nbsp;multipleBirthBoolean: ...,
    #nbsp;#nbsp;_multipleBirthBoolean: ...,
    #nbsp;#nbsp;multipleBirthInteger: ...,
    #nbsp;#nbsp;contact: [...]
    }
    "]
    E["**Patient object**
    gender: Enumeration#lt;AdministrativeGender#gt;?
    deceased: Patient.Deceased?
    #nbsp;#nbsp;↳ .Boolean | .DateTime
    multipleBirth: Patient.MultipleBirth?
    #nbsp;#nbsp;↳ .Boolean | .Integer
    contact: List#lt;Patient.Contact#gt;
    "]

    subgraph PS["PatientSerializer"]
      direction TB
      Desc["**SerialDescriptor**
      resourceType
      gender, _gender
      deceasedBoolean, _deceasedBoolean
      deceasedDateTime, _deceasedDateTime
      multipleBirthBoolean, _multipleBirthBoolean
      multipleBirthInteger, _multipleBirthInteger
      contact"]

      Prim["Combine value and _extension<br/>(e.g. gender + _gender)"]
      Choice["Construct sealed choice types<br/>(e.g. Deceased, MultipleBirth)"]
      BB["Delegate backbone elements<br/>(e.g. PatientContactSerializer)"]

      Desc --> Prim
      Desc --> Choice
      Desc --> BB
    end

    A --> Desc
    Prim --> E
    Choice --> E
    BB --> E

    style A text-align:left
    style E text-align:left
    style Desc text-align:left
    style PS stroke-dasharray: 5 5
```

*Figure 2: Deserialization of a Patient JSON*

## Implementation

### Overview

The Kotlin FHIR library uses a Gradle binary plugin to automate the generation of Kotlin code
directly
from FHIR specification. This plugin uses [
`kotlinx.serialization`](https://github.com/Kotlin/kotlinx.serialization) library to parse and load
FHIR resource `StructureDefinition`s into an in-memory representation, and then
uses [KotlinPoet](https://square.github.io/kotlinpoet/) to generate corresponding class definitions
for each FHIR resource type. Finally, these generated Kotlin classes are compiled into JVM,
Wasm, JS, Native, and Android targets, enabling their use across various platforms.

```mermaid
graph LR
    subgraph Gradle binary plugin
        A(FHIR spec<br>in JSON) -- kotlinx.serialization --> B(instances of<br>StructureDefinition<br>Kotlin data class<br>)
        B -- KotlinPoet --> C[generated FHIR Resource classes]
    end
    C -- compiler --> D[Kotlin/JVM]
    C -- compiler --> E[Kotlin/Wasm]
    C -- compiler --> F[KotlinJS]
    C -- compiler --> G[Kotlin/Native]
    C -- compiler --> H[Android]
```

*Figure 3: Architecture diagram*

### Definitions

Kotlin code is generated for StructureDefinitions in the following FHIR packages:

| FHIR package                                                                      | Version           | Generated into                                   |
|:----------------------------------------------------------------------------------|:------------------|:-------------------------------------------------|
| [hl7.fhir.r6.core](https://hl7.org/fhir/6.0.0-snapshot1/downloads.html)           | `6.0.0-snapshot1` | `fhir-model` (`dev.ohs.fhir.model`)              |
| [hl7.fhir.r5.core](https://simplifier.net/packages/hl7.fhir.r5.core)              | `5.0.0`           | `fhir-model-r5` (`dev.ohs.fhir.model.r5`)        |
| [hl7.fhir.r4b.core](https://simplifier.net/packages/hl7.fhir.r4b.core)            | `4.3.0`           | `fhir-model-r4b` (`dev.ohs.fhir.model.r4b`)      |
| [hl7.fhir.r4.core](https://simplifier.net/packages/hl7.fhir.r4.core)              | `4.0.1`           | `fhir-model-r4` (`dev.ohs.fhir.model.r4`)        |

ValueSet expansions for [enum generation](#mapping-fhir-valuesets-to-kotlin) come from the
corresponding `hl7.fhir.<version>.expansions` packages.

> [!NOTE]
> The following are **NOT** included in the generated code:
> - [Logical](https://hl7.org/fhir/R4/valueset-structure-definition-kind.html) StructureDefinitions,
> such as [Definition](https://hl7.org/fhir/R4/definition.html),
> [Request](https://hl7.org/fhir/R4/request.html), and [Event](https://hl7.org/fhir/R4/event.html)
> in R4
> - Profiles StructureDefinitions
> - Constraints (e.g. in [R4](https://hl7.org/fhir/R4/conformance-rules.html#constraints)) and
> bindings (e.g. in [R4](https://hl7.org/fhir/R4/terminologies.html#binding)) in
> StructureDefinitions are not represented in the generated code
> - CapabilityStatements, CodeSystems, ConceptMaps, NamingSystems, OperationDefinitions,
> and ValueSets

### FHIR codegen

To put all this together, the
[FHIR codegen](fhir-codegen/gradle-plugin/src/main/kotlin/dev/ohs/fhir/codegen) in the Gradle
binary plugin[^codegen] generates, for each FHIR resource type:

[^codegen]: The codegen is structured as a Gradle
[composite build](https://docs.gradle.org/current/userguide/composite_builds.html)
(`includeBuild`) rather than `buildSrc` because it needs the `kotlinx-serialization` compiler
plugin (to deserialize FHIR spec JSON) and runtime dependencies (`bignum`, `kotlinx-datetime`,
KotlinPoet) that `buildSrc` cannot cleanly support.

- the model class (the primary class) in the root package e.g. `dev.ohs.fhir.model` or
  `dev.ohs.fhir.model.r4`, and
- the custom serializer classes (one per resource and complex type, plus one per
  BackboneElement) in the `serializers` subpackage e.g. `dev.ohs.fhir.model.serializers` or
  `dev.ohs.fhir.model.r4.serializers`,

using
[`ModelFileSpecGenerator`](fhir-codegen/gradle-plugin/src/main/kotlin/dev/ohs/fhir/codegen/ModelFileSpecGenerator.kt)
and
[`SerializerFileSpecGenerator`](fhir-codegen/gradle-plugin/src/main/kotlin/dev/ohs/fhir/codegen/SerializerFileSpecGenerator.kt),
respectively.

Additionally,
the [`schema`](fhir-codegen/gradle-plugin/src/main/kotlin/dev/ohs/fhir/codegen/schema) package in
the FHIR codegen contains the schema for structure definitions and helper functions for processing
them, and the
[`primitives`](fhir-codegen/gradle-plugin/src/main/kotlin/dev/ohs/fhir/codegen/primitives)
package contains code to generate special data classes and serializers for primitive data types as
mentioned [earlier](#mapping-fhir-primitive-data-types-to-kotlin).

## User Guide

### Adding the library dependency to your project

To use the Kotlin FHIR model in your project, first make sure `mavenCentral()`[^maven] is listed in
your repositories:

[^maven]: Early versions of this library (up to `1.0.0-beta02`) were published under the group ID
`com.google.fhir` on [Google Maven](https://maven.google.com/web/index.html?q=fhir-model).

```
// build.gradle.kts
repositories {
    // Other repositories such as gradlePluginPortal() and google()
    mavenCentral()
}
```

Then choose the appropriate artifact for your project:

1. **FHIR version** — `fhir-model` for the latest FHIR version (currently R6, unversioned package
   `dev.ohs.fhir.model`), or `fhir-model-r4`, `fhir-model-r4b`, or `fhir-model-r5` for a specific
   FHIR version (see [FHIR versions](#fhir-versions)).
2. **Target platform** — choose the setup that matches your project type (see sections below).

> [!IMPORTANT]
> Upgrading from 1.x? `fhir-model` no longer includes the R4, R4B, and R5 models. See
> [Migrating from 1.x](#migrating-from-1x).

#### Kotlin Multiplatform Projects

For Kotlin Multiplatform projects, add the dependency to the shared `commonMain` source set within
the `kotlin` block of the module's `build.gradle.kts` file (e.g., `composeApp/build.gradle.kts` or
`shared/build.gradle.kts`). This makes the library available across all platforms in your project.

```
// e.g., composeApp/build.gradle.kts or shared/build.gradle.kts
kotlin {
    sourceSets {
        commonMain.dependencies {
            // The latest FHIR version (currently R6, package dev.ohs.fhir.model):
            implementation("dev.ohs.fhir:fhir-model:2.0.0")

            // Or depend on a specific FHIR version (r4, r4b, r5):
            // implementation("dev.ohs.fhir:fhir-model-r4:2.0.0")
        }
    }
}
```

#### Android projects

For Android projects, add the dependency to the `dependency` block in the Android module's
`build.gradle.kts` file (e.g., `app/build.gradle.kts`).

```kotlin
// e.g., app/build.gradle.kts
dependencies {
    implementation("dev.ohs.fhir:fhir-model:2.0.0")
}
```

#### Java and Kotlin JVM projects

For JVM-only projects (Java or Kotlin), add the dependency to your build configuration depending on
the build system you use:

**Gradle:**

```kotlin
// e.g., build.gradle.kts
dependencies {
    // Gradle's variant-aware resolution automatically fetches the JVM target variant
    implementation("dev.ohs.fhir:fhir-model:2.0.0")
}
```

**Maven:**

```xml
<!-- e.g., pom.xml -->
<dependency>
    <groupId>dev.ohs.fhir</groupId>
    <artifactId>fhir-model-jvm</artifactId>
    <version>2.0.0</version>
</dependency>
```

### Working with FHIR resources

Each artifact has a root package containing the Kotlin classes for all FHIR resources and data types
of its FHIR release, and the same subpackages:

| Package                         | Contents                                         | Example                                                 |
|:--------------------------------|:-------------------------------------------------|:--------------------------------------------------------|
| `<root>`                        | Resources, data types, and primitive types       | `dev.ohs.fhir.model.Patient`                            |
| `<root>.terminologies`          | Enums for [ValueSets](#mapping-fhir-valuesets-to-kotlin) | `dev.ohs.fhir.model.terminologies.AdministrativeGender` |
| `<root>.search`                 | [Search parameters](#working-with-search-parameters) | `dev.ohs.fhir.model.search.PatientSearchParams`         |
| `<root>.serializers`            | Generated serializers (internal)                 | `dev.ohs.fhir.model.serializers.PatientSerializer`      |

where `<root>` is `dev.ohs.fhir.model` for the current FHIR model (`fhir-model`), and
`dev.ohs.fhir.model.r4`, `dev.ohs.fhir.model.r4b`, or `dev.ohs.fhir.model.r5` for the
version-specific artifacts.

The examples below use the current FHIR model. To use them with a version-specific artifact,
replace `dev.ohs.fhir.model` in the imports with the package of that artifact (e.g.
`dev.ohs.fhir.model.r4`).

#### Creating FHIR resources

To create a new instance of a FHIR resource, use the generated data class constructors directly with
named arguments. Since all optional fields have default values, you only need to specify the
properties you actually use.

For example:

```kotlin
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.FhirDate
import dev.ohs.fhir.model.HumanName
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.String as FhirString

fun main() {
    val patient = Patient(
        id = "patient-01",
        name = listOf(
            HumanName(
                given = listOf(FhirString(value = "John"))
            )
        ),
        birthDate = Date(value = FhirDate.fromString("2000-01-01"))
    )
}
```

> [!TIP]
> Import the FHIR `String` type with an alias (e.g.
> `import dev.ohs.fhir.model.String as FhirString`) to avoid clashing with `kotlin.String`.

Alternatively, all generated models and backbone elements implement `FhirBuildable` and provide a
nested `Builder` class (implementing `FhirBuilder`):

```kotlin
import dev.ohs.fhir.model.Date
import dev.ohs.fhir.model.FhirDate
import dev.ohs.fhir.model.HumanName
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.String as FhirString

fun main() {
    val patient = Patient.Builder()
        .apply {
            id = "patient-01"
            name.add(
                HumanName.Builder().apply {
                    given.add(FhirString.Builder().apply { value = "John" })
                }
            )
            birthDate = Date.Builder().apply { value = FhirDate.fromString("2000-01-01") }
        }
        .build()
}
```

#### Modifying FHIR resources

All generated FHIR classes are immutable Kotlin `data class`es. To modify a resource, use `copy()`
with named arguments:

```kotlin
val updated = patient.copy(
    id = "patient-02",
    birthDate = Date(value = FhirDate.fromString("1990-06-15"))
)
```

For deeper mutations (e.g. appending to lists or modifying nested elements), use `toBuilder()` to
avoid nesting `copy()` multiple times:

```kotlin
val updated = patient.toBuilder().apply {
    name.add(
        HumanName.Builder().apply {
            given.add(FhirString.Builder().apply { value = "Jane" })
        }
    )
}.build()
```

### Working with FHIR primitives

To handle FHIR-specific semantics, FHIR primitives like `decimal`, `date`, and `dateTime` map to
specialized Kotlin helper classes instead of Kotlin standard library types.

#### Working with decimals (`FhirDecimal`)

The FHIR `decimal` type is mapped to `FhirDecimal` class, which implements `BigNumber<FhirDecimal>`
and `Comparable<Any>` and wraps a Kotlin Multiplatform `BigDecimal` for safe arbitrary-precision
arithmetic calculations.

To instantiate and use `FhirDecimal`:

```kotlin
import dev.ohs.fhir.model.FhirDecimal

// Create FhirDecimal instances
val value1 = FhirDecimal.fromString("1.50") // Preserves exact "1.50"
val value2 = FhirDecimal.fromInt(10)

// Perform math operations using standard operators
val sum = value1 + value2 // 11.50

// Access the underlying BigDecimal representation
val bigDecimalValue = value1.asBigDecimal()

// Access the string representation
val rawString = value1.toString() // "1.50"
```

#### Working with partial dates (`FhirDate` and `FhirDateTime`)

`FhirDate` and `FhirDateTime` are sealed interfaces representing FHIR `date` and `dateTime` data
types, supporting partial dates and date-times. Specifically, `FhirDate` supports Year, YearMonth,
or full Date precision, while `FhirDateTime` additionally supports full DateTime precision (with a
required UTC offset).

Here is how you parse and construct them in code:

```kotlin
import dev.ohs.fhir.model.FhirDate
import dev.ohs.fhir.model.FhirDateTime
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.UtcOffset
import kotlinx.datetime.YearMonth

// Use constructors
val dateYear = FhirDate.Year(1985)
val dateYearMonth = FhirDate.YearMonth(YearMonth(1985, 3))
val dateFull = FhirDate.Date(LocalDate(1985, 3, 15))

val dateTimeYear = FhirDateTime.Year(1985)
val dateTimeYearMonth = FhirDateTime.YearMonth(YearMonth(1985, 3))
val dateTimeDate = FhirDateTime.Date(LocalDate(1985, 3, 15))
val dateTimeFull = FhirDateTime.DateTime(
    dateTime = LocalDateTime(1985, 3, 15, 13, 0, 0),
    utcOffset = UtcOffset(hours = 1)
)

// Parse from strings
val dateYearFromString = FhirDate.fromString("1985")
val dateYearMonthFromString = FhirDate.fromString("1985-03")
val dateFullFromString = FhirDate.fromString("1985-03-15")

val dateTimeYearFromString = FhirDateTime.fromString("1985")
val dateTimeYearMonthFromString = FhirDateTime.fromString("1985-03")
val dateTimeDateFromString = FhirDateTime.fromString("1985-03-15")
val dateTimeFullFromString = FhirDateTime.fromString("1985-03-15T13:00:00+01:00")
```

##### Pattern Matching

Because `FhirDate` and `FhirDateTime` are sealed interfaces, you can use exhaustive `when`
expressions to safely destructure and handle each precision level:

```kotlin
fun describeDate(date: FhirDate): String = when (date) {
    is FhirDate.Year -> "Year: ${date.value}"
    is FhirDate.YearMonth -> "Year-Month: ${date.value}"
    is FhirDate.Date -> "Full Date: ${date.date}"
}

fun describeDateTime(dateTime: FhirDateTime): String = when (dateTime) {
    is FhirDateTime.Year -> "Year: ${dateTime.value}"
    is FhirDateTime.YearMonth -> "Year-Month: ${dateTime.value}"
    is FhirDateTime.Date -> "Date: ${dateTime.date}"
    is FhirDateTime.DateTime -> "Date-Time: ${dateTime.dateTime} with offset ${dateTime.utcOffset}"
}
```

### Working with search parameters

You can extract search parameter values from resources using the parameters in the generated
`{Resource}SearchParams` objects.

To extract a specific parameter:

```kotlin
import dev.ohs.fhir.model.search.PatientSearchParams

val birthDates: List<Date> = PatientSearchParams.birthdate.extractFrom(patient)
```

Alternatively, use the fluent `extract()` extension function on the resource object itself:

```kotlin
import dev.ohs.fhir.model.search.extract

val birthDates: List<Date> = patient.extract(PatientSearchParams.birthdate)
```

To iterate over all supported parameters for a given resource type (e.g. to build a search index):

```kotlin
import dev.ohs.fhir.model.search.PatientSearchParams

PatientSearchParams.all.forEach { searchParam ->
    val values = searchParam.extractFrom(patient)
    // ...
}
```

### Serialization and deserialization

Each generated FHIR resource class has its own generated serializer (marked by the `@Serializable`
annotation). To encode and decode FHIR resources, use [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization)'s `Json` object,
which is thread-safe and can be shared across threads and coroutines:

#### Configuration

```kotlin
import kotlinx.serialization.json.Json

val json = Json {
    // Format JSON with indentation for readability
    prettyPrint = true

    // Ignore unrecognized JSON keys during deserialization
    ignoreUnknownKeys = true

    // Tolerate relaxed JSON syntax (e.g. unquoted keys or strings)
    isLenient = true
}
```

> [!NOTE]
> Do not use `useArrayPolymorphism` or `namingStrategy` as they produce JSON that is not FHIR
> compliant. Options such as `explicitNulls`, `encodeDefaults`, `useAlternativeNames`, and
> `classDiscriminator` have no effect because field encoding and null handling are handled directly
> by the generated serializers.

#### Serialization

To serialize a FHIR resource to a JSON string, use `encodeToString()`:

```kotlin
import kotlinx.serialization.encodeToString

val serializedPatient = json.encodeToString(patient)
```

#### Deserialization

```kotlin
import dev.ohs.fhir.model.OperationOutcome
import dev.ohs.fhir.model.Patient
import dev.ohs.fhir.model.Resource
import kotlinx.serialization.SerializationException
import kotlinx.serialization.decodeFromString

val patientJson = """
    {
      "resourceType": "Patient",
      "id": "example",
      "name": [
        {
          "use": "official",
          "family": "Doe",
          "given": ["Jane"]
        }
      ],
      "gender": "female",
      "birthDate": "1985-03-15"
    }
""".trimIndent()

try {
    // Deserialize to a specific type when you know the resource type
    val patient = json.decodeFromString<Patient>(patientJson)

    // Deserialize to Resource when the type is unknown
    val resource = json.decodeFromString<Resource>(patientJson)
    when (resource) {
        is OperationOutcome -> { /* handle operation outcome */ }
        is Patient -> { /* handle patient */ }
        else -> { /* other resource types */ }
    }
} catch (e: SerializationException) {
    // Handle malformed JSON, invalid data, or unknown resource types
}
```

> [!NOTE]
> The library does not enforce limits on JSON nesting depth or decimal precision during
> deserialization:
> - **Deeply nested JSON**: Nested FHIR elements (e.g. `Extension` or `Bundle`) are decoded
>   recursively on the call stack and may cause a `StackOverflowError` if deeply nested.
> - **Extreme decimal values**: Due to upstream limitations in
>   [`kotlin-multiplatform-bignum`](https://github.com/ionspin/kotlin-multiplatform-bignum),
>   parsing decimals with tens of thousands of digits or operating on extreme exponents (e.g.
>   `1e1000000`) can cause high CPU usage or `OutOfMemoryError`.
>
> When accepting FHIR payloads from untrusted sources, enforce limits on payload size, JSON nesting
> depth, and numeric string length before deserialization.

#### Non-JSON Serializers

The generated models can be serialized to and deserialized from any format [supported](https://github.com/Kotlin/kotlinx.serialization/blob/master/formats/README.md) by
`kotlinx.serialization`, but only JSON is extensively tested.

> [!NOTE]
> Compatibility between serialized Protocol Buffers from this library and
> [Google's FHIR Protos](https://github.com/google/fhir) has not been tested.

## Developer Guide

This section is for developers who want to contribute to the library.

### Running the codegen locally

You can run the codegen locally to generate FHIR models for all supported FHIR versions at once, or
for a specific FHIR version:

```bash
# Generate models for all modules (current, R4, R4B, R5) at once:
./gradlew codegen

# Generate the current FHIR model:
./gradlew :fhir-model:codegen

# Generate models for a specific FHIR version (r4, r4b, or r5):
./gradlew :fhir-model-<FHIR_VERSION>:codegen
```

This will sync all generated code into each module's `src/commonMain/kotlin` directory and apply
consistent formatting using the [`spotless`](https://github.com/diffplug/spotless) plugin.

#### Verifying generated code

Before pushing changes, you can verify that the committed FHIR models are up-to-date with the
codegen:

```bash
./gradlew verifyCodegen
```

This task regenerates the FHIR models and checks if the output differs from the committed code in
Git. If this task fails, it means there are changes in the generated output that need to be
committed.

> [!NOTE]
> The library is designed for use as a dependency. Directly copying generated code into
> your project is generally discouraged as it can lead to maintenance issues and conflicts with
> future updates.

### Testing

Tests are organized into two categories:

#### Example-based tests

These tests validate the library against the full set of official HL7 FHIR example resources
(the R6 examples are used for the current FHIR model):

- [hl7.fhir.r4.examples](https://simplifier.net/packages/hl7.fhir.r4.examples) (5309 examples)
- [hl7.fhir.r4b.examples](https://simplifier.net/packages/hl7.fhir.r4b.examples) (2840 examples)
- [hl7.fhir.r5.examples](https://simplifier.net/packages/hl7.fhir.r5.examples) (2822 examples)
- [hl7.fhir.r6.examples](https://hl7.org/fhir/6.0.0-snapshot1/downloads.html) (2321 examples, `6.0.0-snapshot1`)

For each JSON example of a FHIR resource in the referenced packages, three categories of tests are
executed:

1. Equality test:
   - First instance: Deserialize the JSON into a FHIR resource object.
   - Second instance: Deserialize the same JSON into another FHIR resource object.
   - Verification: The two objects are structurally equal (using `==` operator).
2. Serialization round-trip test:
   - Deserialization: Deserialize the JSON into a FHIR resource object.
   - Serialization: Serialize the object back into JSON.
   - Verification: The regenerated JSON is compared character by character[^character] with the
     original JSON.
3. Builder round-trip test:
   - Deserialization: Deserialize the JSON into a resource object.
   - Conversion to builder: Convert the object into a builder using `toBuilder()` function.
   - Conversion to resource: Build a new FHIR resource object using `build()` function
   - Verification: The reconstructed object from the builder is equal to the original object.

[^character]: There are several exceptions. The FHIR specification allows for some variability in
data representation, which may lead to differences between the original and newly serialized JSON.
For example, non-standard JSON property ordering, additional trailing zeros in datetime and time,
and the use of `+00:00` instead of `Z` for zero UTC offset. The serialization process normalizes
these variations, resulting in potentially different JSON output. However, in all of these cases,
semantic equivalence is maintained.

#### Unit tests

These tests live in the unpublished `fhir-model-test` module, use inline test data, run across all
platforms, and are parameterized across the current FHIR model and FHIR versions R4, R4B, and R5.

- **Primitive and value types:**
  - `FhirDateTest`: Date parsing and formatting (`YYYY`, `YYYY-MM`, `YYYY-MM-DD`).
  - `FhirDateTimeTest`: DateTime parsing, timezone validation, and millisecond precision.
  - `FhirDecimalTest`: Lexical precision, scientific notation, `BigDecimal` conversions, and arithmetic.
  - `FhirEnumTest`: `Enumeration<T>` helpers, `getCode()`, extensions, and factory creation.
  - `ExtensibleEnumerationTest`: Sealed hierarchy (`Predefined` / `Custom`) and companion factory resolution for extensible value set bindings.
  - `SpdxLicenseBindingTest`: SPDX license code binding behavior across FHIR versions.
  - `FhirChoiceTest`: Polymorphic choice-type accessors (`value?.asQuantity()`, `asString()`, etc.) and builders.
  - `FhirSpecTest`: Generated `FhirSpec.VERSION` metadata across all FHIR models.
  - `NullSafetyTest`: Nullability and optionality contracts on generated models and builders.
- **Serialization:**
  - `PolymorphicSerializationTest`: `resourceType` discriminator handling.
  - `EnumerationSerializationTest`: Enum element extensions (`_field`) and missing-value lists.
  - `SerializationExceptionTest`: Missing required property validation.
  - `IndexOrderingTest`: Serializer descriptor slot indexing and field tag alignment in ProtoBuf.
  - `JsonConfigurationTest`: Behavior with custom `Json { ... }` configurations.
- **Search parameters:**
  - `SearchParamTest`: Value extraction for choice types, filtered contexts, and type expressions.

#### Platform coverage and CI

The [CI pipeline](.github/workflows/run-tests.yml) runs tests across six platform targets on every push
and pull request. Unit tests run on all platforms, while example-based tests only run on JVM and
Android since they require loading HL7 example packages from the local filesystem.

| Platform              | Gradle task             | CI runner       | Example-based tests | Unit tests |
|:----------------------|:------------------------|:----------------|:-------------------:|:----------:|
| **JVM**               | `jvmTest`               | `ubuntu-latest` |         ✅          |     ✅     |
| **Android**           | `testAndroidHostTest`   | `ubuntu-latest` |         ✅          |     ✅     |
| **Wasm JS (Browser)** | `wasmJsBrowserTest`     | `ubuntu-latest` |          —          |     ✅     |
| **Wasm WASI (Node)**  | `wasmWasiNodeTest`      | `ubuntu-latest` |          —          |     ✅     |
| **JS (Browser)**      | `jsBrowserTest`         | `ubuntu-latest` |          —          |     ✅     |
| **iOS (Simulator)**   | `iosSimulatorArm64Test` | `macos-latest`  |          —          |     ✅     |

> [!NOTE]
> Android tests run as host (JVM) unit tests via the Android Kotlin Multiplatform library plugin's
> `androidHostTest` compilation — there is no separate debug/release unit-test variant.

To run tests locally, use any Gradle task from the table above (e.g. `./gradlew jvmTest`), or
`./gradlew check` to run all targets.

### Publishing

To publish a new release, first update `mavenVersion` in `gradle.properties` to the new version.
Then follow one of the methods below:

#### Maven Local

To publish artifacts to your local Maven repository (`~/.m2/repository`) for local development and
testing, run:

```bash
./gradlew publishToMavenLocal
```

#### Maven Central

Publishing to Maven Central requires two sets of credentials:

1. Maven Central credentials: your Sonatype portal username and password tokens.
2. GPG signing: a GPG key and its passphrase, used to sign all published artifacts.

See the
[Kotlin Multiplatform Publishing Guide](https://kotlinlang.org/docs/multiplatform/multiplatform-publish-libraries-to-maven.html)
and the
[Maven Central Publishing Guide](https://central.sonatype.org/publish/publish-portal-guide/) for
more information on how to set up these credentials.

##### Publishing to Maven Central manually

For manual publishing, store the credentials in the global `~/.gradle/gradle.properties` (not the
project's `gradle.properties`) so they are never committed to the repository:

```properties
# Maven Central Credentials
mavenCentralUsername=YOUR_USERNAME_TOKEN
mavenCentralPassword=YOUR_PASSWORD_TOKEN

# GPG Signing (file-based)
signing.keyId=YOUR_KEY_ID
signing.password=YOUR_KEY_PASSWORD
signing.secretKeyRingFile=/path/to/secring.gpg
```

Then run:

```bash
./gradlew publishToMavenCentral
```

##### Publishing to Maven Central using GitHub Actions

The project includes a GitHub Actions [workflow](.github/workflows/publish.yml) that publishes to
Maven Central when a new GitHub release (or pre-release) is created.

The workflow requires the following GitHub organization or repository secrets (already set up):

| Secret                   | Description                                                                           |
|:-------------------------|:--------------------------------------------------------------------------------------|
| `MAVEN_CENTRAL_USERNAME` | Same as `mavenCentralUsername`                                                        |
| `MAVEN_CENTRAL_PASSWORD` | Same as `mavenCentralPassword`                                                        |
| `GPG_KEY_CONTENTS`       | Needs to be exported using the command `gpg --armor --export-secret-keys YOUR_KEY_ID` |
| `SIGNING_PASSWORD`       | Same as `signing.password`                                                            |

## Acknowledgements

Thanks to [Yigit Boyar](https://github.com/yigit) for helping bootstrap this project and generously
sharing his expertise in Kotlin Multiplatform and Gradle.
