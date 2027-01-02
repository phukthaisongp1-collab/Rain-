package com.rain.browser.feature.browser

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rain.browser.feature.browser.data.BrowserDatabase
import com.rain.browser.feature.browser.data.BrowserHistoryEntity
import com.rain.browser.feature.browser.data.BrowserTabEntity
import com.rain.browser.feature.browser.data.BookmarkEntity
import java.util.UUID
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserDatabasePersistenceTest {
    @Test
    fun browserTabsHistoryAndBookmarksSurviveDatabaseRecreation(): Unit = runBlocking {
        val context: Context = InstrumentationRegistry.getInstrumentation().targetContext
        val databaseName = "browser-test-${UUID.randomUUID()}.db"
        val firstDatabase = createDatabase(context, databaseName)
        val tabId = UUID.randomUUID().toString()
        val bookmarkId = UUID.randomUUID().toString()
        val visitId = UUID.randomUUID().toString()

        firstDatabase.browserDao().insertTab(
            BrowserTabEntity(
                tabId = tabId,
                url = "https://example.com",
                title = "Example",
                position = 0,
                selected = true,
                canGoBack = false,
                canGoForward = false,
                lastAccessedAt = 100L
            )
        )
        firstDatabase.browserDao().insertHistory(
            BrowserHistoryEntity(
                visitId = visitId,
                url = "https://example.com",
                normalizedUrl = "https://example.com",
                title = "Example",
                visitedAt = 100L
            )
        )
        firstDatabase.browserDao().insertBookmark(
            BookmarkEntity(
                bookmarkId = bookmarkId,
                url = "https://example.com",
                normalizedUrl = "https://example.com",
                title = "Example",
                folderId = null,
                folderKey = "",
                createdAt = 100L
            )
        )
        firstDatabase.close()

        val reopenedDatabase = createDatabase(context, databaseName)
        val restoredTab = reopenedDatabase.browserDao().getTab(tabId)
        assertNotNull(restoredTab)
        assertEquals("https://example.com", restoredTab?.url)
        assertEquals(visitId, reopenedDatabase.browserDao().observeHistory().first().single().visitId)
        assertEquals(
            bookmarkId,
            reopenedDatabase.browserDao().observeBookmarks().first().single().bookmarkId
        )

        reopenedDatabase.close()
        context.deleteDatabase(databaseName)
    }

    private fun createDatabase(context: Context, name: String): BrowserDatabase =
        Room.databaseBuilder<BrowserDatabase>(context, name)
            .setDriver(AndroidSQLiteDriver())
            .build()
}
