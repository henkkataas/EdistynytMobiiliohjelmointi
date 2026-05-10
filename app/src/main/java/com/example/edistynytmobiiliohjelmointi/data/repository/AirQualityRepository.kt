package com.example.edistynytmobiiliohjelmointi.data.repository

import com.example.edistynytmobiiliohjelmointi.data.remote.responses.AirQualityApi
import com.example.edistynytmobiiliohjelmointi.data.remote.responses.MeasurementDto
import com.example.edistynytmobiiliohjelmointi.util.Resource
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AirQualityRepository @Inject constructor(
    private val api: AirQualityApi
) {
    suspend fun getDailyMeasurements(openaqId: Int, date: String): Resource<List<MeasurementDto>> {
        return try {
            val response = api.getDailyMeasurements(openaqId, date)
            Resource.Success(response)
        } catch (e: Exception) {
            Resource.Error("Tapahtui virhe: ${e.localizedMessage ?: "Tuntematon virhe"}")
        }
    }
}