package com.rain.browser.feature.browser.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.rain.browser.feature.browser.domain.BrowserSearchProvider
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.browserPreferences: DataStore<Preferences> by preferencesDataStore(
    name = "browser_preferences"
)

@Singleton
class BrowserSearchSettingsRepository @Inject constructor(
    @ApplicationContext context: Context
) {
    private val dataStore = context.browserPreferences
    private val searchProviderKey = stringPreferencesKey("search_provider")

    val searchProvider: Flow<BrowserSearchProvider> = dataStore.data
        .catch { error ->
            if (error is IOException) emit(androidx.datastore.preferences.core.emptyPreferences())
            else throw error
        }
        .map { preferences ->
            preferences[searchProviderKey]
                ?.let { stored -> BrowserSearchProvider.entries.firstOrNull { it.name == stored } }
                ?: BrowserSearchProvider.GOOGLE
        }

    suspend fun setSearchProvider(provider: BrowserSearchProvider) {
        dataStore.edit { preferences ->
            preferences[searchProviderKey] = provider.name
        }
    }
}
