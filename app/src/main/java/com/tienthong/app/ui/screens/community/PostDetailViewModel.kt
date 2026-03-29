package com.tienthong.app.ui.screens.community

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tienthong.app.data.model.Comment
import com.tienthong.app.data.model.Post
import com.tienthong.app.data.repository.CommunityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PostDetailUiState(
    val post: Post? = null,
    val comments: List<Comment> = emptyList(),
)

class PostDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val communityRepository: CommunityRepository,
) : ViewModel() {

    private val postId: String = checkNotNull(savedStateHandle["postId"])
    private val postFlow = MutableStateFlow<Post?>(null)

    init {
        viewModelScope.launch {
            postFlow.value = communityRepository.getPost(postId)
        }
    }

    val uiState: StateFlow<PostDetailUiState> = combine(
        postFlow,
        communityRepository.commentsFor(postId),
    ) { post, comments ->
        PostDetailUiState(post = post, comments = comments)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PostDetailUiState(),
    )

    fun refreshPost() {
        viewModelScope.launch {
            postFlow.value = communityRepository.getPost(postId)
        }
    }

    fun addComment(text: String, parentId: String?, authorName: String) {
        viewModelScope.launch {
            communityRepository.addComment(postId, text, parentId, authorName)
            refreshPost()
        }
    }

    fun upvote() {
        viewModelScope.launch {
            communityRepository.toggleUpvote(postId)
            refreshPost()
        }
    }
}
