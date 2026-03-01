package com.github.coffeabeans.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val CoffeeColorScheme = lightColorScheme(
    primary          = CoffeeBrown,
    onPrimary        = WarmWhite,
    primaryContainer = CoffeeCream,
    onPrimaryContainer = CoffeeBeans,
    secondary        = CafeAuLait,
    onSecondary      = WarmWhite,
    secondaryContainer = MilkFoam,
    onSecondaryContainer = CoffeeRoast,
    tertiary         = CoffeeGold,
    onTertiary       = WarmWhite,
    background       = ParchmentBg,
    onBackground     = TextDark,
    surface          = ParchmentLight,
    onSurface        = TextDark,
    surfaceVariant   = MilkFoam,
    onSurfaceVariant = TextMedium,
    outline          = CoffeeCream
)

@Composable
fun CoffeaBeansTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CoffeeColorScheme,
        typography  = CoffeeTypography,
        content     = content
    )
}