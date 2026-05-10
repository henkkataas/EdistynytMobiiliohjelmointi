package com.example.edistynytmobiiliohjelmointi.di

import com.example.edistynytmobiiliohjelmointi.data.remote.responses.AirQualityApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

// Hilt hoitaa riippuvuuksien luomisen ja singleton pitää luodut oliot muistissa
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAirQualityApi(): AirQualityApi {
        return Retrofit.Builder()
            .baseUrl(AirQualityApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AirQualityApi::class.java)
    }
}