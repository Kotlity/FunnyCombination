package com.funnycombination.model.splash

interface SplashRepository {

    suspend fun performStartupDelay()
}