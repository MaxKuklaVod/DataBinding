plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-kapt")
}

android {
    namespace = "com.example.databinding"

    // FIX: Updated from 34 to 36
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.databinding"
        minSdk = 24

        // FIX: Updated from 34 to 36 to match compileSdk
        targetSdk = 36

        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        dataBinding = true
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)

    // Библиотеки для задания
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.6.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("com.github.bumptech.glide:glide:4.16.0")
    kapt("com.github.bumptech.glide:compiler:4.16.0")

    // --- ИСПРАВЛЕННЫЕ СТРОКИ ДЛЯ ТЕСТОВ ---
    // Это для обычных unit-тестов
    testImplementation(libs.junit)
    // Это для instrumented-тестов (которые запускаются на устройстве)
    androidTestImplementation(libs.androidx.test.ext.junit) // <-- ВОТ ИСПРАВЛЕНИЕ
    androidTestImplementation(libs.androidx.espresso.core)
    // ------------------------------------
}