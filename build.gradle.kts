buildscript {
    val config = java.util.Properties()
    val configFile = rootProject.file("build.config.properties")
    if (configFile.isFile) configFile.inputStream().use(config::load)

    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.github.com/remax-ci2/remax-launcher-guide") {
            content { includeModule("com.remax", "launcher-guide-plugin") }
            credentials {
                username = providers.gradleProperty("launcherGuide.maven.username").orNull
                    ?: System.getenv("LAUNCHER_GUIDE_MAVEN_USERNAME")
                    ?: config.getProperty("launcherGuide.maven.username")
                    ?: config.getProperty("github.user")
                    ?: System.getenv("GH_PACKAGES_USER")
                    ?: System.getenv("GITHUB_ACTOR")
                password = providers.gradleProperty("launcherGuide.maven.password").orNull
                    ?: System.getenv("LAUNCHER_GUIDE_MAVEN_PASSWORD")
                    ?: config.getProperty("launcherGuide.maven.password")
                    ?: config.getProperty("github.token")
                    ?: System.getenv("GH_PACKAGES_TOKEN")
                    ?: System.getenv("GITHUB_TOKEN")
            }
        }
    }
    dependencies {
        classpath("com.remax:launcher-guide-plugin:0.1.1-debug01")
    }
}

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.room) apply false
    alias(libs.plugins.google.ksp) apply false
    alias(libs.plugins.google.gms.google.services) apply false
    alias(libs.plugins.google.firebase.crashlytics) apply false
}

val launcherBuildProfile: String by extra
val configFile = if (launcherBuildProfile == "google") file("scripts/official.gradle") else file("scripts/internal.gradle")
apply(from = configFile)
