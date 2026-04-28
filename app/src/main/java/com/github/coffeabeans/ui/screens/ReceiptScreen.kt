package com.github.coffeabeans.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.coffeabeans.data.model.MilkType
import com.github.coffeabeans.data.model.OrderItem
import com.github.coffeabeans.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.floor

@Composable
fun ReceiptScreen(
    order: OrderItem,
    onDismiss: () -> Unit,
    currencySymbol: String = "$",
    isRupee: Boolean = false
) {
    val conversionRate = 83.0f
    val formatPrice: (Float) -> Float = { if (isRupee) it * conversionRate else it }

    // dim backdrop
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x80000000))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onDismiss
            )
    ) {
        // receipt card - rises from bottom
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.88f)
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(WarmWhite)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {} // consume click to prevent dismiss
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // ── Decorative top border ────────────────────────────────────
                DiamondBorderStrip()

                Spacer(Modifier.height(16.dp))

                // Coffee beans + cup header icons
                Text("☕", fontSize = 28.sp)

                Spacer(Modifier.height(8.dp))

                // Shop name
                Text(
                    "BREW & BEAN",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 22.sp,
                    letterSpacing = 3.sp,
                    color = TextDark
                )
                Text(
                    "COFFEE HOUSE",
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Medium,
                    fontSize = 10.sp,
                    letterSpacing = 2.sp,
                    color = TextMedium
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "123 Roastery Lane · (555) 789-0123",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextLight
                )

                Spacer(Modifier.height(14.dp))
                DashedDivider()
                Spacer(Modifier.height(10.dp))

                // ── Order meta ───────────────────────────────────────────────
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            "ORDER #${order.orderId}",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 11.sp),
                            color = TextMedium
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            "Dine In",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextLight
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            formatDate(order.orderTime),
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 11.sp),
                            color = TextMedium
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            formatTime(order.orderTime),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextLight
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
                DashedDivider()
                Spacer(Modifier.height(10.dp))

                // ── Table header ─────────────────────────────────────────────
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "ITEM",
                        style = MaterialTheme.typography.labelMedium.copy(
                            letterSpacing = 1.2.sp, fontSize = 10.sp
                        ),
                        color = TextLight,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        "QTY",
                        style = MaterialTheme.typography.labelMedium.copy(
                            letterSpacing = 1.2.sp, fontSize = 10.sp
                        ),
                        color = TextLight,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.width(40.dp)
                    )
                    Text(
                        "PRICE",
                        style = MaterialTheme.typography.labelMedium.copy(
                            letterSpacing = 1.2.sp, fontSize = 10.sp
                        ),
                        color = TextLight,
                        textAlign = TextAlign.End,
                        modifier = Modifier.width(60.dp)
                    )
                }

                Spacer(Modifier.height(8.dp))

                // ── Coffee line ───────────────────────────────────────────────
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            order.coffee.name,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold
                            ),
                            color = TextDark,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            order.quantity.toString(),
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMedium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.width(40.dp)
                        )
                        Text(
                            "${currencySymbol}${"%.2f".format(formatPrice(order.coffee.basePrice * order.size.multiplier) * order.quantity)}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextDark,
                            textAlign = TextAlign.End,
                            modifier = Modifier.width(60.dp)
                        )
                    }
                    Text(
                        "${order.size.label}mall · ${order.size.oz}",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextLight
                    )

                    // Milk add-on
                    if (order.milk != MilkType.NONE && order.milk != MilkType.WHOLE) {
                        Spacer(Modifier.height(4.dp))
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "· ${order.milk.label} Milk",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMedium,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                order.quantity.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMedium,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.width(40.dp)
                            )
                            Text(
                                "${currencySymbol}${"%.2f".format(formatPrice(order.milk.extraCost))}",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMedium,
                                textAlign = TextAlign.End,
                                modifier = Modifier.width(60.dp)
                            )
                        }
                    } else {
                        Spacer(Modifier.height(4.dp))
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "· ${order.milk.label} Milk",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMedium,
                                modifier = Modifier.weight(1f)
                            )
                            Text("1", style = MaterialTheme.typography.labelSmall, color = TextMedium,
                                textAlign = TextAlign.Center, modifier = Modifier.width(40.dp))
                            Text(
                                "${currencySymbol}${"%.2f".format(formatPrice(0.50f))}",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMedium,
                                textAlign = TextAlign.End,
                                modifier = Modifier.width(60.dp)
                            )
                        }
                    }

                    // Sugar
                    Spacer(Modifier.height(4.dp))
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "· Sugar (${order.sugar.label})",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMedium,
                            modifier = Modifier.weight(1f)
                        )
                        Text("1", style = MaterialTheme.typography.labelSmall, color = TextMedium,
                            textAlign = TextAlign.Center, modifier = Modifier.width(40.dp))
                        Text(
                            "${currencySymbol}${"%.2f".format(formatPrice(0.00f))}",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMedium,
                            textAlign = TextAlign.End,
                            modifier = Modifier.width(60.dp)
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
                DashedDivider()
                Spacer(Modifier.height(10.dp))

                // ── Subtotal / Tax / Total ────────────────────────────────────
                val coffeePrice = order.coffee.basePrice * order.size.multiplier
                val milkPrice = if (order.milk != MilkType.NONE && order.milk != MilkType.WHOLE) order.milk.extraCost else 0.50f
                val unitPriceUsd = coffeePrice + milkPrice
                
                val subtotal = formatPrice(unitPriceUsd) * order.quantity
                val tax = subtotal * 0.08f
                val total = subtotal + tax

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                ) {
                    PriceRow("Subtotal", subtotal, currencySymbol)
                    Spacer(Modifier.height(4.dp))
                    PriceRow("Tax (8%)", tax, currencySymbol)
                }

                Spacer(Modifier.height(10.dp))
                DashedDivider()
                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "TOTAL",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        letterSpacing = 1.sp,
                        color = TextDark
                    )
                    Text(
                        "${currencySymbol}${"%.2f".format(total)}",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 26.sp,
                        color = TextDark
                    )
                }

                Spacer(Modifier.height(14.dp))

                // ── Payment box ───────────────────────────────────────────────
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(ParchmentLight)
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Payment Method", style = MaterialTheme.typography.labelSmall, color = TextMedium)
                        Text("···· 4242", style = MaterialTheme.typography.labelSmall, color = TextDark)
                    }
                    Spacer(Modifier.height(4.dp))
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Status", style = MaterialTheme.typography.labelSmall, color = TextMedium)
                        Text(
                            "✓ Paid",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color(0xFF4CAF50),
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                Spacer(Modifier.height(18.dp))

                // ── Barcode ───────────────────────────────────────────────────
                ReceiptBarcode(
                    modifier = Modifier
                        .fillMaxWidth(0.75f)
                        .height(50.dp)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "${order.orderId}-${order.orderId * 67}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextLight
                )

                Spacer(Modifier.height(16.dp))

                // ── Thank you ─────────────────────────────────────────────────
                Text("✓", fontSize = 24.sp, color = Color(0xFF4CAF50))
                Spacer(Modifier.height(4.dp))
                Text(
                    "Thank You!",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = TextDark
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Your coffee will be ready shortly.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMedium,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Please show this receipt when collecting your order.",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextLight,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )

                Spacer(Modifier.height(16.dp))
                DiamondBorderStrip()
                Spacer(Modifier.height(24.dp))
            }

            // Close button
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0x60806050))
                    .clickable(onClick = onDismiss),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Filled.Close,
                    contentDescription = "Close",
                    tint = WarmWhite,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun PriceRow(label: String, amount: Float, currencySymbol: String) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = TextMedium)
        Text(
            "${currencySymbol}${"%.2f".format(amount)}",
            style = MaterialTheme.typography.bodyMedium,
            color = TextDark
        )
    }
}

