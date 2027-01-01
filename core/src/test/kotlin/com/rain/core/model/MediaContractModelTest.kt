package com.rain.core.model

import com.rain.core.result.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MediaContractModelTest {
    @Test
    fun preservesNullOptionalMediaMetadata() {
        val item = MediaItem(
            id = MediaId("media-1"),
            providerId = ProviderId("provider-1"),
            url = safeUrl("https://example.com/video"),
            title = "Example",
            creator = null,
            durationMs = null,
            thumbnailUrl = null,
            isLive = false
        )

        assertNull(item.creator)
        assertNull(item.durationMs)
        assertNull(item.thumbnailUrl)
    }

    @Test
    fun preservesPartialCreatorMetadataWithoutInventingFields() {
        val creator = MediaCreator(
            id = null,
            name = "Creator",
            url = null
        )
        val item = MediaItem(
            id = MediaId("media-2"),
            providerId = ProviderId("provider-1"),
            url = safeUrl("https://example.com/partial"),
            title = "Partial metadata",
            creator = creator,
            durationMs = 12_000,
            thumbnailUrl = null,
            isLive = false
        )

        assertNull(item.creator?.id)
        assertEquals("Creator", item.creator?.name)
        assertNull(item.creator?.url)
        assertEquals(12_000L, item.durationMs)
        assertNull(item.thumbnailUrl)
    }

    private fun safeUrl(value: String): SafeUrl =
        (SafeUrl.parse(value) as AppResult.Success).value
}
