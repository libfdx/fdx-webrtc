plugins {
    `java-library`
    `maven-publish`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

base { archivesName.set("webrtc_web") }

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "webrtc_web"
            from(components["java"])
        }
    }
}

dependencies {
    api(project(":webrtc:core"))
    compileOnly(libs.teavm.jso)
    compileOnly(libs.teavm.jso.apis)
}
