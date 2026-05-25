package com.sqlingo.presentation.ui.playground

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sqlingo.data.local.practice.TableSchema
import com.sqlingo.domain.model.QueryResult

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaygroundScreen(
    onBack: () -> Unit,
    viewModel: PlaygroundViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Playground SQL", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            // Table selector chips
            if (uiState.schemas.isNotEmpty()) {
                Text(
                    "Tablas disponibles",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    letterSpacing = 0.5.sp
                )
                Spacer(Modifier.height(4.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(uiState.schemas) { schema ->
                        FilterChip(
                            selected = schema.tableName == uiState.selectedTable,
                            onClick = { viewModel.onSelectTable(schema.tableName) },
                            label = { Text(schema.tableName, fontSize = 12.sp) }
                        )
                    }
                }

                // Column list for selected table
                val selectedSchema = uiState.schemas.find { it.tableName == uiState.selectedTable }
                if (selectedSchema != null) {
                    Spacer(Modifier.height(4.dp))
                    SchemaColumns(selectedSchema)
                }
                Spacer(Modifier.height(12.dp))
            }

            // SQL editor
            OutlinedTextField(
                value = uiState.sql,
                onValueChange = viewModel::onQueryChanged,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp),
                label = { Text("Escribe tu query SQL") },
                textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
                placeholder = { Text("SELECT * FROM productos LIMIT 10", fontFamily = FontFamily.Monospace, fontSize = 12.sp) }
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = viewModel::onExecute,
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState.sql.isNotBlank() && !uiState.isExecuting
            ) {
                if (uiState.isExecuting) {
                    CircularProgressIndicator(modifier = Modifier.height(16.dp).width(16.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                }
                Text("Ejecutar")
            }

            Spacer(Modifier.height(12.dp))

            // Results
            when (val result = uiState.result) {
                is QueryResult.Success -> QueryResultTable(result, Modifier.weight(1f))
                is QueryResult.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.errorContainer, RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            result.message,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 12.sp
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                }
                null -> {}
            }
        }
    }
}

@Composable
private fun SchemaColumns(schema: TableSchema) {
    Text(
        schema.columns,
        fontFamily = FontFamily.Monospace,
        fontSize = 10.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(6.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    )
}

@Composable
private fun QueryResultTable(result: QueryResult.Success, modifier: Modifier = Modifier) {
    if (result.rows.isEmpty()) {
        Text(
            "La query no devolvio filas.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier
        )
        return
    }

    Text(
        "${result.rows.size} fila(s)",
        fontSize = 11.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Spacer(Modifier.height(4.dp))

    val scrollH = rememberScrollState()
    Box(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollH)
        ) {
            // Header row
            TableRow(
                cells = result.columns,
                isHeader = true
            )
            // Data rows — use LazyColumn inside a fixed-height box via verticalScroll
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                result.rows.forEach { row ->
                    TableRow(cells = row, isHeader = false)
                }
            }
        }
    }
}

@Composable
private fun TableRow(cells: List<String?>, isHeader: Boolean) {
    val bg = if (isHeader) MaterialTheme.colorScheme.primaryContainer
    else MaterialTheme.colorScheme.surface
    Row(
        modifier = Modifier
            .background(bg)
            .padding(vertical = 6.dp)
    ) {
        cells.forEach { cell ->
            Text(
                text = cell ?: "NULL",
                modifier = Modifier
                    .widthIn(min = 80.dp, max = 160.dp)
                    .padding(horizontal = 10.dp),
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal,
                color = if (isHeader) MaterialTheme.colorScheme.onPrimaryContainer
                else MaterialTheme.colorScheme.onSurface
            )
        }
    }
    Box(Modifier.fillMaxWidth().height(0.5.dp).background(MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)))
}
