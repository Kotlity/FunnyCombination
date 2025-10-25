package com.funnycombination.view.main_menu.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.funnycombination.view.PressScale

@Composable
fun MainMenuButton(
    modifier: Modifier = Modifier,
    @StringRes textRes: Int,
    onClick: () -> Unit
) {
    val interaction = remember {
        MutableInteractionSource()
    }
    PressScale(interactionSource = interaction) { scaleModifier ->
        Button(
            modifier = modifier
                .then(scaleModifier)
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            onClick = onClick,
            interactionSource = interaction,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(text = stringResource(textRes), style = MaterialTheme.typography.titleMedium)
        }
    }
}