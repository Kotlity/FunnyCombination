package com.funnycombination.viewmodel.main_menu.events

sealed interface MainMenuEvent {
    data object NavigatePlay: MainMenuEvent
    data object NavigateHighScore: MainMenuEvent
    data object NavigatePrivacyPolicy: MainMenuEvent
    data object Exit: MainMenuEvent
}