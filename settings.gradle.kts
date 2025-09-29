// settings.gradle.kts (Fixed)

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }

    // --- 💡 CORRECTED PLUGIN BLOCK LOCATION ---
    plugins {
        // Add the Android application plugin, which is required
        id("com.android.application") version "8.5.1" apply false

        id("org.jetbrains.kotlin.android") version "2.0.21" apply false
        id("com.google.dagger.hilt.android") version "2.51.1" apply false
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "CouroutineSample"
include(":app")