import java.util.Properties
import java.util.Locale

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
}

val buildConfigFile = file("build.config.properties")
val buildConfig = Properties()
if (buildConfigFile.exists()) {
    buildConfig.load(buildConfigFile.inputStream())
}

// The official and internal app configuration scripts are project-wide.
// Resolve one channel per invocation, with Local selected for IDE sync.
val requestedTasks = gradle.startParameter.taskNames.map { it.substringAfterLast(':').lowercase(Locale.ROOT) }
val googleRequested = requestedTasks.any { "google" in it && "local" !in it }
val localRequested = requestedTasks.any { "local" in it }
require(!googleRequested || !localRequested) {
    "Run Google and Local tasks in separate Gradle invocations."
}
gradle.rootProject {
    extensions.extraProperties["launcherBuildProfile"] = if (googleRequested) "google" else "local"
}

val noviMavenUsername = providers.gradleProperty("novi.maven.username").orNull
    ?: System.getenv("NOVI_APPPLAT_MAVEN_USER")
    ?: buildConfig.getProperty("novi.maven.username")
val noviMavenPassword = providers.gradleProperty("novi.maven.password").orNull
    ?: System.getenv("NOVI_APPPLAT_MAVEN_PASSWORD")
    ?: buildConfig.getProperty("novi.maven.password")

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // A verified SDK can be staged locally with the metadata from its Maven publication.
        buildConfig.getProperty("novi.maven.localRepository")?.let { directory ->
            maven(uri(file(directory))) {
                content {
                    includeModule("com.launcher.android", "com.leafmotivation.quizguessoncolor-remotecontroltv-local")
                }
            }
        }
        google()
        mavenCentral()
        maven("https://jitpack.io")
        maven("https://artifact.bytedance.com/repository/pangle/")
        maven("https://repo.itextsupport.com/android")
        if (!noviMavenUsername.isNullOrBlank() && !noviMavenPassword.isNullOrBlank()) {
            maven("https://maven.app-plat.com/repository/maven-public") {
                credentials {
                    username = noviMavenUsername
                    password = noviMavenPassword
                }
            }
        }
        maven("https://maven.pkg.github.com/remax-ci2/remax-launcher-guide") {
            content { includeModule("com.remax", "launcher-guide") }
            credentials {
                username = providers.gradleProperty("launcherGuide.maven.username").orNull
                    ?: System.getenv("LAUNCHER_GUIDE_MAVEN_USERNAME")
                    ?: buildConfig.getProperty("launcherGuide.maven.username")
                    ?: buildConfig.getProperty("github.user")
                    ?: System.getenv("GH_PACKAGES_USER")
                    ?: System.getenv("GITHUB_ACTOR")
                password = providers.gradleProperty("launcherGuide.maven.password").orNull
                    ?: System.getenv("LAUNCHER_GUIDE_MAVEN_PASSWORD")
                    ?: buildConfig.getProperty("launcherGuide.maven.password")
                    ?: buildConfig.getProperty("github.token")
                    ?: System.getenv("GH_PACKAGES_TOKEN")
                    ?: System.getenv("GITHUB_TOKEN")
            }
        }
        maven("https://repo.dgtverse.cn/repository/maven-public/")
        maven("https://dl-maven-android.mintegral.com/repository/mbridge_android_sdk_oversea")
        maven("https://android-sdk.is.com/")
        maven("https://jfrog.anythinktech.com/artifactory/overseas_sdk")
        maven("https://artifacts.applovin.com/android")
        maven("https://repo.dgtverse.cn/repository/maven-public")
        maven {
            url = uri("https://maven.pkg.github.com/toukaRemax/remax_sdk")
            credentials {
                username = buildConfig.getProperty("github.user")
                    ?: System.getenv("GH_PACKAGES_USER")
                    ?: System.getenv("GITHUB_ACTOR")
                password = buildConfig.getProperty("github.token")
                    ?: System.getenv("GH_PACKAGES_TOKEN")
                    ?: System.getenv("GITHUB_TOKEN")
            }
        }
    }
}

rootProject.name = "LCB_UniversalRemoteControl"
include(":app")
//include(":bill")
//include(":core")
include(":metrics")
