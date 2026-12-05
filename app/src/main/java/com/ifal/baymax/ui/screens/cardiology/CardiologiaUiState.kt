package com.ifal.baymax.ui.screens.cardiology

data class CardiologiaUiState(
    val nivelDeDor: Int = 5,
    val sintomaSelecionado: String? = null,
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val recomendacao: String = ""
)