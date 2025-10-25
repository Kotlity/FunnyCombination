package com.funnycombination.view.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.funnycombination.R
import com.funnycombination.view.common.AppGradientBackground
import com.funnycombination.view.game.components.EmojiBoard
import com.funnycombination.view.game.components.EmojiPicker
import com.funnycombination.viewmodel.game.actions.GameAction
import com.funnycombination.viewmodel.game.events.GameEvent
import com.funnycombination.viewmodel.game.state.GameUiState
import com.funnycombination.viewmodel.game.state.toString
import kotlinx.coroutines.flow.Flow

@Composable
fun GameScreen(
    modifier: Modifier = Modifier,
    state: GameUiState,
    events: Flow<GameEvent>,
    onAction: (GameAction) -> Unit,
    onNavigateBackToMenu: () -> Unit,
    onNavigateToGameOver: (Int, Boolean) -> Unit,
) {

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        onAction(GameAction.Start)
    }

    LaunchedEffect(Unit) {
        events.collect { e ->
            when (e) {
                is GameEvent.GameOver -> onNavigateToGameOver(e.level, e.isHighScore)
                GameEvent.NavigateBackToMenu -> onNavigateBackToMenu()
            }
        }
    }

    AppGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onAction(GameAction.BackToMenuClicked) }
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_back),
                        contentDescription = null
                    )
                }

                Text(
                    text = "Level: ${state.level}",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                EmojiBoard(
                    modifier = Modifier.fillMaxWidth(),
                    emoji = state.shownEmoji
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (state.transientMessage != null) {
                    Surface(tonalElevation = 2.dp, shape = MaterialTheme.shapes.medium) {
                        Text(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            text = state.transientMessage.toString(context),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.weight(1f))

                EmojiPicker(
                    modifier = Modifier.fillMaxWidth(),
                    emojis = state.emojis,
                    enabled = state.inputEnabled,
                    onClick = { onAction(GameAction.EmojiClicked(it)) }
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}