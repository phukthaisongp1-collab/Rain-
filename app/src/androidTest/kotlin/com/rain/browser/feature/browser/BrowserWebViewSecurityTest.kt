package com.rain.browser.feature.browser

import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebSettings
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rain.browser.MainActivity
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserWebViewSecurityTest {
    @Test
    fun webViewUsesRestrictedBrowserSecuritySettings() {
        val scenario = ActivityScenario.launch(MainActivity::class.java)
        val controller = BrowserWebViewController()

        try {
            scenario.onActivity { activity ->
                val webView = controller.getOrCreate(
                    tabId = "security-test",
                    context = activity,
                    initialUrl = null
                )
                activity.addContentView(webView, ViewGroup.LayoutParams(1, 1))
                val settings = webView.settings

                assertTrue(settings.javaScriptEnabled)
                assertTrue(settings.domStorageEnabled)
                assertFalse(settings.allowFileAccess)
                assertFalse(settings.allowContentAccess)
                assertFalse(settings.allowFileAccessFromFileURLs)
                assertFalse(settings.allowUniversalAccessFromFileURLs)
                assertFalse(settings.javaScriptCanOpenWindowsAutomatically)
                assertFalse(settings.supportMultipleWindows())
                assertEquals(
                    WebSettings.MIXED_CONTENT_NEVER_ALLOW,
                    settings.mixedContentMode
                )
                assertFalse(CookieManager.getInstance().acceptThirdPartyCookies(webView))
                assertTrue(settings.safeBrowsingEnabled)
            }
        } finally {
            runCatching { scenario.onActivity { controller.releaseAll() } }
            scenario.close()
        }
    }
}
