package com.rain.browser.feature.browser

import android.webkit.WebChromeClient
import android.webkit.ValueCallback
import android.net.Uri
import android.view.ViewGroup
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rain.browser.MainActivity
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import kotlinx.coroutines.runBlocking
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.ServerSocket
import java.net.SocketException
import java.net.URI
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserWebViewNavigationTest {
    @Test
    fun webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val scenario = ActivityScenario.launch(MainActivity::class.java)
        val server = LocalBrowserTestServer()
        val activityRef = AtomicReference<MainActivity>()
        scenario.onActivity { activityRef.set(it) }
        val activity = requireNotNull(activityRef.get())
        val gateway = activity.browserGateway
        val tabId = runBlocking {
            (gateway.createTab() as AppResult.Success).value
        }
        instrumentation.waitForIdleSync()
        val controller = activity.browserWebViewController
        val expectedPath = AtomicReference<String>("")
        val pageFinished = AtomicReference(CountDownLatch(1))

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
            override fun onDownloadRequested(url: String, mimeType: String?, contentLength: Long) = Unit
            })
        }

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
            val firstUrl = server.url("/page-one")
            val redirectUrl = server.url("/redirect")

            scenario.onActivity { activity ->
                expect("/page-one")
            }
            runBlocking {
                val safeUrl = (SafeUrl.parse(firstUrl) as AppResult.Success).value
                gateway.navigate(tabId, safeUrl)
            }
            awaitExpectedPage()

            }
            awaitExpectedPage()

            instrumentation.runOnMainSync { expect("/page-two") }
            controller.loadUrl(tabId.value, redirectUrl)
            awaitExpectedPage()

            instrumentation.runOnMainSync {
                expect("/page-one")
                assertTrue(controller.goBack(tabId.value))
            }
            awaitExpectedPage()

            instrumentation.runOnMainSync {
                expect("/page-two")
                assertTrue(controller.goForward(tabId.value))
            }
            awaitExpectedPage()

            instrumentation.runOnMainSync {
                expect("/page-two")
                assertTrue(controller.reload(tabId.value))
            }
            awaitExpectedPage()

            scenario.onActivity { activity ->
                expect("/page-one")
                controller.recover(tabId.value, firstUrl)
                val restoredView = controller.getOrCreate(tabId.value, activity, null)
                if (restoredView.parent == null) {
                    activity.addContentView(restoredView, ViewGroup.LayoutParams(1, 1))
                }
            }
            awaitExpectedPage()
        } finally {
            instrumentation.runOnMainSync {
                controller.setUiListener(tabId.value, null)
                controller.destroyTab(tabId.value)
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
                Thread { respond(socket) }.apply { isDaemon = true; start() }
            } catch (error: SocketException) {
                if (running) throw error
            }
        }
    }.apply { isDaemon = true; start() }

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
