package com.ifal.baymax.domain.cardiology

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class CardiologiaRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nivel: String,
    val sintoma: String,
    val recomendacao: String
)