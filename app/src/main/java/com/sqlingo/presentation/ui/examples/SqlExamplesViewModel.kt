package com.sqlingo.presentation.ui.examples

import androidx.lifecycle.ViewModel
import com.sqlingo.domain.model.SqlExample
import com.sqlingo.domain.model.SqlExampleCategory
import com.sqlingo.domain.repository.PlaygroundRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class SqlExamplesViewModel @Inject constructor(
    repository: PlaygroundRepository
) : ViewModel() {

    private val allExamples: List<SqlExample> = repository.getExamples()

    private val _selectedCategory = MutableStateFlow<SqlExampleCategory?>(null)
    val selectedCategory: StateFlow<SqlExampleCategory?> = _selectedCategory.asStateFlow()

    private val _filteredExamples = MutableStateFlow(allExamples)
    val filteredExamples: StateFlow<List<SqlExample>> = _filteredExamples.asStateFlow()

    fun onCategorySelected(category: SqlExampleCategory?) {
        _selectedCategory.update { if (it == category) null else category }
        _filteredExamples.value = if (_selectedCategory.value == null) allExamples
        else allExamples.filter { it.category == _selectedCategory.value }
    }
}
