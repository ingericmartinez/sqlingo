package com.sqlingo.presentation.ui.lesson

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sqlingo.domain.model.Lesson
import com.sqlingo.domain.model.World
import com.sqlingo.domain.repository.LessonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class LessonViewModel @Inject constructor(
    private val repository: LessonRepository
) : ViewModel() {

    fun lessonState(lessonId: Int): StateFlow<LessonUiState> =
        combine(
            repository.getWorlds(),
            repository.getCurrentLesson()
        ) { worlds, _ ->
            val lesson = worlds.flatMap { it.lessons }.find { it.id == lessonId }
            val world = worlds.find { it.id == lesson?.worldId }
            if (lesson != null && world != null) LessonUiState.Success(lesson, world)
            else LessonUiState.NotFound
        }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), LessonUiState.Loading)
}

sealed interface LessonUiState {
    data object Loading : LessonUiState
    data object NotFound : LessonUiState
    data class Success(val lesson: Lesson, val world: World) : LessonUiState
}
