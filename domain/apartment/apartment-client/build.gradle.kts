plugins {
    java
}

dependencies {
    implementation(project(":domain:apartment:apartment-core"))
    implementation(libs.spring.boot.starter.webflux)
}
