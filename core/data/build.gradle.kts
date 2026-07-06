plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.androidLint)
}

kotlin {
    androidLibrary {
        namespace = "com.projects.data"
        compileSdk {
            version = release(36) { minorApiLevel = 1 }
        }
        minSdk = 24
    }

    val xcfName = "core:dataKit"
    if (org.gradle.internal.os.OperatingSystem.current().isMacOsX) {


        iosX64 {
            binaries.framework {
                baseName = xcfName
            }
        }

        iosArm64 {
            binaries.framework {
                baseName = xcfName
            }
        }

        iosSimulatorArm64 {
            binaries.framework {
                baseName = xcfName
            }
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
                api(project(":core:domain"))
                implementation(project(":core:network"))
                implementation(libs.bundles.ktor.common)
                implementation(project(":core:database"))
                implementation(project(":core:datastore"))
                implementation(project(":core:session"))
                implementation(project(":core:common"))
                implementation(libs.koin.core)
            }
        }
    }
}