package com.ifal.baymax.data.db.general

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.ifal.baymax.data.api.general.UnidadeSaude

@Dao
interface UnidadeSaudeDao {

    @Upsert
    suspend fun upsertAll(unidades: List<UnidadeSaude>)

    @Query(
        "SELECT * FROM unidade_saude " +
            "WHERE codigoMunicipio = :codigoMunicipio AND codigoTipoUnidade = :codigoTipoUnidade " +
            "ORDER BY nome"
    )
    suspend fun findAll(codigoMunicipio: Int, codigoTipoUnidade: Int): List<UnidadeSaude>
}
