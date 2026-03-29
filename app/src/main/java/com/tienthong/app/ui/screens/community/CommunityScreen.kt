package com.tienthong.app.ui.screens.community

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tienthong.app.data.repository.CommunitySort
import com.tienthong.app.ui.components.PostCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityScreen(
    viewModel: CommunityViewModel,
    onPostClick: (String) -> Unit,
    onCreatePost: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Cộng đồng") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreatePost) {
                androidx.compose.material3.Icon(Icons.Filled.Add, contentDescription = "Tạo bài")
            }
        },
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            item {
                Text(
                    "Lọc nhanh",
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
                androidx.compose.foundation.layout.Row(
                    modifier = Modifier.padding(horizontal = 8.dp),
                ) {
                    FilterChip(
                        selected = state.sort == CommunitySort.NEW,
                        onClick = { viewModel.setSort(CommunitySort.NEW) },
                        label = { Text("Mới nhất") },
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                    FilterChip(
                        selected = state.sort == CommunitySort.HOT,
                        onClick = { viewModel.setSort(CommunitySort.HOT) },
                        label = { Text("Hot") },
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                }
                Text(
                    "Chủ đề",
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(horizontal = 16.dp, top = 8.dp),
                )
                androidx.compose.foundation.layout.Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                ) {
                    FilterChip(
                        selected = state.categoryId == null,
                        onClick = { viewModel.setCategory(null) },
                        label = { Text("Tất cả") },
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                    listOf("saving" to "Tiết kiệm", "investing" to "Đầu tư", "debt" to "Nợ").forEach { (id, label) ->
                        FilterChip(
                            selected = state.categoryId == id,
                            onClick = {
                                viewModel.setCategory(if (state.categoryId == id) null else id)
                            },
                            label = { Text(label) },
                            modifier = Modifier.padding(horizontal = 4.dp),
                        )
                    }
                }
            }
            items(state.posts, key = { it.id }) { post ->
                PostCard(
                    authorName = post.authorName,
                    authorAvatarUrl = post.authorAvatarUrl,
                    title = post.title,
                    preview = post.content,
                    commentCount = post.commentCount,
                    upvotes = post.upvotes,
                    createdAt = post.createdAt,
                    onClick = { onPostClick(post.id) },
                )
            }
        }
    }
}
