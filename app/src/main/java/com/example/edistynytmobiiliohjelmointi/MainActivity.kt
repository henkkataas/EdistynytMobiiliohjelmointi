package com.example.edistynytmobiiliohjelmointi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.edistynytmobiiliohjelmointi.ui.measurements.MeasurementScreen
import com.example.edistynytmobiiliohjelmointi.ui.theme.EdistynytMobiiliohjelmointiTheme // Huom: Tarkista oman teemasi nimi!
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint // Tämä kytkee Hiltin tähän Activityyn
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Käytetään Android Studion omaa teemaa
            EdistynytMobiiliohjelmointiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MeasurementScreen()
                }
            }
        }
    }
}