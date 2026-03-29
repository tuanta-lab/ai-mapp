package com.tienthong.app.data.repository

import kotlinx.coroutines.flow.Flow

interface ProgressRepository {
    val completedLessonIds: Flow<Set<String>>
    val readStoryIds: Flow<Set<String>>

    suspend fun markLessonCompleted(lessonId: String)
    suspend fun markStoryRead(storyId: String)
}
