package com.zynu.utils

object AuthManager {
    private val KEY_PATTERN = Regex("^zynu_[a-zA-Z0-9]{32,}$")

    fun isValidKey(apiKey: String): Boolean = KEY_PATTERN.matches(apiKey)

    fun buildHeader(apiKey: String): Pair<String, String> =
        "Authorization" to "Bearer $apiKey"
}
