# zynu-mobile-sdk

Official Android SDK for the [ZynU](https://zynu.net) video platform.

![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF)
![Min SDK](https://img.shields.io/badge/minSdk-24-green)
![license](https://img.shields.io/badge/license-MIT-blue)

## Installation

Add to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.zynu:sdk:0.1.0")
}
```

## Quick Start

```kotlin
val zynu = ZynuClient.Builder()
    .apiKey("zynu_your_api_key")
    .build()

// Fetch trending videos
val trending = zynu.videos.trendingVideos(limit = 10)

// Get current user
val me = zynu.users.getCurrentUser()
```

## Embed Video Player

```xml
<com.zynu.player.ZynuPlayer
    android:id="@+id/player"
    android:layout_width="match_parent"
    android:layout_height="200dp" />
```

```kotlin
val player = findViewById<ZynuPlayer>(R.id.player)
player.load(videoId = "abc123", autoplay = false)
```

## Requirements

- Android API 24+
- Kotlin 1.9+

## License

MIT © [ZynU](https://zynu.net)
