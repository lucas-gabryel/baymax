package com.ifal.baymax.data.db.ortophedics

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface OrtopediaDao {

    @Insert
    suspend fun criarTriagem(triagem: OrtopediaTriagem)

    @Query("SELECT * FROM ortopedia_triagem ORDER BY id DESC")
    suspend fun mostrarTodasAsTriagens(): List<OrtopediaTriagem>
}