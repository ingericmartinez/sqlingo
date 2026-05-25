# Domain models and Room entities
-keep class com.sqlingo.domain.model.** { *; }
-keep class com.sqlingo.data.local.entity.** { *; }
-keep class com.sqlingo.data.local.practice.** { *; }

# Keep all enums in the project
-keepclassmembers enum com.sqlingo.** { *; }

# Kotlin Coroutines
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**
-keepclassmembernames class kotlinx.** {
    volatile <fields>;
}

# Kotlin metadata (needed for reflection in some cases)
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**

# Room — keep generated _Impl classes
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers @androidx.room.Entity class * { *; }

# Hilt — keep generated components and entry points
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep @dagger.hilt.android.HiltAndroidApp class * { *; }
-keep @dagger.hilt.android.AndroidEntryPoint class * { *; }
-keep class * extends dagger.hilt.android.internal.managers.ActivityComponentManager { *; }
-keepclasseswithmembers class * {
    @dagger.hilt.* <methods>;
}
-dontwarn dagger.hilt.**

# AppCompat
-keep class androidx.appcompat.** { *; }
-dontwarn androidx.appcompat.**

# Navigation Compose
-keep class androidx.navigation.** { *; }

# Jetpack Compose
-dontwarn androidx.compose.**

# Prevent stripping of classes accessed via reflection
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes SourceFile,LineNumberTable
