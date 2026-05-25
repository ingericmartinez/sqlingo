package com.sqlingo.presentation.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sqlingo.domain.repository.UserProfileRepository
import com.sqlingo.presentation.ui.theme.ThemePreference
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface OnboardingState {
    data object EnterName : OnboardingState
    data object Loading : OnboardingState
    data class Welcome(val name: String) : OnboardingState
}

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val userProfileRepository: UserProfileRepository,
    private val themePreference: ThemePreference
) : ViewModel() {

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _state = MutableStateFlow<OnboardingState>(OnboardingState.EnterName)
    val state: StateFlow<OnboardingState> = _state.asStateFlow()

    fun onNameChanged(value: String) {
        _name.value = value
    }

    fun onComplete() {
        val trimmedName = _name.value.trim()
        if (trimmedName.isBlank()) return
        viewModelScope.launch {
            _state.value = OnboardingState.Loading
            userProfileRepository.updateDisplayName(trimmedName)
            _state.value = OnboardingState.Welcome(trimmedName)
            delay(2_200)
            themePreference.completeOnboarding()
        }
    }
}
