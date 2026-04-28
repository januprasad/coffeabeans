package com.github.coffeabeans.util

import java.util.Calendar

object TimeUtils {
    data class Greeting(val title: String, val message: String)

    fun getGreeting(): Greeting {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 5..11 -> Greeting("GOOD MORNING", "Time to brew your first cup!")
            in 12..16 -> Greeting("GOOD AFTERNOON", "How about a mid-day pick-me-up?")
            in 17..20 -> Greeting("GOOD EVENING", "Unwind with a warm latte.")
            else -> Greeting("GOOD NIGHT", "Late night cravings? We got you.")
        }
    }
}