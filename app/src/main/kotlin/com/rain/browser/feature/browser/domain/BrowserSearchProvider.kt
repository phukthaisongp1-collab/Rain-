package com.rain.browser.feature.browser.domain

enum class BrowserSearchProvider(
    val label: String,
    val endpoint: String
) {
    GOOGLE("Google", "https://www.google.com/search?q="),
    DUCKDUCKGO("DuckDuckGo", "https://duckduckgo.com/?q=")
}
