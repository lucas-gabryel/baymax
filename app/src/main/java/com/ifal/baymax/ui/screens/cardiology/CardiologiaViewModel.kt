package com.ifal.baymax.ui.screens.cardiology

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ifal.baymax.data.db.cardiology.CardiologiaRecord
import com.ifal.baymax.data.repository.cardiology.CardiologiaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CardiologiaViewModel(
    private val repository: CardiologiaRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(CardiologiaUiState())
    val uiState: StateFlow<CardiologiaUiState> = _uiState.asStateFlow()

    fun atualizarNivelDeDor(novoValor: Int) {
        _uiState.update { currentState ->
            currentState.copy(nivelDeDor = novoValor)
        }
    }
    fun atualizarSintoma(novoSintoma: String?) {
        _uiState.update { currentState ->
            currentState.copy(sintomaSelecionado = novoSintoma)
        }
    }
    fun salvarTriagem(record: CardiologiaRecord) {
        viewModelScope.launch {
            repository.salvarTriagem(record)
        }
    }
    fun buscarRecomendacao(nivel: Int, sintoma: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isError = false) }

            try {
                val nivelTexto = when {
                    nivel >= 8 -> "Alto"
                    nivel >= 5 -> "Moderado"
                    else -> "Leve"
                }

                val recomendacao = repository.buscarRecomendacao(nivelTexto, sintoma)
                _uiState.update { currentState ->
                    currentState.copy(
                        recomendacao = recomendacao,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoading = false,
                        isError = true,
                    )
                }
            }
        }
    }
}