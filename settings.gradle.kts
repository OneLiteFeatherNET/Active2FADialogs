rootProject.name = "Active2FADialogs"
include(
    "core",
    "ports",
    "adapters:paper",
    "adapters:persistence-hibernate",
    "adapters:logging-slf4j",
    "adapters:luckperms",
    "boot:paper-plugin",
    //"boot:cli-tools"
)

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://repo.codemc.io/repository/maven-public")
        maven("https://maven.enginehub.org/repo/")
        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://s01.oss.sonatype.org/content/repositories/snapshots/")
    }
    versionCatalogs {
        create("libs") {
            version("junit", "5.10.0")

            version("paper", "1.21.10-R0.1-SNAPSHOT")
            version("hibernate-core", "6.6.1.Final")
            version("hikaricp", "5.1.0")
            version("slf4j", "2.0.13")
            version("log4j2", "2.23.1")

            library("paper", "io.papermc.paper", "paper-api").versionRef("paper")
            library("hibernate-core", "org.hibernate.orm", "hibernate-core").versionRef("hibernate-core")
            library("hikaricp", "com.zaxxer", "HikariCP").versionRef("hikaricp")
            library("slf4j-api", "org.slf4j", "slf4j-api").versionRef("slf4j")
            library("log4j2-core", "org.apache.logging.log4j", "log4j-core").versionRef("log4j2")
            library("log4j2-slf4j-impl", "org.apache.logging.log4j", "log4j-slf4j-impl").versionRef("log4j2")

            library("junit-bom", "org.junit", "junit-bom").versionRef("junit")
            library("junit-jupiter", "org.junit.jupiter", "junit-jupiter").withoutVersion()
            library("junit-platform-launcher", "org.junit.platform", "junit-platform-launcher").withoutVersion()
        }
    }
}