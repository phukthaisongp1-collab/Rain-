package com.rain.browser.feature.browser.engine

import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Looper
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.SslErrorHandler
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebSettings
import android.webkit.WebResourceResponse
import android.webkit.WebChromeClient.FileChooserParams
import android.net.http.SslError
import androidx.annotation.RequiresApi
import com.rain.browser.feature.browser.domain.BrowserUrlPolicy
import com.rain.core.model.BrowserResourceKind
import com.rain.core.model.BrowserResourceSignal
import com.rain.core.model.BrowserTabId
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import java.net.URI
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BrowserWebViewController @Inject constructor() {
    interface Observer {
        fun onPageStarted(tabId: String, url: String)
        fun onPageCommitted(
            tabId: String,
            url: String,
            title: String,
            canGoBack: Boolean,
            canGoForward: Boolean
        )
        fun onResourceSignal(signal: BrowserResourceSignal)
    }

    interface UiListener {
        fun onPageStarted(url: String)
        fun onPageFinished(url: String, title: String, canGoBack: Boolean, canGoForward: Boolean)
        fun onProgressChanged(progress: Int)
        fun onNavigationBlocked(url: String)
        fun onPageError()
        fun onRendererGone()
        fun onRendererRecoveryFailed()
        fun onShowFileChooser(
            callback: ValueCallback<Array<Uri>>,
            params: FileChooserParams
        ): Boolean
        fun onDownloadRequested(url: String, mimeType: String?, contentLength: Long)
    }

    private val webViews = mutableMapOf<String, WebView>()
    private val pendingDestroyViews = mutableSetOf<WebView>()
    private val viewContexts = mutableMapOf<String, Context>()
    private val pendingUrls = mutableMapOf<String, String>()
    private val lastKnownUrls = mutableMapOf<String, String>()
    private val rendererRecoveryAttempts = mutableMapOf<String, Int>()
    private val uiListeners = mutableMapOf<String, UiListener>()
    private var observer: Observer? = null

    fun setObserver(observer: Observer) {
        this.observer = observer
    }

    fun setUiListener(tabId: String, listener: UiListener?) {
        assertMainThread()
        if (listener == null) uiListeners.remove(tabId) else uiListeners[tabId] = listener
    }

    fun getOrCreate(tabId: String, context: Context, initialUrl: String?): WebView {
        assertMainThread()
        webViews[tabId]?.let { return it }

        val webView = WebView(context).apply {
            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                allowFileAccess = false
                allowContentAccess = false
                allowFileAccessFromFileURLs = false
                allowUniversalAccessFromFileURLs = false
                javaScriptCanOpenWindowsAutomatically = false
                setSupportMultipleWindows(false)
                mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    safeBrowsingEnabled = true
                }
            }
            CookieManager.getInstance().setAcceptThirdPartyCookies(this, false)

            webViewClient = createWebViewClient(tabId)
            webChromeClient = createWebChromeClient(tabId)
            setDownloadListener { url, _, _, mimeType, contentLength ->
                val safeUrl = (SafeUrl.parse(url) as? AppResult.Success)?.value
                if (safeUrl != null) {
                    uiListeners[tabId]?.onDownloadRequested(
                        safeUrl.value,
                        mimeType,
                        contentLength
                    )
                    observer?.onResourceSignal(
                        BrowserResourceSignal(
                            tabId = BrowserTabId(tabId),
                            url = safeUrl,
                            mimeType = mimeType,
                            resourceKind = BrowserResourceKind.DOWNLOAD,
                            observedAtEpochMs = System.currentTimeMillis()
                        )
                    )
                } else {
                    uiListeners[tabId]?.onNavigationBlocked(url)
                }
            }
        }

        webViews[tabId] = webView
        viewContexts[tabId] = context
        val urlToLoad = pendingUrls.remove(tabId) ?: initialUrl
        if (!urlToLoad.isNullOrBlank() && BrowserUrlPolicy.accepts(urlToLoad)) {
            lastKnownUrls[tabId] = urlToLoad
            webView.loadUrl(urlToLoad)
        }
        return webView
    }

    fun loadUrl(tabId: String, url: String) {
        assertMainThread()
        if (!BrowserUrlPolicy.accepts(url)) {
            uiListeners[tabId]?.onNavigationBlocked(url)
            return
        }
        lastKnownUrls[tabId] = url
        val webView = webViews[tabId]
        if (webView == null) pendingUrls[tabId] = url else webView.loadUrl(url)
    }

    fun goHome(tabId: String) {
        assertMainThread()
        pendingUrls.remove(tabId)
        lastKnownUrls.remove(tabId)
        rendererRecoveryAttempts.remove(tabId)
        viewContexts.remove(tabId)
        webViews.remove(tabId)?.let(::retireView)
    }

    fun goBack(tabId: String): Boolean {
        assertMainThread()
        val webView = webViews[tabId] ?: return false
        if (!webView.canGoBack()) return false
        webView.goBack()
        return true
    }

    fun goForward(tabId: String): Boolean {
        assertMainThread()
        val webView = webViews[tabId] ?: return false
        if (!webView.canGoForward()) return false
        webView.goForward()
        return true
    }

    fun reload(tabId: String): Boolean {
        assertMainThread()
        val webView = webViews[tabId] ?: return false
        webView.reload()
        return true
    }

    fun canGoBack(tabId: String): Boolean = webViews[tabId]?.canGoBack() == true

    fun destroyTab(tabId: String) {
        assertMainThread()
        pendingUrls.remove(tabId)
        lastKnownUrls.remove(tabId)
        viewContexts.remove(tabId)
        rendererRecoveryAttempts.remove(tabId)
        uiListeners.remove(tabId)
        webViews.remove(tabId)?.let(::retireView)
    }

    fun releaseAll() {
        assertMainThread()
        uiListeners.clear()
        pendingUrls.clear()
        lastKnownUrls.clear()
        viewContexts.clear()
        rendererRecoveryAttempts.clear()
        webViews.values.toList().forEach(::destroyView)
        webViews.clear()
        pendingDestroyViews.toList().forEach(::destroyView)
        pendingDestroyViews.clear()
    }

    fun onViewReleased(view: WebView) {
        assertMainThread()
        if (pendingDestroyViews.remove(view)) destroyView(view)
    }

    fun recover(tabId: String, url: String) {
        assertMainThread()
        if (!BrowserUrlPolicy.accepts(url)) {
            uiListeners[tabId]?.onRendererRecoveryFailed()
            return
        }
        webViews.remove(tabId)?.let(::retireView)
        pendingUrls[tabId] = url
        lastKnownUrls[tabId] = url
        uiListeners[tabId]?.onRendererGone()
    }

    private fun createWebViewClient(tabId: String): WebViewClient =
        object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView,
                request: WebResourceRequest
            ): Boolean = validateNavigation(tabId, request.url.toString())

            @Suppress("DEPRECATION")
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean =
                validateNavigation(tabId, url)

            override fun onPageStarted(view: WebView, url: String, favicon: android.graphics.Bitmap?) {
                if (url == "about:blank") return
                if (BrowserUrlPolicy.accepts(url)) {
                    lastKnownUrls[tabId] = url
                    observer?.onPageStarted(tabId, url)
                    uiListeners[tabId]?.onPageStarted(url)
                }
            }

            override fun onPageFinished(view: WebView, url: String) {
                if (url == "about:blank") return
                if (BrowserUrlPolicy.accepts(url)) {
                    lastKnownUrls[tabId] = url
                    rendererRecoveryAttempts.remove(tabId)
                    observer?.onPageCommitted(
                        tabId = tabId,
                        url = url,
                        title = view.title.orEmpty(),
                        canGoBack = view.canGoBack(),
                        canGoForward = view.canGoForward()
                    )
                    uiListeners[tabId]?.onPageFinished(
                        url,
                        view.title.orEmpty(),
                        view.canGoBack(),
                        view.canGoForward()
                    )
                }
            }

            override fun onLoadResource(view: WebView, url: String) {
                val safeUrl = (SafeUrl.parse(url) as? AppResult.Success)?.value ?: return
                val mimeType = mediaMimeType(url) ?: return
                observer?.onResourceSignal(
                    BrowserResourceSignal(
                        tabId = BrowserTabId(tabId),
                        url = safeUrl,
                        mimeType = mimeType,
                        resourceKind = BrowserResourceKind.MEDIA,
                        observedAtEpochMs = System.currentTimeMillis()
                    )
                )
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                if (request.isForMainFrame) uiListeners[tabId]?.onPageError()
            }

            override fun onReceivedHttpError(
                view: WebView,
                request: WebResourceRequest,
                errorResponse: WebResourceResponse
            ) {
                if (request.isForMainFrame && errorResponse.statusCode >= 400) {
                    uiListeners[tabId]?.onPageError()
                }
            }

            override fun onReceivedSslError(
                view: WebView,
                handler: SslErrorHandler,
                error: SslError
            ) {
                handler.cancel()
                uiListeners[tabId]?.onPageError()
            }

            @RequiresApi(Build.VERSION_CODES.O)
            override fun onRenderProcessGone(
                view: WebView,
                detail: android.webkit.RenderProcessGoneDetail
            ): Boolean {
                webViews.remove(tabId)
                retireView(view)

                val restoreUrl = lastKnownUrls[tabId]
                val attempts = rendererRecoveryAttempts[tabId] ?: 0
                if (restoreUrl != null && attempts == 0) {
                    rendererRecoveryAttempts[tabId] = 1
                    pendingUrls[tabId] = restoreUrl
                    uiListeners[tabId]?.onRendererGone()
                } else {
                    uiListeners[tabId]?.onRendererRecoveryFailed()
                }
                return true
            }

            private fun validateNavigation(tabId: String, rawUrl: String): Boolean {
                val allowed = BrowserUrlPolicy.accepts(rawUrl)
                if (!allowed) uiListeners[tabId]?.onNavigationBlocked(rawUrl)
                return !allowed
            }
        }

    private fun createWebChromeClient(tabId: String): WebChromeClient =
        object : WebChromeClient() {
            override fun onProgressChanged(view: WebView, newProgress: Int) {
                uiListeners[tabId]?.onProgressChanged(newProgress.coerceIn(0, 100))
            }

            override fun onCreateWindow(
                view: WebView,
                isDialog: Boolean,
                isUserGesture: Boolean,
                resultMsg: android.os.Message
            ): Boolean = false

            override fun onShowFileChooser(
                webView: WebView,
                filePathCallback: ValueCallback<Array<Uri>>,
                fileChooserParams: FileChooserParams
            ): Boolean {
                val handled = uiListeners[tabId]?.onShowFileChooser(
                    filePathCallback,
                    fileChooserParams
                ) == true
                if (!handled) filePathCallback.onReceiveValue(null)
                return true
            }
        }

    private fun retireView(view: WebView) {
        if (view.parent == null) {
            destroyView(view)
        } else {
            pendingDestroyViews.add(view)
        }
    }

    private fun destroyView(view: WebView) {
        (view.parent as? ViewGroup)?.removeView(view)
        view.stopLoading()
        view.webChromeClient = null
        view.webViewClient = WebViewClient()
        view.removeAllViews()
        view.destroy()
    }

    private fun mediaMimeType(rawUrl: String): String? {
        val extension = runCatching {
            URI(rawUrl).path.substringAfterLast('.', "").lowercase(Locale.ROOT)
        }.getOrNull() ?: return null
        return when (extension) {
            "mp4", "m4v" -> "video/mp4"
            "webm" -> "video/webm"
            "m3u8" -> "application/vnd.apple.mpegurl"
            "mpd" -> "application/dash+xml"
            "mp3" -> "audio/mpeg"
            "m4a" -> "audio/mp4"
            "aac" -> "audio/aac"
            "ogg", "oga" -> "audio/ogg"
            "wav" -> "audio/wav"
            "flac" -> "audio/flac"
            "ts" -> "video/mp2t"
            else -> null
        }
    }

    private fun assertMainThread() {
        check(Looper.myLooper() == Looper.getMainLooper()) {
            "WebView operations must run on the main thread."
        }
    }
}
