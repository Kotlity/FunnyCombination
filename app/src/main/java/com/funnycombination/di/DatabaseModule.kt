package com.funnycombination.di

import android.content.Context
import androidx.room.Room
import com.funnycombination.model.highscore.db.FunnyCombinationDatabase
import com.funnycombination.model.highscore.db.HighScoreDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FunnyCombinationDatabase =
        Room.databaseBuilder(
            context,
            FunnyCombinationDatabase::class.java,
            "funny_combination.db"
        )
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideHighScoreDao(db: FunnyCombinationDatabase): HighScoreDao = db.highScoreDao()
}