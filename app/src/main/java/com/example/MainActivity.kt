package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.SillokHomeScreen
import com.example.ui.SillokViewModel
import com.example.ui.theme.JoseonSillokTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JoseonSillokTheme {
                val sillokViewModel: SillokViewModel = viewModel()
                SillokHomeScreen(viewModel = sillokViewModel)
            }
        }
    }
}
