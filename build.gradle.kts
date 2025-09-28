import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("java")
    id("org.jetbrains.intellij.platform")           version "2.5.0"
    id("org.jetbrains.kotlin.jvm")                  version "2.1.20"
    id("org.jetbrains.kotlin.plugin.serialization") version "2.1.20"
}

group = "ir.farsroidx.m31"
version = "1.2.0"

intellijPlatform {

    this.buildSearchableOptions = false
    this.instrumentCode         = false
    this.projectName            = project.name

    this.publishing {
        this.token.set(System.getenv("PUBLISH_TOKEN"))
    }

    this.signing {
        this.certificateChain.set(System.getenv("CERTIFICATE_CHAIN"))
        this.privateKey.set(System.getenv("PRIVATE_KEY"))
        this.password.set(System.getenv("PRIVATE_KEY_PASSWORD"))
    }
}

tasks.jar { archiveBaseName.set("Andromeda") }

tasks {

    withType<JavaCompile> {
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }

    withType<KotlinCompile> {
        compilerOptions {
            jvmTarget.set( JvmTarget.JVM_17 )
        }
    }

    patchPluginXml {
        sinceBuild.set("233")
        untilBuild.set("251.*")
    }
}

tasks.register("export") {
    group = "build"
    description = "Builds, verifies, and signs the plugin"
    dependsOn("buildPlugin", "verifyPlugin", "signPlugin")
}

repositories {
    intellijPlatform { defaultRepositories() }
    mavenLocal()
    mavenCentral()
    google()
}

dependencies {

    intellijPlatform {

        local("D:\\IDEAs\\Android Studio\\idea")

        bundledPlugin(id = "org.jetbrains.android")

    }

    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.1.20")
    implementation("org.jetbrains.kotlin:kotlin-reflect:2.1.20")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1")
    runtimeOnly("com.jetbrains.intellij.platform:editor-ui:251.27812.54")
}