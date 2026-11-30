plugins {
    alias(libs.plugins.btshutter.android.library)
    alias(libs.plugins.btshutter.hilt)
}

android {
    namespace = "com.apbley.btshutter.data.repository"
}

dependencies {
    implementation(libs.androidx.core.ktx)
}
