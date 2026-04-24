plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.cafecito"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.cafecito"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // ═════════════════════════════════════════════════════════
    // Core Android Libraries
    // ═════════════════════════════════════════════════════════
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // ═════════════════════════════════════════════════════════
    // Material Design & UI
    // ═════════════════════════════════════════════════════════
    implementation("com.google.android.material:material:1.11.0")

    // ═════════════════════════════════════════════════════════
    // Networking - Retrofit & OkHttp
    // ═════════════════════════════════════════════════════════
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // ═════════════════════════════════════════════════════════
    // JSON Serialization
    // ═════════════════════════════════════════════════════════
    implementation("com.google.code.gson:gson:2.10.1")

    // ═════════════════════════════════════════════════════════
    // Coroutines
    // ═════════════════════════════════════════════════════════
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.0")

    // ═════════════════════════════════════════════════════════
    // Lifecycle
    // ═════════════════════════════════════════════════════════
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")

    // ═════════════════════════════════════════════════════════
    // Image Loading - Glide
    // ═════════════════════════════════════════════════════════
    implementation("com.github.bumptech.glide:glide:4.15.1")
    annotationProcessor("com.github.bumptech.glide:compiler:4.15.1")

    // ═════════════════════════════════════════════════════════
    // RecyclerView
    // ═════════════════════════════════════════════════════════
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // ═════════════════════════════════════════════════════════
    // Testing
    // ═════════════════════════════════════════════════════════
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
}