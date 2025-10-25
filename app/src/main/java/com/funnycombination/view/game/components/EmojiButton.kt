package com.funnycombination.view.game.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.funnycombination.view.PressScale

@Composable
fun RowScope.EmojiButton(
    modifier: Modifier = Modifier,
    emoji: String,
    enabled: Boolean,
    onClick: () -> Unit
) {

    val interaction = remember { MutableInteractionSource() }

    PressScale(interactionSource = interaction) { scaleModifier ->
        Button(
            modifier = modifier
                .then(scaleModifier)
                .height(56.dp)
                .weight(1f),
            onClick = onClick,
            enabled = enabled,
            interactionSource = interaction,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
        ) {
            Text(text = emoji, textAlign = TextAlign.Center, style = MaterialTheme.typography.titleLarge)
        }
    }
}