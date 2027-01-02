package com.rain.browser.feature.browser.data

import com.rain.core.model.BrowserResourceKind
import com.rain.core.model.BrowserResourceSignal
import com.rain.core.model.BrowserTabId
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BrowserMediaDetectorImplTest {
    @Test
    fun detectsVideoResourceWithoutCapturingHeaders() = runBlocking {
        val url = (SafeUrl.parse("https://cdn.example.com/video.mp4?sig=temporary") as AppResult.Success).value
        val detector = BrowserMediaDetectorImpl()

        val result = detector.inspect(
            BrowserResourceSignal(
                tabId = BrowserTabId("tab-1"),
                url = url,
                mimeType = null,
                resourceKind = BrowserResourceKind.OTHER,
                observedAtEpochMs = 100L
            )
        )

        assertEquals(1, result.size)
        assertEquals(url, result.single().sourceUrl)
        assertEquals("video/mp4", result.single().mimeType)
        assertEquals(1, detector.candidates.value.size)
    }

    @Test
    fun ignoresNonMediaBrowserDownloads() = runBlocking {
        val url = (SafeUrl.parse("https://example.com/report.pdf") as AppResult.Success).value
        val detector = BrowserMediaDetectorImpl()

        val result = detector.inspect(
            BrowserResourceSignal(
                tabId = BrowserTabId("tab-1"),
                url = url,
                mimeType = "application/pdf",
                resourceKind = BrowserResourceKind.DOWNLOAD,
                observedAtEpochMs = 100L
            )
        )

        assertTrue(result.isEmpty())
        assertTrue(detector.candidates.value.isEmpty())
    }

    @Test
    fun ignoresOrdinaryDocumentResources() = runBlocking {
        val url = (SafeUrl.parse("https://example.com/article") as AppResult.Success).value
        val detector = BrowserMediaDetectorImpl()

        val result = detector.inspect(
            BrowserResourceSignal(
                tabId = BrowserTabId("tab-1"),
                url = url,
                mimeType = "text/html",
                resourceKind = BrowserResourceKind.DOCUMENT,
                observedAtEpochMs = 100L
            )
        )

        assertTrue(result.isEmpty())
        assertTrue(detector.candidates.value.isEmpty())
    }
}
