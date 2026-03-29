package com.tienthong.app.data.repository

import com.tienthong.app.data.local.MockCatalog
import com.tienthong.app.data.model.Story
import com.tienthong.app.data.model.StoryType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class MockStoryRepository : StoryRepository {
    override fun storiesByType(type: StoryType?): Flow<List<Story>> {
        val list = if (type == null) MockCatalog.stories else MockCatalog.stories.filter { it.type == type }
        return flowOf(list.sortedByDescending { it.createdAt })
    }

    override suspend fun getStory(storyId: String): Story? =
        MockCatalog.stories.find { it.id == storyId }
}
