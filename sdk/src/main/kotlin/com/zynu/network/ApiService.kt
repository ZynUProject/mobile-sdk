package com.zynu.network

import com.zynu.models.*
import retrofit2.http.*

interface ApiService {

    // Videos
    @GET("videos")
    suspend fun listVideos(
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 20,
        @Query("sort") sort: String = "latest",
    ): VideoPage

    @GET("videos/{id}")
    suspend fun getVideo(@Path("id") id: String): Video

    @POST("videos")
    suspend fun createVideo(@Body options: UploadOptions): PresignedUpload

    @PATCH("videos/{id}")
    suspend fun updateVideo(@Path("id") id: String, @Body options: UploadOptions): Video

    @DELETE("videos/{id}")
    suspend fun deleteVideo(@Path("id") id: String)

    @GET("videos/trending")
    suspend fun trendingVideos(@Query("limit") limit: Int = 20): List<Video>

    // Users
    @GET("users/{id}")
    suspend fun getUser(@Path("id") id: String): User

    @GET("users/me")
    suspend fun getCurrentUser(): User

    @POST("users/{id}/subscribe")
    suspend fun subscribe(@Path("id") userId: String)

    @DELETE("users/{id}/subscribe")
    suspend fun unsubscribe(@Path("id") userId: String)

    @GET("users/search")
    suspend fun searchUsers(@Query("q") query: String): List<User>

    // Analytics
    @GET("analytics/channel")
    suspend fun channelSummary(@Query("range") range: String = "30d"): AnalyticsSummary
}
