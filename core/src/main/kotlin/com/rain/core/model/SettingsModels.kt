package com.rain.core.model

data class AppSettings(
    val defaultSearchProvider: String,
    val backgroundPlaybackEnabled: Boolean,
    val sourceNotificationsEnabled: Boolean,
    val downloadWifiOnly: Boolean,
    val cacheRetentionHours: Int,
    val languageTag: String
)

sealed interface SettingsUpdate {
    data class SearchProvider(val providerId: String) : SettingsUpdate
    data class BackgroundPlayback(val enabled: Boolean) : SettingsUpdate
    data class SourceNotifications(val enabled: Boolean) : SettingsUpdate
    data class DownloadWifiOnly(val enabled: Boolean) : SettingsUpdate
    data class CacheRetentionHours(val hours: Int) : SettingsUpdate
    data class Language(val languageTag: String) : SettingsUpdate
}

enum class PermissionState {
    NOT_REQUESTED,
    GRANTED,
    DENIED,
    PARTIALLY_GRANTED,
    REVOKED
}
