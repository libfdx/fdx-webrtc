plugins {
    id("java-library")
}

java {
    sourceCompatibility = JavaVersion.toVersion(25)
    targetCompatibility = JavaVersion.toVersion(25)
}

base {
    archivesName.set("sample_multiplayer_2d_webrtc_core")
}

dependencies {
    api(libs.libfdx.application)
    implementation(libs.libfdx.graphics)
    implementation(libs.libfdx.g2d)
    implementation(libs.libfdx.uiKit)
    implementation(libs.libfdx.net)
    implementation(project(":webrtc:core"))
    implementation(libs.libfdx.scenarioValidator)
    implementation(libs.libfdx.scenarioValidatorUiKit)
}
