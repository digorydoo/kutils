plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-library`
}

kotlin {
    jvmToolchain(libs.versions.targetJDK.get().toInt())

    compilerOptions {
        // Use position-based destructuring for the parenthesized short form and report warnings when variable names
        // used for data classes don't match their property names.
        freeCompilerArgs.add("-Xname-based-destructuring=name-mismatch")
    }
}
sourceSets {
    main {
        java {
            setSrcDirs(listOf("src/java"))
        }
    }
}

dependencies {
    // Versions are maintained in gradle/libs.versions.toml
    implementation(platform(kotlin("bom")))
    testImplementation(kotlin("test"))

    implementation(libs.kotlinx.datetime)
}
