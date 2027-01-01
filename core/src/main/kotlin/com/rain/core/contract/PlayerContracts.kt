package com.rain.core.contract

import com.rain.core.model.PlaybackItem
import com.rain.core.model.PlaybackQueue
import com.rain.core.model.PlaybackSnapshot
import com.rain.core.result.AppResult
import kotlinx.coroutines.flow.StateFlow

interface PlayerGateway {
    val playback: StateFlow<PlaybackSnapshot>
    val queue: StateFlow<PlaybackQueue>

    suspend fun prepare(item: PlaybackItem): AppResult<Unit>
    suspend fun play(): AppResult<Unit>
    suspend fun pause(): AppResult<Unit>
    suspend fun seekTo(positionMs: Long): AppResult<Unit>
    suspend fun setSpeed(speed: Float): AppResult<Unit>
    suspend fun enqueue(item: PlaybackItem): AppResult<Unit>
    suspend fun removeFromQueue(index: Int): AppResult<Unit>
    suspend fun moveQueueItem(from: Int, to: Int): AppResult<Unit>
    suspend fun skipNext(): AppResult<Unit>
    suspend fun skipPrevious(): AppResult<Unit>
    suspend fun release(): AppResult<Unit>
}
