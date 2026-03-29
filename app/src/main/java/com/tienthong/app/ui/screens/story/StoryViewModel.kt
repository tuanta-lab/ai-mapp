package com.tienthong.app.ui.screens.story

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tienthong.app.data.model.Story
import com.tienthong.app.data.model.StoryType
import com.tienthong.app.data.repository.ProgressRepository
import com.tienthong.app.data.repository.StoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

data class StoryUiState(
    val tab: StoryType = StoryType.COMIC,
    val stories: List<Story> = emptyList(),
    val readStoryIds: Set<String> = emptySet(),
)

class StoryViewModel(
    private val storyRepository: StoryRepository,
    progressRepository: ProgressRepository,
) : ViewModel() {

    private val tabFlow = MutableStateFlow(StoryType.COMIC)

    private val storiesFlow = tabFlow.flatMapLatest { type ->
        storyRepository.storiesByType(type)
    }

    val uiState: StateFlow<StoryUiState> = combine(
        storiesFlow,
        progressRepository.readStoryIds,
        tabFlow,
    ) { stories, read, tab ->
        StoryUiState(tab = tab, stories = stories, readStoryIds = read)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StoryUiState(),
    )

    fun selectTab(type: StoryType) {
        tabFlow.value = type
    }
}
