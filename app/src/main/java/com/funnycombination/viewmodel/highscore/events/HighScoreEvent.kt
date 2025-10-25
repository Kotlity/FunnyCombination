package com.funnycombination.viewmodel.highscore.events

sealed interface HighScoreEvent {
    data object NavigateBack: HighScoreEvent
}