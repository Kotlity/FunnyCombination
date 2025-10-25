package com.funnycombination.viewmodel.highscore.state

import com.funnycombination.model.highscore.ui.HighScoreUiModel

data class HighScoreUiState(
    val isLoading: Boolean = true,
    val items: List<HighScoreUiModel> = emptyList(),
    val isSortedDesc: Boolean = true
)