@Composable
private fun DashedDivider() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .padding(horizontal = 24.dp)
    ) {
        drawLine(
            color = Color(0xFFCBB99A),
            start = Offset(0f, center.y),
            end = Offset(size.width, center.y),
            strokeWidth = 1.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                intervals = floatArrayOf(8.dp.toPx(), 5.dp.toPx()),
                phase = 0f
            )
        )
    }
}

@Composable
private fun DiamondBorderStrip() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(18.dp)
    ) {
        val diamondSize = 10.dp.toPx()
        val totalDiamonds = floor(size.width / (diamondSize * 1.8f)).toInt()
        val spacing = size.width / totalDiamonds
        repeat(totalDiamonds) { i ->
            val cx = i * spacing + spacing / 2f
            val cy = size.height / 2f
            val path = androidx.compose.ui.graphics.Path().apply {
                moveTo(cx, cy - diamondSize / 2f)
                lineTo(cx + diamondSize / 2f, cy)
                lineTo(cx, cy + diamondSize / 2f)
                lineTo(cx - diamondSize / 2f, cy)
                close()
            }
            drawPath(path, Color(0xFF8B5E3C))
        }
        // top/bottom lines
        drawLine(Color(0xFFCBB99A), Offset(0f, 2f), Offset(size.width, 2f), 1.dp.toPx())
        drawLine(Color(0xFFCBB99A), Offset(0f, size.height - 2f), Offset(size.width, size.height - 2f), 1.dp.toPx())
    }
}

@Composable
private fun ReceiptBarcode(modifier: Modifier = Modifier) {
    val barPattern = remember {
        listOf(
            2, 1, 3, 1, 2, 4, 1, 3, 2, 1, 4, 2, 1, 3, 1,
            2, 3, 1, 4, 1, 2, 1, 3, 1, 2, 1, 4, 2, 1, 3
        )
    }
    Canvas(modifier = modifier) {
        val totalUnits = barPattern.sumOf { it } * 2
        val unitW = size.width / totalUnits
        var x = 0f
        var dark = true
        barPattern.forEach { units ->
            val barW = units * unitW
            if (dark) {
                drawRect(
                    color = Color(0xFF2C1810),
                    topLeft = Offset(x, 0f),
                    size = androidx.compose.ui.geometry.Size(barW, size.height)
                )
            }
            x += barW + unitW
            dark = !dark
        }
    }
}

private fun formatDate(millis: Long): String =
    SimpleDateFormat("d MMM yyyy", Locale.getDefault()).format(Date(millis))

private fun formatTime(millis: Long): String =
    SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(millis))
