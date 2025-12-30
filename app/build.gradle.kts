plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-parcelize")
}

android {
    namespace = "com.example.educourse"
    compileSdk = 36
    // KITA KUNCI DI 35

    defaultConfig {
        applicationId = "com.example.educourse"
        minSdk = 26
        targetSdk = 35 // KITA KUNCI DI 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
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
        viewBinding = true
    }
}

dependencies {
    // --- VERSI "SAFE MODE" (Tidak akan minta SDK 36) ---

    // Core & Appcompat versi stabil lama
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")

    // Material Design
    implementation("com.google.android.material:material:1.11.0")

    // Layout
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Activity KTX (PENTING: Kita pakai 1.8.0 biar ga error)
    implementation("androidx.activity:activity-ktx:1.8.0")
    implementation(libs.androidx.activity)

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}