package com.rain.browser

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.rain.browser.navigation.AppNavigationCatalog
import com.rain.browser.navigation.RainNavigation
import com.rain.browser.ui.theme.RainTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var navigationCatalog: AppNavigationCatalog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RainTheme {
                RainNavigation(catalog = navigationCatalog)
            }
        }
    }
}
