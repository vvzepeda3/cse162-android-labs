plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.vzepeda3cse162lab7qrcode"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.vzepeda3cse162lab7qrcode"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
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
    implementation("com.journeyapps:zxing-android-embedded:4.3.0")
    implementation("com.google.mlkit:barcode-scanning:17.3.0")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    dependencies {
// Lab 7: QR code generation (ZXing)
// and decoding (Google ML Kit)
        //this one turns text into qr image
        implementation("com.journeyapps:zxing-android-embedded:4.3.0")
        //this one reads a qr code from an image /the scan button uses it. text intp qr image and then ml kit
        implementation("com.google.mlkit:barcode-scanning:17.3.0")
    }
}