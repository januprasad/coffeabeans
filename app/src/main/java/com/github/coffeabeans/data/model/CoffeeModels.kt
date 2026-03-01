package com.github.coffeabeans.data.model

enum class CoffeeSize(val label: String, val oz: String, val multiplier: Float) {
    SMALL("S", "8oz", 1.0f),
    MEDIUM("M", "12oz", 1.3f),
    LARGE("L", "16oz", 1.6f),
    XLARGE("XL", "20oz", 2.0f)
}

enum class MilkType(val label: String, val extraCost: Float) {
    WHOLE("Whole", 0.00f),
    OAT("Oat", 0.75f),
    ALMOND("Almond", 0.65f),
    SOY("Soy", 0.60f),
    SKIM("Skim", 0.50f),
    NONE("None", 0.00f)
}

enum class SugarLevel(val label: String) {
    NONE("None"),
    ONE_TSP("1 tsp"),
    TWO_TSP("2 tsp"),
    THREE_TSP("3 tsp")
}

data class CoffeeItem(
    val id: Int,
    val name: String,
    val tagline: String,
    val description: String,
    val basePrice: Float,
    val iconRes: Int      // drawable resource id
)

data class OrderItem(
    val orderId: Int,
    val coffee: CoffeeItem,
    val size: CoffeeSize,
    val milk: MilkType,
    val sugar: SugarLevel,
    val quantity: Int,
    val unitPrice: Float,
    val orderTime: Long = System.currentTimeMillis()
) {
    val totalPrice: Float get() = unitPrice * quantity
}
