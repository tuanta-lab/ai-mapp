package com.tienthong.app.ui.screens.learn

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tienthong.app.data.model.Lesson
import com.tienthong.app.data.repository.LessonRepository
import com.tienthong.app.data.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LessonDetailUiState(
    val lesson: Lesson? = null,
    val isCompleted: Boolean = false,
    val quizAnswers: Map<String, Int> = emptyMap(),
)

class LessonDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val lessonRepository: LessonRepository,
    private val progressRepository: ProgressRepository,
) : ViewModel() {

    private val lessonId: String = checkNotNull(savedStateHandle["lessonId"])
    private val lessonFlow = MutableStateFlow<Lesson?>(null)
    private val quizSelections = MutableStateFlow<Map<String, Int>>(emptyMap())

    init {
        viewModelScope.launch {
            lessonFlow.value = lessonRepository.getLesson(lessonId)
        }
    }

    val uiState: StateFlow<LessonDetailUiState> = combine(
        lessonFlow,
        progressRepository.completedLessonIds,
        quizSelections,
    ) { lesson, completed, answers ->
        LessonDetailUiState(
            lesson = lesson,
            isCompleted = completed.contains(lessonId),
            quizAnswers = answers,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = LessonDetailUiState(),
    )

    fun selectQuizAnswer(questionId: String, optionIndex: Int) {
        quizSelections.value = quizSelections.value + (questionId to optionIndex)
    }

    fun completeLesson() {
        viewModelScope.launch {
            progressRepository.markLessonCompleted(lessonId)
        }
    }
}
