package com.tienthong.app.data.repository

import com.tienthong.app.data.model.LearnCategory
import com.tienthong.app.data.model.Lesson
import kotlinx.coroutines.flow.Flow

interface LessonRepository {
    fun categories(): Flow<List<LearnCategory>>
    fun lessonsByCategory(categoryId: String): Flow<List<Lesson>>
    suspend fun getLesson(lessonId: String): Lesson?
}
