package com.ifal.baymax.data.repository.orthopedics

import com.ifal.baymax.data.api.ortophedics.HospitalItem
import com.ifal.baymax.data.api.ortophedics.OrtopediaApiService
import com.ifal.baymax.data.db.ortophedics.OrtopediaDao
import com.ifal.baymax.data.db.ortophedics.OrtopediaTriagem

class OrtopediaRepository(
    private val local: OrtopediaDao,
    private val remoto: OrtopediaApiService
) {
    suspend fun salvarTriagem(triagem: OrtopediaTriagem) {
        local.criarTriagem(triagem)
    }

    suspend fun listarTriagens(): List<OrtopediaTriagem> {
        return local.mostrarTodasAsTriagens()
    }

    suspend fun buscarHospitais(): List<HospitalItem> {
        return remoto.buscarHospitais()
    }
}