package com.rain.browser.feature.browser.engine

import android.content.Intent
import android.webkit.WebChromeClient
import java.util.Locale

object BrowserFileChooserIntentFactory {
    private val mimeTypePattern = Regex(
        "^(?:[a-z0-9!#$&^_.+-]+|\\*)/(?:[a-z0-9!#$&^_.+-]+|\\*)$",
        RegexOption.IGNORE_CASE
    )

    fun create(acceptedTypes: Array<String>, mode: Int): Intent? {
        val allowMultiple = when (mode) {
            WebChromeClient.FileChooserParams.MODE_OPEN -> false
            WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE -> true
            else -> return null
        }
        val types = acceptedTypes
            .map { it.trim().lowercase(Locale.ROOT) }
            .filter { it.isNotEmpty() && it != "*/*" && mimeTypePattern.matches(it) }
            .distinct()
            .toTypedArray()

        return Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = types.singleOrNull() ?: "*/*"
            if (types.size > 1) putExtra(Intent.EXTRA_MIME_TYPES, types)
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, allowMultiple)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }
}
