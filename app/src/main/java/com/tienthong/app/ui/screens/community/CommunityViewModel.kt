package com.tienthong.app.ui.screens.community

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tienthong.app.data.model.Post
import com.tienthong.app.data.repository.CommunityRepository
import com.tienthong.app.data.repository.CommunitySort
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

data class CommunityUiState(
    val sort: CommunitySort = CommunitySort.NEW,
    val categoryId: String? = null,
    val posts: List<Post> = emptyList(),
)

class CommunityViewModel(
    private val communityRepository: CommunityRepository,
) : ViewModel() {

    private val sortFlow = MutableStateFlow(CommunitySort.NEW)
    private val categoryFlow = MutableStateFlow<String?>(null)

    private val postsFlow = combine(sortFlow, categoryFlow) { sort, cat ->
        sort to cat
    }.flatMapLatest { (sort, cat) ->
        communityRepository.posts(sort, cat)
    }

    val uiState: StateFlow<CommunityUiState> = combine(
        postsFlow,
        sortFlow,
        categoryFlow,
    ) { posts, sort, cat ->
        CommunityUiState(sort = sort, categoryId = cat, posts = posts)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CommunityUiState(),
    )

    fun setSort(sort: CommunitySort) {
        sortFlow.value = sort
    }

    fun setCategory(categoryId: String?) {
        categoryFlow.value = categoryId
    }
}
