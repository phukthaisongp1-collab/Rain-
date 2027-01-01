package com.rain.core.model

import com.rain.core.result.AppError

enum class DownloadOrigin {
    BROWSER_FILE,
    BROWSER_MEDIA,
    EXTRACTOR_STREAM,
    SUBTITLE
}

enum class DownloadStatus {
    CREATED,
    QUEUED,
    RESOLVING,
    DOWNLOADING,
    PAUSED,
    RETRY_WAIT,
    FINALIZING,
    COMPLETED,
    FAILED,
    CANCELED
}

data class DownloadRequest(
    val origin: DownloadOrigin,
    val displayName: String,
    val sourceUrl: SafeUrl?,
    val providerId: ProviderId?,
    val mediaId: MediaId?,
    val streamId: String?,
    val destinationUri: String?,
    val expectedBytes: Long?
)

data class DownloadTask(
    val id: DownloadId,
    val origin: DownloadOrigin,
    val displayName: String,
    val status: DownloadStatus,
    val bytesDownloaded: Long,
    val expectedBytes: Long?,
    val destinationUri: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val retryCount: Int = 0,
    val error: AppError? = null
)
