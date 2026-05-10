package com.example.edistynytmobiiliohjelmointi.ui.measurements

import com.example.edistynytmobiiliohjelmointi.data.remote.responses.MeasurementDto

// Dataclass, joka pitää kirjaa mittausnäkymän tilasta
data class MeasurementState(
    val isLoading: Boolean = false,
    val cityName: String = "",
    val items: List<MeasurementDto> = emptyList(),
    val error: String? = null
)