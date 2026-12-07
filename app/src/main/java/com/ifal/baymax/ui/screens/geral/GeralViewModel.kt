package com.ifal.baymax.ui.screens.geral

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ifal.baymax.data.api.general.GeralRetrofitHelper
import com.ifal.baymax.data.db.general.GeralDatabase
import com.ifal.baymax.data.db.general.GeralTriagem
import com.ifal.baymax.data.repository.general.GeralRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val CODIGO_ARAPIRACA = 270030
private const val TIPO_UBS = 2
private const val TIPO_PRONTO_ATENDIMENTO = 73
private const val NIVEL_URGENTE = 8

fun isUrgente(nivelDor: Int) = nivelDor >= NIVEL_URGENTE

class GeralViewModel(
    private val repository: GeralRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(GeralUiState())
    val uiState: StateFlow<GeralUiState> = _uiState.asStateFlow()

    fun atualizarNivelDor(nivel: Int) {
        _uiState.update { it.copy(nivelDor = nivel) }
    }

    fun alternarSintoma(sintoma: String) {
        _uiState.update {
            val sintomas = if (sintoma in it.sintomas) it.sintomas - sintoma else it.sintomas + sintoma
            it.copy(sintomas = sintomas)
        }
    }

    fun atualizarDetalhes(texto: String) {
        _uiState.update { it.copy(detalhes = texto) }
    }

    fun avaliar(onSalvo: (nivelDor: Int) -> Unit) {
        val estado = _uiState.value
        if (estado.salvando) return

        val triagem = GeralTriagem(
            nivelDor = estado.nivelDor,
            sintomas = estado.sintomas.joinToString(", "),
            detalhes = estado.detalhes
        )

        _uiState.update { it.copy(salvando = true, erro = null) }

        viewModelScope.launch {
            try {
                repository.salvarTriagem(triagem)
            } catch (e: Exception) {
                _uiState.update { it.copy(erro = "Não foi possível salvar a triagem.") }
                return@launch
            } finally {
                _uiState.update { it.copy(salvando = false) }
            }

            onSalvo(triagem.nivelDor)
        }
    }

    fun carregarUnidades(nivelDor: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(carregandoUnidades = true, erroUnidades = false) }

            try {
                val unidades = repository.buscarUnidades(
                    codigoMunicipio = CODIGO_ARAPIRACA,
                    codigoTipoUnidade = if (isUrgente(nivelDor)) TIPO_PRONTO_ATENDIMENTO else TIPO_UBS
                )
                _uiState.update { it.copy(unidades = unidades) }
            } catch (e: Exception) {
                _uiState.update { it.copy(unidades = emptyList(), erroUnidades = true) }
            } finally {
                _uiState.update { it.copy(carregandoUnidades = false) }
            }
        }
    }

    fun carregarHistorico() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregandoHistorico = true, erroHistorico = false) }

            try {
                val historico = repository.listarTriagens()
                _uiState.update { it.copy(historico = historico) }
            } catch (e: Exception) {
                _uiState.update { it.copy(erroHistorico = true) }
            } finally {
                _uiState.update { it.copy(carregandoHistorico = false) }
            }
        }
    }

    fun reiniciarTriagem() {
        _uiState.update {
            it.copy(nivelDor = 5, sintomas = emptySet(), detalhes = "", salvando = false, erro = null)
        }
    }

    companion object {
        fun factory(context: Context) = viewModelFactory {
            initializer {
                val database = GeralDatabase.getInstance(context.applicationContext)
                val repository = GeralRepository(
                    triagemDao = database.triagemDao(),
                    unidadeSaudeDao = database.unidadeSaudeDao(),
                    unidadeSaudeApi = GeralRetrofitHelper().unidadeSaudeApi
                )

                GeralViewModel(repository)
            }
        }
    }
}
