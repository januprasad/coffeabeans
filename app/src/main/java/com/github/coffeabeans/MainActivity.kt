package com.github.coffeabeans

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.coffeabeans.ui.screens.OrderScreen
import com.github.coffeabeans.ui.theme.CoffeaBeansTheme
import com.github.coffeabeans.viewmodel.CoffeeOrderViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoffeaBeansTheme {
                val viewModel: CoffeeOrderViewModel = viewModel()
                OrderScreen(viewModel = viewModel)
            }
        }
    }
}