package com.tienthong.app.ui.screens.learn

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    viewModel: LessonDetailViewModel,
    onBack: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val lesson = state.lesson

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(lesson?.title ?: "Bài học") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quay lại")
                    }
                },
            )
        },
    ) { padding ->
        if (lesson == null) {
            Text("Đang tải…", modifier = Modifier.padding(padding).padding(16.dp))
            return@Scaffold
        }
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        ) {
            if (state.isLocked) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        "Bài này đang khoá. Hãy hoàn thành bài liền trước trong cùng chủ đề để mở.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
                Spacer(Modifier.height(16.dp))
            }
            AsyncImage(
                model = lesson.thumbnailUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
            )
            Spacer(Modifier.height(12.dp))
            Text(lesson.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(16.dp))
            lesson.contentMarkdown.trim().lines().forEach { line ->
                val t = line.trim()
                when {
                    t.startsWith("## ") -> Text(
                        t.removePrefix("## "),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )
                    t.startsWith("> ") -> Text(
                        t.removePrefix("> "),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    t.isEmpty() -> Spacer(Modifier.height(4.dp))
                    else -> Text(t, style = MaterialTheme.typography.bodyLarge)
                }
            }
            lesson.infographicUrl?.let { url ->
                Spacer(Modifier.height(16.dp))
                AsyncImage(
                    model = url,
                    contentDescription = "Infographic",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),
                )
            }
            val quiz = lesson.quiz
            if (quiz != null && !state.isLocked) {
                Spacer(Modifier.height(24.dp))
                Text("Quiz", style = MaterialTheme.typography.titleLarge)
                quiz.questions.forEach { q ->
                    Spacer(Modifier.height(12.dp))
                    Text(q.text, fontWeight = FontWeight.Medium)
                    q.options.forEachIndexed { idx, opt ->
                        val selected = state.quizAnswers[q.id] == idx
                        RowRadio(
                            selected = selected,
                            text = opt,
                            onClick = { viewModel.selectQuizAnswer(q.id, idx) },
                        )
                    }
                    val ans = state.quizAnswers[q.id]
                    if (ans != null) {
                        val ok = ans == q.correctAnswerIndex
                        Text(
                            if (ok) "Đúng ✓" else "Chưa đúng — ${q.explanation}",
                            color = if (ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { viewModel.completeLesson() },
                enabled = !state.isCompleted && !state.isLocked,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    when {
                        state.isLocked -> "Khoá — hoàn thành bài trước"
                        state.isCompleted -> "Đã hoàn thành"
                        else -> "Đánh dấu hoàn thành"
                    },
                )
            }
        }
    }
}

@Composable
private fun RowRadio(selected: Boolean, text: String, onClick: () -> Unit) {
    androidx.compose.foundation.layout.Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onClick, role = Role.RadioButton)
            .padding(vertical = 4.dp),
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Text(text, style = MaterialTheme.typography.bodyLarge)
    }
}
