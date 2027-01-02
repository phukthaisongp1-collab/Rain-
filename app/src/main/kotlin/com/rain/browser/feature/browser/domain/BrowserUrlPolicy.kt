package com.rain.browser.feature.browser.domain

import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult

object BrowserUrlPolicy {
    fun accepts(rawUrl: String): Boolean = SafeUrl.parse(rawUrl) is AppResult.Success
}
