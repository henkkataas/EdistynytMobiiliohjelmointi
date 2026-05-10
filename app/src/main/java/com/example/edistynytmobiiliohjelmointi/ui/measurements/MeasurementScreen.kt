package com.example.edistynytmobiiliohjelmointi.ui.measurements

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.res.stringResource
import com.example.edistynytmobiiliohjelmointi.R

// Luodaan tietomalli kaupungille
data class City(val name: String, val id: Int)

@Composable
fun MeasurementScreen(
    viewModel: MeasurementViewModel = hiltViewModel()
) {
    val state = viewModel.state.value
    val targetDate = "2024-01-01"

    // Lista valittavista kaupungeista, ID:t täsmäävät ViewModelin kanssa
    val cities = remember {
        listOf(
            City("Helsinki", 9287),
            City("Oulu Keskusta", 4644)
        )
    }

    var selectedCity by remember { mutableStateOf(cities[0]) }
    var isDropdownExpanded by remember { mutableStateOf(false) }

    // Haetaan uudet mittaukset aina, kun valittu kaupunki vaihtuu
    LaunchedEffect(key1 = selectedCity) {
        viewModel.loadMeasurements(selectedCity.id, targetDate)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Otsikkorivi, jossa on otsikko ja kaupungin valitsin vierekkäin
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(id = R.string.title_air_quality),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            // Kaupungin valintapainike ja alasvetovalikko
            Box {
                Button(
                    onClick = { isDropdownExpanded = true },
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(text = selectedCity.name)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = stringResource(id = R.string.select_city)
                    )
                }

                DropdownMenu(
                    expanded = isDropdownExpanded,
                    onDismissRequest = { isDropdownExpanded = false }
                ) {
                    cities.forEach { city ->
                        DropdownMenuItem(
                            text = { Text(text = city.name) },
                            onClick = {
                                selectedCity = city
                                isDropdownExpanded = false
                            }
                        )
                    }
                }
            }
        }

        // Näytetään valitun kaupungin nimi vielä alaotsikkona
        Text(
            text = stringResource(id = R.string.title_latest_measurements, state.cityName),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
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
                    text = stringResource(id = R.string.error_loading, state.error),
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
                // Virheenhallinta
            } else if (!state.isLoading && state.error == null) {
                Text(
                    text = stringResource(id = R.string.no_measurements, selectedCity.name),
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}