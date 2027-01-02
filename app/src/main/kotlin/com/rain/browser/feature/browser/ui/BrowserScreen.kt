package com.rain.browser.feature.browser.ui

import android.app.Activity
import android.net.Uri
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.rain.browser.feature.browser.data.BrowserMediaDetectorImpl
import com.rain.browser.feature.browser.data.BrowserSearchSettingsRepository
import com.rain.browser.feature.browser.domain.BrowserInputResolver
import com.rain.browser.feature.browser.domain.BrowserSearchProvider
import com.rain.browser.feature.browser.engine.BrowserFileChooserIntentFactory
import com.rain.browser.feature.browser.engine.BrowserSafUriAccess
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.core.contract.BrowserGateway
import com.rain.core.model.Bookmark
import com.rain.core.model.BrowserTab
import com.rain.core.model.BrowserVisit
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import java.util.UUID
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun BrowserScreen(
    gateway: BrowserGateway,
    controller: BrowserWebViewController,
    searchSettings: BrowserSearchSettingsRepository,
    mediaDetector: BrowserMediaDetectorImpl,
    initialBrowserUrl: SafeUrl?,
    onInitialBrowserUrlConsumed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val tabs by gateway.tabs.collectAsState()
    val history by gateway.observeHistory().collectAsState(initial = emptyList())
    val bookmarks by gateway.observeBookmarks().collectAsState(initial = emptyList())
    val candidates by mediaDetector.candidates.collectAsState()
    val searchProvider by searchSettings.searchProvider.collectAsState(
        initial = BrowserSearchProvider.GOOGLE
    )
    val selectedTab = tabs.firstOrNull { it.isSelected }

    var browserRestored by remember { mutableStateOf(false) }
    var address by remember { mutableStateOf("") }
    var isEditingAddress by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var progress by remember { mutableIntStateOf(0) }
    var rendererRevision by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf<String?>(null) }
    var showTabs by remember { mutableStateOf(false) }
    var showHistory by remember { mutableStateOf(false) }
    var showBookmarks by remember { mutableStateOf(false) }
    var showCandidates by remember { mutableStateOf(false) }
    var pendingFileCallback by remember {
        mutableStateOf<ValueCallback<Array<Uri>>?>(null)
    }

    val fileChooserLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val callback = pendingFileCallback
        if (result.resultCode != Activity.RESULT_OK) {
            pendingFileCallback = null
            callback?.onReceiveValue(null)
        } else if (callback != null) {
            val selectedUris = extractSelectedUris(result.data)
            scope.launch(Dispatchers.IO) {
                val readableUris = selectedUris.mapNotNull { uri ->
                    BrowserSafUriAccess.validateReadAccess(context, uri)
                }.distinct()
                withContext(Dispatchers.Main.immediate) {
                    if (pendingFileCallback === callback) pendingFileCallback = null
                    if (readableUris.isEmpty()) {
                        message = "The selected file is no longer accessible."
                    }
                    callback.onReceiveValue(
                        readableUris.toTypedArray().takeIf { it.isNotEmpty() }
                    )
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        gateway.restoreRecentTabs()
        browserRestored = true
    }

    LaunchedEffect(initialBrowserUrl, browserRestored) {
        if (browserRestored && initialBrowserUrl != null) {
            gateway.open(initialBrowserUrl, selectNewTab = true)
            onInitialBrowserUrlConsumed()
        }
    }

    LaunchedEffect(selectedTab?.id?.value, selectedTab?.url?.value) {
        if (!isEditingAddress) address = selectedTab?.url?.value.orEmpty()
    }

    DisposableEffect(selectedTab?.id?.value) {
        val tabId = selectedTab?.id?.value
        if (tabId != null) {
            controller.setUiListener(tabId, object : BrowserWebViewController.UiListener {
                override fun onPageStarted(url: String) {
                    address = url
                    isEditingAddress = false
                    isLoading = true
                    progress = 0
                    message = null
                }

                override fun onPageFinished(
                    url: String,
                    title: String,
                    canGoBack: Boolean,
                    canGoForward: Boolean
                ) {
                    address = url
                    isEditingAddress = false
                    isLoading = false
                    progress = 100
                }

                override fun onProgressChanged(progressValue: Int) {
                    progress = progressValue
                    isLoading = progressValue < 100
                }

                override fun onNavigationBlocked(url: String) {
                    message = "RAIN blocked an unsupported or unsafe navigation."
                }

                override fun onPageError() {
                    isLoading = false
                    message = "This page could not be loaded. Check the connection and try again."
                }

                override fun onRendererGone() {
                    rendererRevision += 1
                    message = "The browser renderer stopped. RAIN is restoring this tab."
                }

                override fun onRendererRecoveryFailed() {
                    isLoading = false
                    message = "This tab could not be restored. Reload or open it in a new tab."
                }

                override fun onShowFileChooser(
                    callback: ValueCallback<Array<Uri>>,
                    params: WebChromeClient.FileChooserParams
                ): Boolean {
                    pendingFileCallback?.onReceiveValue(null)
                    pendingFileCallback = callback
                    val intent = BrowserFileChooserIntentFactory.create(
                        acceptedTypes = params.acceptTypes,
                        mode = params.mode
                    )
                    if (intent == null) {
                        pendingFileCallback = null
                        callback.onReceiveValue(null)
                        message = "This website requested an unsupported file picker mode."
                        return true
                    }
                    try {
                        fileChooserLauncher.launch(intent)
                    } catch (_: android.content.ActivityNotFoundException) {
                        pendingFileCallback = null
                        callback.onReceiveValue(null)
                        message = "No compatible document picker is available."
                    }
                    return true
                }

                override fun onDownloadRequested(
                    url: String,
                    mimeType: String?,
                    contentLength: Long
                ) {
                    message = "A download was detected, but download management is not available yet."
                }
            })
        }

        onDispose {
            if (tabId != null) controller.setUiListener(tabId, null)
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            pendingFileCallback?.onReceiveValue(null)
            pendingFileCallback = null
            controller.releaseAll()
            mediaDetector.clearAll()
        }
    }

    BackHandler(enabled = selectedTab?.canGoBack == true) {
        selectedTab?.let { tab ->
            scope.launch { gateway.goBack(tab.id) }
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = address,
                onValueChange = {
                    address = it
                    isEditingAddress = true
                    message = null
                },
                modifier = Modifier.weight(1f),
                singleLine = true,
                placeholder = { Text("Search or enter a website") },
                label = { Text("Address") }
            )
            Button(
                onClick = {
                    scope.launch {
                        when (val result = BrowserInputResolver.resolve(address, searchProvider)) {
                            is AppResult.Success -> {
                                val target = selectedTab
                                val navigation = if (target == null) {
                                    when (val created = gateway.createTab()) {
                                        is AppResult.Success -> gateway.navigate(created.value, result.value)
                                        is AppResult.Failure -> created
                                    }
                                } else {
                                    gateway.navigate(target.id, result.value)
                                }
                                if (navigation is AppResult.Failure) {
                                    message = "The address or search request could not be opened."
                                } else {
                                    isEditingAddress = false
                                    message = null
                                }
                            }
                            is AppResult.Failure -> {
                                message = "Enter a valid web address or search phrase."
                            }
                        }
                    }
                }
            ) {
                Text("Go")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                enabled = selectedTab?.canGoBack == true,
                onClick = { selectedTab?.let { tab -> scope.launch { gateway.goBack(tab.id) } } }
            ) { Text("Back") }
            TextButton(
                enabled = selectedTab?.canGoForward == true,
                onClick = { selectedTab?.let { tab -> scope.launch { gateway.goForward(tab.id) } } }
            ) { Text("Forward") }
            TextButton(
                enabled = selectedTab?.url != null,
                onClick = { selectedTab?.let { tab -> scope.launch { gateway.reload(tab.id) } } }
            ) { Text("Reload") }
            TextButton(
                enabled = selectedTab != null,
                onClick = { selectedTab?.let { tab -> scope.launch { gateway.goHome(tab.id) } } }
            ) { Text("Home") }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = { scope.launch { gateway.createTab() } }) { Text("New tab") }
            TextButton(onClick = { showTabs = true }) { Text("Tabs ${tabs.size}") }
            TextButton(onClick = { showHistory = true }) { Text("History") }
            TextButton(onClick = { showBookmarks = true }) { Text("Bookmarks") }
            TextButton(
                enabled = selectedTab?.url != null,
                onClick = {
                    selectedTab?.let { tab ->
                        tab.url?.let { url ->
                            scope.launch {
                                val result = gateway.addBookmark(
                                    Bookmark(
                                        id = UUID.randomUUID().toString(),
                                        url = url,
                                        title = tab.title.ifBlank { url.value },
                                        folderId = null,
                                        createdAtEpochMs = System.currentTimeMillis()
                                    )
                                )
                                message = if (result is AppResult.Success) {
                                    "Bookmark saved."
                                } else {
                                    "Bookmark could not be saved."
                                }
                            }
                        }
                    }
                }
            ) { Text("Add bookmark") }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                enabled = candidates.isNotEmpty(),
                onClick = { showCandidates = true }
            ) { Text("Media ${candidates.size}") }
        }

        if (isLoading) {
            LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier.fillMaxWidth()
            )
        }

        message?.let { text ->
            Text(
                text = text,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }

        if (selectedTab?.url == null) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("RAIN", style = MaterialTheme.typography.headlineLarge)
                Text(
                    "Search the web",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    "Your browsing history, bookmarks and tabs stay on this device.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else if (selectedTab != null) {
            key(selectedTab.id.value, rendererRevision) {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = {
                        controller.getOrCreate(
                            tabId = selectedTab.id.value,
                            context = context,
                            initialUrl = selectedTab.url?.value
                        )
                    },
                    onRelease = { webView ->
                        controller.onViewReleased(webView)
                    }
                )
            }
        }
    }

    if (showTabs) {
        AlertDialog(
            onDismissRequest = { showTabs = false },
            title = { Text("Open tabs") },
            text = {
                LazyColumn {
                    items(tabs, key = { it.id.value }) { tab ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(
                                onClick = {
                                    scope.launch { gateway.selectTab(tab.id) }
                                    showTabs = false
                                }
                            ) {
                                Text(tab.title.ifBlank { tab.url?.value ?: "New tab" })
                            }
                            TextButton(
                                onClick = {
                                    scope.launch { gateway.closeTab(tab.id) }
                                }
                            ) { Text("Close") }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showTabs = false }) { Text("Done") }
            }
        )
    }

    if (showHistory) {
        BrowserHistoryDialog(
            history = history,
            onDismiss = { showHistory = false },
            onClear = { scope.launch { gateway.clearHistory() } },
            onRemove = { visit -> scope.launch { gateway.removeHistory(visit.id) } },
            onOpen = { visit ->
                scope.launch {
                    navigateToSelectedTab(gateway, selectedTab, visit.url)
                    showHistory = false
                }
            }
        )
    }

    if (showBookmarks) {
        BrowserBookmarksDialog(
            bookmarks = bookmarks,
            onDismiss = { showBookmarks = false },
            onOpen = { bookmark ->
                scope.launch {
                    navigateToSelectedTab(gateway, selectedTab, bookmark.url)
                    showBookmarks = false
                }
            },
            onUpdate = { bookmark -> scope.launch { gateway.updateBookmark(bookmark) } },
            onRemove = { bookmark ->
                scope.launch { gateway.removeBookmark(bookmark.id) }
            }
        )
    }

    if (showCandidates) {
        AlertDialog(
            onDismissRequest = { showCandidates = false },
            title = { Text("Detected media") },
            text = {
                LazyColumn {
                    items(candidates, key = { it.candidateId }) { candidate ->
                        TextButton(
                            onClick = {
                                scope.launch {
                                    if (tabs.any { it.id == candidate.tabId }) {
                                        gateway.selectTab(candidate.tabId)
                                        gateway.navigate(candidate.tabId, candidate.sourceUrl)
                                    } else {
                                        gateway.open(candidate.sourceUrl, selectNewTab = true)
                                    }
                                    showCandidates = false
                                }
                            }
                        ) {
                            Text(candidate.mimeType ?: "Media candidate")
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showCandidates = false }) { Text("Done") }
            }
        )
    }
}

