plugins {
    id("com.android.application")
}

android {
    namespace = "com.dummy135.horizonplayer"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.dummy135.horizonplayer"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
