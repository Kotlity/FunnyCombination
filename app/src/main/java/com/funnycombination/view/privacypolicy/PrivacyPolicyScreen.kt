package com.funnycombination.view.privacypolicy

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.funnycombination.view.common.AppGradientBackground
import com.funnycombination.view.privacypolicy.components.PrivacyPolicyContent
import com.funnycombination.view.privacypolicy.components.PrivacyPolicyHeader
import com.funnycombination.viewmodel.privacypolicy.actions.PrivacyPolicyAction
import com.funnycombination.viewmodel.privacypolicy.events.PrivacyPolicyEvent
import kotlinx.coroutines.flow.Flow

@Composable
fun PrivacyPolicyScreen(
    modifier: Modifier = Modifier,
    events: Flow<PrivacyPolicyEvent>,
    onAction: (PrivacyPolicyAction) -> Unit,
    onNavigateBack: () -> Unit,
) {

    LaunchedEffect(Unit) {
        events.collect { e ->
            when (e) {
                PrivacyPolicyEvent.NavigateBack -> onNavigateBack()
            }
        }
    }

    AppGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            PrivacyPolicyHeader(
                onBack = { onAction(PrivacyPolicyAction.BackClicked) }
            )

            Card(
                modifier = Modifier
                    .fillMaxSize(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
            ) {
                PrivacyPolicyContent()
            }
        }
    }
}