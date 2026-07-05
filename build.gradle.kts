plugins {
    id("java")
    id("org.springframework.boot") apply false
    id("io.spring.dependency-management") version "1.1.4"
}

allprojects {
    group = "com.apthaja"
    version = "0.0.1-SNAPSHOT"

    repositories {
        mavenCentral()
    }

    tasks.withType<JavaCompile> {
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }
}

subprojects {
    apply(plugin = "java")

    dependencies {
        // Lombok
        compileOnly(libs.lombok)
        annotationProcessor(libs.lombok)
        
        // Testing
        testImplementation(libs.spring.boot.starter.test)
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }
}
