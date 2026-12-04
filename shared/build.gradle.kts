import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.sqldelight)
}

sqldelight {
    databases {
        create("LaporanDatabase") {
            packageName.set("com.example.mobileappminggu1.data.local")
        }
    }
}

kotlin {
    jvm()
    
    android {
       namespace = "com.example.mobileappminggu1.shared"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
    
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
       withDeviceTestBuilder {
           sourceSetTreeName = "test"
       }.configure {
           instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
       }
    }
    
    sourceSets {
        // Source tugas Pertemuan 3 disimpan di folder pertemuannya agar mudah dibuka.
        commonMain {
            kotlin.srcDir("../Pertemuan-2/src/commonMain/kotlin")
            kotlin.srcDir("../Pertemuan-3/src/commonMain/kotlin")
            kotlin.srcDir("../Pertemuan-4/src/commonMain/kotlin")
            kotlin.srcDir("../Pertemuan-5/src/commonMain/kotlin")
            kotlin.srcDir("../Pertemuan-6/src/commonMain/kotlin")
            kotlin.srcDir("../Pertemuan-7/src/commonMain/kotlin")
            kotlin.srcDir("../Pertemuan-8/src/commonMain/kotlin")
            kotlin.srcDir("../Pertemuan-9/src/commonMain/kotlin")
        }
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
            implementation(libs.ktor.client.android)
            implementation(libs.sqldelight.android)
        }
        androidMain {
            kotlin.srcDir("../Pertemuan-7/src/androidMain/kotlin")
            kotlin.srcDir("../Pertemuan-8/src/androidMain/kotlin")
        }
        jvmMain.dependencies {
            implementation(libs.ktor.client.cio)
            implementation(libs.sqldelight.sqlite)
        }
        jvmMain {
            kotlin.srcDir("../Pertemuan-7/src/jvmMain/kotlin")
            kotlin.srcDir("../Pertemuan-8/src/jvmMain/kotlin")
            kotlin.srcDir("../Pertemuan-10/src/jvmMain/kotlin")
        }
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.navigation.compose)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.sqldelight.runtime)
            implementation(libs.sqldelight.coroutines)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.koin.test)
        }
        commonTest {
            kotlin.srcDir("../Pertemuan-6/src/commonTest/kotlin")
            kotlin.srcDir("../Pertemuan-10/src/commonTest/kotlin")
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}
