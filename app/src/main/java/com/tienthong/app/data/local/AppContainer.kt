package com.tienthong.app.data.local

import android.content.Context
import com.tienthong.app.data.repository.AuthRepository
import com.tienthong.app.data.repository.CommunityRepository
import com.tienthong.app.data.repository.LessonRepository
import com.tienthong.app.data.repository.MockAuthRepository
import com.tienthong.app.data.repository.MockCommunityRepository
import com.tienthong.app.data.repository.MockLessonRepository
import com.tienthong.app.data.repository.MockProgressRepository
import com.tienthong.app.data.repository.MockStoryRepository
import com.tienthong.app.data.repository.ProgressRepository
import com.tienthong.app.data.repository.StoryRepository

class AppContainer(context: Context) {
    private val prefs = OnboardingPreferences(context)

    val progressRepository: ProgressRepository = MockProgressRepository(prefs.dataStore)
    val authRepository: AuthRepository = MockAuthRepository()
    val lessonRepository: LessonRepository = MockLessonRepository()
    val storyRepository: StoryRepository = MockStoryRepository()
    val communityRepository: CommunityRepository = MockCommunityRepository()

    val onboardingPreferences: OnboardingPreferences = prefs
}
