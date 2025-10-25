package com.funnycombination.viewmodel.gameover.events

sealed interface GameOverEvent {
    data object NavigateToMenu: GameOverEvent
    data object NavigatePlayAgain: GameOverEvent
}