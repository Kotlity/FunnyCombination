package com.funnycombination.viewmodel.highscore.actions

sealed interface HighScoreAction {
    data object Start: HighScoreAction
    data object BackClicked: HighScoreAction
    data object ToggleSortClicked: HighScoreAction
}