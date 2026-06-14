package com.zynu

import com.zynu.models.Video
import com.zynu.models.User
import com.zynu.network.ApiService
import com.zynu.network.ApiServiceFactory
import com.zynu.utils.AuthManager

/**
 * Main entry point for the ZynU Android SDK.
 *
 * Usage:
 * ```kotlin
 * val zynu = ZynuClient.Builder()
 *     .apiKey("zynu_your_key")
 *     .build()
 *
 * val videos = zynu.videos.trending(limit = 10)
 * ```
 */
class ZynuClient private constructor(
    private val apiKey: String,
    private val baseUrl: String,
) {
    private val service: ApiService = ApiServiceFactory.create(baseUrl, apiKey)

    val videos: VideoRepository = VideoRepository(service)
    val users: UserRepository = UserRepository(service)
    val analytics: AnalyticsRepository = AnalyticsRepository(service)

    class Builder {
        private var apiKey: String = ""
        private var baseUrl: String = "https://api.zynu.net/v1"

        fun apiKey(key: String) = apply { this.apiKey = key }
        fun baseUrl(url: String) = apply { this.baseUrl = url }

        fun build(): ZynuClient {
            require(apiKey.isNotBlank()) { "API key must not be blank" }
            require(AuthManager.isValidKey(apiKey)) { "Invalid API key format" }
            return ZynuClient(apiKey, baseUrl)
        }
    }
}
