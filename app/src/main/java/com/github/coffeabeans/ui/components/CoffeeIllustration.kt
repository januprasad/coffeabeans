package com.github.coffeabeans.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.coffeabeans.R

@Composable
fun CoffeeBagIllustration(
    coffeeIndex: Int,
    modifier: Modifier = Modifier
) {
    val resId = when (coffeeIndex) {
        0 -> R.drawable.ic_coffee_espresso
        1 -> R.drawable.ic_coffee_cappuccino
        2 -> R.drawable.ic_coffee_latte
        3 -> R.drawable.ic_coffee_coldbrew
        4 -> R.drawable.ic_coffee_flatwhite
        else -> R.drawable.ic_coffee_espresso
    }

    val scale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(400),
        label = "scale"
    )

    Box(
        modifier = modifier
            .size(180.dp, 200.dp)
            .scale(scale),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = resId),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )

        // ☕ icon sitting in the center logo medallion of the cup
        Text(
            text = "☕",
            fontSize = 24.sp,
            modifier = Modifier
                .offset(y = 10.dp) // Adjusted to center within the medallion at (60, 80) in 120x140 viewport
        )
    }
}
