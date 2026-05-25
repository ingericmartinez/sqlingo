package com.sqlingo.presentation.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sqlingo.domain.model.Exercise
import com.sqlingo.domain.usecase.ValidationResult

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BlockAssemblyExercise(
    exercise: Exercise,
    availableTokens: List<IndexedToken>,
    selectedTokens: List<IndexedToken>,
    result: ValidationResult?,
    onTokenTap: (IndexedToken) -> Unit,
    onSelectedTokenTap: (IndexedToken) -> Unit,
    onSubmit: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            exercise.question,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium
        )
        Spacer(Modifier.height(8.dp))
        Text(
            exercise.schemaContext,
            style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                .padding(10.dp)
        )

        Spacer(Modifier.height(20.dp))
        Text(
            "Tu respuesta",
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            letterSpacing = 0.5.sp
        )
        Spacer(Modifier.height(6.dp))

        // Answer assembly area
        val assemblyBorderColor = when (result) {
            is ValidationResult.Correct -> MaterialTheme.colorScheme.tertiary
            is ValidationResult.Incorrect, is ValidationResult.Error -> MaterialTheme.colorScheme.error
            null -> MaterialTheme.colorScheme.outline
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 72.dp)
                .border(1.dp, assemblyBorderColor, RoundedCornerShape(12.dp))
                .padding(10.dp)
        ) {
            if (selectedTokens.isEmpty()) {
                Text(
                    "Toca las fichas de abajo para armar tu query",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                )
            } else {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    selectedTokens.forEach { token ->
                        TokenChip(
                            text = token.text,
                            enabled = result !is ValidationResult.Correct,
                            isSelected = true,
                            onClick = { onSelectedTokenTap(token) }
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(
            "Fichas disponibles",
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            letterSpacing = 0.5.sp
        )
        Spacer(Modifier.height(6.dp))

        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            availableTokens.forEach { token ->
                TokenChip(
                    text = token.text,
                    enabled = result !is ValidationResult.Correct,
                    isSelected = false,
                    onClick = { onTokenTap(token) }
                )
            }
        }

        Spacer(Modifier.height(12.dp))
        when (result) {
            is ValidationResult.Correct -> Text(
                "Correcto!",
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            is ValidationResult.Incorrect -> Text(
                result.hint,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelMedium
            )
            else -> {}
        }

        Spacer(Modifier.weight(1f))

        if (result is ValidationResult.Correct) {
            Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) {
                Text("Continuar")
            }
        } else {
            Button(
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedTokens.isNotEmpty()
            ) {
                Text("Verificar")
            }
        }
    }
}

@Composable
private fun TokenChip(
    text: String,
    enabled: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bg = if (isSelected) MaterialTheme.colorScheme.primaryContainer
    else MaterialTheme.colorScheme.surfaceVariant
    val border = if (isSelected) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.outline

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(8.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
