package com.funnycombination.view.gameover

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.funnycombination.R
import com.funnycombination.view.common.AppGradientBackground
import com.funnycombination.view.PressScale
import com.funnycombination.viewmodel.gameover.actions.GameOverAction
import com.funnycombination.viewmodel.gameover.events.GameOverEvent
import com.funnycombination.viewmodel.gameover.state.GameOverUiState
import kotlinx.coroutines.flow.Flow

@Composable
fun GameOverScreen(
    modifier: Modifier = Modifier,
    state: GameOverUiState,
    events: Flow<GameOverEvent>,
    onAction: (GameOverAction) -> Unit,
    onNavigateToMenu: () -> Unit,
    onNavigatePlayAgain: () -> Unit,
) {

    val menuInteraction = remember { MutableInteractionSource() }

    val againInteraction = remember { MutableInteractionSource() }

    BackHandler {}

    LaunchedEffect(Unit) {
        events.collect { e ->
            when (e) {
                GameOverEvent.NavigatePlayAgain -> onNavigatePlayAgain()
                GameOverEvent.NavigateToMenu -> onNavigateToMenu()
            }
        }
    }

    AppGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.game_over),
                        style = MaterialTheme.typography.headlineLarge
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Level: ${state.level}",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    if (state.isHighScore) {
                        Text(
                            text = stringResource(R.string.high_score),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PressScale(interactionSource = menuInteraction) { scaleModifier ->
                    Button(
                        modifier = scaleModifier,
                        onClick = { onAction(GameOverAction.ToMenuClicked) },
                        interactionSource = menuInteraction,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    ) {
                        Text(text = stringResource(R.string.go_to_menu))
                    }
                }
                PressScale(interactionSource = againInteraction) { scaleModifier ->
                    Button(
                        modifier = scaleModifier,
                        onClick = { onAction(GameOverAction.PlayAgainClicked) },
                        interactionSource = againInteraction,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    ) {
                        Text(text = stringResource(R.string.play_again))
                    }
                }
            }
        }
    }
}