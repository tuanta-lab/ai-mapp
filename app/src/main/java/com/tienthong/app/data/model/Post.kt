package com.tienthong.app.data.model

data class Post(
    val id: String,
    val authorId: String,
    val authorName: String,
    val authorAvatarUrl: String?,
    val title: String,
    val content: String,
    val category: String,
    val upvotes: Int = 0,
    val commentCount: Int = 0,
    val createdAt: Long,
    val updatedAt: Long? = null,
)

data class Comment(
    val id: String,
    val postId: String,
    val authorId: String,
    val authorName: String,
    val authorAvatarUrl: String?,
    val content: String,
    val parentCommentId: String? = null,
    val upvotes: Int = 0,
    val createdAt: Long,
)
