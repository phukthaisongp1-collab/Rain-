package com.rain.core.model

import com.rain.core.result.AppError

data class PlaybackItem(
    val mediaId: MediaId?,
    val title: String,
    val source: PlaybackSource,
    val startPositionMs: Long = 0
)

sealed interface PlaybackSource {
    data class LocalUri(val uri: String) : PlaybackSource
    data class BrowserCandidate(val candidateId: String) : PlaybackSource
    data class ProviderStream(
        val streamId: String,
        val mediaId: MediaId
    ) : PlaybackSource
}

data class PlaybackSnapshot(
    val state: PlaybackStatus,
    val currentItem: PlaybackItem?,
    val positionMs: Long,
    val durationMs: Long?,
    val speed: Float,
    val error: AppError?
)

data class PlaybackQueue(
    val items: List<PlaybackItem>,
    val currentIndex: Int
)

enum class PlaybackStatus {
    IDLE,
    BUFFERING,
    READY,
    PLAYING,
    PAUSED,
    ENDED,
    ERROR
}
