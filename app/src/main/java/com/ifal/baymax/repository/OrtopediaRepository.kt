package com.ifal.baymax.repository

import com.ifal.baymax.api.ortophedics.HospitalItem
import com.ifal.baymax.api.ortophedics.OrtopediaApiService
import com.ifal.baymax.db.ortophedics.OrtopediaDao
import com.ifal.baymax.db.ortophedics.OrtopediaTriagem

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