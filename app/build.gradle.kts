plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    // 💡 Add the Hilt plugin
    kotlin("kapt")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.trio.couroutinesample"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.trio.couroutinesample"
        minSdk = 28
        targetSdk = 36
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
        compose = true
    }
}

dependencies {

    // 💡 Add this line to enable the composable viewModel() function
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.3")

    // You likely also have this for your ViewModel class itself
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.3")

    // Hilt Core
    implementation("com.google.dagger:hilt-android:2.51.1") // Use the latest stable version
    kapt("com.google.dagger:hilt-compiler:2.51.1")

    // Hilt Navigation Compose (for injecting ViewModel into Composables)
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0") // Use the latest stable version

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}