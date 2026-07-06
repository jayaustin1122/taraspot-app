plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.androidLint)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {

    // Target declarations - add or remove as needed below. These define
    // which platforms this KMP module supports.
    // See: https://kotlinlang.org/docs/multiplatform-discover-project.html#targets
    androidLibrary {
        namespace = "com.projects.di"
        compileSdk {
            version = release(36) { minorApiLevel = 1 }
        }
        minSdk = 24

        withHostTestBuilder {
        }

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    // For iOS targets, this is also where you should
    // configure native binary output. For more information, see:
    // https://kotlinlang.org/docs/multiplatform-build-native-binaries.html#build-xcframeworks

    // A step-by-step guide on how to include this library in an XCode
    // project can be found here:
    // https://developer.android.com/kotlin/multiplatform/migrate
    val xcfName = "Shared"
    if (org.gradle.internal.os.OperatingSystem.current().isMacOsX) {


        iosX64 {
            binaries.framework {
                baseName = xcfName
                export(project(":feature:auth"))
                export(project(":feature:home"))
                export(project(":core:common"))
                export(project(":core:network"))
                export(project(":core:database"))
                export(project(":core:datastore"))
                export(project(":core:session"))
                export(project(":core:designsystem"))
                export(project(":core:navigation"))
                export(project(":core:ui"))
                export(project(":core:domain"))
                export(project(":core:data"))
            }
        }

        iosArm64 {
            binaries.framework {
                baseName = xcfName
                export(project(":feature:auth"))
                export(project(":feature:home"))
                export(project(":core:common"))
                export(project(":core:network"))
                export(project(":core:database"))
                export(project(":core:datastore"))
                export(project(":core:session"))
                export(project(":core:designsystem"))
                export(project(":core:navigation"))
                export(project(":core:ui"))
                export(project(":core:domain"))
                export(project(":core:data"))
            }
        }

        iosSimulatorArm64 {
            binaries.framework {
                baseName = xcfName
                export(project(":feature:auth"))
                export(project(":feature:home"))
                export(project(":core:common"))
                export(project(":core:network"))
                export(project(":core:database"))
                export(project(":core:datastore"))
                export(project(":core:session"))
                export(project(":core:designsystem"))
                export(project(":core:navigation"))
                export(project(":core:ui"))
                export(project(":core:domain"))
                export(project(":core:data"))
            }
        }
    }

    // Source set declarations.
    // Declaring a target automatically creates a source set with the same name. By default, the
    // Kotlin Gradle Plugin creates additional source sets that depend on each other, since it is
    // common to share sources between related targets.
    // See: https://kotlinlang.org/docs/multiplatform-hierarchy.html
    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
                api(project(":core:common"))
                api(project(":core:network"))
                api(project(":core:database"))
                api(project(":core:datastore"))
                api(project(":core:session"))
                api(project(":core:designsystem"))
                api(project(":core:navigation"))
                api(project(":core:ui"))
                api(project(":core:domain"))
                api(project(":core:data"))
                api(project(":feature:auth"))
                api(project(":feature:home"))
                api(libs.koin.core)
                api(libs.bundles.koin.compose.bundle)
            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        androidMain {
            dependencies {
                // Add Android-specific dependencies here. Note that this source set depends on
                // commonMain by default and will correctly pull the Android artifacts of any KMP
                // dependencies declared in commonMain.
            }
        }

        getByName("androidDeviceTest") {
            dependencies {
                implementation(libs.androidx.runner)
                implementation(libs.androidx.core)
                implementation(libs.androidx.testExt.junit)
            }
        }

        iosMain {
            dependencies {
                // Add iOS-specific dependencies here. This a source set created by Kotlin Gradle
                // Plugin (KGP) that each specific iOS target (e.g., iosX64) depends on as
                // part of KMP’s default source set hierarchy. Note that this source set depends
                // on common by default and will correctly pull the iOS artifacts of any
                // KMP dependencies declared in commonMain.
            }
        }
    }

}