package com.funnycombination.model.highscore.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [HighScoreEntity::class],
    version = 1,
    exportSchema = true
)
abstract class FunnyCombinationDatabase: RoomDatabase() {
    abstract fun highScoreDao(): HighScoreDao
}