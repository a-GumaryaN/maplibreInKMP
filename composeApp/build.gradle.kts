import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.net.URI

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)

    id("io.github.frankois944.spmForKmp") version "1.0.0-Beta05"

}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

//    listOf(
//        iosArm64(),
//        iosSimulatorArm64()
//        // and more Apple targets...
//    ).forEach {
//
//        it.compilations {
//            val main by getting {
//                // Choose the cinterop name
//                cinterops.create("nativeBridge")
//            }
//        }
//    }

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        // تعریف خروجی framework برای هر target
        iosTarget.binaries.framework {
            baseName = "composeApp" // 👈 این اسم باید با اسم ماژولت بخونه
            isStatic = true       // یا false اگه می‌خوای dynamic باشه
        }

        // تعریف cinterop
        iosTarget.compilations {
            val main by getting {
                cinterops.create("nativeBridge")
            }
        }
    }


    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            implementation("org.maplibre.compose:maplibre-compose:0.11.1")
            implementation("org.maplibre.compose:maplibre-compose-material3:0.11.1")


        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

swiftPackageConfig {
    create("nativeBridge") { // must match with cinterops.create name
        dependency {
            remotePackageVersion(
                url = URI("https://github.com/maplibre/maplibre-gl-native-distribution.git"),
                products = { add("MapLibre") },
                version = "6.17.1",
            )
        }
    }
}
android {
    namespace = "org.example.project"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.example.project"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    debugImplementation(compose.uiTooling)
}

