package com.ifal.baymax.data.api.cardiology

import com.ifal.baymax.domain.cardiology.CardiologiaResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface CardiologiaApiService {
    @GET(".")
    suspend fun buscarRecomendacoes(
        @Query("file") file: String = "api_cardio.json",
        @Query("ref") ref: String = "main"
    ): CardiologiaResponse

    companion object {
        fun create(): CardiologiaApiService = Retrofit.Builder()
            .baseUrl("https://fake-db-pi.vercel.app/dbfake/@KWm2u4qhcXNs/lucas-gabryel/baymax/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CardiologiaApiService::class.java)
    }
}