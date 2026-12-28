plugins {
    alias(libs.plugins.btshutter.jvm.library)
    alias(libs.plugins.btshutter.hilt)
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)
    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
}
