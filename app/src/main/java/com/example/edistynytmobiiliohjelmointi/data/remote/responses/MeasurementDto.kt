package com.example.edistynytmobiiliohjelmointi.data.remote.responses

data class MeasurementDto(
    val parameter: String,
    val value: Double,
    val unit: String,
    val timestamp: String,
    val location_id: Int
)
