package com.funnycombination.view.highscore.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.funnycombination.model.highscore.ui.HighScoreUiModel
import com.funnycombination.view.highscore.widgets.HighScoreItem

@Composable
fun ColumnScope.HighScoreList(
    modifier: Modifier = Modifier,
    items: List<HighScoreUiModel>
) {
    LazyColumn(
        modifier = modifier
            .weight(1f)
            .fillMaxWidth(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items, key = { it.id }) { item ->
            HighScoreItem(item = item)
        }
    }
}