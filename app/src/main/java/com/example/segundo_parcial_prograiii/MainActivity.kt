package com.example.segundo_parcial_prograiii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.segundo_parcial_prograiii.ui.screens.ProductScreen
import com.example.segundo_parcial_prograiii.ui.theme.Segundo_Parcial_PrograiiiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Segundo_Parcial_PrograiiiTheme {
                ProductScreen()
            }
        }
    }
}
