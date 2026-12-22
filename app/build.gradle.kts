
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.rpc0502.orionai"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rpc0502.orionai"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

