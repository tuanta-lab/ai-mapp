package com.tienthong.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tienthong.app.data.model.Lesson
import com.tienthong.app.data.model.Post
import com.tienthong.app.data.model.Story
import com.tienthong.app.data.repository.CommunityRepository
import com.tienthong.app.data.repository.CommunitySort
import com.tienthong.app.data.repository.LessonRepository
import com.tienthong.app.data.repository.ProgressRepository
import com.tienthong.app.data.repository.StoryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val continueLesson: Lesson? = null,
    val latestStories: List<Story> = emptyList(),
    val hotPosts: List<Post> = emptyList(),
    val completedCount: Int = 0,
    val totalLessons: Int = 0,
)

class HomeViewModel(
    lessonRepository: LessonRepository,
    storyRepository: StoryRepository,
    communityRepository: CommunityRepository,
    progressRepository: ProgressRepository,
) : ViewModel() {

    private val allLessonsFlow = combine(
        lessonRepository.lessonsByCategory("saving"),
        lessonRepository.lessonsByCategory("investing"),
        lessonRepository.lessonsByCategory("debt"),
    ) { a, b, c -> a + b + c }

    val uiState: StateFlow<HomeUiState> = combine(
        allLessonsFlow,
        storyRepository.storiesByType(null),
        communityRepository.posts(CommunitySort.HOT, null),
        progressRepository.completedLessonIds,
    ) { lessons, stories, posts, completed ->
        val continueLesson = lessons
            .sortedBy { it.order }
            .firstOrNull { !completed.contains(it.id) }
        HomeUiState(
            continueLesson = continueLesson,
            latestStories = stories.take(3),
            hotPosts = posts.take(4),
            completedCount = completed.size,
            totalLessons = lessons.size,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState(),
    )
}
