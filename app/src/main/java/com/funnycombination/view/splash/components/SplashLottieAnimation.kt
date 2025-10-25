package com.funnycombination.view.splash.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.funnycombination.R

@Composable
fun SplashLottieAnimation(
    modifier: Modifier = Modifier,
    compositionSpec: LottieCompositionSpec = LottieCompositionSpec.RawRes(R.raw.lottie_loading)
) {

    val composition by rememberLottieComposition(compositionSpec)

    LottieAnimation(
        modifier = modifier,
        composition = composition,
        iterations = LottieConstants.IterateForever,
    )
}


