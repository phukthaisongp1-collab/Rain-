package com.rain.browser.feature.browser.ui

import android.webkit.WebView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.rain.browser.feature.browser.domain.BrowserInputResolver
import com.rain.browser.feature.browser.engine.BrowserWebViewEngine
import com.rain.core.result.AppResult

@Composable
fun BrowserScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val engine = remember { BrowserWebViewEngine() }
    var address by remember { mutableStateOf("") }
    var currentUrl by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var progress by remember { mutableIntStateOf(0) }
    var canGoBack by remember { mutableStateOf(false) }
    var canGoForward by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var webView by remember { mutableStateOf<WebView?>(null) }
    var isScreenActive by remember { mutableStateOf(true) }

    fun submitAddress() {
        when (val result = BrowserInputResolver.resolve(address)) {
            is AppResult.Success -> {
                message = null
                address = result.value.value
                webView?.let { engine.loadUrl(it, result.value.value) }
            }
            is AppResult.Failure -> message = "Enter a valid website or search query."
        }
    }

    BackHandler(enabled = canGoBack && isScreenActive) {
        webView?.let(engine::goBack)
    }

    DisposableEffect(Unit) {
        isScreenActive = true
        onDispose { isScreenActive = false }
    }

    DisposableEffect(webView) {
        val attachedView = webView
        onDispose {
            attachedView?.let(engine::destroy)
            if (webView === attachedView) webView = null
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
                onValueChange = { address = it; message = null },
                modifier = Modifier.weight(1f),
                singleLine = true,
                placeholder = { Text("Search with Google or enter URL") },
                label = { Text("Address") }
            )
            Button(onClick = ::submitAddress) { Text("Go") }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(enabled = canGoBack, onClick = { webView?.let(engine::goBack) }) {
                Text("Back")
            }
            TextButton(enabled = canGoForward, onClick = { webView?.let(engine::goForward) }) {
                Text("Forward")
            }
            TextButton(
                enabled = currentUrl != null,
                onClick = { webView?.let(engine::reload) }
            ) { Text("Reload") }
            TextButton(
                onClick = {
                    webView?.let(engine::showHome)
                    currentUrl = null
                    address = ""
                    isLoading = false
                    progress = 0
                    canGoBack = false
                    canGoForward = false
                    message = null
                }
            ) { Text("Home") }
        }

        if (isLoading) {
            androidx.compose.material3.LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier.fillMaxWidth()
            )
        }

        message?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
        }

        Box(modifier = Modifier.fillMaxSize()) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = {
                    WebView(context).also { view ->
                        webView = view
                        engine.attach(view, object : BrowserWebViewEngine.Listener {
                            override fun onPageStarted(url: String) {
                                if (!isScreenActive) return
                                currentUrl = url
                                address = url
                                isLoading = true
                            }

                            override fun onPageFinished(
                                url: String,
                                backAvailable: Boolean,
                                forwardAvailable: Boolean
                            ) {
                                if (!isScreenActive) return
                                currentUrl = url
                                address = url
                                canGoBack = backAvailable
                                canGoForward = forwardAvailable
                                isLoading = false
                                progress = 100
                            }

                            override fun onProgressChanged(newProgress: Int) {
                                if (!isScreenActive) return
                                progress = newProgress
                                isLoading = newProgress < 100
                            }

                            override fun onNavigationBlocked(url: String) {
                                if (!isScreenActive) return
                                message = "Blocked unsupported URL scheme."
                            }

                            override fun onPageError(description: String) {
                                if (!isScreenActive) return
                                message = "Page failed to load: $description"
                                isLoading = false
                            }
                        })
                    }
                },
                update = { view -> webView = view }
            )

            if (currentUrl == null) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("RAIN", style = MaterialTheme.typography.headlineLarge)
                    Text("Search the web with Google", style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(
                        value = address,
                        onValueChange = { address = it; message = null },
                        singleLine = true,
                        placeholder = { Text("What would you like to find?") },
                        label = { Text("Google Search") }
                    )
                    Button(onClick = ::submitAddress, enabled = address.isNotBlank()) {
                        Text("Search")
                    }
                }
            }
        }
    }
}
