plugins {
    `java-library`
    `maven-publish`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

base { archivesName.set("webrtc_core") }

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "webrtc_core"
            from(components["java"])
        }
    }
}

dependencies {
    api(libs.libfdx.collections)
    api(libs.libfdx.net)
    api(libs.libfdx.json)
    testImplementation(libs.junit)
    testRuntimeOnly(libs.junit.launcher)
}

tasks.test {
    useJUnitPlatform()
}
