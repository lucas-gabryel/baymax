package com.ifal.baymax.db.ortophedics

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [OrtopediaTriagem::class], version = 1, exportSchema = false)
abstract class OrtopediaDatabase : RoomDatabase() {

    abstract fun ortopediaDao(): OrtopediaDao

    companion object {

        @Volatile
        private var INSTANCE: OrtopediaDatabase? = null

        fun getInstance(context: Context): OrtopediaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    OrtopediaDatabase::class.java,
                    "ortopedia.db"
                )
                    .allowMainThreadQueries()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}