package com.sqlingo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sqlingo.presentation.navigation.NavGraph
import com.sqlingo.presentation.ui.onboarding.OnboardingScreen
import com.sqlingo.presentation.ui.theme.SqlingoTheme
import com.sqlingo.presentation.ui.theme.ThemePreference
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var themePreference: ThemePreference

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeMode by themePreference.mode.collectAsStateWithLifecycle()
            val onboardingComplete by themePreference.isOnboardingComplete.collectAsStateWithLifecycle()

            SqlingoTheme(themeMode = themeMode) {
                if (onboardingComplete) {
                    NavGraph()
                } else {
                    OnboardingScreen()
                }
            }
        }
    }
}
