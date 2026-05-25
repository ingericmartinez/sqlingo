package com.sqlingo.presentation.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sqlingo.domain.model.Trophy
import com.sqlingo.domain.model.UserProfile
import com.sqlingo.domain.repository.UserProfileRepository
import com.sqlingo.presentation.ui.theme.ThemeMode
import com.sqlingo.presentation.ui.theme.ThemePreference
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userProfileRepository: UserProfileRepository,
    private val themePreference: ThemePreference
) : ViewModel() {

    val profile: StateFlow<UserProfile> = userProfileRepository.getUserProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserProfile.default())

    val trophies: StateFlow<List<Trophy>> = userProfileRepository.getTrophies()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val themeMode: StateFlow<ThemeMode> = themePreference.mode

    fun setThemeMode(mode: ThemeMode) = themePreference.set(mode)

    fun updateDisplayName(name: String) {
        viewModelScope.launch {
            userProfileRepository.updateDisplayName(name)
        }
    }
}
