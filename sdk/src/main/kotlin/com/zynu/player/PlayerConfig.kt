package com.zynu.player

data class PlayerConfig(
    val autoplay: Boolean = false,
    val muted: Boolean = false,
    val loop: Boolean = false,
    val showControls: Boolean = true,
    val theme: Theme = Theme.DARK,
) {
    enum class Theme { DARK, LIGHT }

    fun toQueryParams(): String = buildString {
        append("autoplay=$autoplay")
        append("&muted=$muted")
        append("&loop=$loop")
        append("&controls=$showControls")
        append("&theme=${theme.name.lowercase()}")
    }
}
