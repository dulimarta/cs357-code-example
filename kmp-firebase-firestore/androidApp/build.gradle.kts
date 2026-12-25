plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
//    alias(libs.plugins.androidBuiltInKotlin)
    alias(libs.plugins.googleServices)
//    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "edu.gvsu.cis.kmpfirebase"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "edu.gvsu.cis.kmpfirebase"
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.compose.uiToolingPreview)
    implementation(libs.androidx.activity.compose)
    implementation(projects.composeApp)
    implementation(libs.gitlive.firebase.firestore)

}