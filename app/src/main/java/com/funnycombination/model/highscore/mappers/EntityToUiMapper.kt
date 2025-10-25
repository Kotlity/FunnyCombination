package com.funnycombination.model.highscore.mappers

import com.funnycombination.model.highscore.db.HighScoreEntity
import com.funnycombination.model.highscore.ui.HighScoreUiModel

fun HighScoreEntity.toUiModel(): HighScoreUiModel = HighScoreUiModel(
    id = id,
    dateFormatted = formatDateMillisToYMD(dateMillis),
    comboLength = comboLength
)

fun List<HighScoreEntity>.toUiModels(): List<HighScoreUiModel> = map { it.toUiModel() }