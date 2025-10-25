package com.funnycombination.view.splash.components

import androidx.annotation.StringRes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.funnycombination.R

@Composable
fun SplashLoadingText(
    modifier: Modifier = Modifier,
    @StringRes textRes: Int = R.string.loading,
) {
    Text(
        modifier = modifier,
        text = stringResource(textRes),
        style = MaterialTheme.typography.titleLarge.copy(fontSize = 24.sp),
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center
    )
}