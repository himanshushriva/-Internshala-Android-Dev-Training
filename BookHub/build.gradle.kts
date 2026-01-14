// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.jetbrains.kotlin.android) apply false

    //id ("org.jetbrains.kotlin.kapt") version "2.0.20"     //Without this, plugin {id ("org.jetbrains.kotlin.kapt")} in gradle module app can run also.

    id("com.google.devtools.ksp") version "1.9.0-1.0.13" apply false
}