package com.funnycombination.view.navigation

import kotlinx.serialization.Serializable

sealed interface NavRoutes {
    @Serializable
    data object Splash: NavRoutes
    @Serializable
    data object MainMenu: NavRoutes
    @Serializable
    data object Game: NavRoutes
    @Serializable
    data class GameOver(val level: Int, val isHighScore: Boolean): NavRoutes
    @Serializable
    data object HighScore: NavRoutes
    @Serializable
    data object PrivacyPolicy: NavRoutes
}