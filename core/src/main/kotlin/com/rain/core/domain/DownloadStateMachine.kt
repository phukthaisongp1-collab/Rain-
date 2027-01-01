package com.rain.core.domain

import com.rain.core.model.DownloadStatus
import com.rain.core.model.DownloadTask
import com.rain.core.result.AppError
import com.rain.core.result.AppErrorCode
import com.rain.core.result.AppResult

object DownloadStateMachine {
    private val allowedTransitions = mapOf(
        DownloadStatus.CREATED to setOf(DownloadStatus.QUEUED, DownloadStatus.CANCELED, DownloadStatus.FAILED),
        DownloadStatus.QUEUED to setOf(DownloadStatus.RESOLVING, DownloadStatus.CANCELED, DownloadStatus.FAILED),
        DownloadStatus.RESOLVING to setOf(
            DownloadStatus.DOWNLOADING,
            DownloadStatus.RETRY_WAIT,
            DownloadStatus.CANCELED,
            DownloadStatus.FAILED
        ),
        DownloadStatus.DOWNLOADING to setOf(
            DownloadStatus.PAUSED,
            DownloadStatus.RETRY_WAIT,
            DownloadStatus.FINALIZING,
            DownloadStatus.CANCELED,
            DownloadStatus.FAILED
        ),
        DownloadStatus.PAUSED to setOf(DownloadStatus.QUEUED, DownloadStatus.CANCELED),
        DownloadStatus.RETRY_WAIT to setOf(DownloadStatus.QUEUED, DownloadStatus.CANCELED, DownloadStatus.FAILED),
        DownloadStatus.FINALIZING to setOf(
            DownloadStatus.COMPLETED,
            DownloadStatus.CANCELED,
            DownloadStatus.FAILED
        ),
        DownloadStatus.FAILED to setOf(DownloadStatus.QUEUED, DownloadStatus.CANCELED),
        DownloadStatus.COMPLETED to emptySet(),
        DownloadStatus.CANCELED to emptySet()
    )

    fun canTransition(from: DownloadStatus, to: DownloadStatus): Boolean {
        return to in allowedTransitions.getValue(from)
    }

    fun transition(
        task: DownloadTask,
        next: DownloadStatus,
        updatedAt: Long,
        error: AppError? = null
    ): AppResult<DownloadTask> {
        if (!canTransition(task.status, next)) {
            return AppResult.Failure(
                AppError(
                    code = AppErrorCode.INVALID_STATE,
                    userMessageKey = "download.invalid_transition"
                )
            )
        }

        return AppResult.Success(
            task.copy(
                status = next,
                updatedAt = updatedAt,
                retryCount = if (task.status == DownloadStatus.FAILED && next == DownloadStatus.QUEUED) {
                    task.retryCount + 1
                } else {
                    task.retryCount
                },
                error = if (next == DownloadStatus.FAILED) error else null
            )
        )
    }
}
