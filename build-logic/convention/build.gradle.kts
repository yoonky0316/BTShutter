plugins {
    `kotlin-dsl`
}

group = "com.apbley.btshutter.buildlogic"

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidLibrary") {
            id = libs.plugins.btshutter.android.library.asProvider().get().pluginId // id = "btshutter.android.library"
            implementationClass = "com.apbley.btshutter.buildlogic.AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = libs.plugins.btshutter.android.library.compose.get().pluginId // id = "btshutter.android.library.compose"
            implementationClass = "com.apbley.btshutter.buildlogic.AndroidLibraryComposeConventionPlugin"
        }
        register("jvmLibrary") {
            id = libs.plugins.btshutter.jvm.library.get().pluginId
            implementationClass = "com.apbley.btshutter.buildlogic.JvmLibraryConventionPlugin"
        }
        register("androidTest") {
            id = libs.plugins.btshutter.android.test.get().pluginId
            implementationClass = "com.apbley.btshutter.buildlogic.AndroidTestConventionPlugin"
        }
        register("hilt") {
            id = libs.plugins.btshutter.hilt.get().pluginId
            implementationClass = "com.apbley.btshutter.buildlogic.HiltConventionPlugin"
        }
        register("androidRoom") {
            id = libs.plugins.btshutter.android.room.get().pluginId
            implementationClass = "com.apbley.btshutter.buildlogic.AndroidRoomConventionPlugin"
        }
        register("androidFeature") {
            id = libs.plugins.btshutter.android.feature.get().pluginId
            implementationClass = "com.apbley.btshutter.buildlogic.AndroidFeatureConventionPlugin"
        }
    }
}
