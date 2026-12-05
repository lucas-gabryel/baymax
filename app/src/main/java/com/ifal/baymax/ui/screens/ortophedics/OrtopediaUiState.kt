package com.ifal.baymax.ui.screens.ortophedics

import com.ifal.baymax.data.api.ortophedics.HospitalItem
import com.ifal.baymax.data.db.ortophedics.OrtopediaTriagem

data class OrtopediaUiState(
    val nivelDor: Int = 5,
    val sintomas: Set<String> = emptySet(),
    val detalhes: String = "",
    val salvando: Boolean = false,
    val erro: String? = null,
    val avaliacaoSalva: OrtopediaTriagem? = null,
    val hospitais: List<HospitalItem> = emptyList(),
    val carregandoHospitais: Boolean = true,
    val erroHospitais: String? = null,
    val historico: List<OrtopediaTriagem> = emptyList(),
    val carregandoHistorico: Boolean = true,
    val erroHistorico: String? = null
)