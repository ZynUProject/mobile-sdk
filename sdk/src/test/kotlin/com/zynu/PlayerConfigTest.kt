package com.zynu

import com.zynu.player.PlayerConfig
import org.junit.Assert.*
import org.junit.Test

class PlayerConfigTest {

    @Test
    fun `default config has sensible values`() {
        val config = PlayerConfig()
        assertFalse(config.autoplay)
        assertFalse(config.muted)
        assertFalse(config.loop)
        assertTrue(config.showControls)
        assertEquals(PlayerConfig.Theme.DARK, config.theme)
    }

    @Test
    fun `toQueryParams includes all fields`() {
        val params = PlayerConfig(autoplay = true, muted = true, theme = PlayerConfig.Theme.LIGHT).toQueryParams()
        assertTrue(params.contains("autoplay=true"))
        assertTrue(params.contains("muted=true"))
        assertTrue(params.contains("theme=light"))
    }
}
