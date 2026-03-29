package com.tienthong.app.data.repository

import com.tienthong.app.data.local.MockCatalog
import com.tienthong.app.data.model.LearnCategory
import com.tienthong.app.data.model.Lesson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class MockLessonRepository : LessonRepository {
    override fun categories(): Flow<List<LearnCategory>> = flowOf(MockCatalog.categories)

    override fun lessonsByCategory(categoryId: String): Flow<List<Lesson>> =
        flowOf(MockCatalog.lessons.filter { it.categoryId == categoryId }.sortedBy { it.order })

    override suspend fun getLesson(lessonId: String): Lesson? =
        MockCatalog.lessons.find { it.id == lessonId }
}
