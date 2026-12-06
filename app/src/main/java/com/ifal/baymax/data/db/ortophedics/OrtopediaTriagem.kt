package com.ifal.baymax.data.db.ortophedics

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ortopedia_triagem")
data class OrtopediaTriagem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nivelDor: Int,
    val sintomas: String,
    val detalhes: String,
    val dataHora: Long = System.currentTimeMillis()
)