plugins {
    alias(libs.plugins.btshutter.android.library.compose)
    alias(libs.plugins.btshutter.hilt)
}

android {
    namespace = "com.apbley.btshutter.feature.cameraremote"
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":core:designsystem"))
    implementation(project(":domain:model"))
    implementation(project(":domain:usecase"))
    implementation(libs.androidx.hilt.navigation.compose)
}
