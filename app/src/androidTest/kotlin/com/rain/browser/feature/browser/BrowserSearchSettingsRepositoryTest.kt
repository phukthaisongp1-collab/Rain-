package com.rain.browser.feature.browser

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rain.browser.feature.browser.data.BrowserSearchSettingsRepository
import com.rain.browser.feature.browser.domain.BrowserSearchProvider
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserSearchSettingsRepositoryTest {
    @Test
    fun selectedSearchProviderIsPersisted() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val repository = BrowserSearchSettingsRepository(context)

        try {
            repository.setSearchProvider(BrowserSearchProvider.GOOGLE)
            assertEquals(BrowserSearchProvider.GOOGLE, repository.searchProvider.first())

            repository.setSearchProvider(BrowserSearchProvider.DUCKDUCKGO)
            assertEquals(
                BrowserSearchProvider.DUCKDUCKGO,
                repository.searchProvider.first()
            )
            val reopenedRepository = BrowserSearchSettingsRepository(context)
            assertEquals(
                BrowserSearchProvider.DUCKDUCKGO,
                reopenedRepository.searchProvider.first()
            )
        } finally {
            repository.setSearchProvider(BrowserSearchProvider.GOOGLE)
        }
    }
}
