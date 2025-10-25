package com.funnycombination.viewmodel.game.actions

sealed interface GameAction {
    data object Start: GameAction
    data class EmojiClicked(val emoji: String): GameAction
    data object BackToMenuClicked: GameAction
}