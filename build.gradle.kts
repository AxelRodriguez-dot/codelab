
// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    dependencies {
        // Kotlin 2.3.20: las librerías de Firebase (BoM 35) están compiladas con Kotlin 2.4
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.3.20")
    }
}
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.google.services) apply false
}
