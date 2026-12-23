package com.example.shaktiaiops

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.shaktiaiops.ui.ShaktiAppScreen
import com.example.shaktiaiops.ui.TaskViewModel
import com.example.shaktiaiops.ui.theme.Cream
import com.example.shaktiaiops.ui.theme.ShaktiAIOpsTheme

class MainActivity : ComponentActivity() {
    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShaktiAIOpsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Cream
                ) {
                    ShaktiAppScreen(viewModel = viewModel)
                }
            }
        }
    }
}
