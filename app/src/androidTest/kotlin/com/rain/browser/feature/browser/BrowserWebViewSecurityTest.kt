package com.rain.browser.feature.browser

import android.webkit.CookieManager
import android.webkit.WebSettings
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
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
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val controller = BrowserWebViewController()

        instrumentation.runOnMainSync {
            val webView = controller.getOrCreate(
                tabId = "security-test",
                context = instrumentation.targetContext,
                initialUrl = null
            )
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

            controller.releaseAll()
        }
    }
}
