package com.rain.browser

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.activity.ComponentActivity
import com.rain.browser.feature.browser.data.BrowserMediaDetectorImpl
import com.rain.browser.feature.browser.data.BrowserSearchSettingsRepository
import com.rain.browser.feature.browser.domain.BrowserIntentParser
import com.rain.browser.feature.browser.engine.BrowserWebViewController
import com.rain.browser.navigation.AppNavigationCatalog
import com.rain.browser.navigation.RainNavigation
import com.rain.browser.ui.theme.RainTheme
import com.rain.core.contract.BrowserGateway
import com.rain.core.model.SafeUrl
import com.rain.core.result.AppResult
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var navigationCatalog: AppNavigationCatalog

    @Inject
    lateinit var browserGateway: BrowserGateway

    @Inject
    lateinit var browserWebViewController: BrowserWebViewController

    @Inject
    lateinit var browserSearchSettings: BrowserSearchSettingsRepository

    @Inject
    lateinit var browserMediaDetector: BrowserMediaDetectorImpl

    private var incomingBrowserUrl by mutableStateOf<SafeUrl?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        incomingBrowserUrl = parseIncomingUrl(intent)
        setContent {
            RainTheme {
                RainNavigation(
                    catalog = navigationCatalog,
                    browserGateway = browserGateway,
                    browserWebViewController = browserWebViewController,
                    browserSearchSettings = browserSearchSettings,
                    browserMediaDetector = browserMediaDetector,
                    initialBrowserUrl = incomingBrowserUrl,
                    onInitialBrowserUrlConsumed = { incomingBrowserUrl = null }
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        incomingBrowserUrl = parseIncomingUrl(intent)
    }

    private fun parseIncomingUrl(intent: Intent?): SafeUrl? {
        val result = BrowserIntentParser.parse(intent?.action, intent?.dataString)
        return (result as? AppResult.Success)?.value
    }
}
