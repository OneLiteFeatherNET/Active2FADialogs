plugins {
    id("java")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":ports"))

    implementation(libs.slf4j.api)
    implementation(libs.log4j2.core)
    implementation(libs.log4j2.slf4j.impl)

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks {
    test {
        useJUnitPlatform()
    }
}