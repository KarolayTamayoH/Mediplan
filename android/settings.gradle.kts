pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "MediPlan"
include(":app", ":core:domain")

if (providers.gradleProperty("withAlarmSpike").orNull == "true") {
    include(":alarm-spike")
}
