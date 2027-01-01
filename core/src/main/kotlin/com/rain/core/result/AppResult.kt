package com.rain.core.result

sealed interface AppResult<out T> {
    data class Success<T>(val value: T) : AppResult<T>
    data class Failure(val error: AppError) : AppResult<Nothing>
}

data class AppError(
    val code: AppErrorCode,
    val userMessageKey: String,
    val retryable: Boolean = false
)

enum class AppErrorCode {
    INVALID_INPUT,
    UNSUPPORTED_SCHEME,
    UNSUPPORTED_CAPABILITY,
    PROVIDER_NOT_FOUND,
    CONTENT_UNAVAILABLE,
    CONTENT_RESTRICTED,
    AUTH_REQUIRED,
    NETWORK_UNAVAILABLE,
    NETWORK_FAILURE,
    STREAM_EXPIRED,
    UNSUPPORTED_FORMAT,
    STORAGE_PERMISSION_REQUIRED,
    STORAGE_UNAVAILABLE,
    INSUFFICIENT_SPACE,
    TASK_NOT_FOUND,
    INVALID_STATE,
    CANCELLED,
    INTERNAL
}
