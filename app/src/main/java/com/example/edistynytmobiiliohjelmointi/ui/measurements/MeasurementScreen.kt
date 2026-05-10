package com.example.edistynytmobiiliohjelmointi.ui.measurements

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun MeasurementScreen(
    viewModel: MeasurementViewModel = hiltViewModel()
) {
    val state = viewModel.state.value
    val targetDate = "2024-01-01"
    val locationId = 9287 // Helsinki

    LaunchedEffect(key1 = true) {
        viewModel.loadMeasurements(locationId, targetDate)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // OTSikko päivittyy dynaamisesti kaupungin nimen mukaan
        Text(
            text = if (state.cityName.isNotEmpty()) "Ilmanlaatu ${state.cityName}" else "Ilmanlaatu",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            if (state.error != null) {
                Text(
                    text = state.error,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            if (state.items.isNotEmpty()) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.items) { measurement ->
                        MeasurementCard(measurement = measurement)
                    }
                }
            } else if (!state.isLoading && state.error == null) {
                Text(
                    text = "Ei mittauksia tälle päivälle.",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}