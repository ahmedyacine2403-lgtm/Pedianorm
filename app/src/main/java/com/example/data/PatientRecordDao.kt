package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientRecordDao {

    @Query("SELECT * FROM patient_records ORDER BY updatedAtMillis DESC")
    fun getAllRecords(): Flow<List<PatientRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(record: PatientRecordEntity): Long

    @Query("DELETE FROM patient_records WHERE id = :id")
    suspend fun deleteById(id: Long)
}
