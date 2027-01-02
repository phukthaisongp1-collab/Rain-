package com.rain.browser.feature.browser.engine

import android.os.Build
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import java.net.URI
import java.util.Locale

/**
 * Owns WebView configuration, lifecycle cleanup and the browser-safe navigation boundary.
 * WebView cookies remain inside the platform WebView cookie store.
 */
class BrowserWebViewEngine {

    interface Listener {
        fun onPageStarted(url: String)
        fun onPageFinished(url: String, canGoBack: Boolean, canGoForward: Boolean)
        fun onProgressChanged(progress: Int)
        fun onNavigationBlocked(url: String)
        fun onPageError(description: String)
    }

    fun attach(webView: WebView, listener: Listener) {
        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = false
            allowContentAccess = false
            javaScriptCanOpenWindowsAutomatically = false
            setSupportMultipleWindows(false)
            mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                safeBrowsingEnabled = true
            }
        }
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, false)

        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                val url = request.url.toString()
                val allowed = isAllowedWebUrl(url)
                if (!allowed) listener.onNavigationBlocked(url)
                return !allowed
            }

            @Suppress("DEPRECATION")
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                val allowed = isAllowedWebUrl(url)
                if (!allowed) listener.onNavigationBlocked(url)
                return !allowed
            }

            override fun onPageStarted(view: WebView, url: String, favicon: android.graphics.Bitmap?) {
                if (isAllowedWebUrl(url)) listener.onPageStarted(url)
            }

            override fun onPageFinished(view: WebView, url: String) {
                if (isAllowedWebUrl(url)) {
                    listener.onPageFinished(url, view.canGoBack(), view.canGoForward())
                }
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: android.webkit.WebResourceError
            ) {
                if (request.isForMainFrame && isAllowedWebUrl(request.url.toString())) {
                    listener.onPageError(error.description?.toString().orEmpty())
                }
            }
        }

        webView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView, newProgress: Int) {
                listener.onProgressChanged(newProgress.coerceIn(0, 100))
            }

            override fun onCreateWindow(
                view: WebView,
                isDialog: Boolean,
                isUserGesture: Boolean,
                resultMsg: android.os.Message
            ): Boolean = false
        }
    }

    fun loadUrl(webView: WebView, url: String) {
        if (isAllowedWebUrl(url)) webView.loadUrl(url)
    }

    fun showHome(webView: WebView) {
        webView.stopLoading()
        webView.clearHistory()
        webView.loadUrl("about:blank")
    }

    fun destroy(webView: WebView) {
        webView.stopLoading()
        webView.webChromeClient = null
        webView.webViewClient = WebViewClient()
        webView.removeAllViews()
        webView.destroy()
    }

    fun goBack(webView: WebView): Boolean {
        if (!webView.canGoBack()) return false
        webView.goBack()
        return true
    }

    fun goForward(webView: WebView): Boolean {
        if (!webView.canGoForward()) return false
        webView.goForward()
        return true
    }

    fun reload(webView: WebView) {
        webView.reload()
    }

    fun isAllowedWebUrl(rawUrl: String): Boolean {
        return try {
            val uri = URI(rawUrl)
            val scheme = uri.scheme?.lowercase(Locale.ROOT)
            (scheme == "http" || scheme == "https") &&
                !uri.host.isNullOrBlank() &&
                uri.rawUserInfo == null &&
                (uri.port == -1 || uri.port in 1..65535)
        } catch (_: Exception) {
            false
        }
    }
}
