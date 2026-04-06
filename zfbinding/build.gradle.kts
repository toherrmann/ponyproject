plugins {
    // Apply the java-library plugin for API and implementation separation.
    `java-library`
    `maven-publish`
    id("com.github.ben-manes.versions") version "0.52.0"
    id("com.github.bjornvester.xjc") version "1.8.2"
}

repositories {
    mavenCentral()
}

dependencies {

    implementation(libs.jakarta.xml.api)
    implementation(libs.glassfish.jaxb)

    testRuntimeOnly(libs.junit.engine)

    // Testing
    testImplementation(libs.junit.api)
    testImplementation(libs.junit.launcher)
}

xjc {
    xjcVersion.set("4.0.2")
    xsdDir.set(file("$projectDir/src/main/schema"))
    markGenerated.set(true)
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}
// Apply a specific Java toolchain to ease working on different environments.
java {
    withSourcesJar()
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(26))
    }
}

group = "de.il.torsten"
version = "2.3.2"

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            groupId = "$group"   // oder deine eigene Group ID
            artifactId = "zfbinding"
            version = "$version"
            from(components["java"])
        }
    }
    repositories {
        maven {
            name = "local"
            url = uri("file://${System.getProperty("user.home")}/.m2/repository")
        }
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/toherrmann/ponyproject")
            credentials {
                username = System.getenv("GITHUB_USERNAME")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
}
