package com.funnycombination.view.main_menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.funnycombination.R
import com.funnycombination.view.common.AppGradientBackground
import com.funnycombination.view.main_menu.components.MainMenuButton
import com.funnycombination.view.main_menu.components.MainMenuTitle
import com.funnycombination.viewmodel.main_menu.actions.MainMenuAction
import com.funnycombination.viewmodel.main_menu.events.MainMenuEvent
import kotlinx.coroutines.flow.Flow

@Composable
fun MainMenuScreen(
    modifier: Modifier = Modifier,
    events: Flow<MainMenuEvent>,
    onAction: (MainMenuAction) -> Unit,
    onNavigatePlay: () -> Unit,
    onNavigateHighScore: () -> Unit,
    onNavigatePrivacy: () -> Unit,
    onExit: () -> Unit,
) {
    LaunchedEffect(Unit) {
        events.collect { event ->
            when (event) {
                MainMenuEvent.NavigatePlay -> onNavigatePlay()
                MainMenuEvent.NavigateHighScore -> onNavigateHighScore()
                MainMenuEvent.NavigatePrivacyPolicy -> onNavigatePrivacy()
                MainMenuEvent.Exit -> onExit()
            }
        }
    }

    AppGradientBackground(modifier = modifier, contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MainMenuTitle(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp, bottom = 8.dp)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    MainMenuButton(textRes = R.string.play) {
                        onAction(MainMenuAction.PlayClicked)
                    }
                    MainMenuButton(textRes = R.string.high_score) {
                        onAction(MainMenuAction.HighScoreClicked)
                    }
                    MainMenuButton(textRes = R.string.privacy_policy) {
                        onAction(MainMenuAction.PrivacyPolicyClicked)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    MainMenuButton(textRes = R.string.exit) {
                        onAction(MainMenuAction.ExitClicked)
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}