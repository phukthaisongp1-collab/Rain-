package com.rain.browser.feature.browser.domain

import com.rain.core.model.SafeUrl
import com.rain.core.result.AppError
import com.rain.core.result.AppErrorCode
import com.rain.core.result.AppResult
import java.net.URI
import java.util.Locale

object BrowserIntentParser {
    const val ACTION_VIEW = "android.intent.action.VIEW"

    fun parse(action: String?, rawUrl: String?): AppResult<SafeUrl>? {
        if (action != ACTION_VIEW || rawUrl.isNullOrBlank()) return null

        val candidate = rawUrl.trim()
        val scheme = runCatching { URI(candidate).scheme?.lowercase(Locale.ROOT) }.getOrNull()
        if (scheme != "http" && scheme != "https") {
            return AppResult.Failure(
                AppError(
                    code = AppErrorCode.UNSUPPORTED_SCHEME,
                    userMessageKey = "browser.url.scheme_unsupported"
                )
            )
        }
        return SafeUrl.parse(candidate)
    }
}
