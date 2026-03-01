package com.github.coffeabeans.data.repository

import com.github.coffeabeans.R
import com.github.coffeabeans.data.model.CoffeeItem

object CoffeeRepository {

    val coffeeMenu: List<CoffeeItem> = listOf(
        CoffeeItem(
            id = 1,
            name = "Espresso",
            tagline = "Intense & Bold",
            description = "Rich concentrated coffee shot with thick crema",
            basePrice = 2.98f,
            iconRes = R.drawable.ic_coffee_espresso
        ),
        CoffeeItem(
            id = 2,
            name = "Cappuccino",
            tagline = "Smooth & Creamy",
            description = "Espresso topped with steamed and frothed milk",
            basePrice = 3.50f,
            iconRes = R.drawable.ic_coffee_cappuccino
        ),
        CoffeeItem(
            id = 3,
            name = "Latte",
            tagline = "Milk & Mild",
            description = "Espresso with a generous pour of steamed milk",
            basePrice = 3.80f,
            iconRes = R.drawable.ic_coffee_latte
        ),
        CoffeeItem(
            id = 4,
            name = "Cold Brew",
            tagline = "Chill & Refreshing",
            description = "Slow-steeped smooth cold concentrated brew",
            basePrice = 4.20f,
            iconRes = R.drawable.ic_coffee_coldbrew
        ),
        CoffeeItem(
            id = 5,
            name = "Flat White",
            tagline = "Velvety & Strong",
            description = "Ristretto shots with microfoam velvety foam milk",
            basePrice = 4.00f,
            iconRes = R.drawable.ic_coffee_flatwhite
        )
    )
}
