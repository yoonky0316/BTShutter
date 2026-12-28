plugins {
    alias(libs.plugins.btshutter.jvm.library)
    alias(libs.plugins.btshutter.hilt)
}

dependencies {
    implementation(project(":domain:model"))
    implementation(project(":domain:repository"))
    implementation(libs.kotlinx.coroutines.core)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
}
