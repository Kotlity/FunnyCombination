package com.funnycombination.di

import com.funnycombination.model.game.DefaultGameRepository
import com.funnycombination.model.game.GameRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class GameModule {
    @Binds
    @Singleton
    abstract fun bindGameRepository(impl: DefaultGameRepository): GameRepository
}