package com.funnycombination.viewmodel.highscore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.funnycombination.model.highscore.HighScoreRepository
import com.funnycombination.viewmodel.highscore.actions.HighScoreAction
import com.funnycombination.viewmodel.highscore.events.HighScoreEvent
import com.funnycombination.viewmodel.highscore.state.HighScoreUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class HighScoreViewModel @Inject constructor(private val repository: HighScoreRepository): ViewModel() {

    private val _uiState: MutableStateFlow<HighScoreUiState> = MutableStateFlow(HighScoreUiState())
    val uiState: StateFlow<HighScoreUiState> = _uiState.asStateFlow()

    private val eventsChannel: Channel<HighScoreEvent> = Channel(Channel.BUFFERED)
    val eventsFlow = eventsChannel.receiveAsFlow()

    fun onAction(action: HighScoreAction) {
        when(action) {
            HighScoreAction.Start -> observeScores()
            HighScoreAction.BackClicked -> sendEvent(HighScoreEvent.NavigateBack)
            HighScoreAction.ToggleSortClicked -> toggleSort()
        }
    }

    private fun observeScores() {
        if (!_uiState.value.isLoading) return
        viewModelScope.launch {
            repository.observeHighScores().collectLatest { list ->
                val sorted = if (_uiState.value.isSortedDesc) list else list.asReversed()
                _uiState.update { it.copy(isLoading = false, items = sorted) }
            }
        }
    }

    private fun toggleSort() {
        val desc = !_uiState.value.isSortedDesc
        val items = _uiState.value.items.reversed()
        _uiState.update { it.copy(isSortedDesc = desc, items = items) }
    }

    private fun sendEvent(event: HighScoreEvent) {
        viewModelScope.launch { eventsChannel.send(event) }
    }
}