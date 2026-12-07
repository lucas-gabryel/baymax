package com.ifal.baymax.data.repository.general

import android.util.Log
import com.ifal.baymax.data.api.general.UnidadeSaude
import com.ifal.baymax.data.api.general.UnidadeSaudeApi
import com.ifal.baymax.data.db.general.GeralTriagem
import com.ifal.baymax.data.db.general.GeralTriagemDao
import com.ifal.baymax.data.db.general.UnidadeSaudeDao

class GeralRepository(
    private val triagemDao: GeralTriagemDao,
    private val unidadeSaudeDao: UnidadeSaudeDao,
    private val unidadeSaudeApi: UnidadeSaudeApi
) {
    suspend fun salvarTriagem(triagem: GeralTriagem) {
        triagemDao.inserir(triagem)
    }

    suspend fun listarTriagens(): List<GeralTriagem> {
        return triagemDao.buscarTodas()
    }

    suspend fun buscarUnidades(codigoMunicipio: Int, codigoTipoUnidade: Int): List<UnidadeSaude> {
        var unidades: List<UnidadeSaude>

        try {
            unidades = unidadeSaudeApi
                .buscarUnidades(codigoMunicipio, codigoTipoUnidade)
                .estabelecimentos
                .map {
                    it.copy(codigoMunicipio = codigoMunicipio, codigoTipoUnidade = codigoTipoUnidade)
                }
            unidadeSaudeDao.upsertAll(unidades)
        } catch (e: Exception) {
            Log.e("GeralRepository", "Falha ao buscar unidades da API: ${e.message}", e)
            unidades = unidadeSaudeDao.findAll(codigoMunicipio, codigoTipoUnidade)
        }

        return unidades
    }
}
