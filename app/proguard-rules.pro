# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified in
# /Android/sdk/tools/proguard/proguard-android.txt

# Keep Room database classes
-keep class com.kashtakala.app.data.model.** { *; }
-keep class com.kashtakala.app.data.dao.** { *; }

# Keep Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}

# Kotlin serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
