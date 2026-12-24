package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        BookmarkEntity::class,
        ReminderEntity::class,
        SymptomLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class NabzYarDatabase : RoomDatabase() {
    abstract fun nabzYarDao(): NabzYarDao

    companion object {
        @Volatile
        private var INSTANCE: NabzYarDatabase? = null

        fun getInstance(context: Context): NabzYarDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NabzYarDatabase::class.java,
                    "nabzyar_local.db"
                ).build().also { INSTANCE = it }
            }
    }
}
