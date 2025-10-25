package com.funnycombination.viewmodel.gameover.actions

sealed interface GameOverAction {
    data object ToMenuClicked: GameOverAction
    data object PlayAgainClicked: GameOverAction
}