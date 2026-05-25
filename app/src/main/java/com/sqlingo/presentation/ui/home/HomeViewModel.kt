package com.sqlingo.presentation.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sqlingo.domain.model.DailyChallenge
import com.sqlingo.domain.model.Lesson
import com.sqlingo.domain.model.UserProfile
import com.sqlingo.domain.model.World
import com.sqlingo.domain.repository.LessonRepository
import com.sqlingo.domain.repository.UserProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    lessonRepository: LessonRepository,
    userProfileRepository: UserProfileRepository
) : ViewModel() {

    val profile: StateFlow<UserProfile> = userProfileRepository.getUserProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserProfile.default())

    val currentLesson: StateFlow<Lesson?> = lessonRepository.getCurrentLesson()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val worlds: StateFlow<List<World>> = lessonRepository.getWorlds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val dailyChallenge = DailyChallenge(
        question = "Tienes una tabla ventas con columna monto. Como sacas el ticket promedio?",
        sqlTemplate = "SELECT _____(monto)\nFROM ventas;",
        options = listOf("SUM()", "COUNT()", "AVG()", "MAX()"),
        correctIndex = 2,
        coinReward = 50
    )

    private val _selectedOption = MutableStateFlow<Int?>(null)
    val selectedOption: StateFlow<Int?> = _selectedOption.asStateFlow()

    fun onChallengeOptionSelected(index: Int) {
        if (_selectedOption.value == null) {
            _selectedOption.update { index }
        }
    }
}
