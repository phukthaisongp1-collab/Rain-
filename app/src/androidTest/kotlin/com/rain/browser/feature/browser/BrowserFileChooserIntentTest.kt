package com.rain.browser.feature.browser

import android.content.Intent
import android.net.Uri
import android.webkit.WebChromeClient
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rain.browser.feature.browser.engine.BrowserFileChooserIntentFactory
import com.rain.browser.feature.browser.engine.BrowserSafUriAccess
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserFileChooserIntentTest {
    @Test
    fun fileChooserUsesSafAndHonorsAcceptedMimeTypesAndMultipleSelection() {
        val intent = requireNotNull(
            BrowserFileChooserIntentFactory.create(
                acceptedTypes = arrayOf("image/png", "image/jpeg"),
                mode = WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE
            )
        )

        assertEquals(Intent.ACTION_OPEN_DOCUMENT, intent.action)
        assertTrue(intent.hasCategory(Intent.CATEGORY_OPENABLE))
        assertEquals("*/*", intent.type)
        assertArrayEquals(
            arrayOf("image/png", "image/jpeg"),
            intent.getStringArrayExtra(Intent.EXTRA_MIME_TYPES)
        )
        assertTrue(intent.getBooleanExtra(Intent.EXTRA_ALLOW_MULTIPLE, false))
    }

    @Test
    fun emptyMimeTypesAllowAnyOpenableFile() {
        val intent = requireNotNull(
            BrowserFileChooserIntentFactory.create(
                emptyArray(),
                WebChromeClient.FileChooserParams.MODE_OPEN
            )
        )

        assertEquals("*/*", intent.type)
        assertFalse(intent.getBooleanExtra(Intent.EXTRA_ALLOW_MULTIPLE, true))
    }

    @Test
    fun saveModeIsRejectedUntilSafeDocumentCreationIsImplemented() {
        assertNull(
            BrowserFileChooserIntentFactory.create(
                emptyArray(),
                WebChromeClient.FileChooserParams.MODE_SAVE
            )
        )
    }

    @Test
    fun fileUrisAreRejectedAndUnavailableContentUrisAreHandled() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        assertNull(
            BrowserSafUriAccess.validateReadAccess(
                context,
                Uri.parse("file:///sdcard/private.txt")
            )
        )
        assertNull(
            BrowserSafUriAccess.validateReadAccess(
                context,
                Uri.parse("content://com.rain.browser.test.revoked/document/1")
            )
        )
    }
}
