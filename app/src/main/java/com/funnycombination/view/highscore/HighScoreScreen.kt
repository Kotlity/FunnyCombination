package com.funnycombination.view.highscore

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.funnycombination.view.common.AppGradientBackground
import com.funnycombination.view.highscore.components.HighScoreHeader
import com.funnycombination.view.highscore.components.HighScoreEmpty
import com.funnycombination.view.highscore.components.HighScoreList
import com.funnycombination.view.highscore.components.HighScoreSortBar
import com.funnycombination.viewmodel.highscore.actions.HighScoreAction
import com.funnycombination.viewmodel.highscore.events.HighScoreEvent
import com.funnycombination.viewmodel.highscore.state.HighScoreUiState
import kotlinx.coroutines.flow.Flow

@Composable
fun HighScoreScreen(
    modifier: Modifier = Modifier,
    state: HighScoreUiState,
    events: Flow<HighScoreEvent>,
    onAction: (HighScoreAction) -> Unit,
    onNavigateBack: () -> Unit
) {
    LaunchedEffect(Unit) { onAction(HighScoreAction.Start) }

    LaunchedEffect(Unit) {
        events.collect { e ->
            when (e) {
                HighScoreEvent.NavigateBack -> onNavigateBack()
            }
        }
    }

    AppGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            HighScoreHeader(
                onBack = { onAction(HighScoreAction.BackClicked) }
            )

            if (state.isLoading) {
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else if (state.items.isEmpty()) {
                HighScoreEmpty()
            } else {
                HighScoreSortBar(
                    isSortedDesc = state.isSortedDesc,
                    onToggleSort = { onAction(HighScoreAction.ToggleSortClicked) }
                )
                HighScoreList(
                    items = state.items
                )
            }
        }
    }
}