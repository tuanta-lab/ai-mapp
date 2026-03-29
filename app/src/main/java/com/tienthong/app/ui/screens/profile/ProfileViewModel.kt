package com.tienthong.app.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tienthong.app.data.model.User
import com.tienthong.app.data.repository.AuthRepository
import com.tienthong.app.data.repository.CommunityRepository
import com.tienthong.app.data.repository.CommunitySort
import com.tienthong.app.data.repository.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class ProfileUiState(
    val user: User? = null,
    val postCountEstimate: Int = 0,
)

class ProfileViewModel(
    authRepository: AuthRepository,
    progressRepository: ProgressRepository,
    communityRepository: CommunityRepository,
) : ViewModel() {

    val uiState: StateFlow<ProfileUiState> = combine(
        authRepository.currentUser,
        progressRepository.completedLessonIds,
        progressRepository.readStoryIds,
        communityRepository.posts(CommunitySort.NEW, null),
    ) { user, lessons, stories, posts ->
        val postCount = posts.count { it.authorId == "guest_1" }
        val enriched = user?.copy(
            completedLessons = lessons.toList(),
            readStories = stories.toList(),
        )
        ProfileUiState(user = enriched, postCountEstimate = postCount)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProfileUiState(),
    )
}
