# RAIN Core Contracts

**Status:** R4 contract baseline; WO-03 additive Browser contract update 2027-01-02  
**Owner:** :core contract authority  
**Rule:** Pure Kotlin/JVM types only. No Android View, Context, Uri, WebView, Room entity, provider implementation or feature-package import.

## 1. Shared result and error types

```kotlin
sealed interface AppResult<out T> {
    data class Success<T>(val value: T) : AppResult<T>
    data class Failure(val error: AppError) : AppResult<Nothing>
}

data class AppError(
    val code: AppErrorCode,
    val userMessageKey: String,
    val retryable: Boolean = false
)

enum class AppErrorCode {
    INVALID_INPUT,
    UNSUPPORTED_SCHEME,
    UNSUPPORTED_CAPABILITY,
    PROVIDER_NOT_FOUND,
    CONTENT_UNAVAILABLE,
    CONTENT_RESTRICTED,
    AUTH_REQUIRED,
    NETWORK_UNAVAILABLE,
    NETWORK_FAILURE,
    STREAM_EXPIRED,
    UNSUPPORTED_FORMAT,
    STORAGE_PERMISSION_REQUIRED,
    STORAGE_UNAVAILABLE,
    INSUFFICIENT_SPACE,
    TASK_NOT_FOUND,
    INVALID_STATE,
    CANCELLED,
    INTERNAL
}
```

Do not include raw exception messages, credentials, request headers or source tokens in AppError. Detailed diagnostics remain local and are redacted before logging.

## 2. Safe identifiers and URLs

```kotlin
@JvmInline
value class BrowserTabId(val value: String)

@JvmInline
value class MediaId(val value: String)

@JvmInline
value class ProviderId(val value: String)

@JvmInline
value class DownloadId(val value: String)

@JvmInline
value class PlaylistId(val value: String)

@JvmInline
value class SafeUrl private constructor(val value: String) {
    companion object {
        fun parse(raw: String): AppResult<SafeUrl>
    }
}
```

SafeUrl accepts only validated HTTP/HTTPS URLs for network navigation and transfer. Deep-link schemes are parsed by the app router into typed commands and are not passed to the network layer.

## 3. Browser contracts

```kotlin
data class BrowserTab(
    val id: BrowserTabId,
    val url: SafeUrl?,
    val title: String,
    val isSelected: Boolean,
    val canGoBack: Boolean,
    val canGoForward: Boolean,
    val lastAccessedAt: Long
)

data class BrowserVisit(
    val id: String,
    val url: SafeUrl,
    val title: String,
    val visitedAtEpochMs: Long
)

data class Bookmark(
    val id: String,
    val url: SafeUrl,
    val title: String,
    val folderId: String?,
    val createdAtEpochMs: Long
)

data class BrowserResourceSignal(
    val tabId: BrowserTabId,
    val url: SafeUrl,
    val mimeType: String?,
    val resourceKind: BrowserResourceKind,
    val observedAtEpochMs: Long
)

enum class BrowserResourceKind { DOCUMENT, MEDIA, DOWNLOAD, OTHER }

data class MediaCandidate(
    val candidateId: String,
    val tabId: BrowserTabId,
    val sourceUrl: SafeUrl,
    val title: String?,
    val mimeType: String?,
    val sizeBytes: Long?
)

interface BrowserGateway {
    val tabs: kotlinx.coroutines.flow.StateFlow<List<BrowserTab>>
    suspend fun createTab(): AppResult<BrowserTabId>
    suspend fun open(url: SafeUrl, selectNewTab: Boolean): AppResult<BrowserTabId>
    suspend fun navigate(tabId: BrowserTabId, url: SafeUrl): AppResult<Unit>
    suspend fun goHome(tabId: BrowserTabId): AppResult<Unit>
    suspend fun goBack(tabId: BrowserTabId): AppResult<Unit>
    suspend fun goForward(tabId: BrowserTabId): AppResult<Unit>
    suspend fun reload(tabId: BrowserTabId): AppResult<Unit>
    suspend fun selectTab(tabId: BrowserTabId): AppResult<Unit>
    suspend fun closeTab(tabId: BrowserTabId): AppResult<Unit>
    suspend fun restoreRecentTabs(): AppResult<Unit>
    fun observeHistory(): kotlinx.coroutines.flow.Flow<List<BrowserVisit>>
    fun observeBookmarks(): kotlinx.coroutines.flow.Flow<List<Bookmark>>
    suspend fun addBookmark(bookmark: Bookmark): AppResult<Unit>
    suspend fun updateBookmark(bookmark: Bookmark): AppResult<Unit>
    suspend fun removeBookmark(bookmarkId: String): AppResult<Unit>
    suspend fun removeHistory(visitId: String): AppResult<Unit>
    suspend fun clearHistory(): AppResult<Unit>
}

interface BrowserMediaDetector {
    suspend fun inspect(signal: BrowserResourceSignal): List<MediaCandidate>
}
```

