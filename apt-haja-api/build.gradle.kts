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
    implementation(project(":domain:legally-designated-area-code:area-code-core"))
    implementation(project(":domain:legally-designated-area-code:area-code-storage-mybatis"))
    
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.starter.validation)
    implementation(libs.spring.boot.starter.data.jpa)
    implementation(libs.mybatis.spring.boot.starter)
    
    runtimeOnly(libs.h2)
    runtimeOnly(libs.mysql.connector)
    
    testImplementation(libs.spring.boot.starter.test)
}
