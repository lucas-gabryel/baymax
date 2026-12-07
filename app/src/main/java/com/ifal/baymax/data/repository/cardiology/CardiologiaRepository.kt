package com.ifal.baymax.data.repository.cardiology

import com.ifal.baymax.data.api.cardiology.CardiologiaApiService
import com.ifal.baymax.data.db.cardiology.CardiologiaDao
import com.ifal.baymax.domain.cardiology.CardiologiaRecord

class CardiologiaRepository(
    private val dao: CardiologiaDao,
    private val apiService: CardiologiaApiService
) {
    suspend fun findAll(): List<CardiologiaRecord> {
        var recomendacoes = emptyList<CardiologiaRecord>()

        try {
            recomendacoes = apiService.buscarRecomendacoes().recomendacoes

            dao.upsertAll(recomendacoes)
        } catch (e: Exception) {
            android.util.Log.e("ERRO_API", "Falha ao buscar da API: ${e.message}", e)
            recomendacoes = dao.findAll()
        }

        return recomendacoes
    }
}