@Composable
private fun BrowserHistoryDialog(
    history: List<BrowserVisit>,
    onDismiss: () -> Unit,
    onClear: () -> Unit,
    onRemove: (BrowserVisit) -> Unit,
    onOpen: (BrowserVisit) -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Browser history") },
        text = {
            LazyColumn {
                items(history, key = { it.id }) { visit ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { onOpen(visit) }) {
                            Text(visit.title.ifBlank { visit.url.value })
                        }
                        TextButton(onClick = { onRemove(visit) }) { Text("Remove") }
                    }
                }
            }
        },
        confirmButton = {
            Row {
                TextButton(onClick = onClear) { Text("Clear") }
                TextButton(onClick = onDismiss) { Text("Done") }
            }
        }
    )
}

@Composable
private fun BrowserBookmarksDialog(
    bookmarks: List<Bookmark>,
    onDismiss: () -> Unit,
    onOpen: (Bookmark) -> Unit,
    onUpdate: (Bookmark) -> Unit,
    onRemove: (Bookmark) -> Unit
) {
    var editingBookmark by remember { mutableStateOf<Bookmark?>(null) }
    var editedTitle by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Bookmarks") },
        text = {
            LazyColumn {
                items(bookmarks, key = { it.id }) { bookmark ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { onOpen(bookmark) }) {
                            Text(bookmark.title.ifBlank { bookmark.url.value })
                        }
                        TextButton(
                            onClick = {
                                editingBookmark = bookmark
                                editedTitle = bookmark.title
                            }
                        ) { Text("Edit") }
                        TextButton(onClick = { onRemove(bookmark) }) { Text("Remove") }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Done") }
        }
    )

    editingBookmark?.let { bookmark ->
        AlertDialog(
            onDismissRequest = { editingBookmark = null },
            title = { Text("Edit bookmark") },
            text = {
                OutlinedTextField(
                    value = editedTitle,
                    onValueChange = { editedTitle = it },
                    singleLine = true,
                    label = { Text("Title") }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onUpdate(bookmark.copy(title = editedTitle.trim()))
                        editingBookmark = null
                    },
                    enabled = editedTitle.isNotBlank()
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { editingBookmark = null }) { Text("Cancel") }
            }
        )
    }
}

private suspend fun navigateToSelectedTab(
    gateway: BrowserGateway,
    selectedTab: BrowserTab?,
    url: SafeUrl
) {
    if (selectedTab == null) gateway.open(url, selectNewTab = true)
    else gateway.navigate(selectedTab.id, url)
}

private fun extractSelectedUris(intent: android.content.Intent?): List<Uri> {
    if (intent == null) return emptyList()
    val clipData = intent.clipData
    if (clipData != null) {
        return (0 until clipData.itemCount).mapNotNull { index ->
            clipData.getItemAt(index).uri
        }
    }
    return listOfNotNull(intent.data)
}
