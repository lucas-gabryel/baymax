package com.ifal.baymax.ui.screens.ortophedics

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun OrtopediaHistoricoScreen(navController: NavController, viewModel: OrtopediaViewModel) {
    val estado = viewModel.estado

    LaunchedEffect(Unit) {
        viewModel.carregarHistorico()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Histórico de Triagens",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = OrtopediaLaranjaEscuro
        )

        when {
            estado.carregandoHistorico -> {
                CircularProgressIndicator(color = OrtopediaLaranjaEscuro)
            }

            estado.erroHistorico != null -> {
                Text(
                    text = estado.erroHistorico,
                    color = Color.Red
                )
            }

            estado.historico.isEmpty() -> {
                Text(
                    text = "Nenhuma triagem encontrada no banco.",
                    color = Color.Gray
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(estado.historico, key = { it.id }) { triagem ->
                        OutlinedCard(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, OrtopediaLaranja),
                            colors = CardDefaults.outlinedCardColors(containerColor = Color.White)
                        ) {
                            Text(
                                text = "Nível de dor · ${triagem.nivelDor}/10",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(OrtopediaLaranjaClaro)
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                color = OrtopediaLaranjaEscuro,
                                fontWeight = FontWeight.Bold
                            )

                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = "Região: ${triagem.sintomas}")

                                if (triagem.detalhes.isNotBlank()) {
                                    Text(
                                        text = "Detalhes: ${triagem.detalhes}",
                                        color = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = OrtopediaLaranjaEscuro)
        ) {
            Text("Voltar")
        }
    }
}