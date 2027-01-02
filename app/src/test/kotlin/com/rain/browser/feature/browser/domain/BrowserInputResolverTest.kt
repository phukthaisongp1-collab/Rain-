package com.rain.browser.feature.browser.domain

import com.rain.core.result.AppResult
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
    fun hostLikeInputUsesHttps() {
        val result = BrowserInputResolver.resolve("example.com/docs")

        assertTrue(result is AppResult.Success)
        assertEquals(
            "https://example.com/docs",
            (result as AppResult.Success).value.value
        )
    }

    @Test
    fun plainTextUsesGoogleAsDefaultSearchProvider() {
        val result = BrowserInputResolver.resolve("rain browser project")

        assertTrue(result is AppResult.Success)
        assertEquals(
            "https://www.google.com/search?q=rain+browser+project",
            (result as AppResult.Success).value.value
        )
    }

    @Test
    fun emptyInputIsRejected() {
        assertTrue(BrowserInputResolver.resolve("   ") is AppResult.Failure)
    }
    @Test
    fun unsupportedExplicitSchemeIsRejected() {
        assertTrue(BrowserInputResolver.resolve("ftp://example.com/file") is AppResult.Failure)
    }

    @Test
    fun credentialsInUrlAreRejected() {
        assertTrue(BrowserInputResolver.resolve("https://user:pass@example.com") is AppResult.Failure)
    }

    @Test
    fun invalidPortIsRejected() {
        assertTrue(BrowserInputResolver.resolve("https://example.com:99999") is AppResult.Failure)
    }

    @Test
    fun oversizedUrlIsRejected() {
        val longUrl = "https://example.com/" + "a".repeat(8200)
        assertTrue(BrowserInputResolver.resolve(longUrl) is AppResult.Failure)
    }
}

