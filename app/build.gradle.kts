plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "it.biliardo2p.camera"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "it.biliardo2p.camera"
        minSdk = 24
        targetSdk = 37
        versionCode = 5
        versionName = "0.7.3"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            // Ottimizzazione (R8) spenta: con lei accesa l'APK release si chiudeva subito all'avvio (10/11/2026).
            // La libreria RootEncoder usa classi caricate "per nome" che l'ottimizzatore toglie o rinomina.
            optimization {
                enable = false
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    implementation("com.github.pedroSG94.RootEncoder:library:2.8.1")
}