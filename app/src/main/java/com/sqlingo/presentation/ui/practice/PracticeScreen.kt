package com.sqlingo.presentation.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sqlingo.domain.model.ExerciseType
import com.sqlingo.domain.usecase.ValidationResult

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeScreen(
    lessonId: Int,
    onBack: () -> Unit,
    onCompleted: () -> Unit,
    viewModel: PracticeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(lessonId) { viewModel.loadExercises(lessonId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Practica") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        when (val state = uiState) {
            is PracticeUiState.Loading -> Box(
                Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            is PracticeUiState.NoExercises -> Box(
                Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) { Text("No hay ejercicios disponibles para esta leccion todavia.") }

            is PracticeUiState.Completed -> LaunchedEffect(Unit) { onCompleted() }

            is PracticeUiState.Active -> {
                val exercise = state.currentExercise
                val progress = (state.currentIndex + 1).toFloat() / state.exercises.size

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "${state.currentIndex + 1} / ${state.exercises.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))

                    if (exercise.exerciseType == ExerciseType.BLOCK_ASSEMBLY) {
                        BlockAssemblyExercise(
                            exercise = exercise,
                            availableTokens = state.availableTokens,
                            selectedTokens = state.selectedTokens,
                            result = state.result,
                            onTokenTap = viewModel::onTokenTap,
                            onSelectedTokenTap = viewModel::onSelectedTokenTap,
                            onSubmit = viewModel::onSubmitBlock,
                            onNext = { viewModel.onNext(lessonId) },
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        FillInExercise(
                            exercise = exercise,
                            userQuery = state.userQuery,
                            result = state.result,
                            onQueryChanged = viewModel::onQueryChanged,
                            onSubmit = viewModel::onSubmitFillIn,
                            onNext = { viewModel.onNext(lessonId) },
                            isLastExercise = state.currentIndex + 1 >= state.exercises.size,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FillInExercise(
    exercise: com.sqlingo.domain.model.Exercise,
    userQuery: String,
    result: ValidationResult?,
    onQueryChanged: (String) -> Unit,
    onSubmit: () -> Unit,
    onNext: () -> Unit,
    isLastExercise: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.imePadding()) {
        Text(exercise.question, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))
        Text(
            text = exercise.schemaContext,
            style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.small)
                .padding(12.dp)
        )
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = userQuery,
            onValueChange = onQueryChanged,
            modifier = Modifier.fillMaxWidth().height(120.dp),
            label = { Text("Escribe tu query SQL") },
            textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
            isError = result is ValidationResult.Incorrect || result is ValidationResult.Error,
            enabled = result !is ValidationResult.Correct
        )
        Spacer(Modifier.height(8.dp))
        when (result) {
            is ValidationResult.Correct -> Text(
                "Correcto!",
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.labelLarge
            )
            is ValidationResult.Incorrect -> Text(
                result.hint,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelMedium
            )
            is ValidationResult.Error -> Text(
                "Error: ${result.message}",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelMedium
            )
            null -> {}
        }
        Spacer(Modifier.weight(1f))
        if (result is ValidationResult.Correct) {
            Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) {
                Text(if (isLastExercise) "Terminar" else "Siguiente")
            }
        } else {
            Button(
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth(),
                enabled = userQuery.isNotBlank()
            ) { Text("Verificar") }
        }
    }
}
