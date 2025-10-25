package com.funnycombination.view.navigation

import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.funnycombination.view.main_menu.MainMenuScreen
import com.funnycombination.view.splash.SplashScreen
import com.funnycombination.viewmodel.splash.SplashViewModel
import com.funnycombination.viewmodel.main_menu.MainMenuViewModel
import com.funnycombination.view.game.GameScreen
import com.funnycombination.viewmodel.game.GameViewModel
import com.funnycombination.view.gameover.GameOverScreen
import com.funnycombination.viewmodel.gameover.GameOverViewModel
import com.funnycombination.view.highscore.HighScoreScreen
import com.funnycombination.viewmodel.highscore.HighScoreViewModel
import com.funnycombination.view.privacypolicy.PrivacyPolicyScreen
import com.funnycombination.viewmodel.privacypolicy.PrivacyPolicyViewModel

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val activity = LocalActivity.current!!

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = NavRoutes.Splash
    ) {
        composable<NavRoutes.Splash> {
            val splashViewModel = hiltViewModel<SplashViewModel>()

            val state by splashViewModel.uiState.collectAsState()

            SplashScreen(
                state = state,
                onAction = splashViewModel::onAction,
                onNavigateToMainMenu = {
                    navController.navigate(NavRoutes.MainMenu) {
                        popUpTo(NavRoutes.Splash) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoutes.MainMenu> {
            val mainMenuViewModel = hiltViewModel<MainMenuViewModel>()

            MainMenuScreen(
                events = mainMenuViewModel.eventsFlow,
                onAction = mainMenuViewModel::onAction,
                onNavigatePlay = {
                    navController.navigate(NavRoutes.Game)
                },
                onNavigateHighScore = {
                    navController.navigate(NavRoutes.HighScore)
                },
                onNavigatePrivacy = {
                    navController.navigate(NavRoutes.PrivacyPolicy)
                },
                onExit = {
                    activity.finish()
                }
            )
        }

        composable<NavRoutes.Game> {
            val gameViewModel = hiltViewModel<GameViewModel>()

            val state by gameViewModel.uiState.collectAsState()

            GameScreen(
                state = state,
                events = gameViewModel.eventsFlow,
                onAction = gameViewModel::onAction,
                onNavigateBackToMenu = {
                    navController.popBackStack()
                },
                onNavigateToGameOver = { level, isHigh ->
                    navController.navigate(NavRoutes.GameOver(level = level, isHighScore = isHigh))
                }
            )
        }

        composable<NavRoutes.GameOver> {
            val gameOverViewModel = hiltViewModel<GameOverViewModel>()

            val state by gameOverViewModel.uiState.collectAsState()

            GameOverScreen(
                state = state,
                events = gameOverViewModel.eventsFlow,
                onAction = gameOverViewModel::onAction,
                onNavigateToMenu = {
                    navController.navigate(NavRoutes.MainMenu) {
                        popUpTo(NavRoutes.MainMenu) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onNavigatePlayAgain = {
                    navController.navigate(NavRoutes.Game) {
                        popUpTo(NavRoutes.Game) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<NavRoutes.HighScore> {
            val highScoreViewModel = hiltViewModel<HighScoreViewModel>()

            val state by highScoreViewModel.uiState.collectAsState()

            HighScoreScreen(
                state = state,
                events = highScoreViewModel.eventsFlow,
                onAction = highScoreViewModel::onAction,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<NavRoutes.PrivacyPolicy> {
            val privacyPolicyViewModel = hiltViewModel<PrivacyPolicyViewModel>()

            PrivacyPolicyScreen(
                events = privacyPolicyViewModel.eventsFlow,
                onAction = privacyPolicyViewModel::onAction,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}