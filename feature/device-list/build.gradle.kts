plugins {
    alias(libs.plugins.btshutter.android.feature)
}

android {
    namespace = "com.apbley.btshutter.feature.devicelist"
}

dependencies {
    implementation(project(":domain:model"))
    implementation(project(":domain:usecase"))
}
