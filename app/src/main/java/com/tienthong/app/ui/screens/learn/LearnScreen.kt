package com.tienthong.app.ui.screens.learn

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tienthong.app.ui.components.LessonCard
import com.tienthong.app.utils.LessonUnlock

@Composable
fun LearnScreen(
    viewModel: LearnViewModel,
    onLessonClick: (String) -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(Modifier.fillMaxSize()) {
        Text(
            "Thư viện bài học",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp),
        )
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp),
        ) {
            state.categories.forEach { cat ->
                FilterChip(
                    selected = cat.id == state.selectedCategoryId,
                    onClick = { viewModel.selectCategory(cat.id) },
                    label = { Text("${cat.iconEmoji} ${cat.nameVi}") },
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
            }
        }
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 16.dp),
        ) {
            items(state.lessons, key = { it.id }) { lesson ->
                val cat = state.categories.find { it.id == lesson.categoryId }
                val done = state.completedLessonIds.contains(lesson.id)
                val locked = !LessonUnlock.isUnlocked(
                    lesson,
                    state.completedLessonIds,
                    state.lessons,
                )
                LessonCard(
                    title = lesson.title,
                    durationMinutes = lesson.duration,
                    iconEmoji = cat?.iconEmoji ?: "📘",
                    progress = if (done) 1f else 0f,
                    onClick = { onLessonClick(lesson.id) },
                    locked = locked && !done,
                )
            }
        }
    }
}
