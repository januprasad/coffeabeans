package com.github.coffeabeans.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.coffeabeans.data.model.CoffeeSize
import com.github.coffeabeans.ui.theme.*

// ── Page Indicator Dots ─────────────────────────────────────────────────────
@Composable
fun PageIndicator(
    count: Int,
    current: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count) { i ->
            val isSelected = i == current
            Box(
                modifier = Modifier
                    .size(if (isSelected) 24.dp else 7.dp, 7.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) CoffeeBrown else MilkFoam)
            )
        }
    }
}

// ── Size Chip ───────────────────────────────────────────────────────────────
@Composable
fun RowScope.SizeChip(
    size: CoffeeSize,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    // Animate background and text colours
    val animSpec = spring<Color>(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
    val bg    by animateColorAsState(targetValue = if (isSelected) CoffeeBrown else MilkFoam,  animationSpec = animSpec, label = "sizeBg")
    val textC by animateColorAsState(targetValue = if (isSelected) WarmWhite   else TextMedium, animationSpec = animSpec, label = "sizeTxt")
    val ozC   by animateColorAsState(targetValue = if (isSelected) Color(0xFFDEB895) else TextLight, animationSpec = animSpec, label = "sizeOz")

    // Animate a subtle scale pop on selection
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 0.90f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "sizeScale"
    )

    Box(
        modifier = Modifier
            .weight(1.25f)
            .aspectRatio(1.25f)
            .scale(scale)
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = size.label,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 20.sp,
                    fontFamily = PlayfairDisplay
                ),
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = textC
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = size.oz,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = PlayfairDisplay
                ),
                color = ozC
            )
        }
    }
}

// ── Option Chip (Milk / Sugar) ───────────────────────────────────────────────
@Composable
fun OptionChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bg      = if (isSelected) CoffeeBrown else Color.Transparent
    val textC   = if (isSelected) WarmWhite   else TextMedium
    val border  = if (isSelected) CoffeeBrown else MilkFoam

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bg)
            .border(1.5.dp, border, RoundedCornerShape(50))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 14.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge.copy(
                fontSize = 12.sp,
                color = textC
            )
        )
    }
}

// ── Quantity Control ─────────────────────────────────────────────────────────
@Composable
fun QuantityControl(
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(MilkFoam)
            .padding(horizontal = 4.dp, vertical = 4.dp)
    ) {
        // Minus
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(WarmWhite)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDecrement
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("−", style = MaterialTheme.typography.titleLarge, color = TextDark)
        }

        Text(
            text = quantity.toString(),
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
            color = TextDark,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(min = 20.dp),
        )

        // Plus
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(WarmWhite)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onIncrement
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("+", style = MaterialTheme.typography.titleLarge, color = TextDark)
        }
    }
}
