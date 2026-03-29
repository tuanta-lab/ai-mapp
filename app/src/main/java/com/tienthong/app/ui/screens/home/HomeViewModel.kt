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
import com.tienthong.app.utils.LessonUnlock
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val continueLesson: Lesson? = null,
    /** true nếu [continueLesson] chưa mở (dữ liệu cũ / edge case). */
    val continueLessonLocked: Boolean = false,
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

    private val catalogFlow = combine(
        lessonRepository.categories(),
        allLessonsFlow,
    ) { cats, lessons ->
        cats to lessons
    }

    val uiState: StateFlow<HomeUiState> = combine(
        catalogFlow,
        storyRepository.storiesByType(null),
        communityRepository.posts(CommunitySort.HOT, null),
        progressRepository.completedLessonIds,
    ) { (cats, lessons), stories, posts, completed ->
        val catOrder = cats.associate { it.id to it.order }
        val ordered = LessonUnlock.globalLessonOrder(catOrder, lessons)
        val next = ordered.firstOrNull { !completed.contains(it.id) }
        val sameCat = lessons.filter { it.categoryId == next?.categoryId }
        val locked = next != null &&
            !LessonUnlock.isUnlocked(next, completed, sameCat)
        HomeUiState(
            continueLesson = next,
            continueLessonLocked = locked,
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
