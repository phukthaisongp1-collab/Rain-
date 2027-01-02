package com.rain.browser.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rain.browser.feature.browser.data.BrowserMediaDetectorImpl
import com.rain.browser.feature.browser.data.BrowserSearchSettingsRepository
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.browser.feature.browser.ui.BrowserScreen
import com.rain.browser.feature.browser.ui.BrowserSearchSettingsScreen
import com.rain.core.contract.BrowserGateway
import com.rain.core.model.SafeUrl

@Composable
fun RainNavigation(
    catalog: AppNavigationCatalog,
    browserGateway: BrowserGateway,
    browserWebViewController: BrowserWebViewController,
    browserSearchSettings: BrowserSearchSettingsRepository,
    browserMediaDetector: BrowserMediaDetectorImpl,
    initialBrowserUrl: SafeUrl?,
    onInitialBrowserUrlConsumed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route

    LaunchedEffect(initialBrowserUrl) {
        if (initialBrowserUrl != null) {
            navController.navigate(AppDestination.BROWSER.route) {
                launchSingleTop = true
            }
        }
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                catalog.destinations.forEach { destination ->
                    NavigationBarItem(
                        modifier = Modifier.testTag("destination-${destination.route}"),
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Text(destination.label.take(1)) },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { contentPadding ->
        NavHost(
            navController = navController,
            startDestination = catalog.startDestination.route,
            modifier = Modifier.padding(contentPadding)
        ) {
            catalog.destinations.forEach { destination ->
                composable(destination.route) {
                    when (destination) {
                        AppDestination.BROWSER -> BrowserScreen(
                            gateway = browserGateway,
                            controller = browserWebViewController,
                            searchSettings = browserSearchSettings,
                            mediaDetector = browserMediaDetector,
                            initialBrowserUrl = initialBrowserUrl,
                            onInitialBrowserUrlConsumed = onInitialBrowserUrlConsumed,
                            modifier = Modifier.fillMaxSize()
                        )
                        AppDestination.SETTINGS -> BrowserSearchSettingsScreen(
                            searchSettings = browserSearchSettings,
                            modifier = Modifier.fillMaxSize()
                        )
                        else -> DestinationPlaceholder(destination = destination)
                    }
                }
            }
        }
    }
}

@Composable
private fun DestinationPlaceholder(destination: AppDestination) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = destination.label,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "RAIN ${destination.label} workspace",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
