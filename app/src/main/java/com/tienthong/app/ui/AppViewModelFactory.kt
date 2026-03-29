package com.tienthong.app.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import com.tienthong.app.TienThongApp
import com.tienthong.app.ui.screens.community.CommunityViewModel
import com.tienthong.app.ui.screens.community.PostDetailViewModel
import com.tienthong.app.ui.screens.home.HomeViewModel
import com.tienthong.app.ui.screens.learn.LearnViewModel
import com.tienthong.app.ui.screens.learn.LessonDetailViewModel
import com.tienthong.app.ui.screens.profile.ProfileViewModel
import com.tienthong.app.ui.screens.story.StoryViewModel

class AppViewModelFactory(
    private val application: TienThongApp,
) : ViewModelProvider.Factory {

    private val c get() = application.container

    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        val handle: SavedStateHandle = extras.createSavedStateHandle()
        @Suppress("UNCHECKED_CAST")
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(
                c.lessonRepository,
                c.storyRepository,
                c.communityRepository,
                c.progressRepository,
            )

            modelClass.isAssignableFrom(LearnViewModel::class.java) -> LearnViewModel(
                c.lessonRepository,
                c.progressRepository,
            )

            modelClass.isAssignableFrom(LessonDetailViewModel::class.java) -> LessonDetailViewModel(
                handle,
                c.lessonRepository,
                c.progressRepository,
            )

            modelClass.isAssignableFrom(StoryViewModel::class.java) -> StoryViewModel(
                c.storyRepository,
                c.progressRepository,
            )

            modelClass.isAssignableFrom(CommunityViewModel::class.java) -> CommunityViewModel(
                c.communityRepository,
            )

            modelClass.isAssignableFrom(PostDetailViewModel::class.java) -> PostDetailViewModel(
                handle,
                c.communityRepository,
            )

            modelClass.isAssignableFrom(ProfileViewModel::class.java) -> ProfileViewModel(
                c.authRepository,
                c.progressRepository,
                c.communityRepository,
            )

            else -> throw IllegalArgumentException("Unknown VM: ${modelClass.name}")
        } as T
    }
}
