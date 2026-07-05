plugins {
    java
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    implementation(project(":domain:member:member-core"))
    implementation(project(":domain:member:member-storage-jpa"))
    implementation(project(":domain:apartment:apartment-core"))
    implementation(project(":domain:apartment:apartment-storage-jpa"))
    
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.starter.thymeleaf)
    implementation(libs.spring.boot.starter.data.jpa)
    
    runtimeOnly(libs.h2)
    runtimeOnly(libs.mysql.connector)
    
    testImplementation(libs.spring.boot.starter.test)
}
