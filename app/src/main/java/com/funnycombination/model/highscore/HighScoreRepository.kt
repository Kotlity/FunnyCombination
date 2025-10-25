package com.funnycombination.model.highscore

import com.funnycombination.model.highscore.ui.HighScoreUiModel
import kotlinx.coroutines.flow.Flow

interface HighScoreRepository {

    fun observeHighScores(): Flow<List<HighScoreUiModel>>
}