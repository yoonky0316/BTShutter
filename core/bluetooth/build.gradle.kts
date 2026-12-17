plugins {
    alias(libs.plugins.btshutter.android.library)
    alias(libs.plugins.btshutter.hilt)
}

android {
    namespace = "com.apbley.btshutter.core.bluetooth"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.kotlinx.coroutines.android)
}
