package com.ifal.baymax.data.api.general

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

data class EstabelecimentosResponse(
    @SerializedName("estabelecimentos") val estabelecimentos: List<UnidadeSaude>
)

@Entity(tableName = "unidade_saude")
data class UnidadeSaude(
    @PrimaryKey
    @SerializedName("codigo_cnes") val codigoCnes: Int,
    @SerializedName("nome_fantasia") val nome: String?,
    @SerializedName("endereco_estabelecimento") val endereco: String?,
    @SerializedName("numero_estabelecimento") val numero: String?,
    @SerializedName("bairro_estabelecimento") val bairro: String?,
    @SerializedName("numero_telefone_estabelecimento") val telefone: String?,
    @SerializedName("codigo_municipio") val codigoMunicipio: Int = 0,
    @SerializedName("codigo_tipo_unidade") val codigoTipoUnidade: Int = 0
)
