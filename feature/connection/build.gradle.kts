plugins {
    alias(libs.plugins.btshutter.android.feature)
}

android {
    namespace = "com.apbley.btshutter.feature.connection"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
}
