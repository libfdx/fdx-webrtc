pluginManagement {
    repositories {
        google {
            content {
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.google.android")
                includeGroup("com.google.testing.platform")
            }
        }
        mavenCentral { mavenContent { releasesOnly() } }
        maven("https://central.sonatype.com/repository/maven-snapshots/") {
            mavenContent { snapshotsOnly() }
        }
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            content {
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.google.android")
                includeGroup("com.google.testing.platform")
            }
        }
        mavenCentral { mavenContent { releasesOnly() } }
        maven("https://central.sonatype.com/repository/maven-snapshots/") {
            mavenContent { snapshotsOnly() }
        }
    }
}

rootProject.name = "fdx-webrtc"

include(":webrtc:core")
include(":webrtc:signaling_server")
include(":webrtc:platform:desktop_jni")
include(":webrtc:platform:android_jni")
include(":webrtc:platform:web")

include(":samples:multiplayer-webrtc:core")
include(":samples:multiplayer-webrtc:platform:desktop")
include(":samples:multiplayer-webrtc:platform:android")
include(":samples:multiplayer-webrtc:platform:web")
