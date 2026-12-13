# Preserve line numbers and source file attributes for Firebase Crashlytics stack traces
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep Hilt and ViewModel classes
-keep class * extends androidx.lifecycle.ViewModel