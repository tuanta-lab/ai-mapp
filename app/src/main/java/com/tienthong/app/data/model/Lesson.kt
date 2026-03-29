package com.tienthong.app.data.model

data class Lesson(
    val id: String,
    val categoryId: String,
    val title: String,
    val description: String,
    val duration: Int,
    val thumbnailUrl: String,
    val videoUrl: String? = null,
    val contentMarkdown: String,
    val infographicUrl: String? = null,
    val quiz: Quiz? = null,
    val order: Int,
    val isPremium: Boolean = false,
)

data class Quiz(
    val questions: List<Question>,
)

data class Question(
    val id: String,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String,
)
