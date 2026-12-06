package com.ifal.baymax.data.db.cardiology

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import com.ifal.baymax.domain.cardiology.CardiologiaRecord

@Database(
    version = 3, entities = [CardiologiaRecord::class]
)
abstract class CardiologiaDatabase : RoomDatabase() {

    abstract fun cardiologiaDao(): CardiologiaDao

    companion object {
        fun getInstance(context: Context): CardiologiaDatabase {
            return Room.databaseBuilder(
                context,
                CardiologiaDatabase::class.java,
                "baymax_cardio.db"
            ).fallbackToDestructiveMigration(dropAllTables = true)
                .build()
        }
    }
}