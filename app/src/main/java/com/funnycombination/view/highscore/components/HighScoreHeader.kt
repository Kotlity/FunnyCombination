package com.funnycombination.view.highscore.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.funnycombination.R
import com.funnycombination.view.common.BackTitleBar

@Composable
fun HighScoreHeader(
    modifier: Modifier = Modifier,
    onBack: () -> Unit
) {
    BackTitleBar(
        modifier = modifier,
        titleRes = R.string.high_score,
        onBack = onBack
    )
}