plugins {
    java
}

dependencies {
    implementation(libs.spring.boot.starter.data.jpa)
    implementation(libs.h2)
    runtimeOnly(libs.mysql.connector)
}
