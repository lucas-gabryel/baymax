package com.ifal.baymax.data.repository.cardiology

import com.ifal.baymax.data.api.cardiology.CardiologiaApiService
import com.ifal.baymax.data.db.cardiology.CardiologiaDao
import com.ifal.baymax.data.db.cardiology.CardiologiaRecord

class CardiologiaRepository(
    private val dao: CardiologiaDao,
    private val apiService: CardiologiaApiService
) {
    suspend fun salvarTriagem(record: CardiologiaRecord) {
        dao.salvarTriagem(record)
    }
    suspend fun buscarRecomendacao(nivel: String, sintoma: String): String {
        try {
            val lista = apiService.buscarRecomendacoes()

            val resultado = lista.find {
                it.nivel == nivel && it.sintoma == sintoma
            }

            return resultado?.recomendacao ?: "Recomendação não encontrada para esta combinação."
        } catch (e: Exception) {
            throw Exception("Erro ao conectar com a API: ${e.message}")
        }
    }
}