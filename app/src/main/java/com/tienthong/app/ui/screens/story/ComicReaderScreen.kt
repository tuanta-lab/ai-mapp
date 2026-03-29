package com.tienthong.app.ui.screens.story

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.tienthong.app.ui.theme.LocalAppContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComicReaderScreen(
    storyId: String,
    onBack: () -> Unit,
) {
    val container = LocalAppContainer.current
    var title by remember { mutableStateOf("Truyện") }
    var panelUrls by remember { mutableStateOf<List<String>>(emptyList()) }

    LaunchedEffect(storyId) {
        val story = container.storyRepository.getStory(storyId)
        title = story?.title ?: "Truyện"
        val ch0 = story?.chapters?.firstOrNull()
        panelUrls = ch0?.panels.orEmpty()
        container.progressRepository.markStoryRead(storyId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quay lại")
                    }
                },
            )
        },
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            item {
                Text(
                    "Cuộn dọc kiểu webtoon (MVP — chưa zoom/pan).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(16.dp),
                )
            }
            items(panelUrls) { url ->
                AsyncImage(
                    model = url,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    contentScale = ContentScale.FillWidth,
                )
            }
        }
    }
}
