package com.tienthong.app.ui.screens.story

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tienthong.app.data.model.StoryType
import com.tienthong.app.ui.components.StoryCard

@Composable
fun StoryScreen(
    viewModel: StoryViewModel,
    onStoryClick: (String, Boolean) -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        Text(
            "Truyện & hoạt hình",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp),
        )
        TabRow(selectedTabIndex = if (state.tab == StoryType.COMIC) 0 else 1) {
            Tab(
                selected = state.tab == StoryType.COMIC,
                onClick = { viewModel.selectTab(StoryType.COMIC) },
                text = { Text("Truyện tranh") },
            )
            Tab(
                selected = state.tab == StoryType.ANIMATION,
                onClick = { viewModel.selectTab(StoryType.ANIMATION) },
                text = { Text("Hoạt hình") },
            )
        }
        LazyColumn {
            items(state.stories, key = { it.id }) { s ->
                StoryCard(
                    title = s.title,
                    description = s.description,
                    thumbnailUrl = s.thumbnailUrl,
                    type = s.type,
                    onClick = { onStoryClick(s.id, s.type == StoryType.COMIC) },
                )
            }
        }
    }
}
