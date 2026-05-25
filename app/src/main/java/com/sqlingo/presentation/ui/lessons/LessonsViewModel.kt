package com.sqlingo.presentation.ui.lessons

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sqlingo.domain.model.World
import com.sqlingo.domain.usecase.GetWorldsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class LessonsViewModel @Inject constructor(
    getWorlds: GetWorldsUseCase
) : ViewModel() {

    val uiState: StateFlow<LessonsUiState> = getWorlds()
        .map<List<World>, LessonsUiState> { LessonsUiState.Success(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), LessonsUiState.Loading)
}

sealed interface LessonsUiState {
    data object Loading : LessonsUiState
    data class Success(val worlds: List<World>) : LessonsUiState
}
