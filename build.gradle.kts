buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Override AGP 9 built-in Kotlin default with the pinned Kotlin 2.5 toolchain.
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.5.0")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt.android) apply false
}
