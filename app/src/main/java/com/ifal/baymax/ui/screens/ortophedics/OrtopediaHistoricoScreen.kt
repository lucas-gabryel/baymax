package com.ifal.baymax.ui.screens.ortophedics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ifal.baymax.db.ortophedics.OrtopediaDatabase
import com.ifal.baymax.db.ortophedics.OrtopediaTriagem
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun OrtopediaHistoricoScreen(navController: NavController) {
    val context = LocalContext.current

    var triagens by remember { mutableStateOf<List<OrtopediaTriagem>>(emptyList()) }

    LaunchedEffect(Unit) {
        triagens = OrtopediaDatabase.getInstance(context).ortopediaDao().mostrarTodasAsTriagens()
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

        if (triagens.isEmpty()) {
            Text(
                text = "Nenhuma triagem encontrada no banco.",
                color = Color.Gray
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(triagens) { triagem ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Dor: ${triagem.nivelDor}/10",
                                fontWeight = FontWeight.Bold,
                                color = OrtopediaLaranjaEscuro
                            )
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

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = OrtopediaLaranjaEscuro)
        ) {
            Text("Voltar")
        }
    }
}