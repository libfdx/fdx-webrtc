plugins {
    base
    alias(libs.plugins.libfdx) apply false
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.easyPublishing)
}

val checkoutSnapshot = providers.exec {
    workingDir(rootDir)
    commandLine("git", "rev-parse", "HEAD")
}.standardOutput.asText.map { "${it.trim().take(7)}-SNAPSHOT" }

easyPublishing {
    modules(
        ":webrtc:core",
        ":webrtc:signaling_server",
        ":webrtc:platform:desktop_jni",
        ":webrtc:platform:android_jni",
        ":webrtc:platform:web"
    )
    groupId.set("io.github.libfdx")
    releaseVersion.set(libs.versions.extensionRelease)
    snapshotVersion.set(providers.gradleProperty("extensionSnapshot").orElse(checkoutSnapshot))
    snapshotRepositoryUrl.set("https://central.sonatype.com/repository/maven-snapshots/")
    releaseRepositoryUrl.set("https://central.sonatype.com")
    username.set(providers.environmentVariable("CENTRAL_PORTAL_USERNAME"))
    password.set(providers.environmentVariable("CENTRAL_PORTAL_PASSWORD"))
    signingKey.set(providers.environmentVariable("SIGNING_KEY"))
    signingPassword.set(providers.environmentVariable("SIGNING_PASSWORD"))
    automaticRelease.set(
        providers.environmentVariable("CENTRAL_PUBLISHING_TYPE")
            .map { it.equals("AUTOMATIC", ignoreCase = true) }
            .orElse(false)
    )

    pomName.set("fdx-webrtc")
    pomDescription.set("WebRTC transports for libFDX on desktop, Android and web, with a standalone signaling server.")
    projectUrl.set("https://github.com/libfdx/fdx-webrtc")
    developerId.set("Xpe")
    developerName.set("Natan")
    scmUrl.set("https://github.com/libfdx/fdx-webrtc")
    scmConnection.set("scm:git:https://github.com/libfdx/fdx-webrtc.git")
    scmDeveloperConnection.set("scm:git:ssh://git@github.com/libfdx/fdx-webrtc.git")
}

tasks.check {
    dependsOn(
        ":webrtc:core:test",
        ":webrtc:signaling_server:test",
        ":webrtc:platform:desktop_jni:test",
        ":samples:multiplayer-webrtc:core:classes",
        ":samples:multiplayer-webrtc:platform:desktop:classes",
        ":samples:multiplayer-webrtc:platform:android:compileDebugJavaWithJavac",
        ":samples:multiplayer-webrtc:platform:web:classes"
    )
}

val extensionRelease = libs.versions.extensionRelease.get()

tasks.register("printExtensionVersion") {
    group = "help"
    description = "Prints the WebRTC release version from the version catalog."
    doLast {
        println(extensionRelease)
    }
}

val libfdxVersion = libs.versions.libfdx.get()
val verifyReleaseDependencies = tasks.register("verifyReleaseDependencies") {
    group = "verification"
    description = "Checks that WebRTC releases depend on a released libFDX version."
    inputs.property("libfdxVersion", libfdxVersion)
    doLast {
        check(!libfdxVersion.endsWith("-SNAPSHOT", ignoreCase = true)) {
            "Select a released libFDX version before publishing a WebRTC release. Current version is $libfdxVersion."
        }
    }
}

tasks.named("prepareRelease") { dependsOn(verifyReleaseDependencies) }
tasks.named("publishRelease") { dependsOn(verifyReleaseDependencies) }
