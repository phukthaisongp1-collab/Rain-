package com.rain.browser.feature.browser.data

import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.browser.feature.browser.domain.BrowserUrlSanitizer
import com.rain.browser.feature.browser.data.BrowserMediaDetectorImpl
import com.rain.core.contract.BrowserGateway
import com.rain.core.model.Bookmark
import com.rain.core.model.BrowserTab
import com.rain.core.model.BrowserTabId
import com.rain.core.model.BrowserVisit
import com.rain.core.model.BrowserResourceSignal
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppError
import com.rain.core.result.AppErrorCode
import com.rain.core.result.AppResult
import java.net.URI
import java.util.UUID
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.cancel
import kotlinx.coroutines.withContext

class RoomBrowserGateway(
    private val dao: BrowserDao,
    private val controller: BrowserWebViewController,
    private val mediaDetector: BrowserMediaDetectorImpl
) : BrowserGateway, BrowserWebViewController.Observer, AutoCloseable {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override val tabs: StateFlow<List<BrowserTab>> = dao.observeTabs()
        .map { rows -> rows.mapNotNull(::toBrowserTab) }
        .stateIn(scope, SharingStarted.Eagerly, emptyList())

    init {
        controller.setObserver(this)
    }

    override suspend fun createTab(): AppResult<BrowserTabId> = guarded {
        val currentTabs = dao.getTabs()
        val id = BrowserTabId(UUID.randomUUID().toString())
        dao.insertTab(
            BrowserTabEntity(
                tabId = id.value,
                url = null,
                title = "",
                position = (currentTabs.maxOfOrNull { it.position } ?: -1) + 1,
                selected = false,
                canGoBack = false,
                canGoForward = false,
                lastAccessedAt = System.currentTimeMillis()
            )
        )
        dao.selectTab(id.value, System.currentTimeMillis())
        AppResult.Success(id)
    }

    override suspend fun open(
        url: SafeUrl,
        selectNewTab: Boolean
    ): AppResult<BrowserTabId> = guarded {
        val targetId = if (!selectNewTab) {
            dao.getSelectedTab()?.tabId
        } else {
            null
        }

        val tabId = if (targetId != null) {
            BrowserTabId(targetId)
        } else {
            when (val created = createTab()) {
                is AppResult.Success -> created.value
                is AppResult.Failure -> return@guarded created
            }
        }

        when (val navigation = navigate(tabId, url)) {
            is AppResult.Success -> AppResult.Success(tabId)
            is AppResult.Failure -> navigation
        }
    }

    override suspend fun navigate(tabId: BrowserTabId, url: SafeUrl): AppResult<Unit> = guarded {
        if (dao.getTab(tabId.value) == null) {
            return@guarded failure(AppErrorCode.INVALID_STATE, "browser.tab.not_found")
        }
        val parsed = SafeUrl.parse(url.value)
        if (parsed !is AppResult.Success) {
            return@guarded failure(AppErrorCode.INVALID_INPUT, "browser.url.invalid")
        }
        val navigationUrl = parsed.value.value
        val persistedUrl = BrowserUrlSanitizer.forPersistence(parsed.value).value

        dao.updateStartedNavigation(
            tabId = tabId.value,
            url = persistedUrl,
            lastAccessedAt = System.currentTimeMillis()
        )
        withContext(Dispatchers.Main.immediate) {
            controller.loadUrl(tabId.value, navigationUrl)
        }
        AppResult.Success(Unit)
    }

    override suspend fun goHome(tabId: BrowserTabId): AppResult<Unit> = guarded {
        if (dao.getTab(tabId.value) == null) {
            return@guarded failure(AppErrorCode.INVALID_STATE, "browser.tab.not_found")
        }
        mediaDetector.clearForTab(tabId.value)
        dao.updateNavigation(
            tabId = tabId.value,
            url = null,
            title = "",
            canGoBack = false,
            canGoForward = false,
            lastAccessedAt = System.currentTimeMillis()
        )
        withContext(Dispatchers.Main.immediate) {
            controller.goHome(tabId.value)
        }
        AppResult.Success(Unit)
    }

    override suspend fun goBack(tabId: BrowserTabId): AppResult<Unit> = engineCommand(tabId) {
        controller.goBack(tabId.value)
    }

    override suspend fun goForward(tabId: BrowserTabId): AppResult<Unit> = engineCommand(tabId) {
        controller.goForward(tabId.value)
    }

    override suspend fun reload(tabId: BrowserTabId): AppResult<Unit> = engineCommand(tabId) {
        controller.reload(tabId.value)
    }

    override suspend fun selectTab(tabId: BrowserTabId): AppResult<Unit> = guarded {
        if (dao.getTab(tabId.value) == null) {
            return@guarded failure(AppErrorCode.INVALID_STATE, "browser.tab.not_found")
        }
        dao.selectTab(tabId.value, System.currentTimeMillis())
        AppResult.Success(Unit)
    }

    override suspend fun closeTab(tabId: BrowserTabId): AppResult<Unit> = guarded {
        val closing = dao.getTab(tabId.value)
            ?: return@guarded failure(AppErrorCode.INVALID_STATE, "browser.tab.not_found")
        dao.deleteTab(tabId.value)
        withContext(Dispatchers.Main.immediate) {
            controller.destroyTab(tabId.value)
        }
        mediaDetector.clearForTab(tabId.value)

        val remaining = dao.getTabs()
        if (remaining.isEmpty()) {
            when (val created = createTab()) {
                is AppResult.Success -> Unit
                is AppResult.Failure -> return@guarded created
            }
        } else if (closing.selected) {
            val next = remaining.maxByOrNull { it.lastAccessedAt } ?: remaining.first()
            dao.selectTab(next.tabId, System.currentTimeMillis())
        }
        AppResult.Success(Unit)
    }

    override suspend fun restoreRecentTabs(): AppResult<Unit> = guarded {
        dao.resetNavigationHistory()
        val existing = dao.getTabs()
        if (existing.isEmpty()) {
            when (val created = createTab()) {
                is AppResult.Success -> AppResult.Success(Unit)
                is AppResult.Failure -> created
            }
        } else {
            if (existing.count { it.selected } != 1) {
                val mostRecent = existing.maxByOrNull { it.lastAccessedAt } ?: existing.first()
                dao.selectTab(mostRecent.tabId, System.currentTimeMillis())
            }
            AppResult.Success(Unit)
        }
    }

    override fun observeHistory() = dao.observeHistory().map { rows ->
        rows.mapNotNull { row ->
            val url = (SafeUrl.parse(row.url) as? AppResult.Success)?.value ?: return@mapNotNull null
            BrowserVisit(
                id = row.visitId,
                url = url,
                title = row.title,
                visitedAtEpochMs = row.visitedAt
            )
        }
    }

    override fun observeBookmarks() = dao.observeBookmarks().map { rows ->
        rows.mapNotNull { row ->
            val url = (SafeUrl.parse(row.url) as? AppResult.Success)?.value ?: return@mapNotNull null
            Bookmark(
                id = row.bookmarkId,
                url = url,
                title = row.title,
                folderId = row.folderId,
                createdAtEpochMs = row.createdAt
            )
        }
    }

    override suspend fun addBookmark(bookmark: Bookmark): AppResult<Unit> = guarded {
        val parsed = SafeUrl.parse(bookmark.url.value)
        if (parsed !is AppResult.Success) {
            return@guarded failure(AppErrorCode.INVALID_INPUT, "browser.bookmark.invalid_url")
        }
        val persistedUrl = BrowserUrlSanitizer.forPersistence(parsed.value).value
        dao.insertBookmark(
            BookmarkEntity(
                bookmarkId = bookmark.id,
                url = persistedUrl,
                normalizedUrl = normalizeUrl(persistedUrl),
                title = bookmark.title.take(MAX_TITLE_LENGTH),
                folderId = bookmark.folderId,
                folderKey = bookmark.folderId.orEmpty(),
                createdAt = bookmark.createdAtEpochMs
            )
        )
        AppResult.Success(Unit)
    }

    override suspend fun updateBookmark(bookmark: Bookmark): AppResult<Unit> = guarded {
        if (dao.getBookmark(bookmark.id) == null) {
            return@guarded failure(AppErrorCode.INVALID_STATE, "browser.bookmark.not_found")
        }
        when (val result = addBookmark(bookmark)) {
            is AppResult.Success -> AppResult.Success(Unit)
            is AppResult.Failure -> result
        }
    }

    override suspend fun removeBookmark(bookmarkId: String): AppResult<Unit> = guarded {
        dao.deleteBookmark(bookmarkId)
        AppResult.Success(Unit)
    }

    override suspend fun removeHistory(visitId: String): AppResult<Unit> = guarded {
        dao.deleteHistory(visitId)
        AppResult.Success(Unit)
    }

    override suspend fun clearHistory(): AppResult<Unit> = guarded {
        dao.clearHistory()
        AppResult.Success(Unit)
    }

    override fun onPageStarted(tabId: String, url: String) {
        mediaDetector.clearForTab(tabId)
        val safeUrl = (SafeUrl.parse(url) as? AppResult.Success)?.value ?: return
        val persistedUrl = runCatching {
            BrowserUrlSanitizer.forPersistence(safeUrl).value
        }.getOrNull() ?: return
        scope.launch {
            dao.updateStartedNavigation(
                tabId = tabId,
                url = persistedUrl,
                lastAccessedAt = System.currentTimeMillis()
            )
        }
    }

    override fun onPageCommitted(
        tabId: String,
        url: String,
        title: String,
        canGoBack: Boolean,
        canGoForward: Boolean
    ) {
        val safeUrl = (SafeUrl.parse(url) as? AppResult.Success)?.value ?: return
        val persistedUrl = runCatching {
            BrowserUrlSanitizer.forPersistence(safeUrl).value
        }.getOrNull() ?: return
        scope.launch {
            val visitedAt = System.currentTimeMillis()
            dao.updateNavigation(
                tabId = tabId,
                url = persistedUrl,
                title = title.take(MAX_TITLE_LENGTH),
                canGoBack = canGoBack,
                canGoForward = canGoForward,
                lastAccessedAt = visitedAt
            )
            dao.insertHistory(
                BrowserHistoryEntity(
                    visitId = UUID.randomUUID().toString(),
                    url = persistedUrl,
                    normalizedUrl = normalizeUrl(persistedUrl),
                    title = title.take(MAX_TITLE_LENGTH),
                    visitedAt = visitedAt
                )
            )
        }
    }

    override fun onResourceSignal(signal: BrowserResourceSignal) {
        scope.launch { mediaDetector.inspect(signal) }
    }

    private suspend fun engineCommand(
        tabId: BrowserTabId,
        command: () -> Boolean
    ): AppResult<Unit> = guarded {
        if (dao.getTab(tabId.value) == null) {
            return@guarded failure(AppErrorCode.INVALID_STATE, "browser.tab.not_found")
        }
        val succeeded = withContext(Dispatchers.Main.immediate) { command() }
        if (succeeded) AppResult.Success(Unit)
        else failure(AppErrorCode.INVALID_STATE, "browser.navigation.unavailable")
    }

    override fun close() {
        scope.cancel()
    }

    private fun toBrowserTab(entity: BrowserTabEntity): BrowserTab? {
        val url = entity.url?.let { (SafeUrl.parse(it) as? AppResult.Success)?.value }
        if (entity.url != null && url == null) return null
        return BrowserTab(
            id = BrowserTabId(entity.tabId),
            url = url,
            title = entity.title,
            isSelected = entity.selected,
            canGoBack = entity.canGoBack,
            canGoForward = entity.canGoForward,
            lastAccessedAt = entity.lastAccessedAt
        )
    }

    private fun normalizeUrl(rawUrl: String): String = runCatching {
        val uri = URI(rawUrl).normalize()
        URI(
            uri.scheme?.lowercase(),
            null,
            uri.host?.lowercase(),
            uri.port,
            uri.path,
            uri.query,
            uri.fragment
        ).toASCIIString()
    }.getOrDefault(rawUrl)

    private suspend fun <T> guarded(block: suspend () -> AppResult<T>): AppResult<T> =
        try {
            block()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            failure(AppErrorCode.INTERNAL, "browser.operation.failed", retryable = true)
        }

    private fun failure(
        code: AppErrorCode,
        messageKey: String,
        retryable: Boolean = false
    ): AppResult.Failure = AppResult.Failure(AppError(code, messageKey, retryable))

    private companion object {
        const val MAX_TITLE_LENGTH = 500
    }
}
