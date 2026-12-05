package com.ifal.baymax.ui.screens.ortophedics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ifal.baymax.db.ortophedics.OrtopediaDatabase
import com.ifal.baymax.db.ortophedics.OrtopediaTriagem
import com.ifal.baymax.ui.navigation.Screen
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

val OrtopediaLaranja = Color(0xFFFB923C)
val OrtopediaLaranjaEscuro = Color(0xFFEA580C)
val OrtopediaLaranjaClaro = Color(0xFFFFF7ED)

private val sintomasOrtopedia = listOf("Tornozelo", "Coluna", "Joelho", "Pancada recente")

@Composable
private fun OrtopediaHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.linearGradient(listOf(OrtopediaLaranja, OrtopediaLaranjaEscuro)))
            .padding(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "🦴", fontSize = 40.sp)
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = "Ortopedia",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Assistente de triagem",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun CardNivelDor(
    nivelDor: Int,
    onNivelDorChange: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Qual o seu nível de dor?",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("\uD83D\uDE42")
                Text("\uD83D\uDE10")
                Text("\uD83D\uDE1F")
                Text("\uD83D\uDE2B")
                Text("\uD83D\uDE2D")
            }
            Slider(
                value = nivelDor.toFloat(),
                onValueChange = { onNivelDorChange(it.roundToInt()) },
                valueRange = 0f..10f,
                steps = 9,
                modifier = Modifier.padding(top = 12.dp),
                colors = SliderDefaults.colors(
                    thumbColor = Color(0xFFEA580C),
                    activeTrackColor = Color(0xFFEA580C)
                )
            )
            Text(
                text = nivelDor.toString(),
                color = Color(0xFFEA580C),
                fontSize = 40.sp,
                fontWeight = FontWeight.Black
            )
        }
    }
}

@Composable
private fun SelecaoSintomasOrtopedia(
    selecionados: Set<String>,
    onSintomaClick: (String) -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            text = "Selecione o(s) sintoma(s)",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        FlowRow(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            sintomasOrtopedia.forEach { sintoma ->
                ChipSintomaOrtopedia(
                    sintoma = sintoma,
                    selecionado = sintoma in selecionados,
                    onClick = { onSintomaClick(sintoma) }
                )
            }
        }
    }
}

@Composable
private fun ChipSintomaOrtopedia(
    sintoma: String,
    selecionado: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selecionado,
        onClick = onClick,
        label = { Text(sintoma) },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = OrtopediaLaranjaClaro,
            selectedLabelColor = OrtopediaLaranjaEscuro
        )
    )
}

object OrtopediaTriageManager {
    var nivelDor: Int = 5
    var sintomas: Set<String> = emptySet()
    var detalhes: String = ""
}

@Composable
private fun CampoDetalhesOrtopedia(
    detalhes: String,
    onDetalhesChange: (String) -> Unit
) {
    OutlinedTextField(
        value = detalhes,
        onValueChange = onDetalhesChange,
        label = { Text("Adicione outros detalhes (opcional)") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        minLines = 3,
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
fun OrtopediaScreen(navController: NavController) {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var nivelDor by remember { mutableIntStateOf(5) }
    var sintomas by remember { mutableStateOf(setOf<String>()) }
    var detalhes by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FAFB))
            .verticalScroll(rememberScrollState())
    ) {
        OrtopediaHeader()

        CardNivelDor(
            nivelDor = nivelDor,
            onNivelDorChange = { nivelDor = it }
        )
        SelecaoSintomasOrtopedia(
            selecionados = sintomas,
            onSintomaClick = { sintoma ->
                sintomas = if (sintoma in sintomas) sintomas - sintoma else sintomas + sintoma
            }
        )
        CampoDetalhesOrtopedia(
            detalhes = detalhes,
            onDetalhesChange = { detalhes = it }
        )
        Button(
            onClick = {

                val banco = OrtopediaDatabase.getInstance(context)

                scope.launch {
                    banco.ortopediaDao().criarTriagem(
                        OrtopediaTriagem(
                            nivelDor = nivelDor,
                            sintomas = sintomas.joinToString(", "),
                            detalhes = detalhes
                        )
                    )
                }

                OrtopediaTriageManager.nivelDor = nivelDor
                OrtopediaTriageManager.sintomas = sintomas
                OrtopediaTriageManager.detalhes = detalhes

                navController.navigate(Screen.OrtopediaResultado.route)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = OrtopediaLaranjaEscuro)
        ) {
            Text("Avaliação", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        OutlinedButton(
            onClick = {
                navController.navigate(Screen.OrtopediaHistorico.route)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(50.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Verificar histórico de triagens", color = Color.DarkGray)
        }
    }
}
