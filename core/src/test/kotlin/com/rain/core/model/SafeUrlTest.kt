package com.rain.core.model

import com.rain.core.result.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SafeUrlTest {
    @Test
    fun acceptsHttpsUrl() {
        val result = SafeUrl.parse("https://example.com/path?q=rain")

        assertTrue(result is AppResult.Success)
        assertEquals(
            "https://example.com/path?q=rain",
            (result as AppResult.Success).value.value
        )
    }

    @Test
    fun acceptsHttpForBrowserNavigation() {
        val result = SafeUrl.parse("http://example.com")

        assertTrue(result is AppResult.Success)
    }

    @Test
    fun rejectsUnsafeSchemes() {
        listOf(
            "javascript:alert(1)",
            "file:///etc/passwd",
            "intent://example.com",
            "ftp://example.com/file"
        ).forEach { candidate ->
            assertTrue(SafeUrl.parse(candidate) is AppResult.Failure)
        }
    }

    @Test
    fun rejectsEmbeddedCredentials() {
        assertTrue(
            SafeUrl.parse("https://user:password@example.com/") is AppResult.Failure
        )
    }

    @Test
    fun rejectsEmptyAndMalformedValues() {
        assertTrue(SafeUrl.parse("") is AppResult.Failure)
        assertTrue(SafeUrl.parse("not a url") is AppResult.Failure)
    }
}
