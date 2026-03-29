package com.tienthong.app.ui.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tienthong.app.ui.components.LessonCard
import com.tienthong.app.ui.components.PostCard
import com.tienthong.app.ui.components.StoryCard

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onOpenLesson: (String) -> Unit,
    onOpenStory: (String, isComic: Boolean) -> Unit,
    onOpenPost: (String) -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp),
    ) {
        Text(
            text = "Xin chào, học viên 👋",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        Text(
            text = "Học tài chính cá nhân qua truyện vui — nghiêm túc nhưng không \"khô khan\".",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        )
        if (state.totalLessons > 0) {
            val p = state.completedCount.toFloat() / state.totalLessons.toFloat()
            Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text("Tiến độ tổng: ${state.completedCount}/${state.totalLessons} bài")
                LinearProgressIndicator(
                    progress = { p },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                )
            }
        }
        Text(
            "Tiếp tục học",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp, top = 8.dp),
        )
        val cont = state.continueLesson
        if (cont != null) {
            LessonCard(
                title = cont.title,
                durationMinutes = cont.duration,
                iconEmoji = "📚",
                progress = if (state.completedCount > 0) 0.35f else 0f,
                onClick = { onOpenLesson(cont.id) },
                locked = state.continueLessonLocked,
            )
        } else {
            Text(
                "Bạn đã xong tất cả bài mẫu — chúc mừng!",
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
            )
        }
        Text(
            "Truyện mới nhất",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp, top = 16.dp),
        )
        state.latestStories.forEach { s ->
            StoryCard(
                title = s.title,
                description = s.description,
                thumbnailUrl = s.thumbnailUrl,
                type = s.type,
                onClick = { onOpenStory(s.id, s.type == com.tienthong.app.data.model.StoryType.COMIC) },
            )
        }
        Text(
            "Thảo luận nổi bật",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp, top = 16.dp),
        )
        state.hotPosts.forEach { p ->
            PostCard(
                authorName = p.authorName,
                authorAvatarUrl = p.authorAvatarUrl,
                title = p.title,
                preview = p.content,
                commentCount = p.commentCount,
                upvotes = p.upvotes,
                createdAt = p.createdAt,
                onClick = { onOpenPost(p.id) },
            )
        }
        Spacer(Modifier.height(32.dp))
    }
}
