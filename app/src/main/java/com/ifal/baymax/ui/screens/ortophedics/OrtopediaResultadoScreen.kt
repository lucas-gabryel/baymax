package com.ifal.baymax.ui.screens.ortophedics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun OrtopediaResultadoScreen(navController: NavController) {
    val nivelDor = OrtopediaTriageManager.nivelDor
    val sintomas = OrtopediaTriageManager.sintomas
    val detalhes = OrtopediaTriageManager.detalhes

    val sintomasTexto = if (sintomas.isEmpty()) "Nenhum sintoma selecionado" else sintomas.joinToString(", ")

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
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = OrtopediaLaranjaClaro)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Unidades com emergência ortopédica",
                    fontWeight = FontWeight.Bold,
                    color = OrtopediaLaranjaEscuro
                )
                Text(
                    text = "A lista em tempo real dos hospitais mais próximos da sua localização será carregada aqui via API.",
                    fontSize = 14.sp,
                    color = Color(0xFF4B5563)
                )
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