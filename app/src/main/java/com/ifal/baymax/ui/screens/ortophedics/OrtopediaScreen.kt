package com.ifal.baymax.ui.screens.ortophedics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrtopediaScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Ortopedia - Unidades de Urgência",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFEA580C)
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(top = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ItemHospital(
                nome = "HGE - Hospital Geral",
                tipoAtendimento = "Trauma e Fraturas 24h",
                distanciaOuStatus = "1.2 km",
            )
            ItemHospital(
                nome = "UPA Tabuleiro",
                tipoAtendimento = "Pronto Atendimento Ortopédico",
                distanciaOuStatus = "3.8 km",
            )
            ItemHospital(
                nome = "Hospital Veredas",
                tipoAtendimento = "Emergência Ortopédica",
                distanciaOuStatus = "4.5 km",
            )
            ItemHospital(
                nome = "UPA Jacintinho",
                tipoAtendimento = "Imobilizações e Suturas",
                distanciaOuStatus = "5.1 km",
            )
            ItemHospital(
                nome = "Hospital Metropolitano",
                tipoAtendimento = "Centro Ortopédico Especializado",
                distanciaOuStatus = "7.0 km",
            )
        }
    }
}