BrowserGateway never exposes the WebView instance or WebView cookies. UI-specific browser callbacks remain in the browser feature adapter. BrowserResourceSignal and MediaCandidate carry only URL/MIME/type/time metadata; no request headers are part of the Core contract. Live signed URLs are in-memory signals only and must be sanitized before any Room persistence.

## 4. Provider and discovery contracts

```kotlin
enum class ProviderCapability {
    RESOLVE_URL, SEARCH, CHANNEL, PLAYLIST, COMMENTS, LIVE_CHAT,
    SHORTS, MUSIC, VIDEO_STREAMS, AUDIO_STREAMS, SUBTITLES, FEED
}

data class ProviderCapabilities(val supported: Set<ProviderCapability>)

data class MediaItem(
    val id: MediaId,
    val providerId: ProviderId,
    val url: SafeUrl,
    val title: String,
    val creator: MediaCreator?,
    val durationMs: Long?,
    val thumbnailUrl: SafeUrl?,
    val isLive: Boolean
)

data class MediaPage<T>(
    val items: List<T>,
    val nextPageToken: String?,
    val hasMore: Boolean
)

data class MediaCreator(
    val id: String?,
    val name: String,
    val url: SafeUrl?
)

data class MediaCollection(
    val id: String,
    val providerId: ProviderId,
    val title: String,
    val url: SafeUrl?,
    val itemCount: Int?
)

data class MediaStream(
    val streamId: String,
    val mediaId: MediaId,
    val kind: StreamKind,
    val url: SafeUrl,
    val mimeType: String?,
    val container: String?,
    val codecs: String?,
    val bitrate: Long?,
    val width: Int?,
    val height: Int?,
    val language: String?,
    val delivery: DeliveryMethod,
    val expiresAtEpochMs: Long?
)

data class AudioTrack(
    val streamId: String,
    val language: String?,
    val codec: String?,
    val bitrate: Long?
)

data class SubtitleTrack(
    val streamId: String,
    val language: String?,
    val format: String?,
    val isAutoGenerated: Boolean
)

data class MediaFormat(
    val container: String?,
    val videoCodec: String?,
    val audioCodec: String?,
    val width: Int?,
    val height: Int?,
    val bitrate: Long?
)

enum class StreamKind { VIDEO, AUDIO, SUBTITLE }
enum class DeliveryMethod { DIRECT, HLS, DASH, SABR, UNKNOWN }

interface MediaResolver {
    suspend fun resolve(url: SafeUrl): AppResult<ResolvedMedia>
    suspend fun capabilities(providerId: ProviderId): AppResult<ProviderCapabilities>
}

interface DiscoveryRepository {
    suspend fun search(providerId: ProviderId?, query: String, pageToken: String?): AppResult<MediaPage<MediaItem>>
    suspend fun loadMedia(mediaId: MediaId): AppResult<MediaItem>
    suspend fun loadStreams(mediaId: MediaId): AppResult<List<MediaStream>>
    suspend fun browseCategory(providerId: ProviderId, categoryId: String, pageToken: String?): AppResult<MediaPage<MediaItem>>
    suspend fun loadChannel(providerId: ProviderId, sourceId: String, pageToken: String?): AppResult<MediaPage<MediaItem>>
    suspend fun loadPlaylist(providerId: ProviderId, sourceId: String, pageToken: String?): AppResult<MediaPage<MediaItem>>
    suspend fun loadFeed(groupId: String, pageToken: String?): AppResult<MediaPage<MediaItem>>
    suspend fun loadShorts(providerId: ProviderId, pageToken: String?): AppResult<MediaPage<MediaItem>>
    suspend fun loadComments(mediaId: MediaId, pageToken: String?): AppResult<MediaPage<CommentItem>>
    suspend fun loadLiveChat(mediaId: MediaId, pageToken: String?): AppResult<MediaPage<ChatItem>>
}
```

