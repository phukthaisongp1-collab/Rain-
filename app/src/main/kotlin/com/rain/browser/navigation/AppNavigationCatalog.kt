package com.rain.browser.navigation

enum class AppDestination(
    val route: String,
    val label: String
) {
    BROWSER("browser", "Browser"),
    DISCOVER("discover", "Discover"),
    DOWNLOADS("downloads", "Downloads"),
    LIBRARY("library", "Library"),
    SETTINGS("settings", "Settings")
}

class AppNavigationCatalog {
    val destinations: List<AppDestination> = AppDestination.entries
    val startDestination: AppDestination = AppDestination.BROWSER
}
