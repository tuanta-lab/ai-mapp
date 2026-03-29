package com.tienthong.app.utils

import com.tienthong.app.data.model.Lesson

/**
 * Trong mỗi chủ đề: bài [order] chỉ mở khi bài [order - 1] đã hoàn thành (hoặc là bài đầu tiên).
 */
object LessonUnlock {

    fun isUnlocked(
        lesson: Lesson,
        completedLessonIds: Set<String>,
        lessonsInSameCategory: List<Lesson>,
    ): Boolean {
        val sorted = lessonsInSameCategory.sortedBy { it.order }
        val idx = sorted.indexOfFirst { it.id == lesson.id }
        if (idx <= 0) return true
        return completedLessonIds.contains(sorted[idx - 1].id)
    }

    /** Thứ tự học gợi ý: theo [LearnCategory.order], rồi [Lesson.order]. */
    fun globalLessonOrder(
        categoryOrderById: Map<String, Int>,
        allLessons: List<Lesson>,
    ): List<Lesson> {
        return allLessons.sortedWith(
            compareBy<Lesson>(
                { categoryOrderById[it.categoryId] ?: Int.MAX_VALUE },
                { it.order },
            ),
        )
    }
}
