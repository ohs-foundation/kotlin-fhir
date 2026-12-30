plugins {
    id("fhir-model-conventions")
    id("fhir-codegen")
}

val basePackage: String by project

// The current FHIR model is generated from the latest FHIR release into the version-less package
// `dev.ohs.fhir.model` (e.g. `dev.ohs.fhir.model.Patient`). When a new FHIR release is adopted,
// update the packages below; the previous release remains available in its own
// `fhir-model-r<N>` module.

// Run `./gradlew :fhir-model:current` to generate the current FHIR models (from R6)
val codegenTaskCurrent = fhirCodegenExtension.newTask("current") {
    description = "Generate the current FHIR models (from R6) without a FHIR version in the package name"
    this.corePackageFiles.from(
        File(project.rootDir, "third_party/hl7.fhir.r6.core/package").listFiles()
    )
    this.expansionPackageFiles.from(
        File(project.rootDir, "third_party/hl7.fhir.r6.expansions/package").listFiles()
    )
    this.packageName.set(basePackage)
}

// Run `./gradlew :fhir-model:codegen` to generate and sync the current FHIR models
val codegen = tasks.register<Sync>("codegen") {
    description = "Generate the current FHIR models and sync into the main source set."
    from(codegenTaskCurrent)
    into(project.layout.projectDirectory.dir("src/commonMain/kotlin"))
    finalizedBy(":spotlessApply")
}
