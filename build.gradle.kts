// PROJECT-LEVEL GRADLE - kontrollon tërë projektin

plugins {
    // Plugin për Android Application
    alias(libs.plugins.android.application) apply false

    // Plugin për Kotlin
    alias(libs.plugins.kotlin.android) apply false

    // Plugin për Jetpack Compose (UI modern)
    alias(libs.plugins.kotlin.compose) apply false

    // KSP - gjeneron kod automatikisht, nevojitet për Room Database
    id("com.google.devtools.ksp") version "2.0.21-1.0.27" apply false
}