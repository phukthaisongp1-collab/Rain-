package com.rain.browser.feature.browser.domain

import com.rain.core.result.AppErrorCode
import com.rain.core.result.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BrowserIntentParserTest {
    @Test
    fun acceptsOnlySafeViewIntents() {
        val result = BrowserIntentParser.parse(
            BrowserIntentParser.ACTION_VIEW,
            "https://example.com/path"
        )
        assertTrue(result is AppResult.Success)
    }

    @Test
    fun rejectsUnsafeViewIntentSchemes() {
        val result = BrowserIntentParser.parse(
            BrowserIntentParser.ACTION_VIEW,
            "javascript:alert(1)"
        )
        assertTrue(result is AppResult.Failure)
        assertEquals(
            AppErrorCode.UNSUPPORTED_SCHEME,
            (result as AppResult.Failure).error.code
        )
    }

    @Test
    fun ignoresUnrelatedActionsAndMissingData() {
        assertNull(BrowserIntentParser.parse("android.intent.action.SEND", "https://example.com"))
        assertNull(BrowserIntentParser.parse(BrowserIntentParser.ACTION_VIEW, null))
    }
}
