package com.rain.core.contract

import com.rain.core.model.Bookmark
import com.rain.core.model.BrowserResourceSignal
import com.rain.core.model.BrowserTab
import com.rain.core.model.BrowserTabId
import com.rain.core.model.BrowserVisit
import com.rain.core.model.MediaCandidate
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface BrowserGateway {
    val tabs: StateFlow<List<BrowserTab>>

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

    fun observeHistory(): Flow<List<BrowserVisit>>
    fun observeBookmarks(): Flow<List<Bookmark>>
    suspend fun addBookmark(bookmark: Bookmark): AppResult<Unit>
    suspend fun updateBookmark(bookmark: Bookmark): AppResult<Unit>
    suspend fun removeBookmark(bookmarkId: String): AppResult<Unit>
    suspend fun removeHistory(visitId: String): AppResult<Unit>
    suspend fun clearHistory(): AppResult<Unit>
}

interface BrowserMediaDetector {
    suspend fun inspect(signal: BrowserResourceSignal): List<MediaCandidate>
}
