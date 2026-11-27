package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PatientRecordEntity::class], version = 1, exportSchema = false)
abstract class PediaNormDatabase : RoomDatabase() {
    abstract fun patientRecordDao(): PatientRecordDao

    companion object {
        @Volatile
        private var INSTANCE: PediaNormDatabase? = null

        fun getInstance(context: Context): PediaNormDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PediaNormDatabase::class.java,
                    "pedianorm_offline.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
