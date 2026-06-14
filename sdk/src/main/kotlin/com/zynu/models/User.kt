package com.zynu.models

import com.google.gson.annotations.SerializedName

data class User(
    val id: String,
    val username: String,
    @SerializedName("display_name") val displayName: String,
    @SerializedName("avatar_url") val avatarUrl: String,
    val bio: String,
    @SerializedName("subscriber_count") val subscriberCount: Long,
    @SerializedName("video_count") val videoCount: Int,
    @SerializedName("created_at") val createdAt: String,
)

data class AnalyticsSummary(
    @SerializedName("total_views") val totalViews: Long,
    @SerializedName("unique_viewers") val uniqueViewers: Long,
    @SerializedName("watch_time_minutes") val watchTimeMinutes: Long,
    @SerializedName("avg_view_duration") val avgViewDuration: Double,
    val likes: Long,
    val shares: Long,
    val comments: Long,
    @SerializedName("subscribers_gained") val subscribersGained: Long,
)
