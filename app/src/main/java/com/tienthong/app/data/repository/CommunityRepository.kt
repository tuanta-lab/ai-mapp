package com.tienthong.app.data.repository

import com.tienthong.app.data.model.Comment
import com.tienthong.app.data.model.Post

enum class CommunitySort {
    NEW,
    HOT,
}

interface CommunityRepository {
    fun posts(sort: CommunitySort, categoryId: String?): kotlinx.coroutines.flow.Flow<List<Post>>
    suspend fun getPost(postId: String): Post?
    fun commentsFor(postId: String): kotlinx.coroutines.flow.Flow<List<Comment>>
    suspend fun addComment(postId: String, content: String, parentId: String?, authorName: String)
    suspend fun createPost(title: String, content: String, category: String, authorName: String)
    suspend fun toggleUpvote(postId: String): Int
}
