package com.rain.core.result

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppResultTest {
    @Test
    fun preservesTypedUnsupportedCapabilityFailure() {
        val failure = AppResult.Failure(
            AppError(
                code = AppErrorCode.UNSUPPORTED_CAPABILITY,
                userMessageKey = "provider.capability.unsupported"
            )
        )

        assertEquals(
            AppErrorCode.UNSUPPORTED_CAPABILITY,
            failure.error.code
        )
        assertEquals(
            "provider.capability.unsupported",
            failure.error.userMessageKey
        )
    }

    @Test
    fun preservesRetryableNetworkFailure() {
        val failure = AppResult.Failure(
            AppError(
                code = AppErrorCode.NETWORK_FAILURE,
                userMessageKey = "network.failure",
                retryable = true
            )
        )

        assertTrue(failure.error.retryable)
        assertEquals(AppErrorCode.NETWORK_FAILURE, failure.error.code)
    }
}
