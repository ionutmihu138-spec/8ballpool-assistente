plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.jonx.poolassistant"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.jonx.poolassistant"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
