package com.funnycombination.di

import com.funnycombination.model.highscore.DefaultHighScoreRepository
import com.funnycombination.model.highscore.HighScoreRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HighScoreModule {
    @Binds
    @Singleton
    abstract fun bindHighScoreRepository(impl: DefaultHighScoreRepository): HighScoreRepository
}