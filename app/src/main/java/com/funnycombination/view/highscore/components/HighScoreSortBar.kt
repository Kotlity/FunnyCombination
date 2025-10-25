package com.funnycombination.view.highscore.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.funnycombination.R

@Composable
fun HighScoreSortBar(
    modifier: Modifier = Modifier,
    isSortedDesc: Boolean,
    onToggleSort: () -> Unit
) {
    val icon = if (isSortedDesc) ImageVector.vectorResource(R.drawable.ic_arrow_downward) else ImageVector.vectorResource(R.drawable.ic_arrow_upward)
    val label = if (isSortedDesc) stringResource(R.string.sorted_desc_long) else stringResource(R.string.sorted_asc_long)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimary
        )
        IconButton(onClick = onToggleSort) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}