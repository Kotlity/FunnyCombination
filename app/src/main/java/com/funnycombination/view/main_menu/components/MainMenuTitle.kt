package com.funnycombination.view.main_menu.components

import androidx.annotation.StringRes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.funnycombination.R

@Composable
fun MainMenuTitle(
    modifier: Modifier = Modifier,
    @StringRes titleRes: Int = R.string.app_name,
) {
    Text(
        modifier = modifier,
        text = stringResource(titleRes),
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center
    )
}