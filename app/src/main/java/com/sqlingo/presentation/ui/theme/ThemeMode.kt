package com.sqlingo.presentation.ui.theme

import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

enum class ThemeMode { SYSTEM, LIGHT, DARK }

@Singleton
class ThemePreference @Inject constructor(private val prefs: SharedPreferences) {

    private val _mode = MutableStateFlow(
        ThemeMode.valueOf(prefs.getString(KEY_THEME, ThemeMode.SYSTEM.name) ?: ThemeMode.SYSTEM.name)
    )
    val mode: StateFlow<ThemeMode> = _mode.asStateFlow()

    private val _onboardingComplete = MutableStateFlow(prefs.getBoolean(KEY_ONBOARDING, false))
    val isOnboardingComplete: StateFlow<Boolean> = _onboardingComplete.asStateFlow()

    fun set(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME, mode.name).apply()
        _mode.value = mode
    }

    fun completeOnboarding() {
        prefs.edit().putBoolean(KEY_ONBOARDING, true).apply()
        _onboardingComplete.value = true
    }

    companion object {
        private const val KEY_THEME = "theme_mode"
        private const val KEY_ONBOARDING = "onboarding_complete"
    }
}
