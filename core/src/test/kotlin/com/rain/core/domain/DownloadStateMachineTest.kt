package com.rain.core.domain

import com.rain.core.model.DownloadId
import com.rain.core.model.DownloadOrigin
import com.rain.core.model.DownloadStatus
import com.rain.core.model.DownloadTask
import com.rain.core.result.AppResult
import com.rain.core.result.AppErrorCode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DownloadStateMachineTest {
    private fun task(status: DownloadStatus) = DownloadTask(
        id = DownloadId("task-1"),
        origin = DownloadOrigin.BROWSER_FILE,
        displayName = "sample.mp4",
        status = status,
        bytesDownloaded = 0,
        expectedBytes = 100,
        destinationUri = null,
        createdAt = 1,
        updatedAt = 1
    )

    @Test
    fun allowsValidQueueAndTransferTransitions() {
        assertTrue(DownloadStateMachine.canTransition(DownloadStatus.CREATED, DownloadStatus.QUEUED))
        assertTrue(DownloadStateMachine.canTransition(DownloadStatus.QUEUED, DownloadStatus.RESOLVING))
        assertTrue(DownloadStateMachine.canTransition(DownloadStatus.RESOLVING, DownloadStatus.DOWNLOADING))
        assertTrue(DownloadStateMachine.canTransition(DownloadStatus.DOWNLOADING, DownloadStatus.FINALIZING))
        assertTrue(DownloadStateMachine.canTransition(DownloadStatus.FINALIZING, DownloadStatus.COMPLETED))
    }

    @Test
    fun rejectsTransitionFromCompleted() {
        val result = DownloadStateMachine.transition(
            task(DownloadStatus.COMPLETED),
            DownloadStatus.DOWNLOADING,
            updatedAt = 2
        )

        assertTrue(result is AppResult.Failure)
        assertEquals(
            AppErrorCode.INVALID_STATE,
            (result as AppResult.Failure).error.code
        )
    }

    @Test
    fun incrementsRetryCountWhenFailedTaskIsRetried() {
        val result = DownloadStateMachine.transition(
            task(DownloadStatus.FAILED),
            DownloadStatus.QUEUED,
            updatedAt = 2
        )

        assertTrue(result is AppResult.Success)
        assertEquals(1, (result as AppResult.Success).value.retryCount)
    }
}
