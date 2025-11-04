plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.clean.aa"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.clean.aa"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures{
        viewBinding = true
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")

    implementation ("com.melnykov:floatingactionbutton:1.3.0")

    implementation("com.google.android.gms:play-services-ads:23.3.0")

    implementation("com.facebook.android:audience-network-sdk:6.1.0")
    implementation("com.startapp:inapp-sdk:4.6.+")



    implementation("com.intuit.sdp:sdp-android:1.0.6")
    implementation("com.intuit.ssp:ssp-android:1.0.6")
    implementation("com.startapp:inapp-sdk:4.6.+")

    implementation ("com.github.mmoamenn:LuckyWheel_Android:0.3.0")

    implementation("in.codeshuffle.scratchcardlayout:ScratchCardLayout:1.0.8")
    implementation("de.hdodenhof:circleimageview:3.1.0")
    implementation("com.android.support:multidex:1.0.3")
    implementation("com.android.volley:volley:1.1.1")
    implementation("com.google.code.gson:gson:2.8.6")

    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")

    //activityLifeCycle
    implementation ("androidx.lifecycle:lifecycle-extensions:2.2.0")


    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")


}