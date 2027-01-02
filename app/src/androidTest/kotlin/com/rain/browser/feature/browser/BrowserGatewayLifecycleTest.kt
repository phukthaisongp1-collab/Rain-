package com.rain.browser.feature.browser

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rain.browser.feature.browser.data.BrowserDatabase
import com.rain.browser.feature.browser.data.BrowserMediaDetectorImpl
import com.rain.browser.feature.browser.data.RoomBrowserGateway
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.core.model.BrowserTabId
import com.rain.core.result.AppResult
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserGatewayLifecycleTest {
    @Test
    fun tabsCanBeCreatedSelectedClosedAndRestored(): Unit = runBlocking {
        val context: Context = InstrumentationRegistry.getInstrumentation().targetContext
        val databaseName = "browser-gateway-${java.util.UUID.randomUUID()}.db"
        val database = Room.databaseBuilder<BrowserDatabase>(context, databaseName)
            .setDriver(AndroidSQLiteDriver())
            .build()
        val gateway = RoomBrowserGateway(
            dao = database.browserDao(),
            controller = BrowserWebViewController(),
            mediaDetector = BrowserMediaDetectorImpl()
        )

        val first = (gateway.createTab() as AppResult.Success).value
        val second = (gateway.createTab() as AppResult.Success).value
        assertEquals(2, gateway.tabs.first { it.size == 2 }.size)

        assertTrue(gateway.selectTab(first) is AppResult.Success)
        val signedUrl = (com.rain.core.model.SafeUrl.parse(
            "https://example.com/watch?token=private-value&quality=720"
        ) as AppResult.Success).value
        assertTrue(gateway.navigate(first, signedUrl) is AppResult.Success)
        assertEquals(
            "https://example.com/watch?quality=720",
            database.browserDao().getTab(first.value)?.url
        )
        database.browserDao().updateNavigation(
            tabId = first.value,
            url = "https://example.com",
            title = "Example",
            canGoBack = true,
            canGoForward = true,
            lastAccessedAt = System.currentTimeMillis()
        )
        gateway.tabs.first { tabs ->
            tabs.any { it.id == first && it.canGoBack && it.canGoForward }
        }
        assertTrue(gateway.restoreRecentTabs() is AppResult.Success)
        val restored = gateway.tabs.first { tabs ->
            tabs.any { it.id == first && !it.canGoBack && !it.canGoForward }
        }.first { it.id == first }
        assertFalse(restored.canGoBack)
        assertFalse(restored.canGoForward)

        assertTrue(gateway.closeTab(second) is AppResult.Success)
        assertEquals(first, gateway.tabs.first { it.size == 1 }.single().id)

        val bookmark = com.rain.core.model.Bookmark(
            id = java.util.UUID.randomUUID().toString(),
            url = (com.rain.core.model.SafeUrl.parse(
                "https://example.com/bookmark?access_token=bookmark-secret&id=42"
            ) as AppResult.Success).value,
            title = "Example",
            folderId = null,
            createdAtEpochMs = System.currentTimeMillis()
        )
        assertTrue(gateway.addBookmark(bookmark) is AppResult.Success)
        assertTrue(gateway.updateBookmark(bookmark.copy(title = "Updated")) is AppResult.Success)
        val persistedBookmark = gateway.observeBookmarks().first().single()
        assertEquals("Updated", persistedBookmark.title)
        assertFalse(persistedBookmark.url.value.contains("bookmark-secret"))
        assertEquals("https://example.com/bookmark?id=42", persistedBookmark.url.value)
        assertTrue(gateway.removeBookmark(bookmark.id) is AppResult.Success)

        database.browserDao().insertHistory(
            com.rain.browser.feature.browser.data.BrowserHistoryEntity(
                visitId = "visit-1",
                url = "https://example.com",
                normalizedUrl = "https://example.com",
                title = "Example",
                visitedAt = System.currentTimeMillis()
            )
        )
        assertTrue(gateway.removeHistory("visit-1") is AppResult.Success)
        assertTrue(gateway.observeHistory().first().isEmpty())

        database.browserDao().insertHistory(
            com.rain.browser.feature.browser.data.BrowserHistoryEntity(
                visitId = "visit-2",
                url = "https://example.com/second",
                normalizedUrl = "https://example.com/second",
                title = "Second",
                visitedAt = System.currentTimeMillis()
            )
        )
        assertTrue(gateway.clearHistory() is AppResult.Success)
        assertTrue(gateway.observeHistory().first().isEmpty())

        gateway.close()
        database.close()
        context.deleteDatabase(databaseName)
    }
}