ResolvedMedia, CommentItem and ChatItem are immutable core models defined alongside these interfaces. Provider adapters must return UNSUPPORTED_CAPABILITY when a source does not support an operation. Stream URLs may be short-lived and must not be written to ordinary logs or long-lived media metadata.

```kotlin
data class ResolvedMedia(
    val providerId: ProviderId,
    val media: MediaItem,
    val streams: List<MediaStream>,
    val capabilities: ProviderCapabilities
)

data class CommentItem(
    val id: String,
    val author: String?,
    val text: String,
    val publishedAtEpochMs: Long?
)

data class ChatItem(
    val id: String,
    val author: String?,
    val text: String,
    val publishedAtEpochMs: Long?
)

data class LocalMediaItem(
    val id: String,
    val uri: String,
    val displayName: String,
    val mimeType: String?,
    val sizeBytes: Long?,
    val durationMs: Long?
)

data class Playlist(
    val id: PlaylistId,
    val name: String,
    val isRemote: Boolean,
    val providerId: ProviderId?,
    val entries: List<MediaId>
)

data class Subscription(
    val id: String,
    val providerId: ProviderId,
    val sourceId: String,
    val title: String,
    val enabled: Boolean
)

data class FeedGroup(
    val id: String,
    val name: String,
    val subscriptionIds: List<String>
)

enum class PermissionState { NOT_REQUESTED, GRANTED, DENIED, PARTIALLY_GRANTED, REVOKED }

data class AppSettings(
    val defaultSearchProvider: String,
    val backgroundPlaybackEnabled: Boolean,
    val sourceNotificationsEnabled: Boolean,
    val downloadWifiOnly: Boolean,
    val cacheRetentionHours: Int,
    val languageTag: String
)

sealed interface SettingsUpdate {
    data class SearchProvider(val providerId: String) : SettingsUpdate
    data class BackgroundPlayback(val enabled: Boolean) : SettingsUpdate
    data class SourceNotifications(val enabled: Boolean) : SettingsUpdate
    data class DownloadWifiOnly(val enabled: Boolean) : SettingsUpdate
    data class CacheRetentionHours(val hours: Int) : SettingsUpdate
    data class Language(val languageTag: String) : SettingsUpdate
}
```

## 5. Player contracts

```kotlin
data class PlaybackItem(
    val mediaId: MediaId?,
    val title: String,
    val source: PlaybackSource,
    val startPositionMs: Long = 0
)

sealed interface PlaybackSource {
    data class LocalUri(val uri: String) : PlaybackSource
    data class BrowserCandidate(val candidateId: String) : PlaybackSource
    data class ProviderStream(val streamId: String, val mediaId: MediaId) : PlaybackSource
}

data class PlaybackSnapshot(
    val state: PlaybackStatus,
    val currentItem: PlaybackItem?,
    val positionMs: Long,
    val durationMs: Long?,
    val speed: Float,
    val error: AppError?
)

enum class PlaybackStatus { IDLE, BUFFERING, READY, PLAYING, PAUSED, ENDED, ERROR }

data class PlaybackQueue(
    val items: List<PlaybackItem>,
    val currentIndex: Int
)

interface PlayerGateway {
    val playback: kotlinx.coroutines.flow.StateFlow<PlaybackSnapshot>
    val queue: kotlinx.coroutines.flow.StateFlow<PlaybackQueue>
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
```

