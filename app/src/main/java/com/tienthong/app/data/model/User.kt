package com.tienthong.app.data.model

data class User(
    val id: String,
    val email: String,
    val displayName: String,
    val avatarUrl: String? = null,
    val bio: String? = null,
    val createdAt: Long,
    val completedLessons: List<String> = emptyList(),
    val readStories: List<String> = emptyList(),
    val bookmarks: List<String> = emptyList(),
)
