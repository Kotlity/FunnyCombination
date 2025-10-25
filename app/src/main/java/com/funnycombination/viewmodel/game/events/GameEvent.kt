package com.funnycombination.viewmodel.game.events

sealed interface GameEvent {
    data object NavigateBackToMenu: GameEvent
    data class GameOver(val level: Int, val isHighScore: Boolean): GameEvent
}