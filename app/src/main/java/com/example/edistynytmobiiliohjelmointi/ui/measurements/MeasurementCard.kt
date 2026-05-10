package com.example.edistynytmobiiliohjelmointi.ui.measurements

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edistynytmobiiliohjelmointi.data.remote.responses.MeasurementDto

// Tilaton korttikomponentti
@Composable
fun MeasurementCard(
    measurement: MeasurementDto,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Parametrien muotoilu
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = measurement.parameter.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.Gray
                )
                Text(
                    text = measurement.timestamp.substring(11, 16), // Näyttää ajan
                    style = MaterialTheme.typography.labelSmall
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Mittausarvon muotoilu
            Row(verticalAlignment = androidx.compose.ui.Alignment.Bottom) {
                Text(
                    text = measurement.value.toString(),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = getParameterColor(measurement.parameter)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = measurement.unit,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }
        }
    }
}

// Kustomoitu väri eri arvoille
fun getParameterColor(parameter: String): Color {
    return when(parameter.lowercase()) {
        "no2" -> Color(0xFFE91E63) // Punertava
        "pm10" -> Color(0xFF3F51B5) // Sinertävä
        else -> Color.DarkGray
    }
}