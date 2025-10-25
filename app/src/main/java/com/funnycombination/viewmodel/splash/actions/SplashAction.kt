package com.funnycombination.viewmodel.splash.actions

sealed interface SplashAction {
    data object Start: SplashAction
    data object OnTimeout: SplashAction
    data object NavigationHandled: SplashAction
}