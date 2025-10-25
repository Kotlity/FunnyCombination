package com.funnycombination.viewmodel.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.funnycombination.model.game.GameRepository
import com.funnycombination.viewmodel.game.actions.GameAction
import com.funnycombination.viewmodel.game.events.GameEvent
import com.funnycombination.viewmodel.game.state.GameTransient
import com.funnycombination.viewmodel.game.state.GameUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class GameViewModel @Inject constructor(private val repository: GameRepository): ViewModel() {

    private val _uiState: MutableStateFlow<GameUiState> = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    private val eventsChannel: Channel<GameEvent> = Channel(Channel.BUFFERED)
    val eventsFlow = eventsChannel.receiveAsFlow()

    private val sequence: MutableList<String> = mutableListOf()
    private var showJob: Job? = null

    fun onAction(action: GameAction) {
        when(action) {
            GameAction.Start -> startGame()
            is GameAction.EmojiClicked -> onEmojiClicked(action.emoji)
            GameAction.BackToMenuClicked -> sendEvent(GameEvent.NavigateBackToMenu)
        }
    }

    private fun startGame() {
        sequence.clear()
        _uiState.update { GameUiState(level = 1, emojis = repository.getAvailableEmojis()) }
        extendSequenceAndShow()
    }

    private fun extendSequenceAndShow() {
        sequence.add(repository.generateRandomEmoji())
        _uiState.update { it.copy(isShowingSequence = true, inputEnabled = false) }
        showSequence()
    }

    private fun showSequence() {
        showJob?.cancel()
        showJob = viewModelScope.launch {
            val startIndex = if (_uiState.value.level > 1) sequence.lastIndex else 0
            for (i in startIndex..sequence.lastIndex) {
                val emoji = sequence[i]
                _uiState.update { it.copy(shownEmoji = emoji) }
                delay(1000L)
                _uiState.update { it.copy(shownEmoji = null) }
                delay(150L)
            }
            _uiState.update { it.copy(isShowingSequence = false, inputEnabled = true, playerInput = emptyList()) }
        }
    }

    private fun onEmojiClicked(emoji: String) {
        if (!_uiState.value.inputEnabled) return
        viewModelScope.launch {
            val newInput = _uiState.value.playerInput + emoji
            _uiState.update { it.copy(inputEnabled = false, playerInput = newInput, shownEmoji = emoji) }
            delay(1000L)

            val idx = newInput.lastIndex
            val isCorrect = sequence[idx] == emoji
            if (!isCorrect) {
                gameOver()
                return@launch
            }

            if (newInput.size == sequence.size) {
                val nextLevel = _uiState.value.level + 1
                _uiState.update { it.copy(level = nextLevel, inputEnabled = false, shownEmoji = null, playerInput = emptyList(), transientMessage = GameTransient.LevelUp) }
                launch {
                    delay(800L)
                    _uiState.update { it.copy(transientMessage = null) }
                    extendSequenceAndShow()
                }
            } else {
                _uiState.update { it.copy(shownEmoji = null, inputEnabled = true) }
            }
        }
    }

    private fun gameOver() {
        viewModelScope.launch {
            _uiState.update { it.copy(transientMessage = GameTransient.Wrong) }
            delay(800L)
            val level = _uiState.value.level - 1
            val isHigh = repository.saveIfBestAndReturnIsHighScore(level)
            eventsChannel.send(GameEvent.GameOver(level = level, isHighScore = isHigh))
        }
    }

    private fun sendEvent(event: GameEvent) {
        viewModelScope.launch { eventsChannel.send(event) }
    }
}