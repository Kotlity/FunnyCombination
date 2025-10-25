package com.funnycombination.model.highscore.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HighScoreDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(score: HighScoreEntity): Long

    @Query("SELECT * FROM HighScoreEntity ORDER BY comboLength DESC, dateMillis DESC")
    fun observeAllSorted(): Flow<List<HighScoreEntity>>

    @Query("SELECT MAX(comboLength) FROM HighScoreEntity")
    suspend fun getMaxCombo(): Int?
}