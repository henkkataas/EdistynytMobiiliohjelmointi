package com.example.edistynytmobiiliohjelmointi.data.remote.responses

import com.example.edistynytmobiiliohjelmointi.data.remote.responses.MeasurementDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AirQualityApi {

    // Määritellään haku openaq_id:n perusteella
    @GET("measurements/{openaq_id}")
    suspend fun getDailyMeasurements(
        @Path("openaq_id") openaqId: Int,
        @Query("date") date: String // FastAPI odottaa muotoa YYYY-MM-DD
    ): List<MeasurementDto>

    companion object {
        // Erikoisosoite 10.0.2.2 reitittää liikenteen tietokoneen localhostiin
        const val BASE_URL = "http://10.0.2.2:8000/"
    }
}