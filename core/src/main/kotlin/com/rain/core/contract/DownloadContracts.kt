package com.rain.core.contract

import com.rain.core.model.DownloadId
import com.rain.core.model.DownloadRequest
import com.rain.core.model.DownloadTask
import com.rain.core.result.AppResult
import kotlinx.coroutines.flow.Flow

interface DownloadGateway {
    val tasks: Flow<List<DownloadTask>>

    suspend fun enqueue(request: DownloadRequest): AppResult<DownloadId>
    suspend fun pause(id: DownloadId): AppResult<Unit>
    suspend fun resume(id: DownloadId): AppResult<Unit>
    suspend fun cancel(id: DownloadId): AppResult<Unit>
    suspend fun retry(id: DownloadId): AppResult<Unit>
    suspend fun remove(id: DownloadId): AppResult<Unit>
}
