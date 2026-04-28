package com.github.coffeabeans.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.coffeabeans.data.model.OrderItem
import com.github.coffeabeans.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistorySidebar(
    isOpen: Boolean,
    onToggle: () -> Unit,
    orders: List<OrderItem>,
    currencySymbol: String = "$",
    isRupee: Boolean = false
) {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp
    
    // Sidebar width is 30% of total screen width
    val sidebarWidth = screenWidth * 0.30f
    val bulgeWidth = 40.dp // Organic curve budget
    val totalSidebarWidth = sidebarWidth + bulgeWidth
    // Always keep the tab visible (36dp) when closed
    val tabWidth = 36.dp

    // Animate only when toggling — hidden: slide so only tabWidth is visible
    val offsetX by animateDpAsState(
        targetValue = if (isOpen) 0.dp else -(totalSidebarWidth - tabWidth),
        animationSpec = spring(dampingRatio = 0.80f, stiffness = Spring.StiffnessLow),
        label = "sidebarOffset"
    )

    // Organic blob shape — right edge curves outward then back in
    val wavyShape = remember {
        GenericShape { size, _ ->
            val w = size.width
            val h = size.height
            moveTo(0f, 0f)
            lineTo(w * 0.72f, 0f)

            // Upper bulge: swells to peak at ~25% height
            cubicTo(
                w * 0.82f, h * 0.05f,
                w * 0.98f, h * 0.18f,
                w * 0.88f, h * 0.32f
            )
            // Mid dip between bulges
            cubicTo(
                w * 0.78f, h * 0.46f,
                w * 0.78f, h * 0.54f,
                w * 0.88f, h * 0.68f
            )
            // Lower bulge back out and tuck in to bottom
            cubicTo(
                w * 0.98f, h * 0.82f,
                w * 0.82f, h * 0.95f,
                w * 0.72f, h * 1.0f
            )

            lineTo(0f, h)
            close()
        }
    }

    // Wrap both in one sliding container to sync animation perfectly
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .offset(x = offsetX) 
    ) {
        // ── Sidebar Content ──────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .width(totalSidebarWidth)
                .fillMaxHeight()
                .clip(wavyShape)
                .background(CoffeeRoast)
        ) {
            // Floating Decorative Coffee Beans
            CoffeeBeanDecoration(Modifier.offset(10.dp, 40.dp).rotate(45f))
            CoffeeBeanDecoration(Modifier.align(Alignment.CenterEnd).offset((-35).dp, 0.dp).rotate(10f))
            CoffeeBeanDecoration(Modifier.align(Alignment.BottomStart).offset(20.dp, (-40).dp).rotate(30f))

            Column(
                modifier = Modifier
                    .width(sidebarWidth)
                    .fillMaxHeight()
                    .statusBarsPadding()
                    .padding(start = 12.dp, end = 4.dp, top = 20.dp)
            ) {
                Text(
                    text = "HISTORY",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = PlayfairDisplay,
                        letterSpacing = 1.sp
                    ),
                    color = Color(0x80FFFFFF)
                )
                Text(
                    text = "Previous\nOrders",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 18.sp,
                        lineHeight = 20.sp,
                        fontFamily = PlayfairDisplay
                    ),
                    color = Color.White
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .width(30.dp)
                        .height(2.dp)
                        .background(CoffeeGold)
                )

                Spacer(modifier = Modifier.height(20.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(orders) { order ->
                        HistoryCard(order, currencySymbol, isRupee)
                    }
                }
            }
        }

        // ── Toggle Tab — always peeks out on the right edge of the sidebar ──
        Box(
            modifier = Modifier
                .offset(
                    x = totalSidebarWidth - tabWidth,
                    y = screenHeight * 0.28f
                )
                .size(tabWidth, 56.dp)
                .clip(RoundedCornerShape(topEnd = 50.dp, bottomEnd = 50.dp))
                .background(CoffeeRoast)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onToggle
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isOpen) Icons.Default.ChevronLeft else Icons.Default.ChevronRight,
                contentDescription = "Toggle History",
                tint = Color(0xFFDEB895),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun CoffeeBeanDecoration(modifier: Modifier = Modifier) {
    Text(
        "🫘",
        fontSize = 18.sp,
        modifier = modifier.alpha(0.12f)
    )
}

@Composable
fun HistoryCard(order: OrderItem, currencySymbol: String = "$", isRupee: Boolean = false) {
    val dateFormat = remember { SimpleDateFormat("EEE h:mm", Locale.getDefault()) }
    val conversionRate = 83.0f
    val displayPrice = if (isRupee) order.totalPrice * conversionRate else order.totalPrice
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0x1A000000))
            .border(1.dp, Color(0x10FFFFFF), RoundedCornerShape(18.dp))
            .padding(8.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CoffeeBagIllustration(
                coffeeIndex = order.coffee.id,
                modifier = Modifier.size(50.dp, 60.dp)
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = order.coffee.name,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontFamily = PlayfairDisplay,
                    fontSize = 13.sp
                ),
                color = Color.White,
                maxLines = 1
            )
            
            Box(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(Color(0x20DEB895)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = order.size.label,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
                    color = Color(0xFFDEB895),
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = dateFormat.format(Date(order.orderTime)),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                    color = Color(0x60FFFFFF)
                )
                
                Text(
                    text = "${currencySymbol}${"%.2f".format(displayPrice)}",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
