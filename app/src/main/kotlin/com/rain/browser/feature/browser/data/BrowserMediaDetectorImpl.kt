package com.rain.browser.feature.browser.data

import com.rain.core.contract.BrowserMediaDetector
import com.rain.core.model.BrowserResourceKind
import com.rain.core.model.BrowserResourceSignal
import com.rain.core.model.MediaCandidate
import java.net.URI
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@Singleton
class BrowserMediaDetectorImpl @Inject constructor() : BrowserMediaDetector {
    private val mutableCandidates = MutableStateFlow<List<MediaCandidate>>(emptyList())
    val candidates: StateFlow<List<MediaCandidate>> = mutableCandidates.asStateFlow()

    override suspend fun inspect(signal: BrowserResourceSignal): List<MediaCandidate> {
        val mimeType = signal.mimeType
            ?.substringBefore(';')
            ?.trim()
            ?.lowercase()
        val pathMime = mimeTypeFromPath(signal.url.value)
        val extensionMime = mimeType
            ?.takeUnless { it == "application/octet-stream" }
            ?: pathMime
            ?: mimeType
        val isMedia = signal.resourceKind == BrowserResourceKind.MEDIA ||
            extensionMime?.startsWith("audio/") == true ||
            extensionMime?.startsWith("video/") == true ||
            extensionMime == "application/vnd.apple.mpegurl" ||
            extensionMime == "application/dash+xml"

        if (!isMedia) return emptyList()

        val candidate = MediaCandidate(
            candidateId = UUID.randomUUID().toString(),
            tabId = signal.tabId,
            sourceUrl = signal.url,
            title = null,
            mimeType = extensionMime,
            sizeBytes = null
        )

        mutableCandidates.update { current ->
            (current.filterNot { it.tabId == signal.tabId && it.sourceUrl == signal.url } +
                candidate).takeLast(MAX_CANDIDATES)
        }
        return listOf(candidate)
    }

    fun clearForTab(tabId: String) {
        mutableCandidates.update { current -> current.filterNot { it.tabId.value == tabId } }
    }

    fun clearAll() {
        mutableCandidates.value = emptyList()
    }

    private fun mimeTypeFromPath(rawUrl: String): String? {
        val extension = runCatching {
            URI(rawUrl).path.substringAfterLast('.', "").lowercase()
        }.getOrNull() ?: return null

        return when (extension) {
            "mp4", "m4v" -> "video/mp4"
            "webm" -> "video/webm"
            "m3u8" -> "application/vnd.apple.mpegurl"
            "mpd" -> "application/dash+xml"
            "mp3" -> "audio/mpeg"
            "m4a" -> "audio/mp4"
            "aac" -> "audio/aac"
            "ogg", "oga" -> "audio/ogg"
            "wav" -> "audio/wav"
            "flac" -> "audio/flac"
            "ts" -> "video/mp2t"
            else -> null
        }
    }

    private companion object {
        const val MAX_CANDIDATES = 50
    }
}
