package com.funnycombination.viewmodel.gameover

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.funnycombination.view.navigation.NavRoutes
import com.funnycombination.viewmodel.gameover.actions.GameOverAction
import com.funnycombination.viewmodel.gameover.events.GameOverEvent
import com.funnycombination.viewmodel.gameover.state.GameOverUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class GameOverViewModel @Inject constructor(savedStateHandle: SavedStateHandle): ViewModel() {

    private val route = savedStateHandle.toRoute<NavRoutes.GameOver>()

    private val _uiState = MutableStateFlow(GameOverUiState(level = route.level, isHighScore = route.isHighScore))
    val uiState: StateFlow<GameOverUiState> = _uiState.asStateFlow()

    private val eventsChannel = Channel<GameOverEvent>(Channel.BUFFERED)
    val eventsFlow = eventsChannel.receiveAsFlow()

    fun onAction(action: GameOverAction) {
        when(action) {
            GameOverAction.PlayAgainClicked -> sendEvent(GameOverEvent.NavigatePlayAgain)
            GameOverAction.ToMenuClicked -> sendEvent(GameOverEvent.NavigateToMenu)
        }
    }

    private fun sendEvent(event: GameOverEvent) {
        viewModelScope.launch { eventsChannel.send(event) }
    }
}