plugins {
    kotlin("jvm") version "2.2.0"
    kotlin("plugin.serialization") version "1.9.20"
    application
}

repositories {
    mavenCentral() // KMongo доступен здесь
}

dependencies {
    // HTTP + JSON
    implementation("io.ktor:ktor-client-cio:2.3.7")
    implementation("io.ktor:ktor-client-content-negotiation:2.3.7")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.7")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")

    // MongoDB — КОРРЕКТНАЯ ЗАВИСИМОСТЬ
    implementation("org.litote.kmongo:kmongo-coroutine:5.5.1")

    // Kotlin stdlib
    implementation(kotlin("stdlib"))
}

application {
    mainClass.set("MainKt")
}

kotlin {
    jvmToolchain(17)
}