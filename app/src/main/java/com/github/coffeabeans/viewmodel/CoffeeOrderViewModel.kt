package com.github.coffeabeans.viewmodel

import androidx.lifecycle.ViewModel
import com.github.coffeabeans.data.model.CoffeeItem
import com.github.coffeabeans.data.model.CoffeeSize
import com.github.coffeabeans.data.model.MilkType
import com.github.coffeabeans.data.model.OrderItem
import com.github.coffeabeans.data.model.SugarLevel
import com.github.coffeabeans.data.repository.CoffeeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CoffeeOrderUiState(
    val coffeeMenu: List<CoffeeItem> = emptyList(),
    val selectedCoffeeIndex: Int = 0,
    val selectedSize: CoffeeSize = CoffeeSize.SMALL,
    val selectedMilk: MilkType = MilkType.WHOLE,
    val selectedSugar: SugarLevel = SugarLevel.NONE,
    val quantity: Int = 1,
    val currentOrders: List<OrderItem> = emptyList(),
    val lastPlacedOrder: OrderItem? = null,
    val showReceipt: Boolean = false,
    val isDarkTheme: Boolean = false,
    val isRupee: Boolean = true
) {
    val selectedCoffee: CoffeeItem? get() = coffeeMenu.getOrNull(selectedCoffeeIndex)
    
    private val conversionRate = 83.0f

    val currentPrice: Float get() {
        val coffee = selectedCoffee ?: return 0f
        val sizePrice = coffee.basePrice * selectedSize.multiplier
        val milkPrice = selectedMilk.extraCost
        val basePrice = sizePrice + milkPrice
        return if (isRupee) basePrice * conversionRate else basePrice
    }
    
    val totalWithQuantity: Float get() = currentPrice * quantity
    
    val currencySymbol: String get() = if (isRupee) "₹" else "$"
}

class CoffeeOrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CoffeeOrderUiState())
    val uiState: StateFlow<CoffeeOrderUiState> = _uiState.asStateFlow()

    private var orderCounter = 8100

    init {
        _uiState.update { it.copy(coffeeMenu = CoffeeRepository.coffeeMenu) }
    }

    fun selectCoffee(index: Int) {
        _uiState.update { it.copy(selectedCoffeeIndex = index) }
    }

    fun selectSize(size: CoffeeSize) {
        _uiState.update { it.copy(selectedSize = size) }
    }

    fun selectMilk(milk: MilkType) {
        _uiState.update { it.copy(selectedMilk = milk) }
    }

    fun selectSugar(sugar: SugarLevel) {
        _uiState.update { it.copy(selectedSugar = sugar) }
    }

    fun incrementQuantity() {
        _uiState.update { it.copy(quantity = (it.quantity + 1).coerceAtMost(10)) }
    }

    fun decrementQuantity() {
        _uiState.update { it.copy(quantity = (it.quantity - 1).coerceAtLeast(1)) }
    }

    fun placeOrder() {
        val state = _uiState.value
        val coffee = state.selectedCoffee ?: return
        
        // Always store unit price in base currency (USD) for history consistency
        val baseUnitPrice = (coffee.basePrice * state.selectedSize.multiplier) + state.selectedMilk.extraCost
        
        orderCounter++
        val newOrder = OrderItem(
            orderId = orderCounter,
            coffee = coffee,
            size = state.selectedSize,
            milk = state.selectedMilk,
            sugar = state.selectedSugar,
            quantity = state.quantity,
            unitPrice = baseUnitPrice
        )
        _uiState.update {
            it.copy(
                currentOrders = it.currentOrders + newOrder,
                lastPlacedOrder = newOrder,
                showReceipt = true
            )
        }
    }

    fun dismissReceipt() {
        _uiState.update { it.copy(showReceipt = false) }
    }

    fun toggleTheme() {
        _uiState.update { it.copy(isDarkTheme = !it.isDarkTheme) }
    }

    fun toggleCurrency() {
        _uiState.update { it.copy(isRupee = !it.isRupee) }
    }
}
