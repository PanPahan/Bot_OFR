plugins {
    kotlin("jvm") version "2.3.0"
}

group = "org.ofr"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.kord.core)

    implementation(libs.exposed.core)
    implementation(libs.exposed.jdbc)
    implementation(libs.sqlite)

}

kotlin {
    jvmToolchain(20)
}

tasks.test {
    useJUnitPlatform()
}