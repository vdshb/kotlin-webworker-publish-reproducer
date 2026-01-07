import org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11

plugins {
    kotlin("multiplatform") version "2.2.21"
    `maven-publish`
}

group = "com.example"
version = "0.1.0-SNAPSHOT"

//=========================================================================================================
//                                                Building
//=========================================================================================================

kotlin {
    @Suppress("OPT_IN_USAGE")
    applyDefaultHierarchyTemplate {}
    jvmToolchain(11)
    jvm {
        compilerOptions {
            jvmTarget = JVM_11
        }
        testRuns["test"].executionTask.configure {
            useJUnitPlatform()
        }
    }
    js {
        binaries.executable()
        browser()
        compilerOptions {
            freeCompilerArgs.add("-Xes-long-as-bigint")
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation("com.example:kotlin-js-webworker-library:0.1.0-SNAPSHOT")
            }
        }
        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation("io.kotest:kotest-assertions-core:5.9.1")
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.9.0")
            }
        }
    }
}
