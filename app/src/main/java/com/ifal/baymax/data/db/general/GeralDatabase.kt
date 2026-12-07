package com.ifal.baymax.data.db.general

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ifal.baymax.data.api.general.UnidadeSaude

@Database(
    version = 2,
    entities = [GeralTriagem::class, UnidadeSaude::class],
    exportSchema = false
)
abstract class GeralDatabase: RoomDatabase() {

    abstract fun triagemDao(): GeralTriagemDao

    abstract fun unidadeSaudeDao(): UnidadeSaudeDao

    companion object {
        fun getInstance(context: Context): GeralDatabase {
            return Room.databaseBuilder(
                context,
                GeralDatabase::class.java,
                "baymax_geral.db"
            ).build()
        }
    }
}
