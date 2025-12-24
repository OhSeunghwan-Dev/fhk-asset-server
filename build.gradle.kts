import org.gradle.jvm.toolchain.JavaLanguageVersion

plugins {
    id("org.springframework.boot") version "3.5.7"
    id("io.spring.dependency-management") version "1.1.7"
    java
}

group = "com.fhk"
version = "0.0.1-SNAPSHOT"
description = "fhk-asset-server"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

dependencies {
    // Web + JSON
    implementation("org.springframework.boot:spring-boot-starter-web")

    // JPA / MariaDB
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("org.mariadb.jdbc:mariadb-java-client")

    // Redis
    implementation("org.springframework.boot:spring-boot-starter-data-redis")

    // Kafka
    implementation("org.springframework.kafka:spring-kafka")

    // Validation
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // Actuator (모니터링)
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    // Lombok
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")

    // @ConfigurationProperties 메타데이터
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

    add(
        "implementation",
        fileTree(
            mapOf(
                "dir" to rootProject.file("libs"),
                "include" to listOf("*.jar")
            )
        )
    )

    // Test
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.kafka:spring-kafka-test")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
