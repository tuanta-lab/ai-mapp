package com.tienthong.app.ui.screens.learn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tienthong.app.data.model.LearnCategory
import com.tienthong.app.data.model.Lesson
import com.tienthong.app.data.repository.LessonRepository
import com.tienthong.app.data.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

data class LearnUiState(
    val categories: List<LearnCategory> = emptyList(),
    val selectedCategoryId: String = "saving",
    val lessons: List<Lesson> = emptyList(),
    val completedLessonIds: Set<String> = emptySet(),
)

class LearnViewModel(
    private val lessonRepository: LessonRepository,
    progressRepository: ProgressRepository,
) : ViewModel() {

    private val selectedCategory = MutableStateFlow("saving")

    private val lessonsForCategory = selectedCategory.flatMapLatest { id ->
        lessonRepository.lessonsByCategory(id)
    }

    val uiState: StateFlow<LearnUiState> = combine(
        lessonRepository.categories(),
        lessonsForCategory,
        progressRepository.completedLessonIds,
        selectedCategory,
    ) { cats, lessons, completed, catId ->
        LearnUiState(
            categories = cats.sortedBy { it.order },
            selectedCategoryId = catId,
            lessons = lessons,
            completedLessonIds = completed,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = LearnUiState(),
    )

    fun selectCategory(categoryId: String) {
        selectedCategory.value = categoryId
    }
}
