plugins {
    alias(libs.plugins.btshutter.android.library)
    alias(libs.plugins.btshutter.hilt)
}

android {
    namespace = "com.apbley.btshutter.data.repository"
}

dependencies {
    implementation(project(":domain:model"))
    implementation(project(":domain:repository"))
    implementation(project(":data:local"))
    implementation(project(":data:network"))
    implementation(project(":core:bluetooth"))
    implementation(libs.kotlinx.coroutines.android)
}
