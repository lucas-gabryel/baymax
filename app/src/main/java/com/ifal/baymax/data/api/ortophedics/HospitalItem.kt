package com.ifal.baymax.data.api.ortophedics

import com.google.gson.annotations.SerializedName

data class HospitalItem(
    @SerializedName("place_id")
    val id: Long,
    val name: String?,
    @SerializedName("display_name")
    val endereco: String?
)