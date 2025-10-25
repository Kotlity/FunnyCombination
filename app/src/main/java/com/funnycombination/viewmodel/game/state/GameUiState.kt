package com.funnycombination.viewmodel.game.state

data class GameUiState(
    val level: Int = 1,
    val isShowingSequence: Boolean = false,
    val shownEmoji: String? = null,
    val inputEnabled: Boolean = false,
    val playerInput: List<String> = emptyList(),
    val emojis: List<String> = emptyList(),
    val transientMessage: GameTransient? = null
)