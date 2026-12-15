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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Lupu_Alexandra_Elena_ActivitateDAM2026"
include(":app")
include(":laborator2")
include(":laborator4")
include(":pregatiretest1")
include(":simularetest")
include(":simularetest2")
include(":laborator9")
include(":lab9")
include(":laborator10")
include(":pregatire_pt_test2")
include(":pregatire_pt_test_2_1")
include(":testroom")
