/*
 * Copyright 2025-2026 Open Health Stack Foundation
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

package dev.ohs.fhir.gradle

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import com.vanniktech.maven.publish.MavenPublishBaseExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.get
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmDefaultMode
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig

/**
 * Shared build convention for the fhir-model, fhir-model-r4, fhir-model-r4b, and fhir-model-r5
 * modules.
 *
 * Configures Kotlin Multiplatform targets, Android library, common dependencies, and Maven Central
 * publishing. Version-specific values (artifact ID, Android namespace, POM name, iOS framework
 * name) are derived from the Gradle module name (e.g. "fhir-model-r4" → "R4"). The "fhir-model"
 * module contains the current FHIR model, which has no FHIR version in its package name.
 */
class FhirModelConventionsPlugin : Plugin<Project> {
  @OptIn(ExperimentalWasmDsl::class)
  override fun apply(project: Project) =
    with(project) {
      // Apply plugins. kotlin.multiplatform must be applied before the Android KMP library
      // plugin and KSP.
      pluginManager.apply("org.jetbrains.kotlin.multiplatform")
      pluginManager.apply("com.android.kotlin.multiplatform.library")
      pluginManager.apply("com.google.devtools.ksp")
      pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")
      pluginManager.apply("com.vanniktech.maven.publish")
      pluginManager.apply("maven-publish")

      // Derive optional FHIR version suffix from module name:
      // - "fhir-model" -> null (current FHIR model, no FHIR version in the package name)
      // - "fhir-model-r4" -> "r4" ("R4")
      val fhirVersionSuffix =
        name.substringAfter("fhir-model-", missingDelimiterValue = "").ifEmpty { null }
      val fhirVersionLabel = fhirVersionSuffix?.uppercase()

      // Access version catalog
      val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")
      val compileSdk = libs.findVersion("android-compileSdk").get().toString().toInt()
      val minSdk = libs.findVersion("android-minSdk").get().toString().toInt()

      val mavenGroupId = property("mavenGroupId") as String
      val mavenVersion = property("mavenVersion") as String

      // ── Kotlin Multiplatform ──────────────────────────────────────────────
      extensions.configure<KotlinMultiplatformExtension> {
        jvmToolchain(21)

        jvm {
          compilerOptions {
            // Pin the published bytecode level so it doesn't silently track the toolchain (21).
            jvmTarget.set(JvmTarget.JVM_11)
            // Skip generating legacy $DefaultImpls classes for interface functions to reduce
            // binary size.
            jvmDefault.set(JvmDefaultMode.NO_COMPATIBILITY)
          }
        }
        wasmJs {
          browser {
            val rootDirPath = project.rootDir.path
            val projectDirPath = project.projectDir.path
            commonWebpackConfig { config ->
              config.devServer =
                (config.devServer ?: KotlinWebpackConfig.DevServer()).apply {
                  static(rootDirPath)
                  static(projectDirPath)
                }
            }
          }
        }
        wasmWasi {
          nodejs()
          binaries.library()
        }
        js {
          browser()
          binaries.library()
        }
        // Configure the Android KMP target ("android"). A plugin class has no generated DSL
        // accessor, so use the documented targets.withType(...) approach.
        targets.withType(KotlinMultiplatformAndroidLibraryTarget::class.java).configureEach {
          android ->
          android.namespace =
            if (fhirVersionSuffix != null) {
              "dev.ohs.fhir.model.$fhirVersionSuffix"
            } else {
              "dev.ohs.fhir.model"
            }
          android.compileSdk = compileSdk
          android.minSdk = minSdk
          // jvmTarget conventions to the Java toolchain (21); pin it so the published bytecode
          // level doesn't silently track the toolchain.
          android.compilerOptions.jvmTarget.set(JvmTarget.JVM_1_8)
          // Skip generating legacy $DefaultImpls classes for interface functions to reduce
          // binary size.
          android.compilerOptions.jvmDefault.set(JvmDefaultMode.NO_COMPATIBILITY)
        }
        macosArm64()
        iosSimulatorArm64()
        iosArm64()
        linuxX64()
        linuxArm64()

        val commonMain = sourceSets.getByName("commonMain")
        // Explicitly set source dirs to avoid "redeclaration" errors with build/generated
        commonMain.kotlin.setSrcDirs(listOf(project.file("src/commonMain/kotlin")))
        commonMain.dependencies {
          api(libs.findLibrary("bignum").get())
          api(libs.findLibrary("kotlinx-datetime").get())
          api(libs.findLibrary("kotlinx-serialization-json").get())
        }
      }

      // ── Maven Central Publishing ──────────────────────────────────────────
      extensions.configure<MavenPublishBaseExtension> {
        publishToMavenCentral()
        signAllPublications()
        coordinates(mavenGroupId, project.name, mavenVersion)
        pom { pom ->
          pom.name.set(
            if (fhirVersionLabel != null) "Kotlin FHIR $fhirVersionLabel" else "Kotlin FHIR"
          )
          pom.description.set(
            if (fhirVersionLabel != null) {
              "A Kotlin Multiplatform library for the FHIR $fhirVersionLabel data model"
            } else {
              "A Kotlin Multiplatform library for the latest FHIR data model (currently FHIR R6 6.0.0-snapshot1)"
            }
          )
          pom.inceptionYear.set("2025")
          pom.url.set("https://github.com/ohs-foundation/kotlin-fhir")
          pom.licenses { licenses ->
            licenses.license { license ->
              license.name.set("The Apache License, Version 2.0")
              license.url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
              license.distribution.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
            }
          }
          pom.developers { developers ->
            developers.developer { developer ->
              developer.id.set("ohs-foundation")
              developer.name.set("Open Health Stack Foundation")
              developer.url.set("https://ohs.dev/")
            }
          }
          pom.scm { scm ->
            scm.url.set("https://github.com/ohs-foundation/kotlin-fhir/")
            scm.connection.set("scm:git:git://github.com/ohs-foundation/kotlin-fhir.git")
            scm.developerConnection.set(
              "scm:git:ssh://git@github.com/ohs-foundation/kotlin-fhir.git"
            )
          }
        }
      }

      // Avoid implicit task dependency failures when spotless/codegen and compilation run together.
      // Matches every compile task (e.g. compileKotlinJvm and the Android KMP plugin's
      // compileAndroidMain / compileAndroidHostTest) plus sources jars, since all consume the
      // generated sources produced by the codegen task.
      tasks.configureEach { task ->
        val name = task.name
        if (
          name.startsWith("compile", ignoreCase = true) ||
            name.contains("sourcesJar", ignoreCase = true)
        ) {
          task.dependsOn("codegen")
        }
      }
    }
}
