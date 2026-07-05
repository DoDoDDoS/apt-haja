plugins {
    java
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    implementation(project(":domain:apartment:apartment-core"))
    implementation(project(":domain:apartment:apartment-client"))
    implementation(project(":domain:apartment:apartment-storage-jpa"))
    implementation(project(":domain:legally-designated-area-code:area-code-core"))
    implementation(project(":domain:legally-designated-area-code:area-code-storage-mybatis"))
    
    implementation(libs.spring.boot.starter.batch)
    implementation(libs.spring.boot.starter.data.jpa)
    implementation(libs.mybatis.spring.boot.starter)
    
    runtimeOnly(libs.h2)
    runtimeOnly(libs.mysql.connector)
    
    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.spring.batch.test)
}
