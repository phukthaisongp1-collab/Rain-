package com.rain.browser.feature.browser.domain

import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

/**
 * Resolves user-entered browser text into a safe web URL.
 *
 * URL-like input is navigated directly; all other non-empty input is sent
 * to the configured default web search provider (Google).
 */
object BrowserInputResolver {
    private const val GOOGLE_SEARCH_ENDPOINT = "https://www.google.com/search?q="

    fun resolve(input: String): AppResult<SafeUrl> {
        val value = input.trim()
        if (value.isEmpty()) {
            return SafeUrl.parse("")
        }

        val candidate = when {
            value.contains("://") -> value
            value.startsWith("www.", ignoreCase = true) -> "https://$value"
            looksLikeHost(value) -> "https://$value"
            else -> googleSearchUrl(value)
        }
        return SafeUrl.parse(candidate)
    }

    private fun looksLikeHost(value: String): Boolean {
        if (value.any(Char::isWhitespace)) return false
        val hostPart = value.substringBefore('/')
        return hostPart.contains('.') && !hostPart.startsWith('.') && !hostPart.endsWith('.')
    }

    private fun googleSearchUrl(query: String): String {
        val encoded = URLEncoder.encode(query, StandardCharsets.UTF_8.name())
        return "$GOOGLE_SEARCH_ENDPOINT$encoded"
    }
}
