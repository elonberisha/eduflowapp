// MODULE-LEVEL GRADLE - kontrollon vetëm app-in

// Plugins - shtojcat që aktivizojmë
plugins {
    alias(libs.plugins.android.application) // Ky është app Android
    alias(libs.plugins.kotlin.android)       // Përdor Kotlin
    alias(libs.plugins.kotlin.compose)       // Përdor Compose për UI
    id("com.google.devtools.ksp") version "2.0.21-1.0.27" // Për Room
}

android {
    namespace = "com.example.eduflow" // Identifikuesi unik i app-it
    compileSdk = 36 // SDK për kompilim (Android 15)

    defaultConfig {
        applicationId = "com.example.eduflow" // ID në Play Store
        minSdk = 24      // Minimumi Android 7.0
        targetSdk = 36   // Targetojmë Android 15
        versionCode = 1  // Numri i versionit
        versionName = "1.0" // Emri i versionit
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false // Mos e zvogëlo kodin
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        compose = true // Aktivizo Compose
    }
}

dependencies {
    // Bazë Android
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    // Jetpack Compose - UI
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Room - Databaza lokale SQLite
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    // Navigation - lëvizja mes ekraneve
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Icons - ikonat
    implementation("androidx.compose.material:material-icons-extended:1.6.1")

    // Biometric - fingerprint login
    implementation("androidx.biometric:biometric:1.1.0")

    // ViewModel - logjika e UI
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

    // Testing
    implementation("androidx.appcompat:appcompat:1.6.1")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}