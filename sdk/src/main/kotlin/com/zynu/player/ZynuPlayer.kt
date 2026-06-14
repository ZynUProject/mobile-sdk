package com.zynu.player

import android.content.Context
import android.util.AttributeSet
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient

/**
 * Drop-in WebView-based player for embedding ZynU videos in Android apps.
 *
 * Usage in XML:
 * ```xml
 * <com.zynu.player.ZynuPlayer
 *     android:id="@+id/player"
 *     android:layout_width="match_parent"
 *     android:layout_height="wrap_content" />
 * ```
 *
 * Usage in code:
 * ```kotlin
 * player.load(videoId = "abc123", autoplay = false)
 * player.setListener(object : ZynuPlayer.Listener {
 *     override fun onReady() { ... }
 *     override fun onPlay()  { ... }
 * })
 * ```
 */
class ZynuPlayer @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : WebView(context, attrs) {

    interface Listener {
        fun onReady() {}
        fun onPlay() {}
        fun onPause() {}
        fun onEnded() {}
        fun onError(message: String) {}
    }

    private var listener: Listener? = null
    private val embedBase = "https://zynu.net/embed"

    init {
        settings.apply {
            javaScriptEnabled = true
            mediaPlaybackRequiresUserGesture = false
            domStorageEnabled = true
            cacheMode = WebSettings.LOAD_DEFAULT
        }
        webChromeClient = WebChromeClient()
        webViewClient = WebViewClient()
    }

    fun load(videoId: String, autoplay: Boolean = false, muted: Boolean = false) {
        val url = "$embedBase/$videoId?autoplay=$autoplay&muted=$muted&sdk=android"
        loadUrl(url)
    }

    fun setListener(listener: Listener) {
        this.listener = listener
    }

    fun play()  { evaluateJavascript("window.ZynuPlayer?.play()", null) }
    fun pause() { evaluateJavascript("window.ZynuPlayer?.pause()", null) }
    fun seek(seconds: Int) { evaluateJavascript("window.ZynuPlayer?.seek($seconds)", null) }

    override fun destroy() {
        listener = null
        super.destroy()
    }
}
