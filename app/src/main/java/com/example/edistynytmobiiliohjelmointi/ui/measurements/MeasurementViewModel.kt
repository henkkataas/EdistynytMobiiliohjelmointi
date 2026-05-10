package com.example.edistynytmobiiliohjelmointi.ui.measurements

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.edistynytmobiiliohjelmointi.data.repository.AirQualityRepository
import com.example.edistynytmobiiliohjelmointi.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MeasurementViewModel @Inject constructor(
    private val repository: AirQualityRepository
) : ViewModel() {

    private val _state = mutableStateOf(MeasurementState())
    val state: State<MeasurementState> = _state

    fun loadMeasurements(openaqId: Int, date: String) {
        viewModelScope.launch {
            _state.value = MeasurementState(isLoading = true)

            // Haetaan kaupungin nimi ID:n perusteella
            val city = getCityNameById(openaqId)

            when (val result = repository.getDailyMeasurements(openaqId, date)) {
                is Resource.Success -> {
                    val rawItems = result.data ?: emptyList()

                    // Ryhmitellään mittaukset parametrin mukaan ja päivitetään käyttöliittymä
                    // Valitaan jokaisesta ryhmästä kaikkein uusin aikaleiman perusteella.
                    val latestItems = rawItems
                        .groupBy { it.parameter }
                        .mapValues { entry ->
                            entry.value.maxByOrNull { it.timestamp }
                        }
                        .values
                        .filterNotNull()
                        .sortedBy { it.parameter } // Muotoillaan lista aakkosjärjestykseen

                    _state.value = MeasurementState(
                        cityName = city,
                        items = latestItems,
                        isLoading = false
                    )
                }// Virheenhallinta
                is Resource.Error -> {
                    _state.value = MeasurementState(
                        error = result.message,
                        isLoading = false
                    )
                }

                else -> Unit
            }
        }
    }

    // Funktio ID:n muuttamiseksi kaupungin nimeen
    private fun getCityNameById(id: Int): String {
        return when (id) {
            9287 -> "Helsinki"
            4644 -> "Oulu Keskusta"
            else -> "Tuntematon paikka (ID: $id)"
        }
    }
}