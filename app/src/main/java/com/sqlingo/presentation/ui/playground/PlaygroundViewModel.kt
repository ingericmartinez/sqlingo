package com.sqlingo.presentation.ui.playground

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.sqlingo.data.local.practice.TableSchema
import com.sqlingo.domain.model.QueryResult
import com.sqlingo.domain.repository.PlaygroundRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class PlaygroundUiState(
    val sql: String = "",
    val result: QueryResult? = null,
    val schemas: List<TableSchema> = emptyList(),
    val selectedTable: String? = null,
    val isExecuting: Boolean = false
)

@HiltViewModel
class PlaygroundViewModel @Inject constructor(
    private val repository: PlaygroundRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlaygroundUiState())
    val uiState: StateFlow<PlaygroundUiState> = _uiState.asStateFlow()

    init {
        val initialQuery = savedStateHandle.get<String>("query") ?: ""
        val schemas = repository.getTableSchemas()
        _uiState.value = PlaygroundUiState(
            sql = initialQuery,
            schemas = schemas,
            selectedTable = schemas.firstOrNull()?.tableName
        )
    }

    fun onQueryChanged(sql: String) {
        _uiState.update { it.copy(sql = sql, result = null) }
    }

    fun onExecute() {
        val sql = _uiState.value.sql.trim()
        if (sql.isBlank()) return
        _uiState.update { it.copy(isExecuting = true) }
        val result = repository.executeQuery(sql)
        _uiState.update { it.copy(result = result, isExecuting = false) }
    }

    fun onSelectTable(tableName: String) {
        val sql = "SELECT * FROM $tableName LIMIT 10"
        _uiState.update { it.copy(selectedTable = tableName, sql = sql, result = null) }
    }

    fun onLoadQuery(query: String) {
        _uiState.update { it.copy(sql = query, result = null) }
    }
}
