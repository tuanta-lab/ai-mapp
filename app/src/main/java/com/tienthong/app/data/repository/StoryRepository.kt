package com.tienthong.app.data.repository

import com.tienthong.app.data.model.Story
import com.tienthong.app.data.model.StoryType
import kotlinx.coroutines.flow.Flow

interface StoryRepository {
    fun storiesByType(type: StoryType?): Flow<List<Story>>
    suspend fun getStory(storyId: String): Story?
}
