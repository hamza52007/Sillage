// Root build file. Declares plugins only; each is applied in :app.
// Versions come from gradle/libs.versions.toml.
//
// Kotlin wiring (AGP 9 built-in Kotlin): there is no kotlin-android plugin and no
// buildscript classpath. Declaring the Compose compiler plugin here pins Kotlin
// (2.4.21 via the catalog), and Gradle aligns the Kotlin Gradle plugin to it.
//
// Order follows Hilt's guidance: Android plugin first, then Hilt, then KSP.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.androidx.room) apply false
}
