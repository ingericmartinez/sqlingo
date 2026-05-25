package com.sqlingo.presentation.ui.practice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sqlingo.domain.model.Exercise
import com.sqlingo.domain.model.ExerciseType
import com.sqlingo.domain.repository.LessonRepository
import com.sqlingo.domain.usecase.ValidationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class IndexedToken(val index: Int, val text: String)

@HiltViewModel
class PracticeViewModel @Inject constructor(
    private val repository: LessonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PracticeUiState>(PracticeUiState.Loading)
    val uiState: StateFlow<PracticeUiState> = _uiState.asStateFlow()

    fun loadExercises(lessonId: Int) {
        viewModelScope.launch {
            val exercises = repository.getExercisesByLessonId(lessonId).first()
            if (exercises.isEmpty()) {
                _uiState.value = PracticeUiState.NoExercises
            } else {
                val first = exercises.first()
                _uiState.value = PracticeUiState.Active(
                    exercises = exercises,
                    currentIndex = 0,
                    availableTokens = if (first.exerciseType == ExerciseType.BLOCK_ASSEMBLY)
                        tokenize(first.expectedQuery) else emptyList()
                )
            }
        }
    }

    fun onQueryChanged(query: String) {
        _uiState.update { if (it is PracticeUiState.Active) it.copy(userQuery = query) else it }
    }

    fun onSubmitFillIn() {
        val state = _uiState.value as? PracticeUiState.Active ?: return
        val exercise = state.currentExercise
        val result = if (state.userQuery.trim().equals(exercise.expectedQuery.trim(), ignoreCase = true)) {
            ValidationResult.Correct
        } else {
            ValidationResult.Incorrect(exercise.hint ?: "Revisa tu sintaxis e intentalo de nuevo.")
        }
        _uiState.update { state.copy(result = result) }
    }

    fun onTokenTap(token: IndexedToken) {
        _uiState.update { state ->
            if (state !is PracticeUiState.Active) return@update state
            state.copy(
                availableTokens = state.availableTokens - token,
                selectedTokens = state.selectedTokens + token
            )
        }
    }

    fun onSelectedTokenTap(token: IndexedToken) {
        _uiState.update { state ->
            if (state !is PracticeUiState.Active) return@update state
            state.copy(
                selectedTokens = state.selectedTokens - token,
                availableTokens = state.availableTokens + token
            )
        }
    }

    fun onSubmitBlock() {
        val state = _uiState.value as? PracticeUiState.Active ?: return
        val assembled = state.selectedTokens.joinToString(" ") { it.text }
        val expected = state.currentExercise.expectedQuery.replace(Regex("\\s+"), " ").trim()
        val result = if (assembled.equals(expected, ignoreCase = true)) {
            ValidationResult.Correct
        } else {
            ValidationResult.Incorrect(
                state.currentExercise.hint ?: "El orden no es correcto, intenta de nuevo."
            )
        }
        _uiState.update { state.copy(result = result) }
    }

    fun onNext(lessonId: Int) {
        val state = _uiState.value as? PracticeUiState.Active ?: return
        if (state.currentIndex + 1 >= state.exercises.size) {
            viewModelScope.launch { repository.markLessonCompleted(lessonId) }
            _uiState.value = PracticeUiState.Completed
        } else {
            val nextIndex = state.currentIndex + 1
            val next = state.exercises[nextIndex]
            _uiState.update {
                state.copy(
                    currentIndex = nextIndex,
                    userQuery = "",
                    availableTokens = if (next.exerciseType == ExerciseType.BLOCK_ASSEMBLY)
                        tokenize(next.expectedQuery) else emptyList(),
                    selectedTokens = emptyList(),
                    result = null
                )
            }
        }
    }

    private fun tokenize(query: String): List<IndexedToken> =
        query.split(Regex("\\s+"))
            .filter { it.isNotBlank() }
            .mapIndexed { i, text -> IndexedToken(i, text) }
            .shuffled()
}

sealed interface PracticeUiState {
    data object Loading : PracticeUiState
    data object NoExercises : PracticeUiState
    data object Completed : PracticeUiState
    data class Active(
        val exercises: List<Exercise>,
        val currentIndex: Int,
        val userQuery: String = "",
        val availableTokens: List<IndexedToken> = emptyList(),
        val selectedTokens: List<IndexedToken> = emptyList(),
        val result: ValidationResult? = null
    ) : PracticeUiState {
        val currentExercise get() = exercises[currentIndex]
    }
}