Media3 types must not appear in :core. The player feature maps core models to Media3 internally.

## 6. Download contracts

```kotlin
enum class DownloadOrigin { BROWSER_FILE, BROWSER_MEDIA, EXTRACTOR_STREAM, SUBTITLE }

enum class DownloadStatus {
    CREATED, QUEUED, RESOLVING, DOWNLOADING, PAUSED,
    RETRY_WAIT, FINALIZING, COMPLETED, FAILED, CANCELED
}

data class DownloadRequest(
    val origin: DownloadOrigin,
    val displayName: String,
    val sourceUrl: SafeUrl?,
    val providerId: ProviderId?,
    val mediaId: MediaId?,
    val streamId: String?,
    val destinationUri: String?,
    val expectedBytes: Long?
)

data class DownloadTask(
    val id: DownloadId,
    val origin: DownloadOrigin,
    val displayName: String,
    val status: DownloadStatus,
    val bytesDownloaded: Long,
    val expectedBytes: Long?,
    val destinationUri: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val retryCount: Int = 0,
    val error: AppError?
)

interface DownloadGateway {
    val tasks: kotlinx.coroutines.flow.Flow<List<DownloadTask>>
    suspend fun enqueue(request: DownloadRequest): AppResult<DownloadId>
    suspend fun pause(id: DownloadId): AppResult<Unit>
    suspend fun resume(id: DownloadId): AppResult<Unit>
    suspend fun cancel(id: DownloadId): AppResult<Unit>
    suspend fun retry(id: DownloadId): AppResult<Unit>
    suspend fun remove(id: DownloadId): AppResult<Unit>
}
```

DownloadRequest is an in-memory command. Persisted DownloadTask does not contain raw cookies, authorization headers, tokens or unredacted sensitive URLs. If a direct URL must be retained for resume, the download feature must encrypt it in a private platform-specific store and must never expose it through :core task streams.

## 7. Library, settings and notification contracts

```kotlin
interface LibraryGateway {
    fun observeLocalMedia(): kotlinx.coroutines.flow.Flow<List<LocalMediaItem>>
    fun observePlaylists(): kotlinx.coroutines.flow.Flow<List<Playlist>>
    fun observeSubscriptions(): kotlinx.coroutines.flow.Flow<List<Subscription>>
    fun observeFeedGroups(): kotlinx.coroutines.flow.Flow<List<FeedGroup>>
    suspend fun createPlaylist(name: String): AppResult<PlaylistId>
    suspend fun addToPlaylist(id: PlaylistId, mediaId: MediaId): AppResult<Unit>
    suspend fun removeFromPlaylist(id: PlaylistId, mediaId: MediaId): AppResult<Unit>
    suspend fun requestDeleteLocalMedia(ids: List<String>): AppResult<Unit>
}

interface SettingsGateway {
    fun observeSettings(): kotlinx.coroutines.flow.Flow<AppSettings>
    suspend fun updateSettings(update: SettingsUpdate): AppResult<Unit>
}

interface NotificationGateway {
    suspend fun showDownloadProgress(task: DownloadTask): AppResult<Unit>
    suspend fun showPlaybackControls(snapshot: PlaybackSnapshot): AppResult<Unit>
    suspend fun showSourceUpdate(title: String, bodyKey: String): AppResult<Unit>
}
```

The source-update notification contract may only be called for user-opted-in sources. Android permission prompts and SAF launchers are implemented in platform adapters, not in :core.

## 8. Contract acceptance tests

- :core builds without Android SDK or feature-module imports.
- Invalid URL schemes fail SafeUrl parsing.
- Provider unsupported operations return typed errors.
- Null/partial metadata is preserved without fabricated values.
- Core event/request models contain no Cookie, Authorization, Token or Referer fields.
- DownloadTask state transitions reject invalid transitions.
- Player and download contracts expose Flow/StateFlow and no Android View/Context.
