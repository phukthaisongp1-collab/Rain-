package com.rain.core.model

import com.rain.core.result.AppError
import com.rain.core.result.AppErrorCode
import com.rain.core.result.AppResult
import java.net.URI
import java.util.Locale

@JvmInline
value class BrowserTabId(val value: String)

@JvmInline
value class MediaId(val value: String)

@JvmInline
value class ProviderId(val value: String)

@JvmInline
value class DownloadId(val value: String)

@JvmInline
value class PlaylistId(val value: String)

@JvmInline
value class SafeUrl private constructor(val value: String) {
    companion object {
        private const val MAX_LENGTH = 8192

        fun parse(raw: String): AppResult<SafeUrl> {
            val candidate = raw.trim()
            if (candidate.isEmpty() || candidate.length > MAX_LENGTH) {
                return invalidUrl()
            }

            return try {
                val uri = URI(candidate)
                val scheme = uri.scheme?.lowercase(Locale.ROOT)
                val validScheme = scheme == "http" || scheme == "https"
                val validHost = !uri.host.isNullOrBlank()
                val hasCredentials = uri.rawUserInfo != null
                val validPort = uri.port == -1 || uri.port in 1..65535

                if (!uri.isAbsolute || !validScheme || !validHost || hasCredentials || !validPort) {
                    invalidUrl()
                } else {
                    AppResult.Success(SafeUrl(uri.normalize().toASCIIString()))
                }
            } catch (_: Exception) {
                invalidUrl()
            }
        }

        private fun invalidUrl(): AppResult.Failure = AppResult.Failure(
            AppError(
                code = AppErrorCode.INVALID_INPUT,
                userMessageKey = "url.invalid"
            )
        )
    }
}
