package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        RouteCompletionEntity::class,
        RouteGuessEntity::class,
        RouteQuizEntity::class,
        RevealedFactEntity::class,
        AppFlagEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class JournalDatabase : RoomDatabase() {
    abstract fun journalDao(): JournalDao

    companion object {
        @Volatile
        private var INSTANCE: JournalDatabase? = null

        fun getInstance(context: Context): JournalDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    JournalDatabase::class.java,
                    "rok_na_znackach_2027.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
