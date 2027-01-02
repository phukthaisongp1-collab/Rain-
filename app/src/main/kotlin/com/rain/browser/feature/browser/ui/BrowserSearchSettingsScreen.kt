package com.rain.browser.feature.browser.ui

import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.rain.browser.feature.browser.data.BrowserSearchSettingsRepository
import com.rain.browser.feature.browser.domain.BrowserSearchProvider
import kotlinx.coroutines.launch

@Composable
fun BrowserSearchSettingsScreen(
    searchSettings: BrowserSearchSettingsRepository,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    val selectedProvider by searchSettings.searchProvider.collectAsState(
        initial = BrowserSearchProvider.GOOGLE
    )

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Browser settings",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Default search provider",
            style = MaterialTheme.typography.titleMedium
        )
        BrowserSearchProvider.entries.forEach { provider ->
            Row(
                modifier = Modifier
                    .selectable(
                        selected = selectedProvider == provider,
                        role = Role.RadioButton,
                        onClick = {
                            scope.launch { searchSettings.setSearchProvider(provider) }
                        }
                    )
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedProvider == provider,
                    onClick = null
                )
                Text(
                    text = provider.label,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
        Text(
            text = "Google is the initial default. Your selection is saved on this device.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
