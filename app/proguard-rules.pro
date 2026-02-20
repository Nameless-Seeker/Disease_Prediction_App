# Keep all models (request/response)
-keep class com.example.diseaseprediction.model.** { *; }

# Keep Retrofit
-keep class retrofit2.** { *; }
-keep interface retrofit2.** { *; }

# Keep OkHttp
-keep class okhttp3.** { *; }

# Keep Gson (if using Gson)
-keep class com.google.gson.** { *; }

# Keep Kotlin Serialization (if using it)
-keep class kotlinx.serialization.** { *; }
-keepclassmembers class ** {
    @kotlinx.serialization.SerialName <fields>;
}

# Keep all data classes
-keepclassmembers class ** {
    *;
}
