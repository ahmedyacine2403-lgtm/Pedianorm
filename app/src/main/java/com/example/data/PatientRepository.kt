package com.example.data

import com.example.localization.AppLanguage
import kotlinx.coroutines.flow.Flow

class PatientRepository(
    private val dao: PatientRecordDao,
    private val languagePrefs: LanguagePreferences
) {
    val allRecords: Flow<List<PatientRecordEntity>> = dao.getAllRecords()
    val selectedLanguage: Flow<AppLanguage> = languagePrefs.selectedLanguage
    val darkModeEnabled: Flow<Boolean> = languagePrefs.darkModeEnabled

    suspend fun saveRecord(record: PatientRecordEntity): Long {
        return dao.insertOrUpdate(record)
    }

    suspend fun deleteRecord(id: Long) {
        dao.deleteById(id)
    }

    suspend fun setLanguage(language: AppLanguage) {
        languagePrefs.setLanguage(language)
    }

    suspend fun setDarkMode(enabled: Boolean) {
        languagePrefs.setDarkMode(enabled)
    }
}
