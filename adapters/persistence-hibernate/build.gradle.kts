plugins {
    id("java")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":ports"))

    implementation(libs.hibernate.core)
    implementation(libs.hikaricp)

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks {
    test {
        useJUnitPlatform()
    }
}