package com.rain.core.contract

import com.rain.core.model.AppSettings
import com.rain.core.model.Bookmark
import com.rain.core.model.BrowserResourceSignal
import com.rain.core.model.BrowserTab
import com.rain.core.model.BrowserVisit
import com.rain.core.model.ChatItem
import com.rain.core.model.CommentItem
import com.rain.core.model.DownloadRequest
import com.rain.core.model.DownloadTask
import com.rain.core.model.FeedGroup
import com.rain.core.model.LocalMediaItem
import com.rain.core.model.MediaCandidate
import com.rain.core.model.MediaItem
import com.rain.core.model.MediaPage
import com.rain.core.model.MediaStream
import com.rain.core.model.PlaybackItem
import com.rain.core.model.PlaybackQueue
import com.rain.core.model.PlaybackSnapshot
import com.rain.core.model.Playlist
import com.rain.core.model.ProviderCapabilities
import com.rain.core.model.ResolvedMedia
import com.rain.core.model.SettingsUpdate
import com.rain.core.model.Subscription
import org.junit.Assert.assertEquals
import org.junit.Test

class CoreContractSurfaceTest {
    @Test
    fun exposesEveryGatewayDeclaredByTheArchitecture() {
        val gateways = listOf(
            BrowserGateway::class,
            BrowserMediaDetector::class,
            MediaResolver::class,
            DiscoveryRepository::class,
            PlayerGateway::class,
            DownloadGateway::class,
            LibraryGateway::class,
            SettingsGateway::class,
            NotificationGateway::class
        )

        assertEquals(9, gateways.size)
    }

    @Test
    fun sharedContractModelsRemainAvailableFromCore() {
        val models = listOf(
            AppSettings::class, Bookmark::class, BrowserResourceSignal::class,
            BrowserTab::class, BrowserVisit::class, ChatItem::class,
            CommentItem::class, DownloadRequest::class, DownloadTask::class,
            FeedGroup::class, LocalMediaItem::class, MediaCandidate::class,
            MediaItem::class, MediaPage::class, MediaStream::class,
            PlaybackItem::class, PlaybackQueue::class, PlaybackSnapshot::class,
            Playlist::class, ProviderCapabilities::class, ResolvedMedia::class,
            SettingsUpdate::class, Subscription::class
        )

        assertEquals(23, models.size)
    }
}
