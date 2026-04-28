package com.github.coffeabeans.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightCoffeeColorScheme = lightColorScheme(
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

private val DarkCoffeeColorScheme = darkColorScheme(
    primary          = CoffeeCream,
    onPrimary        = CoffeeBeans,
    primaryContainer = CoffeeBrown,
    onPrimaryContainer = WarmWhite,
    secondary        = CoffeeGold,
    onSecondary      = CoffeeBeans,
    secondaryContainer = CoffeeRoast,
    onSecondaryContainer = MilkFoam,
    tertiary         = CafeAuLait,
    onTertiary       = WarmWhite,
    background       = Color(0xFF1B1411), // Very dark brown
    onBackground     = WarmWhite,
    surface          = Color(0xFF2C1810),
    onSurface        = WarmWhite,
    surfaceVariant   = CoffeeRoast,
    onSurfaceVariant = MilkFoam,
    outline          = CafeAuLait
)

@Composable
fun CoffeaBeansTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkCoffeeColorScheme else LightCoffeeColorScheme
    
    MaterialTheme(
        colorScheme = colorScheme,
        typography  = CoffeeTypography,
        content     = content
    )
}