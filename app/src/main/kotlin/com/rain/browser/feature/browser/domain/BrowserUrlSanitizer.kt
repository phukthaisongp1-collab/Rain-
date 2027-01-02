package com.rain.browser.feature.browser.domain

import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import java.net.URI
import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import java.util.Locale

object BrowserUrlSanitizer {
    private val sensitiveQueryNames = setOf(
        "token",
        "access_token",
        "refresh_token",
        "id_token",
        "auth",
        "authorization",
        "signature",
        "sig",
        "key",
        "api_key",
        "apikey",
        "secret",
        "password",
        "session",
        "sessionid",
        "jwt",
        "expires",
        "expiry",
        "policy",
        "credential",
        "awsaccesskeyid",
        "key-pair-id",
        "client_secret",
        "accesskey",
        "session_token",
        "session_key",
        "auth_key",
        "oauth_token",
        "bearer",
        "sigv4",
        "hdnea",
        "hdntl"
    )

    fun forPersistence(url: SafeUrl): SafeUrl {
        val uri = URI(url.value)
        val safeQuery = uri.rawQuery
            ?.split('&')
            ?.filter { parameter ->
                val rawName = parameter.substringBefore('=')
                val name = decodeQueryName(rawName).lowercase(Locale.ROOT)
                !isSensitiveName(name)
            }
            ?.joinToString("&")
            ?.takeIf(String::isNotEmpty)

        val fragment = uri.rawFragment?.takeUnless { rawFragment ->
            val decoded = runCatching {
                URLDecoder.decode(rawFragment, StandardCharsets.UTF_8.name())
            }.getOrDefault(rawFragment)
            Regex("(?i)(token|access_token|id_token|auth|session)=").containsMatchIn(decoded)
        }

        val sanitized = buildString {
            append(uri.scheme)
            append("://")
            append(uri.rawAuthority)
            append(uri.rawPath.orEmpty())
            if (safeQuery != null) {
                append('?')
                append(safeQuery)
            }
            if (fragment != null) {
                append('#')
                append(fragment)
            }
        }

        return when (val result = SafeUrl.parse(sanitized)) {
            is AppResult.Success -> result.value
            is AppResult.Failure -> throw IllegalArgumentException(
                "Browser URL could not be sanitized for persistence."
            )
        }
    }

    private fun decodeQueryName(rawName: String): String {
        var decoded = rawName
        repeat(2) {
            val next = runCatching {
                URLDecoder.decode(decoded, StandardCharsets.UTF_8.name())
            }.getOrDefault(decoded)
            if (next == decoded) return decoded
            decoded = next
        }
        return decoded
    }

    private fun isSensitiveName(name: String): Boolean =
        name in sensitiveQueryNames ||
            name.startsWith("x-amz-") ||
            name.startsWith("x-goog-") ||
            name.contains("token") ||
            name.endsWith("_signature")
}
