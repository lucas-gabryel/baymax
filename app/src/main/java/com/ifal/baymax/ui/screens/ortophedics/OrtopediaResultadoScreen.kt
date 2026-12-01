package com.ifal.baymax.ui.screens.ortophedics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ifal.baymax.api.ortophedics.HospitalItem
import com.ifal.baymax.api.ortophedics.OrtopediaApiService

@Composable
fun OrtopediaResultadoScreen(navController: NavController) {
    val nivelDor = OrtopediaTriageManager.nivelDor
    val sintomas = OrtopediaTriageManager.sintomas
    val detalhes = OrtopediaTriageManager.detalhes

    val sintomasTexto = if (sintomas.isEmpty()) "Nenhum sintoma selecionado" else sintomas.joinToString(", ")

    var hospitais by remember { mutableStateOf<List<HospitalItem>>(emptyList()) }
    var carregando by remember { mutableStateOf(true) }
    var erro by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            hospitais = OrtopediaApiService.create().buscarHospitais()
        } catch (e: Exception) {
            erro = "Não foi possível carregar os hospitais no momento."
        } finally {
            carregando = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FAFB))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Resultado da Triagem",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Resumo da Avaliação",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = OrtopediaLaranjaEscuro
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Nível de dor informado: ", fontWeight = FontWeight.SemiBold)
                    Text(text = "$nivelDor/10", color = OrtopediaLaranjaEscuro, fontWeight = FontWeight.Bold)
                }
                Text(text = "Região afetada / Sintomas: $sintomasTexto")
                if (detalhes.isNotBlank()) {
                    Text(text = "Detalhes: $detalhes", color = Color.Gray)
                }
            }
        }

        Text(
            text = "Hospitais Recomendados",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937)
        )

        when {
            carregando -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = OrtopediaLaranjaEscuro)
                }
            }
            erro != null -> {
                Text(text = erro!!, color = Color.Red, fontSize = 14.sp)
            }
            hospitais.isEmpty() -> {
                Text(text = "Nenhum hospital encontrado.", color = Color.Gray)
            }
            else -> {
                hospitais.forEach { hospital ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = OrtopediaLaranjaClaro)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = hospital.name ?: "Hospital / UPA",
                                fontWeight = FontWeight.Bold,
                                color = OrtopediaLaranjaEscuro,
                                fontSize = 15.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = hospital.endereco ?: "Endereço não informado",
                                fontSize = 13.sp,
                                color = Color(0xFF4B5563)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = OrtopediaLaranjaEscuro)
        ) {
            Text("Fazer nova triagem", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}