# R8 rules for Sillage's release build (referenced from app/build.gradle.kts).
#
# Policy: this file is minimal on purpose.
#  - proguard-android-optimize.txt (the default file) already covers standard Android
#    components, and AAPT2 generates keep rules for everything declared in the manifest
#    (Application, Activity, MediaSessionService). Do not repeat them here.
#  - Libraries ship their own consumer rules. Do NOT add keeps for Media3, Room
#    (room-runtime packages the RoomDatabase constructor keep itself), Kotlin
#    coroutines, AndroidX or Compose.
#  - Sillage's own code uses no reflection, JNI or runtime serialization, so none of
#    its classes need protection.
#  - Never add -dontshrink, -dontobfuscate, -dontoptimize, or package-wide keeps such
#    as "-keep class com.sillage.** { *; }". They disable R8's benefits.
#
# Add a rule only when a release build shows a concrete failure, and keep it as
# narrow as possible, with a comment saying what needs it and why.

# Keep line numbers so release stack traces can be retraced with the build's
# mapping.txt (archive mapping.txt for every release APK).
-keepattributes SourceFile,LineNumberTable

# Hide original source file names in stack traces (pairs with the rule above).
-renamesourcefileattribute SourceFile
