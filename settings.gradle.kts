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


            library("junit-bom", "org.junit", "junit-bom").versionRef("junit")
            library("junit-jupiter", "org.junit.jupiter", "junit-jupiter").withoutVersion()
            library("junit-platform-launcher", "org.junit.platform", "junit-platform-launcher").withoutVersion()
        }
    }
}