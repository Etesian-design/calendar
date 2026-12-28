// The Calendar app itself: LineageOS's packages/apps/Etar with Etesian's patches, sources in work/etar. Upstream's own
// Gradle build is not used: it writes Android.bp files with a plugin of no fixed version, and it is another app's id.
plugins {
    alias(libs.plugins.android.application)
}

android {
    // The code's package, as upstream's. The app's id is Etesian's own, so it installs beside a phone's own calendar
    // and beside Etar (the ROM keeps org.lineageos.etar: it is the system's Calendar there).
    namespace = "ws.xsoh.etar"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.bompotis.etesian.calendar"
        minSdk = 33
        // as upstream's app/build.gradle.kts
        targetSdk = 37
        // Releases pass the version (-PcalendarVersion=1.2.3): versionCode 10203, so every release upgrades.
        val v = (project.findProperty("calendarVersion") as String?) ?: "0.1.0"
        versionName = v
        versionCode = v.split(".").map { it.toInt() }.let { (a, b, c) -> a * 10000 + b * 100 + c }
        // the search box's list of recent searches (res/xml/searchable.xml), as upstream's build does
        resValue("string", "search_authority", "$applicationId.CalendarRecentSuggestionsProvider")
    }

    sourceSets {
        getByName("main") {
            manifest.srcFile("../work/etar/app/src/main/AndroidManifest.xml")
            // not src_aosp: it holds what the ROM's build can't generate (view bindings, BuildConfig)
            java.setSrcDirs(listOf("../work/etar/app/src/main/java"))
            kotlin.setSrcDirs(listOf("../work/etar/app/src/main/java"))
            res.setSrcDirs(listOf("../work/etar/app/src/main/res"))
            assets.setSrcDirs(listOf("../work/etar/app/src/main/assets"))
        }
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    buildFeatures {
        buildConfig = true
        viewBinding = true
        resValues = true
    }
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    androidResources {
        generateLocaleConfig = false
    }
    testOptions {
        unitTests.isReturnDefaultValues = true
    }
    lint {
        // upstream's code as it is: its lint findings are not this build's to fail on
        abortOnError = false
        checkReleaseBuilds = false
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.concurrent.futures)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core)
    implementation(libs.androidx.lifecycle.livedata)
    implementation(libs.androidx.preference)
    implementation(libs.androidx.work.runtime)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.lib.recur)
    implementation(libs.material)
    implementation(libs.etesian.ui.toolbar)
    implementation(libs.etesian.ui.controls)
    implementation(libs.etesian.ui.widgets)
    implementation(libs.etesian.ui.theme)
    implementation(libs.etesian.ui.fastscroll)
    coreLibraryDesugaring(libs.android.tools.desugar)

    testImplementation(libs.junit)
    testImplementation(libs.json)
}
