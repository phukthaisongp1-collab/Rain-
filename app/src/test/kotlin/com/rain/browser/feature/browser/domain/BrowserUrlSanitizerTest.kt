package com.rain.browser.feature.browser.domain

import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class BrowserUrlSanitizerTest {
    @Test
    fun removesSignedQueryParametersBeforePersistence() {
        val raw = (SafeUrl.parse(
            "https://cdn.example.com/video.m3u8?token=private&quality=1080&X-Amz-Signature=secret#chapter"
        ) as AppResult.Success).value

        val sanitized = BrowserUrlSanitizer.forPersistence(raw)

        assertEquals(
            "https://cdn.example.com/video.m3u8?quality=1080#chapter",
            sanitized.value
        )
        assertFalse(sanitized.value.contains("private"))
        assertFalse(sanitized.value.contains("secret"))
    }

    @Test
    fun removesSensitiveFragmentAndKeepsOrdinaryQueryParameters() {
        val raw = (SafeUrl.parse(
            "https://example.com/watch?id=42&lang=th#access_token=private"
        ) as AppResult.Success).value

        val sanitized = BrowserUrlSanitizer.forPersistence(raw)

        assertEquals("https://example.com/watch?id=42&lang=th", sanitized.value)
    }
}
