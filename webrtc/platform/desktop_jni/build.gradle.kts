plugins {
    `java-library`
    `maven-publish`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

base { archivesName.set("webrtc_desktop_jni") }

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "webrtc_desktop_jni"
            from(components["java"])
        }
    }
}

dependencies {
    api(project(":webrtc:core"))
    api(libs.webrtc.java)
    implementation(libs.java.websocket)
    testImplementation(project(":webrtc:signaling_server"))
    testImplementation(libs.junit)
    testRuntimeOnly(libs.junit.launcher)
    runtimeOnly(variantOf(libs.webrtc.java) { classifier("windows-x86_64") })
    runtimeOnly(variantOf(libs.webrtc.java) { classifier("linux-x86_64") })
    runtimeOnly(variantOf(libs.webrtc.java) { classifier("macos-x86_64") })
    runtimeOnly(variantOf(libs.webrtc.java) { classifier("macos-aarch64") })
}

tasks.test {
    useJUnitPlatform()
    testLogging.exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    jvmArgs("--enable-native-access=ALL-UNNAMED")
}
