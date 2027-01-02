package com.rain.browser.feature.browser.domain

import com.rain.core.model.SafeUrl
import com.rain.core.result.AppError
import com.rain.core.result.AppErrorCode
import com.rain.core.result.AppResult
import java.net.URI
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object BrowserInputResolver {
    private const val MAX_INPUT_LENGTH = 8192

    fun resolve(
        input: String,
        provider: BrowserSearchProvider = BrowserSearchProvider.GOOGLE
    ): AppResult<SafeUrl> {
        val value = input.trim()
        if (value.isEmpty() || value.length > MAX_INPUT_LENGTH) {
            return invalidInput()
        }

        val candidate = when {
            value.startsWith("http://", ignoreCase = true) ||
                value.startsWith("https://", ignoreCase = true) -> value
            looksLikeHost(value) -> "https://$value"
            hasExplicitUnsupportedScheme(value) -> return unsupportedScheme()
            else -> searchUrl(value, provider)
        }

        return SafeUrl.parse(candidate)
    }

    private fun looksLikeHost(value: String): Boolean {
        if (value.any(Char::isWhitespace) || value.contains("://")) return false
        return try {
            val uri = URI("https://$value")
            if (uri.rawUserInfo != null) return false
            val host = uri.host ?: return false
            host.contains('.') || host.equals("localhost", ignoreCase = true) ||
                host.startsWith("[") || host.all(Char::isDigit)
        } catch (_: Exception) {
            false
        }
    }

    private fun hasExplicitUnsupportedScheme(value: String): Boolean {
        val separator = value.indexOf(':')
        if (separator <= 0) return false
        val prefix = value.substring(0, separator)
        return prefix.matches(Regex("[A-Za-z][A-Za-z0-9+.-]*"))
    }

    private fun searchUrl(query: String, provider: BrowserSearchProvider): String {
        val encoded = URLEncoder.encode(query, StandardCharsets.UTF_8.name())
        return provider.endpoint + encoded
    }

    private fun invalidInput(): AppResult.Failure = AppResult.Failure(
        AppError(AppErrorCode.INVALID_INPUT, "browser.input.invalid")
    )

    private fun unsupportedScheme(): AppResult.Failure = AppResult.Failure(
        AppError(AppErrorCode.UNSUPPORTED_SCHEME, "browser.url.scheme_unsupported")
    )
}
