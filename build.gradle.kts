plugins {
    kotlin("jvm") version "2.2.0"
    alias(libs.plugins.kotlin.serialization)
}

group = "com.bzgnexe.koogexperimental"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation(libs.koog.agents)
    implementation(libs.koog.tools)
    implementation(libs.koog.executor.openai.client)
    implementation(libs.koog.features.event.handler)
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}