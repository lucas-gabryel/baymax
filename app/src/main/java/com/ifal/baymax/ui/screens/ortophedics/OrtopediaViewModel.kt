package com.ifal.baymax.ui.screens.ortophedics

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ifal.baymax.data.api.ortophedics.OrtopediaApiService
import com.ifal.baymax.data.db.ortophedics.OrtopediaDatabase
import com.ifal.baymax.data.db.ortophedics.OrtopediaTriagem
import com.ifal.baymax.data.repository.orthopedics.OrtopediaRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class OrtopediaViewModel(private val repository: OrtopediaRepository) : ViewModel() {

    var estado by mutableStateOf(OrtopediaUiState())
        private set

    fun atualizarDor(nivel: Int) {
        estado = estado.copy(nivelDor = nivel)
    }

    fun alternarSintoma(sintoma: String) {
        val sintomas = if (sintoma in estado.sintomas) {
            estado.sintomas - sintoma
        } else {
            estado.sintomas + sintoma
        }

        estado = estado.copy(sintomas = sintomas)
    }

    fun atualizarDetalhes(texto: String) {
        estado = estado.copy(detalhes = texto)
    }

    fun avaliar(onSalvo: () -> Unit) {
        if (estado.salvando) return

        val triagem = OrtopediaTriagem(
            nivelDor = estado.nivelDor,
            sintomas = estado.sintomas.joinToString(", "),
            detalhes = estado.detalhes
        )

        estado = estado.copy(salvando = true, erro = null)

        viewModelScope.launch {
            try {
                repository.salvarTriagem(triagem)
                estado = estado.copy(avaliacaoSalva = triagem)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                estado = estado.copy(erro = "Não foi possível salvar a triagem.")
                return@launch
            } finally {
                estado = estado.copy(salvando = false)
            }

            onSalvo()
        }
    }

    fun carregarHospitais() {
        viewModelScope.launch {
            estado = estado.copy(
                hospitais = emptyList(),
                carregandoHospitais = true,
                erroHospitais = null
            )

            try {
                val hospitais = repository.buscarHospitais()
                estado = estado.copy(hospitais = hospitais)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                estado = estado.copy(
                    erroHospitais = "Não foi possível carregar os hospitais no momento."
                )
            } finally {
                estado = estado.copy(carregandoHospitais = false)
            }
        }
    }

    fun carregarHistorico() {
        viewModelScope.launch {
            estado = estado.copy(
                carregandoHistorico = true,
                erroHistorico = null
            )

            try {
                val historico = repository.listarTriagens()
                estado = estado.copy(historico = historico)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                estado = estado.copy(
                    erroHistorico = "Não foi possível carregar o histórico."
                )
            } finally {
                estado = estado.copy(carregandoHistorico = false)
            }
        }
    }

    companion object {
        fun factory(context: Context) = viewModelFactory {
            initializer {
                val repository = OrtopediaRepository(
                    local = OrtopediaDatabase
                        .getInstance(context.applicationContext)
                        .ortopediaDao(),
                    remoto = OrtopediaApiService.create()
                )

                OrtopediaViewModel(repository)
            }
        }
    }

    fun reiniciarTriagem() {
        estado = OrtopediaUiState()
    }
}