package com.rain.browser.feature.browser.domain

import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import com.rain.core.result.AppErrorCode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BrowserInputResolverTest {
    @Test
    fun explicitHttpUrlIsPreserved() {
        val result = BrowserInputResolver.resolve("https://example.com/path?q=rain")
        assertTrue(result is AppResult.Success)
        assertEquals(
            "https://example.com/path?q=rain",
            (result as AppResult.Success).value.value
        )
    }

    @Test
    fun hostLikeInputUsesHttpsAndPreservesPort() {
        val result = BrowserInputResolver.resolve("example.com:8443/docs")
        assertTrue(result is AppResult.Success)
        assertEquals("https://example.com:8443/docs", (result as AppResult.Success).value.value)
    }

    @Test
    fun plainTextUsesGoogleByDefault() {
        val result = BrowserInputResolver.resolve("rain browser project")
        assertTrue(result is AppResult.Success)
        assertEquals(
            "https://www.google.com/search?q=rain+browser+project",
            (result as AppResult.Success).value.value
        )
    }

    @Test
    fun configuredDuckDuckGoProviderIsUsed() {
        val result = BrowserInputResolver.resolve("rain browser", BrowserSearchProvider.DUCKDUCKGO)
        assertTrue(result is AppResult.Success)
        assertEquals(
            "https://duckduckgo.com/?q=rain+browser",
            (result as AppResult.Success).value.value
        )
    }

    @Test
    fun emptyInputIsRejected() {
        assertTrue(BrowserInputResolver.resolve("   ") is AppResult.Failure)
    }

    @Test
    fun unsupportedExplicitSchemesAreRejectedInsteadOfSearched() {
        listOf("ftp://example.com/file", "javascript:alert(1)", "file:///etc/passwd", "mailto:test@example.com")
            .forEach { input ->
                val result = BrowserInputResolver.resolve(input)
                assertTrue("$input should be rejected", result is AppResult.Failure)
                assertEquals(AppErrorCode.UNSUPPORTED_SCHEME, (result as AppResult.Failure).error.code)
            }
    }

    @Test
    fun credentialBearingUrlIsRejected() {
        assertTrue(BrowserInputResolver.resolve("https://user:pass@example.com") is AppResult.Failure)
    }

    @Test
    fun invalidPortIsRejected() {
        assertTrue(BrowserInputResolver.resolve("https://example.com:99999") is AppResult.Failure)
    }

    @Test
    fun oversizedInputIsRejected() {
        val input = "https://example.com/" + "a".repeat(8200)
        assertTrue(BrowserInputResolver.resolve(input) is AppResult.Failure)
    }

    @Test
    fun browserUrlPolicyRejectsUnsafeSchemesAndAcceptsWebUrls() {
        assertTrue(BrowserUrlPolicy.accepts("https://example.com"))
        assertTrue(BrowserUrlPolicy.accepts("http://example.com"))
        assertTrue(!BrowserUrlPolicy.accepts("javascript:alert(1)"))
        assertTrue(!BrowserUrlPolicy.accepts("file:///sdcard/private.txt"))
        assertTrue(!BrowserUrlPolicy.accepts("intent://example.com"))
    }

    @Test
    fun externalIntentParserAcceptsOnlyValidatedViewUrls() {
        val valid = BrowserIntentParser.parse(
            BrowserIntentParser.ACTION_VIEW,
            "https://example.com/path"
        )
        assertTrue(valid is AppResult.Success)
        assertEquals(null, BrowserIntentParser.parse("android.intent.action.SEND", "https://example.com"))
        assertTrue(
            BrowserIntentParser.parse(
                BrowserIntentParser.ACTION_VIEW,
                "javascript:alert(1)"
            ) is AppResult.Failure
        )
    }
}
