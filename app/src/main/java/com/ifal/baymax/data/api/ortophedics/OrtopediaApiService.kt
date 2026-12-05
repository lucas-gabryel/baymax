package com.ifal.baymax.data.api.ortophedics

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Headers

data class HospitalItem(
    @SerializedName("place_id")
    val id: Long,
    val name: String?,
    @SerializedName("display_name")
    val endereco: String?
)

interface OrtopediaApiService {

    @Headers("User-Agent: BaymaxIFAL/1.0")
    @GET("search?q=hospital+arapiraca&format=jsonv2&limit=10")
    suspend fun buscarHospitais(): List<HospitalItem>

    companion object {
        fun create(): OrtopediaApiService {
            return Retrofit.Builder()
                .baseUrl("https://nominatim.openstreetmap.org/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(OrtopediaApiService::class.java)
        }
    }
}