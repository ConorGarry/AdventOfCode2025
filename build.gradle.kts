plugins {
    kotlin("jvm") version "2.2.20"
}

group = "dev.conorgarry"
version = "1.0-SNAPSHOT"

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}