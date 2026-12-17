plugins {
    alias(libs.plugins.btshutter.jvm.library)
}

dependencies {
    implementation(project(":domain:model"))
    implementation(libs.kotlinx.coroutines.core)
}