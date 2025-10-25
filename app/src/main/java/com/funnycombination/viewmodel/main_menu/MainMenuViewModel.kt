package com.funnycombination.viewmodel.main_menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.funnycombination.viewmodel.main_menu.actions.MainMenuAction
import com.funnycombination.viewmodel.main_menu.events.MainMenuEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MainMenuViewModel @Inject constructor(): ViewModel() {

    private val eventsChannel: Channel<MainMenuEvent> = Channel(Channel.BUFFERED)
    val eventsFlow = eventsChannel.receiveAsFlow()

    fun onAction(action: MainMenuAction) {
        when(action) {
            MainMenuAction.PlayClicked -> sendEvent(MainMenuEvent.NavigatePlay)
            MainMenuAction.HighScoreClicked -> sendEvent(MainMenuEvent.NavigateHighScore)
            MainMenuAction.PrivacyPolicyClicked -> sendEvent(MainMenuEvent.NavigatePrivacyPolicy)
            MainMenuAction.ExitClicked -> sendEvent(MainMenuEvent.Exit)
        }
    }

    private fun sendEvent(event: MainMenuEvent) {
        viewModelScope.launch { eventsChannel.send(event) }
    }
}