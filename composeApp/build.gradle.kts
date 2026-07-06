import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

val secretsFile = rootProject.file("secrets.properties")
val secrets = Properties()
if (secretsFile.exists()) {
    secretsFile.inputStream().use { secrets.load(it) }
}

fun getSecret(key: String, defaultValue: String = ""): String {
    return secrets.getProperty(key) ?: (project.findProperty(key) as? String) ?: System.getenv(key) ?: defaultValue
}

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}

dependencies {
    // Dependency Injection Hub (brings in all features & cores transitively)
    implementation(project(":di"))
    implementation(project(":core:navigation"))

    implementation(libs.androidx.activity.compose)
    implementation(libs.compose.material3)
    implementation(libs.compose.uiToolingPreview)
    debugImplementation(libs.compose.uiTooling)
    
    // Koin DI
    implementation(libs.koin.android)
    implementation(libs.bundles.koin.compose.bundle)

    // Serialization
    implementation(libs.kotlinx.serialization.json)

    // Silence SLF4J warnings
    implementation(libs.slf4j.nop)
}

android {
    namespace = "com.projects.taraspot"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.projects.taraspot"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"

        buildConfigField("String", "BASE_URL", "\"${getSecret("DEFAULT_BASE_URL", "https://api.taraspot.com")}\"")
        buildConfigField("String", "API_KEY", "\"${getSecret("DEFAULT_API_KEY", "")}\"")
    }

    buildFeatures {
        buildConfig = true
    }

    signingConfigs {
        create("dev") {
            val keystorePath = getSecret("DEV_KEYSTORE_PATH", "keystores/debug.keystore")
            val keystoreFile = rootProject.file(keystorePath)
            if (keystoreFile.exists()) {
                storeFile = keystoreFile
                storePassword = getSecret("DEV_KEYSTORE_PASSWORD", "android")
                keyAlias = getSecret("DEV_KEY_ALIAS", "androiddebugkey")
                keyPassword = getSecret("DEV_KEY_PASSWORD", "android")
            } else {
                val defaultKeystore = file("${System.getProperty("user.home")}/.android/debug.keystore")
                if (defaultKeystore.exists()) {
                    storeFile = defaultKeystore
                    storePassword = "android"
                    keyAlias = "androiddebugkey"
                    keyPassword = "android"
                } else {
                    storeFile = keystoreFile
                    storePassword = getSecret("DEV_KEYSTORE_PASSWORD", "android")
                    keyAlias = getSecret("DEV_KEY_ALIAS", "androiddebugkey")
                    keyPassword = getSecret("DEV_KEY_PASSWORD", "android")
                }
            }
        }
        create("staging") {
            val keystorePath = getSecret("STAGING_KEYSTORE_PATH")
            if (keystorePath.isNotEmpty()) {
                storeFile = rootProject.file(keystorePath)
                storePassword = getSecret("STAGING_KEYSTORE_PASSWORD")
                keyAlias = getSecret("STAGING_KEY_ALIAS")
                keyPassword = getSecret("STAGING_KEY_PASSWORD")
            }
        }
        create("production") {
            val keystorePath = getSecret("PROD_KEYSTORE_PATH")
            if (keystorePath.isNotEmpty()) {
                storeFile = rootProject.file(keystorePath)
                storePassword = getSecret("PROD_KEYSTORE_PASSWORD")
                keyAlias = getSecret("PROD_KEY_ALIAS")
                keyPassword = getSecret("PROD_KEY_PASSWORD")
            }
        }
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            val prodSigning = signingConfigs.findByName("production")
            if (prodSigning?.storeFile?.exists() == true) {
                signingConfig = prodSigning
            }
        }
        getByName("debug") {
            signingConfig = signingConfigs.getByName("dev")
        }
    }

    flavorDimensions.add("environment")
    productFlavors {
        create("dev") {
            dimension = "environment"
            applicationIdSuffix = ".dev"
            versionNameSuffix = "-dev"
            signingConfig = signingConfigs.getByName("dev")
            buildConfigField("String", "BASE_URL", "\"${getSecret("DEV_BASE_URL", "https://api-dev.taraspot.com")}\"")
            buildConfigField("String", "API_KEY", "\"${getSecret("DEV_API_KEY", "dev_secret")}\"")
        }
        create("staging") {
            dimension = "environment"
            applicationIdSuffix = ".staging"
            versionNameSuffix = "-staging"
            signingConfig = signingConfigs.findByName("staging")
            buildConfigField("String", "BASE_URL", "\"${getSecret("STAGING_BASE_URL", "https://api-staging.taraspot.com")}\"")
            buildConfigField("String", "API_KEY", "\"${getSecret("STAGING_API_KEY", "staging_secret")}\"")
        }
        create("production") {
            dimension = "environment"
            val prodSigning = signingConfigs.findByName("production")
            if (prodSigning?.storeFile?.exists() == true) {
                signingConfig = prodSigning
            }
            buildConfigField("String", "BASE_URL", "\"${getSecret("PROD_BASE_URL", "https://api.taraspot.com")}\"")
            buildConfigField("String", "API_KEY", "\"${getSecret("PROD_API_KEY", "prod_secret")}\"")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}