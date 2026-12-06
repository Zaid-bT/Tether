
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false //registers the KSP plugin (the tool that generates Room’s database code) without applying it yet.
}