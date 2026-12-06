// Top-level build file: declares plugins once so modules can apply them without repeating versions.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    // registers the KSP plugin (the tool that generates Room's database code) without applying it yet
    alias(libs.plugins.ksp) apply false
}

plugins {
    alias(libs.plugins.android.application)   // builds an installable app
    alias(libs.plugins.kotlin.compose)        // Compose compiler support
    alias(libs.plugins.ksp)                   // runs Room's code generator
}

android {
    // Where R and BuildConfig live, and what ".MainActivity" in the manifest expands to
    namespace = "io.github.zaidbt.tether"
    // The API level the code compiles against
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        // The app's identity on the device and in stores; changing it makes a different app
        applicationId = "io.github.zaidbt.tether"
        minSdk = 26                 // oldest supported Android (8.0): notification channels always exist
        targetSdk = 37              // newest behavior rules the app is written for
        versionCode = 1             // integer that must go up with every release
        versionName = "1.0"         // version text shown to users

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            // R8 shrinks and optimizes release builds; packageScope limits it to these library packages
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        // Java language level for compiled code
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true              // turns on the Compose compiler
    }
}

dependencies {
    // The BOM pins all Compose libraries to one compatible version
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    // Room: database library, coroutine helpers, and the code generator
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
    // Tests (not part of the shipped app)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    // Debug-only tools: Compose previews and test helpers
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}