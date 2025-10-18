package com.example.practica1moviles23200473

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.practica1moviles23200473.presentation.navigation.AppNavigation
import com.example.practica1moviles23200473.ui.theme.PRACTICA1MOVILES23200473Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PRACTICA1MOVILES23200473Theme {
                AppNavigation()
            }
        }
    }
}
