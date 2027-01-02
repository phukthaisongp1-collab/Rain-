package com.rain.browser.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.rain.browser.feature.browser.data.BrowserDatabase
import com.rain.browser.feature.browser.data.BrowserMediaDetectorImpl
import com.rain.browser.feature.browser.data.BrowserSearchSettingsRepository
import com.rain.browser.feature.browser.data.RoomBrowserGateway
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.browser.navigation.AppNavigationCatalog
import com.rain.core.contract.BrowserGateway
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppCompositionModule {
    @Provides
    @Singleton
    fun provideAppNavigationCatalog(): AppNavigationCatalog = AppNavigationCatalog()

    @Provides
    @Singleton
    fun provideBrowserDatabase(
        @ApplicationContext context: Context
    ): BrowserDatabase = Room.databaseBuilder<BrowserDatabase>(
        context,
        "rain-browser.db"
    ).setDriver(AndroidSQLiteDriver()).build()

    @Provides
    @Singleton
    fun provideBrowserGateway(
        database: BrowserDatabase,
        controller: BrowserWebViewController,
        mediaDetector: BrowserMediaDetectorImpl
    ): BrowserGateway = RoomBrowserGateway(
        dao = database.browserDao(),
        controller = controller,
        mediaDetector = mediaDetector
    )
}
