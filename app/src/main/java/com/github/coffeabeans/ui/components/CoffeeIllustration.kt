package com.github.coffeabeans.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.*

/** Maps each coffee index to its Lottie asset filename inside assets/lottie/. */
private fun lottieAsset(coffeeIndex: Int): String = when (coffeeIndex) {
    0 -> "lottie/lottie_espresso.json"
    1 -> "lottie/lottie_cappuccino.json"
    2 -> "lottie/lottie_latte.json"
    3 -> "lottie/lottie_coldbrew.json"
    4 -> "lottie/lottie_flatwhite.json"
    else -> "lottie/lottie_espresso.json"
}

@Composable
fun CoffeeBagIllustration(
    coffeeIndex: Int,
    modifier: Modifier = Modifier,
    offset: Float = 0f
) {
    val assetName = lottieAsset(coffeeIndex)

    // Load and loop the Lottie animation
    val composition by rememberLottieComposition(
        LottieCompositionSpec.Asset(assetName)
    )
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = LottieConstants.IterateForever,
        isPlaying = true,
        restartOnPlay = false
    )

    // Pager-driven transform: float, tilt, scale, and fade
    val rotation = offset * 25f
    val pagerScale = 1f - (kotlin.math.abs(offset) * 0.15f)
    val pagerAlpha = 1f - kotlin.math.abs(offset) * 0.4f

    Box(
        modifier = modifier
            .size(180.dp, 200.dp)
            .graphicsLayer {
                rotationZ = rotation
                scaleX = pagerScale
                scaleY = pagerScale
                alpha = pagerAlpha
            },
        contentAlignment = Alignment.Center
    ) {
        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.fillMaxSize()
        )
    }
}
