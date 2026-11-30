package com.apbley.btshutter.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class HiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.google.devtools.ksp")

            // Android 모듈인 경우 Hilt Android 플러그인 및 런타임 적용
            pluginManager.withPlugin("com.android.base") {
                pluginManager.apply("com.google.dagger.hilt.android")
                dependencies {
                    add("implementation", libs.findLibrary("hilt.android").get())
                    add("ksp", libs.findLibrary("hilt.compiler").get())
                }
            }

            // 순수 Kotlin JVM 모듈(:domain:*, :core:common)인 경우 @Inject 어노테이션만 경량 추가
            pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
                dependencies {
                    add("implementation", libs.findLibrary("javax.inject").get())
                }
            }
        }
    }
}