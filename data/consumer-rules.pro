# Keep Room Entities and Models
-keep class com.kevinfreyap.data.source.local.entity.** { *; }
-keep class com.kevinfreyap.data.source.local.model.** { *; }

# Keep Remote DTOs (Firebase & Retrofit Response)
-keep class com.kevinfreyap.data.source.remote.firebase.** { *; }
-keep class com.kevinfreyap.data.source.remote.retrofit.response.** { *; }

# Keep Domain Models
-keep class com.kevinfreyap.domain.model.** { *; }
