package com.rain.browser.feature.browser.domain

import com.rain.core.contract.BrowserGateway
import com.rain.core.model.BrowserTab
import com.rain.core.model.BrowserTabId
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import kotlinx.coroutines.flow.StateFlow

class BrowserTabCommands(
    private val browserGateway: BrowserGateway
) {
    val tabs: StateFlow<List<BrowserTab>>
        get() = browserGateway.tabs

    suspend fun createTab(): AppResult<BrowserTabId> = browserGateway.createTab()

    suspend fun open(
        url: SafeUrl,
        selectNewTab: Boolean = true
    ): AppResult<BrowserTabId> = browserGateway.open(url, selectNewTab)

    suspend fun navigate(
        tabId: BrowserTabId,
        url: SafeUrl
    ): AppResult<Unit> = browserGateway.navigate(tabId, url)

    suspend fun goHome(tabId: BrowserTabId): AppResult<Unit> = browserGateway.goHome(tabId)
}
