// App module build file for Sillage.
// All versions come from gradle/libs.versions.toml (approved). No kotlin-android plugin:
// AGP 9 has built-in Kotlin, pinned to 2.4.21 by the kotlin-compose plugin in the root build.
//
// Plugin order: Android first, then Hilt, then KSP; Room's plugin after KSP.
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
    alias(libs.plugins.androidx.room)
}

// Optional release signing, supplied only through environment variables (CI secrets).
// Nothing secret is stored in the repository.
// - SILLAGE_KEYSTORE_FILE not set (or blank): release builds are unsigned.
// - SILLAGE_KEYSTORE_FILE set: ALL of the variables below must be set too, and the
//   keystore file must exist; otherwise the build fails with a configuration error.
val releaseKeystorePath: String? =
    providers.environmentVariable("SILLAGE_KEYSTORE_FILE").orNull?.takeIf { it.isNotBlank() }

if (releaseKeystorePath != null) {
    val requiredSigningVariables = listOf(
        "SILLAGE_KEYSTORE_PASSWORD",
        "SILLAGE_KEY_ALIAS",
        "SILLAGE_KEY_PASSWORD",
    )
    val missingSigningVariables = requiredSigningVariables.filter { name ->
        providers.environmentVariable(name).orNull.isNullOrBlank()
    }
    if (missingSigningVariables.isNotEmpty()) {
        throw GradleException(
            "Incomplete release signing configuration: SILLAGE_KEYSTORE_FILE is set, " +
                "but these environment variables are missing or blank: " +
                missingSigningVariables.joinToString(", ") +
                ". Set all of them, or unset SILLAGE_KEYSTORE_FILE to build an unsigned release.",
        )
    }
    if (!file(releaseKeystorePath).isFile) {
        throw GradleException(
            "Release signing keystore not found: SILLAGE_KEYSTORE_FILE points to " +
                "'$releaseKeystorePath', which is not an existing file.",
        )
    }
}

android {
    namespace = "com.sillage.player"

    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        applicationId = "com.sillage.player"
        minSdk {
            version = release(libs.versions.minSdk.get().toInt())
        }
        targetSdk {
            version = release(libs.versions.targetSdk.get().toInt())
        }
        versionCode = 1
        versionName = "0.1.0"
    }

    signingConfigs {
        if (releaseKeystorePath != null) {
            create("release") {
                storeFile = file(releaseKeystorePath)
                storePassword = providers.environmentVariable("SILLAGE_KEYSTORE_PASSWORD").get()
                keyAlias = providers.environmentVariable("SILLAGE_KEY_ALIAS").get()
                keyPassword = providers.environmentVariable("SILLAGE_KEY_PASSWORD").get()
            }
        }
    }

    buildTypes {
        debug {
            // Lets the debug and release APKs be installed side by side.
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release {
            // R8 code shrinking/optimization and resource shrinking (legacy DSL,
            // still supported by AGP 9.3). Custom keep rules live in app/proguard-rules.pro.
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            signingConfig = signingConfigs.findByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

// Kotlin bytecode target, kept equal to the Java target above.
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

// Room schema export. Commit app/schemas/ to version control: the JSON files are
// the baseline for testing and writing future migrations.
room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    // Compose (versions managed by the BOM)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.bundles.compose)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Core, lifecycle, navigation
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.bundles.lifecycle)
    implementation(libs.androidx.navigation.compose)

    // Dependency injection
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.hilt.lifecycle.viewmodel.compose)

    // Persistence
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.datastore.preferences)

    // Media playback (ExoPlayer, MediaSession, Kotlin helpers)
    implementation(libs.bundles.media3)

    // Artwork loading and adaptive colors
    implementation(libs.coil.compose)
    implementation(libs.androidx.palette)

    // Coroutines (guava: awaiting MediaController futures)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.guava)
}
