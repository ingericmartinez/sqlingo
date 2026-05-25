package com.sqlingo.presentation.ui.lessons

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sqlingo.domain.model.ContentStatus
import com.sqlingo.domain.model.Lesson
import com.sqlingo.domain.model.World

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonsScreen(
    onLessonClick: (Int) -> Unit,
    viewModel: LessonsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Column {
                    Text("Tu aventura SQL", fontWeight = FontWeight.SemiBold)
                    Text(
                        "7 mundos · 38 lecciones · sin necesitar ser DBA",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            })
        }
    ) { padding ->
        when (val state = uiState) {
            is LessonsUiState.Loading -> Box(
                Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            is LessonsUiState.Success -> LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.tertiaryContainer)
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .padding(top = 4.dp)
                    ) {
                        Text(
                            "Meta: que puedas hacer reportes reales sin depender de nadie.",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                }
                items(state.worlds, key = { it.id }) { world ->
                    WorldSection(world = world, onLessonClick = onLessonClick)
                    if (world.num < state.worlds.size - 1) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        )
                    }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun WorldSection(world: World, onLessonClick: (Int) -> Unit) {
    val isLocked = world.status == ContentStatus.LOCKED
    val isDone = world.status == ContentStatus.DONE
    val isActive = world.status == ContentStatus.ACTIVE

    Column(modifier = Modifier.alpha(if (isLocked) 0.55f else 1f)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            val iconBg = when {
                isDone -> MaterialTheme.colorScheme.tertiaryContainer
                isActive -> MaterialTheme.colorScheme.primaryContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Text(world.emoji, fontSize = 22.sp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            world.title,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isLocked) MaterialTheme.colorScheme.onSurfaceVariant
                            else MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            world.subtitle,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (!isLocked) {
                        Text(
                            "${world.progressPct}%",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isDone) MaterialTheme.colorScheme.tertiary
                            else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
                if (isActive) {
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { world.progressPct / 100f },
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (isDone) {
                    Spacer(Modifier.height(4.dp))
                    Row {
                        repeat(3) { Text("\u2605", fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary) }
                    }
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .padding(start = 54.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 10.dp, vertical = 7.dp)
        ) {
            Text(
                "\"${world.why}\"",
                fontSize = 11.sp,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.height(6.dp))
        Column(
            modifier = Modifier.padding(start = 54.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            world.lessons.forEach { lesson ->
                LessonItem(lesson = lesson, onClick = { onLessonClick(lesson.id) })
            }
        }
    }
}

@Composable
private fun LessonItem(lesson: Lesson, onClick: () -> Unit) {
    val isDone = lesson.status == ContentStatus.DONE
    val isActive = lesson.status == ContentStatus.ACTIVE
    val isLocked = lesson.status == ContentStatus.LOCKED

    val rowBg = if (lesson.isProject) MaterialTheme.colorScheme.secondaryContainer
    else MaterialTheme.colorScheme.surface

    val borderColor = if (lesson.isProject) MaterialTheme.colorScheme.secondary
    else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(rowBg)
            .border(0.5.dp, borderColor, RoundedCornerShape(10.dp))
            .clickable(enabled = !isLocked) { onClick() }
            .alpha(if (isLocked) 0.5f else 1f)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatusDot(status = lesson.status)
        Column(modifier = Modifier.weight(1f)) {
            val titleColor = if (lesson.isProject) MaterialTheme.colorScheme.onSecondaryContainer
            else if (isLocked) MaterialTheme.colorScheme.onSurfaceVariant
            else MaterialTheme.colorScheme.onSurface

            Text(
                lesson.title,
                fontSize = 12.sp,
                fontWeight = if (lesson.isProject) FontWeight.Medium else FontWeight.Normal,
                color = titleColor,
                maxLines = 1
            )
            Text(
                lesson.description,
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
        when {
            isDone -> Row { repeat(lesson.stars) { Text("\u2605", fontSize = 11.sp, color = MaterialTheme.colorScheme.secondary) } }
            isActive -> Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text("Aqui", fontSize = 9.sp, color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
private fun StatusDot(status: ContentStatus) {
    val bg = when (status) {
        ContentStatus.DONE -> MaterialTheme.colorScheme.tertiaryContainer
        ContentStatus.ACTIVE -> MaterialTheme.colorScheme.primaryContainer
        ContentStatus.LOCKED -> MaterialTheme.colorScheme.surfaceVariant
    }
    Box(
        modifier = Modifier.size(20.dp).clip(CircleShape).background(bg),
        contentAlignment = Alignment.Center
    ) {
        when (status) {
            ContentStatus.DONE -> Text("\u2713", fontSize = 11.sp, color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
            ContentStatus.ACTIVE -> Text("\u25B6", fontSize = 8.sp, color = MaterialTheme.colorScheme.primary)
            ContentStatus.LOCKED -> Text("\uD83D\uDD12", fontSize = 9.sp)
        }
    }
}
