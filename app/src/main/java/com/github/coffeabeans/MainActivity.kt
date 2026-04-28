package com.github.coffeabeans

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.coffeabeans.ui.screens.OrderScreen
import com.github.coffeabeans.ui.theme.CoffeaBeansTheme
import com.github.coffeabeans.viewmodel.CoffeeOrderViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: CoffeeOrderViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsState()
            
            CoffeaBeansTheme(darkTheme = uiState.isDarkTheme) {
                OrderScreen(viewModel = viewModel)
            }
        }
    }
}