package com.funnycombination.model.splash

import javax.inject.Inject
import kotlinx.coroutines.delay

class DefaultSplashRepository @Inject constructor(): SplashRepository {

    override suspend fun performStartupDelay() {
        delay(3000L)
    }
}