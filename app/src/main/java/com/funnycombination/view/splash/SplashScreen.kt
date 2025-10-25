package com.funnycombination.view.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.funnycombination.R
import com.funnycombination.view.splash.components.SplashLoadingText
import com.funnycombination.view.splash.components.SplashLottieAnimation
import com.funnycombination.view.splash.components.SplashTitle
import com.funnycombination.viewmodel.splash.actions.SplashAction
import com.funnycombination.viewmodel.splash.state.SplashUiState

@Composable
fun SplashScreen(
    state: SplashUiState,
    onAction: (SplashAction) -> Unit,
    onNavigateToMainMenu: () -> Unit,
) {

    LaunchedEffect(Unit) {
        onAction(SplashAction.Start)
    }

    LaunchedEffect(state.navigateToMainMenu) {
        if (state.navigateToMainMenu) {
            onNavigateToMainMenu()
            onAction(SplashAction.NavigationHandled)
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.matchParentSize(),
            painter = painterResource(R.drawable.splash_background),
            contentScale = ContentScale.Crop,
            contentDescription = null
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SplashTitle(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 60.dp)
            )

            SplashLottieAnimation(modifier = Modifier.size(240.dp))

            SplashLoadingText(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            )
        }
    }
}


