package com.rain.browser.navigation

import androidx.compose.ui.test.assertExists
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.rain.browser.MainActivity
import org.junit.Rule
import org.junit.Test

class RainNavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun displaysTopLevelDestinationsAndNavigatesBetweenWorkspaces() {
        composeRule.onNodeWithText("Browser").assertExists()
        composeRule.onNodeWithText("Discover").assertExists()
        composeRule.onNodeWithText("Downloads").assertExists()
        composeRule.onNodeWithText("Library").assertExists()
        composeRule.onNodeWithText("Settings").assertExists()

        composeRule.onNodeWithText("Downloads").performClick()
        composeRule.onNodeWithText("RAIN Downloads workspace").assertExists()

        composeRule.onNodeWithText("Library").performClick()
        composeRule.onNodeWithText("RAIN Library workspace").assertExists()
    }
}
