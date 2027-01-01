package com.rain.core.contract

import com.rain.core.model.AppSettings
import com.rain.core.model.FeedGroup
import com.rain.core.model.LocalMediaItem
import com.rain.core.model.MediaId
import com.rain.core.model.Playlist
import com.rain.core.model.PlaylistId
import com.rain.core.model.SettingsUpdate
import com.rain.core.model.Subscription
import com.rain.core.model.DownloadTask
import com.rain.core.model.PlaybackSnapshot
import com.rain.core.result.AppResult
import kotlinx.coroutines.flow.Flow

interface LibraryGateway {
    fun observeLocalMedia(): Flow<List<LocalMediaItem>>
    fun observePlaylists(): Flow<List<Playlist>>
    fun observeSubscriptions(): Flow<List<Subscription>>
    fun observeFeedGroups(): Flow<List<FeedGroup>>

    suspend fun createPlaylist(name: String): AppResult<PlaylistId>
    suspend fun addToPlaylist(id: PlaylistId, mediaId: MediaId): AppResult<Unit>
    suspend fun removeFromPlaylist(id: PlaylistId, mediaId: MediaId): AppResult<Unit>
    suspend fun requestDeleteLocalMedia(ids: List<String>): AppResult<Unit>
}

interface SettingsGateway {
    fun observeSettings(): Flow<AppSettings>
    suspend fun updateSettings(update: SettingsUpdate): AppResult<Unit>
}

interface NotificationGateway {
    suspend fun showDownloadProgress(task: DownloadTask): AppResult<Unit>
    suspend fun showPlaybackControls(snapshot: PlaybackSnapshot): AppResult<Unit>
    suspend fun showSourceUpdate(title: String, bodyKey: String): AppResult<Unit>
}
