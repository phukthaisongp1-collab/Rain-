package com.rain.core.contract

import com.rain.core.model.ChatItem
import com.rain.core.model.CommentItem
import com.rain.core.model.MediaId
import com.rain.core.model.MediaItem
import com.rain.core.model.MediaPage
import com.rain.core.model.MediaStream
import com.rain.core.model.ProviderCapabilities
import com.rain.core.model.ProviderId
import com.rain.core.model.ResolvedMedia
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult

interface MediaResolver {
    suspend fun resolve(url: SafeUrl): AppResult<ResolvedMedia>
    suspend fun capabilities(providerId: ProviderId): AppResult<ProviderCapabilities>
}

interface DiscoveryRepository {
    suspend fun search(
        providerId: ProviderId?,
        query: String,
        pageToken: String?
    ): AppResult<MediaPage<MediaItem>>

    suspend fun loadMedia(mediaId: MediaId): AppResult<MediaItem>
    suspend fun loadStreams(mediaId: MediaId): AppResult<List<MediaStream>>

    suspend fun browseCategory(
        providerId: ProviderId,
        categoryId: String,
        pageToken: String?
    ): AppResult<MediaPage<MediaItem>>

    suspend fun loadChannel(
        providerId: ProviderId,
        sourceId: String,
        pageToken: String?
    ): AppResult<MediaPage<MediaItem>>

    suspend fun loadPlaylist(
        providerId: ProviderId,
        sourceId: String,
        pageToken: String?
    ): AppResult<MediaPage<MediaItem>>

    suspend fun loadFeed(
        groupId: String,
        pageToken: String?
    ): AppResult<MediaPage<MediaItem>>

    suspend fun loadShorts(
        providerId: ProviderId,
        pageToken: String?
    ): AppResult<MediaPage<MediaItem>>

    suspend fun loadComments(
        mediaId: MediaId,
        pageToken: String?
    ): AppResult<MediaPage<CommentItem>>

    suspend fun loadLiveChat(
        mediaId: MediaId,
        pageToken: String?
    ): AppResult<MediaPage<ChatItem>>
}
