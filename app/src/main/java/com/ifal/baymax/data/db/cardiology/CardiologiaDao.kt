package com.ifal.baymax.data.db.cardiology

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CardiologiaDao {

    @Insert
    suspend fun salvarTriagem(record: CardiologiaRecord)
}