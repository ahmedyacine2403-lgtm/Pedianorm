package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patient_records")
data class PatientRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val patientName: String,
    val sexCode: String, // "MALE" or "FEMALE"
    val weightKg: Double,
    val heightCm: Double,
    val birthDateMillis: Long,
    val lastConstantType: String,
    val diagnosisTitle: String,
    val diagnosisSeverity: String,
    val summaryValue: String,
    val measuredHrBpm: Int? = null,
    val measuredRrPerMin: Int? = null,
    val measuredSbpMmHg: Int? = null,
    val measuredDbpMmHg: Int? = null,
    val measuredTempC: Double? = null,
    val measuredSpo2Pct: Int? = null,
    val serumCreatinineMgDl: Double? = null,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)
