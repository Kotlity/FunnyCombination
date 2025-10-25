package com.funnycombination.di

import com.funnycombination.model.splash.DefaultSplashRepository
import com.funnycombination.model.splash.SplashRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SplashModule {

    @Binds
    @Singleton
    abstract fun bindSplashRepository(impl: DefaultSplashRepository): SplashRepository
}