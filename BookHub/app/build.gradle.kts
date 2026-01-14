import com.android.utils.TraceUtils.simpleId

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)

    //Both of mentioned below is not working (old method)
    //apply plugin: 'kotlin-kapt'       //for groovy
    //id("kotlin.kapt")                 //for kotlin

    //For kapt (working perfectly fine)
    //id("org.jetbrains.kotlin.kapt")   //Seen this piece of code/line in https://youtu.be/NMnBALagTpo?si=qLmzZN7n4QPx9Epk timestamp= 0:10
    //kotlin("kapt")

    //For ksp (working perfectly fine)
    // id("com.google.devtools.ksp") version "1.9.0-1.0.13"    //https://youtu.be/WVhgUGyUnhQ?si=mAMhHKkR93qE6dnM (Phillip Leckner)
    id("com.google.devtools.ksp")
}
android {
    namespace = "com.example.bookhub"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.bookhub"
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
}

dependencies {

    // implementation("androidx.drawerlayout:drawerlayout:1.2.0")
    // implementation 'com.google.android.material:material:1.3.0-alpha03'

    // Dependency for Design Support Library for NavigationView
    //com.android.support:design:28.0.0
    //implementation("com.android.support:design:28.0.0")
    //implementation(libs.design)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // Volley Library
    implementation(libs.volley)

    // Picasso Library
    implementation(libs.picasso)

    // Room Persistence Library
    //implementation("com.google.devtools.ksp:symbol-processing-api:1.9.0-1.0.13")
    implementation(libs.androidx.room.runtime)
    //annotationProcessor(libs.androidx.room.compiler)  //annotationProcessor helps in processing the annotations (like @Database)
                                                        // When I use annotationProcessor instead of kapt of ksp, it will show error in this below line
                                                        // val checkFav = DBAsyncTask(applicationContext, bookEntity, 1).execute()
                                                        // Without kapt or ksp, the code for using room database using AsyncTask class(java class) cannot be compiled in kotlin. (https://developer.android.com/build/migrate-to-ksp)
    //kapt(libs.androidx.room.compiler) // To use Kotlin Annotation Processing Tool (kapt)
    ksp(libs.androidx.room.compiler)    // To use Kotlin Symbol Processing (ksp)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}