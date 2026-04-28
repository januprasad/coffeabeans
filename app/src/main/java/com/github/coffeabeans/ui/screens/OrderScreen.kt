package com.github.coffeabeans.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LocalCafe
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.github.coffeabeans.util.TimeUtils
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.coffeabeans.data.model.CoffeeSize
import com.github.coffeabeans.data.model.MilkType
import com.github.coffeabeans.data.model.SugarLevel
import com.github.coffeabeans.ui.components.*
import com.github.coffeabeans.ui.theme.*
import com.github.coffeabeans.viewmodel.CoffeeOrderViewModel
import kotlin.math.abs

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OrderScreen(viewModel: CoffeeOrderViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val menu = uiState.coffeeMenu
    if (menu.isEmpty()) return

    val pagerState = rememberPagerState(pageCount = { menu.size })
    var showHistory by remember { mutableStateOf(false) }
    val greeting = remember { TimeUtils.getGreeting() }

    // Sync pager page → ViewModel selected index
    LaunchedEffect(pagerState.currentPage) {
        viewModel.selectCoffee(pagerState.currentPage)
    }

    // ── Size swipe gesture state ─────────────────────────────────────────────
    val sizes = CoffeeSize.entries
    var dragAccum by remember { mutableFloatStateOf(0f) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .systemBarsPadding()
        ) {
            // ── Top Bar ──────────────────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = greeting.title,
                        style = MaterialTheme.typography.labelMedium.copy(
                            letterSpacing = 2.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                    Text(
                        text = "Jane Kate",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = greeting.message,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Currency Switcher
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable { viewModel.toggleCurrency() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (uiState.isRupee) "₹" else "$",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Theme Switcher
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable { viewModel.toggleTheme() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (uiState.isDarkTheme) Icons.Outlined.DarkMode else Icons.Outlined.WbSunny,
                            contentDescription = "Theme",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    // Bag icon with badge
                    Box(modifier = Modifier.clickable { showHistory = true }) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.ShoppingBag,
                                contentDescription = "Orders",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        if (uiState.currentOrders.isNotEmpty()) {
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .background(CoffeeBrown)
                                    .align(Alignment.TopEnd),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = uiState.currentOrders.size.toString(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 9.sp,
                                        color = WarmWhite
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // ── Coffee Pager (Bag Illustration + Info) ────────────────────────
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 40.dp),
                pageSpacing = 16.dp
            ) { page ->
                val coffee = menu[page]
                val pageOffset = (pagerState.currentPage - page) +
                    pagerState.currentPageOffsetFraction
                val scale by animateFloatAsState(
                    targetValue = if (abs(pageOffset) < 0.5f)
                        1f - (abs(pageOffset) * 0.1f)
                    else 0.9f,
                    label = "pageScale"
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .scale(scale),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(8.dp))
                    CoffeeBagIllustration(
                        coffeeIndex = page,
                        modifier = Modifier.size(160.dp, 160.dp),
                        offset = pageOffset
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = coffee.name,
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 30.sp),
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = coffee.tagline,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 0.5.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = coffee.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                    Spacer(Modifier.height(14.dp))
                }
            }

            // Page Indicator
            PageIndicator(
                count = menu.size,
                current = pagerState.currentPage,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(Modifier.height(24.dp))

            // ── Order Panel (white-ish card) ──────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(horizontal = 24.dp, vertical = 20.dp)
            ) {

                // ── Size Section ─────────────────────────────────────────────
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column {
                        Text(
                            "SELECT SIZE",
                            style = MaterialTheme.typography.labelMedium.copy(
                                letterSpacing = 1.5.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            "← swipe to change →",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "Price",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "${uiState.currencySymbol}${"%.2f".format(uiState.currentPrice)}",
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontSize = 28.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // Smooth Sliding Size Selector
                SlidingSizeSelector(
                    sizes = sizes,
                    selectedSize = uiState.selectedSize,
                    onSizeSelected = { viewModel.selectSize(it) },
                    modifier = Modifier.pointerInput(uiState.selectedSize) {
                        detectHorizontalDragGestures(
                            onDragEnd = { dragAccum = 0f },
                            onDragCancel = { dragAccum = 0f }
                        ) { _, delta ->
                            dragAccum += delta
                            if (abs(dragAccum) > 60f) {
                                val currentIdx = sizes.indexOf(uiState.selectedSize)
                                if (dragAccum < 0 && currentIdx < sizes.size - 1) {
                                    viewModel.selectSize(sizes[currentIdx + 1])
                                } else if (dragAccum > 0 && currentIdx > 0) {
                                    viewModel.selectSize(sizes[currentIdx - 1])
                                }
                                dragAccum = 0f
                            }
                        }
                    }
                )

                Spacer(Modifier.height(20.dp))

                // ── Milk Section ─────────────────────────────────────────────
                Text(
                    "MILK",
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.5.sp),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MilkType.entries.forEach { milk ->
                        OptionChip(
                            label = milk.label,
                            isSelected = milk == uiState.selectedMilk,
                            onClick = { viewModel.selectMilk(milk) }
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                // ── Sugar Section ────────────────────────────────────────────
                Text(
                    "SUGAR",
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.5.sp),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SugarLevel.entries.forEach { sugar ->
                        OptionChip(
                            label = sugar.label,
                            isSelected = sugar == uiState.selectedSugar,
                            onClick = { viewModel.selectSugar(sugar) }
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                // ── Bottom: Quantity + Add Order ─────────────────────────────
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    QuantityControl(
                        quantity = uiState.quantity,
                        onIncrement = viewModel::incrementQuantity,
                        onDecrement = viewModel::decrementQuantity
                    )

                    Button(
                        onClick = viewModel::placeOrder,
                        modifier = Modifier
                            .weight(1f)
                            .wrapContentHeight(),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Outlined.LocalCafe,
                                    contentDescription = null,
                                    modifier = Modifier.size(8.dp),
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "Add Order",
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                            
                            Spacer(Modifier.height(4.dp))
                            
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f))
                            )
                            
                            Spacer(Modifier.height(4.dp))
                            
                            Text(
                                text = "${uiState.currencySymbol}${"%.2f".format(uiState.totalWithQuantity)}",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                ),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
            }
        }

        // ── History Sidebar ──────────────────────────────────────────────────
        HistorySidebar(
            isOpen = showHistory,
            onToggle = { showHistory = !showHistory },
            orders = uiState.currentOrders,
            currencySymbol = uiState.currencySymbol
        )

        // ── Receipt overlay ──────────────────────────────────────────────────
        AnimatedVisibility(
            visible = uiState.showReceipt,
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            ) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
        ) {
            uiState.lastPlacedOrder?.let { order ->
                ReceiptScreen(
                    order = order,
                    onDismiss = viewModel::dismissReceipt,
                    currencySymbol = uiState.currencySymbol
                )
            }
        }
    }
}
