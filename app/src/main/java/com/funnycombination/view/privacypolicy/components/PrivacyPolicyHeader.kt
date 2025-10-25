package com.funnycombination.view.privacypolicy.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.funnycombination.R
import com.funnycombination.view.common.BackTitleBar

@Composable
fun PrivacyPolicyHeader(
    modifier: Modifier = Modifier,
    onBack: () -> Unit
) {
    BackTitleBar(
        modifier = modifier,
        titleRes = R.string.privacy_policy,
        onBack = onBack
    )
}