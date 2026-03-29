package com.tienthong.app.data.repository

import com.tienthong.app.data.local.MockCatalog
import com.tienthong.app.data.model.Comment
import com.tienthong.app.data.model.Post
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import java.util.UUID

class MockCommunityRepository : CommunityRepository {

    private val postsState = MutableStateFlow(MockCatalog.posts.toMutableList())
    private val commentsState =
        MutableStateFlow(MockCatalog.commentsByPost.toMutableMap())

    override fun posts(sort: CommunitySort, categoryId: String?): Flow<List<Post>> =
        postsState.map { list ->
            val filtered =
                if (categoryId == null) list else list.filter { it.category == categoryId }
            when (sort) {
                CommunitySort.NEW -> filtered.sortedByDescending { it.createdAt }
                CommunitySort.HOT -> filtered.sortedByDescending { it.upvotes }
            }
        }

    override suspend fun getPost(postId: String): Post? =
        postsState.value.find { it.id == postId }

    override fun commentsFor(postId: String): Flow<List<Comment>> =
        commentsState.map { it[postId].orEmpty().sortedBy { c -> c.createdAt } }

    override suspend fun addComment(
        postId: String,
        content: String,
        parentId: String?,
        authorName: String,
    ) {
        val comment = Comment(
            id = UUID.randomUUID().toString(),
            postId = postId,
            authorId = "guest_1",
            authorName = authorName,
            authorAvatarUrl = null,
            content = content,
            parentCommentId = parentId,
            upvotes = 0,
            createdAt = System.currentTimeMillis(),
        )
        commentsState.value = commentsState.value.toMutableMap().apply {
            val cur = this[postId].orEmpty().toMutableList()
            cur.add(comment)
            this[postId] = cur
        }
        postsState.value = postsState.value.map { p ->
            if (p.id == postId) p.copy(commentCount = p.commentCount + 1) else p
        }.toMutableList()
    }

    override suspend fun createPost(title: String, content: String, category: String, authorName: String) {
        val post = Post(
            id = UUID.randomUUID().toString(),
            authorId = "guest_1",
            authorName = authorName,
            authorAvatarUrl = "https://picsum.photos/seed/newpost/128/128",
            title = title,
            content = content,
            category = category,
            upvotes = 0,
            commentCount = 0,
            createdAt = System.currentTimeMillis(),
        )
        postsState.value = (mutableListOf(post) + postsState.value).toMutableList()
    }

    override suspend fun toggleUpvote(postId: String): Int {
        var newVotes = 0
        postsState.value = postsState.value.map { p ->
            if (p.id == postId) {
                val u = p.upvotes + 1
                newVotes = u
                p.copy(upvotes = u)
            } else {
                p
            }
        }.toMutableList()
        return newVotes
    }
}
