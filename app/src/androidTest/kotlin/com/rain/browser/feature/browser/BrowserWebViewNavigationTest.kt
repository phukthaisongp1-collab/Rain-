package com.rain.browser.feature.browser

import android.net.Uri
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rain.browser.MainActivity
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.core.model.BrowserTabId
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.ServerSocket
import java.net.SocketException
import java.net.URI
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserWebViewNavigationTest {
    @Test
    fun webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val server = LocalBrowserTestServer()
        val scenario = ActivityScenario.launch(MainActivity::class.java)
        val activityRef = AtomicReference<MainActivity>()
        val controllerRef = AtomicReference<BrowserWebViewController>()
        val tabIdRef = AtomicReference<BrowserTabId>()
        val expectedPath = AtomicReference("")
        val pageFinished = AtomicReference(CountDownLatch(1))

        fun expect(path: String) {
            expectedPath.set(path)
            pageFinished.set(CountDownLatch(1))
        }

        fun awaitExpectedPage() {
            assertTrue(
                "WebView did not finish loading ${expectedPath.get()}",
                pageFinished.get().await(20, TimeUnit.SECONDS)
            )
        }

        try {
            scenario.onActivity { activity -> activityRef.set(activity) }
            val activity = requireNotNull(activityRef.get())
            val gateway = activity.browserGateway
            runBlocking {
                withTimeout(15_000) {
                    gateway.tabs.first { tabs ->
                        tabs.isNotEmpty() && tabs.any { it.isSelected }
                    }
                }
            }
            val tabId = runBlocking {
                (gateway.createTab() as AppResult.Success).value
            }
            tabIdRef.set(tabId)
            runBlocking {
                withTimeout(15_000) {
                    gateway.tabs.first { tabs ->
                        tabs.any { it.id == tabId && it.isSelected }
                    }
                }
            }
            instrumentation.waitForIdleSync()

            val controller = activity.browserWebViewController
            controllerRef.set(controller)
            instrumentation.runOnMainSync {
                controller.setUiListener(tabId.value, object : BrowserWebViewController.UiListener {
                    override fun onPageStarted(url: String) = Unit

                    override fun onPageFinished(
                        url: String,
                        title: String,
                        canGoBack: Boolean,
                        canGoForward: Boolean
                    ) {
                        if (runCatching { URI(url).path }.getOrNull() == expectedPath.get()) {
                            pageFinished.get().countDown()
                        }
                    }

                    override fun onProgressChanged(progress: Int) = Unit
                    override fun onNavigationBlocked(url: String) = Unit
                    override fun onPageError() = Unit
                    override fun onRendererGone() = Unit
                    override fun onRendererRecoveryFailed() = Unit

                    override fun onShowFileChooser(
                        callback: ValueCallback<Array<Uri>>,
                        params: WebChromeClient.FileChooserParams
                    ): Boolean {
                        callback.onReceiveValue(null)
                        return true
                    }

                    override fun onDownloadRequested(
                        url: String,
                        mimeType: String?,
                        contentLength: Long
                    ) = Unit
                })
            }

            val firstUrl = server.url("/page-one")
            val redirectUrl = server.url("/redirect")

            expect("/page-one")
            runBlocking {
                val safeUrl = (SafeUrl.parse(firstUrl) as AppResult.Success).value
                gateway.navigate(tabId, safeUrl)
            }
            awaitExpectedPage()

            expect("/page-two")
            controller.loadUrl(tabId.value, redirectUrl)
            awaitExpectedPage()

            expect("/page-one")
            instrumentation.runOnMainSync {
                assertTrue(controller.goBack(tabId.value))
            }
            awaitExpectedPage()

            expect("/page-two")
            instrumentation.runOnMainSync {
                assertTrue(controller.goForward(tabId.value))
            }
            awaitExpectedPage()

            expect("/page-two")
            instrumentation.runOnMainSync {
                assertTrue(controller.reload(tabId.value))
            }
            awaitExpectedPage()

            // Request recovery, then let Compose dispose the old AndroidView by
            // switching tabs. Returning to the original tab must create and own
            // the replacement WebView through BrowserScreen's normal factory.
            instrumentation.runOnMainSync {
                controller.recover(tabId.value, firstUrl)
            }
            val temporaryTabId = runBlocking {
                (gateway.createTab() as AppResult.Success).value
            }
            instrumentation.waitForIdleSync()
            runBlocking {
                val selected = gateway.selectTab(tabId)
                assertTrue("Original tab could not be reselected", selected is AppResult.Success)
            }
            instrumentation.waitForIdleSync()

            val restoredPath = AtomicReference<String?>()
            val restored = CountDownLatch(1)
            instrumentation.runOnMainSync {
                val restoredView = controller.getOrCreate(tabId.value, activity, null)
                restoredView.evaluateJavascript("window.location.pathname") { value ->
                    restoredPath.set(value)
                    restored.countDown()
                }
            }
            assertTrue("Replacement WebView did not become ready", restored.await(20, TimeUnit.SECONDS))
            assertTrue(
                "Replacement WebView did not restore the expected page: ${restoredPath.get()}",
                restoredPath.get() == "\"/page-one\""
            )
            runBlocking { gateway.closeTab(temporaryTabId) }
        } finally {
            val controller = controllerRef.get()
            val tabId = tabIdRef.get()
            if (controller != null && tabId != null) {
                instrumentation.runOnMainSync {
                    controller.setUiListener(tabId.value, null)
                    controller.destroyTab(tabId.value)
                }
            }
            scenario.close()
            server.close()
        }
    }
}

private class LocalBrowserTestServer : AutoCloseable {
    private val server = ServerSocket(0, 8, java.net.InetAddress.getByName("127.0.0.1"))
    @Volatile private var running = true
    private val acceptThread = Thread {
        while (running) {
            try {
                val socket = server.accept()
                Thread { respond(socket) }.apply {
                    isDaemon = true
                    start()
                }
            } catch (error: SocketException) {
                if (running) throw error
            }
        }
    }.apply {
        isDaemon = true
        start()
    }

    fun url(path: String): String = "http://127.0.0.1:${server.localPort}$path"

    private fun respond(socket: java.net.Socket) {
        socket.use { client ->
            val reader = BufferedReader(InputStreamReader(client.getInputStream()))
            val requestLine = reader.readLine().orEmpty()
            while (true) {
                val header = reader.readLine() ?: break
                if (header.isEmpty()) break
            }

            val path = requestLine.split(" ").getOrNull(1).orEmpty()
            if (path == "/redirect") {
                val response = "HTTP/1.1 302 Found\r\nLocation: /page-two\r\nContent-Length: 0\r\nConnection: close\r\n\r\n"
                client.getOutputStream().write(response.toByteArray(Charsets.US_ASCII))
            } else {
                val title = if (path == "/page-one") "Page One" else "Page Two"
                val body = "<html><head><title>$title</title></head><body>$title</body></html>"
                val bytes = body.toByteArray(Charsets.UTF_8)
                val headers = "HTTP/1.1 200 OK\r\nContent-Type: text/html; charset=utf-8\r\nContent-Length: ${bytes.size}\r\nConnection: close\r\n\r\n"
                client.getOutputStream().apply {
                    write(headers.toByteArray(Charsets.US_ASCII))
                    write(bytes)
                    flush()
                }
            }
        }
    }

    override fun close() {
        running = false
        server.close()
        acceptThread.join(1000)
    }
}
