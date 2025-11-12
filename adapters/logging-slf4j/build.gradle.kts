plugins {
    id("java")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":ports"))
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks {
    test {
        useJUnitPlatform()
    }
}