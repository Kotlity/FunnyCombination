package com.funnycombination.model.highscore

import com.funnycombination.model.highscore.db.HighScoreDao
import com.funnycombination.model.highscore.mappers.toUiModels
import com.funnycombination.model.highscore.ui.HighScoreUiModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultHighScoreRepository @Inject constructor(private val highScoreDao: HighScoreDao): HighScoreRepository {

    override fun observeHighScores(): Flow<List<HighScoreUiModel>> =
        highScoreDao.observeAllSorted().map { list ->
            list.toUiModels()
        }
}