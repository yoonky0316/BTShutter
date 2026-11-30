plugins {
    alias(libs.plugins.btshutter.android.library)
    alias(libs.plugins.btshutter.hilt)
}

android {
    namespace = "com.apbley.btshutter.core.bluetooth"
}

dependencies {
    // 로컬 단위 테스트 (src/test/)용
    testImplementation(libs.junit)

    // 안드로이드 기기 계측 테스트 (src/androidTest/)용
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
}
