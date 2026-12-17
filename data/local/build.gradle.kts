plugins {
    alias(libs.plugins.btshutter.android.library)
    alias(libs.plugins.btshutter.hilt)
    alias(libs.plugins.btshutter.android.room)
}

android {
    namespace = "com.apbley.btshutter.data.local"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.kotlinx.coroutines.android)
}
