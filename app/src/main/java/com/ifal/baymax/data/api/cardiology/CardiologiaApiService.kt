package com.ifal.baymax.data.api.cardiology

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface CardiologiaApiService {
    @GET("lucas-gabryel/baymax/main/api_cardio.json")
    suspend fun buscarRecomendacoes(): List<RecomendacaoCardio>

    companion object {
        fun create(): CardiologiaApiService = Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CardiologiaApiService::class.java)
    }
}