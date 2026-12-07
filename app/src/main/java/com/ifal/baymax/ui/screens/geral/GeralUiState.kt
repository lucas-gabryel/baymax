package com.ifal.baymax.ui.screens.geral

import com.ifal.baymax.data.api.general.UnidadeSaude
import com.ifal.baymax.data.db.general.GeralTriagem

data class GeralUiState(
    val nivelDor: Int = 5,
    val sintomas: Set<String> = emptySet(),
    val detalhes: String = "",
    val salvando: Boolean = false,
    val erro: String? = null,

    val unidades: List<UnidadeSaude> = emptyList(),
    val carregandoUnidades: Boolean = true,
    val erroUnidades: Boolean = false,

    val historico: List<GeralTriagem> = emptyList(),
    val carregandoHistorico: Boolean = true,
    val erroHistorico: Boolean = false
)
