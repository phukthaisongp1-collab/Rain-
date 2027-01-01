package com.rain.core.model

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

enum class BrowserResourceKind {
    DOCUMENT,
    MEDIA,
    DOWNLOAD,
    OTHER
}

data class MediaCandidate(
    val candidateId: String,
    val tabId: BrowserTabId,
    val sourceUrl: SafeUrl,
    val title: String?,
    val mimeType: String?,
    val sizeBytes: Long?
)
