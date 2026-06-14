package com.zynu

import org.junit.Assert.*
import org.junit.Test

class ZynuClientTest {

    @Test(expected = IllegalArgumentException::class)
    fun `builder throws on blank api key`() {
        ZynuClient.Builder().build()
    }

    @Test(expected = IllegalArgumentException::class)
    fun `builder throws on invalid api key format`() {
        ZynuClient.Builder().apiKey("bad_key").build()
    }

    @Test
    fun `builder succeeds with valid api key`() {
        val client = ZynuClient.Builder()
            .apiKey("zynu_abcdefghijklmnopqrstuvwxyz123456")
            .build()
        assertNotNull(client)
        assertNotNull(client.videos)
        assertNotNull(client.users)
        assertNotNull(client.analytics)
    }
}
