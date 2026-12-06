package com.ifal.baymax.data.db.cardiology

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import com.ifal.baymax.domain.cardiology.CardiologiaRecord

@Dao
interface CardiologiaDao {
    @Insert(onConflict = REPLACE)
    suspend fun insertAll(records: List<CardiologiaRecord>)

    @Upsert
    suspend fun upsertAll(records: List<CardiologiaRecord>)

    @Query("SELECT * FROM CardiologiaRecord")
    suspend fun findAll(): List<CardiologiaRecord>
}