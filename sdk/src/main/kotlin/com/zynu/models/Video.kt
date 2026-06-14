package com.zynu.models

import com.google.gson.annotations.SerializedName

data class Video(
    val id: String,
    val title: String,
    val description: String,
    val duration: Long,
    @SerializedName("thumbnail_url") val thumbnailUrl: String,
    @SerializedName("stream_url") val streamUrl: String,
    @SerializedName("creator_id") val creatorId: String,
    val views: Long,
    val likes: Long,
    @SerializedName("created_at") val createdAt: String,
    val status: VideoStatus,
    val visibility: VideoVisibility,
)

enum class VideoStatus { PROCESSING, READY, FAILED }

enum class VideoVisibility { PUBLIC, UNLISTED, PRIVATE }

data class VideoPage(
    val data: List<Video>,
    val total: Long,
    val page: Int,
    @SerializedName("per_page") val perPage: Int,
    @SerializedName("has_more") val hasMore: Boolean,
)

data class UploadOptions(
    val title: String,
    val description: String? = null,
    val visibility: VideoVisibility = VideoVisibility.PUBLIC,
    val tags: List<String> = emptyList(),
)

data class PresignedUpload(
    @SerializedName("upload_url") val uploadUrl: String,
    val video: Video,
)
