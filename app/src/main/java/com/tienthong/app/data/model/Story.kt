package com.tienthong.app.data.model

data class Story(
    val id: String,
    val title: String,
    val description: String,
    val thumbnailUrl: String,
    val type: StoryType,
    val chapters: List<Chapter>? = null,
    val videoUrl: String? = null,
    val duration: Int? = null,
    val createdAt: Long,
)

enum class StoryType {
    COMIC,
    ANIMATION,
}

data class Chapter(
    val id: String,
    val chapterNumber: Int,
    val title: String,
    val panels: List<String>,
)
