plugins {
    id("java")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":ports"))
    implementation(project(":adapters:paper"))
    implementation(project(":adapters:persistence-hibernate"))
    implementation(project(":adapters:logging-slf4j"))
    implementation(project(":adapters:luckperms"))

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks {
    test {
        useJUnitPlatform()
    }
}