package com.rain.browser.navigation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppNavigationCatalogTest {
    @Test
    fun exposesAllTopLevelDestinationsInExpectedOrder() {
        val catalog = AppNavigationCatalog()

        assertEquals(
            listOf("browser", "discover", "downloads", "library", "settings"),
            catalog.destinations.map(AppDestination::route)
        )
    }

    @Test
    fun startsAtBrowser() {
        assertEquals(AppDestination.BROWSER, AppNavigationCatalog().startDestination)
    }

    @Test
    fun destinationRoutesAreUniqueAndNonBlank() {
        val routes = AppNavigationCatalog().destinations.map(AppDestination::route)

        assertEquals(routes.size, routes.toSet().size)
        assertTrue(routes.all { it.isNotBlank() })
    }
}
