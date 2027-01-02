package com.rain.browser.navigation

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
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
        composeRule.onNodeWithTag("destination-browser").assertExists()
        composeRule.onNodeWithTag("destination-discover").assertExists()
        composeRule.onNodeWithTag("destination-downloads").assertExists()
        composeRule.onNodeWithTag("destination-library").assertExists()
        composeRule.onNodeWithTag("destination-settings").assertExists()

        composeRule.onNodeWithTag("destination-downloads").performClick()
        composeRule.onNodeWithText("RAIN Downloads workspace").assertExists()

        composeRule.onNodeWithTag("destination-library").performClick()
        composeRule.onNodeWithText("RAIN Library workspace").assertExists()

        composeRule.onNodeWithTag("destination-settings").performClick()
        composeRule.onNodeWithText("Default search provider").assertExists()
    }
}
