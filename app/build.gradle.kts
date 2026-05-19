import org.gradle.api.tasks.testing.Test

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.pz3vmp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.pz3vmp"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

afterEvaluate {
    tasks.withType<Test>().configureEach {
        useJUnit()
        if (name == "testDebugUnitTest") {
            val javaTestClasses = layout.buildDirectory.dir("intermediates/javac/debugUnitTest/classes")
            val kotlinMainClasses = layout.buildDirectory.dir("tmp/kotlin-classes/debug")
            testClassesDirs = files(javaTestClasses)
            classpath = files(javaTestClasses, kotlinMainClasses, classpath)
        }
    }
}
