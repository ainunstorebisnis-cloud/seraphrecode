plugins {
    id("fabric-loom") version "1.6-SNAPSHOT"
    id("org.jetbrains.kotlin.jvm") version "1.9.23"
    id("maven-publish")
}

version = "1.0.0"
group = "com.seraphrecode"

base { archivesName.set("seraphrecode") }

repositories {
    maven("https://maven.fabricmc.net/")
    mavenCentral()
    maven("https://maven.terraformersmc.com/releases/")
}

dependencies {
    minecraft("com.mojang:minecraft:1.20.4")
    mappings("net.fabricmc:yarn:1.20.4+build.3:v2")
    modImplementation("net.fabricmc:fabric-loader:0.15.7")
    modImplementation("net.fabricmc.fabric-api:fabric-api:0.97.1+1.20.4")
    modImplementation("net.fabricmc:fabric-language-kotlin:1.10.19+kotlin.1.9.23")
    modImplementation("com.terraformersmc:modmenu:9.0.0")
}

tasks {
    processResources {
        inputs.property("version", project.version)
        filesMatching("fabric.mod.json") { expand(project.properties) }
    }
    compileKotlin { kotlinOptions.jvmTarget = "17" }
}
