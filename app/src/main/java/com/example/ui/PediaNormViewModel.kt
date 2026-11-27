package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.PatientRecordEntity
import com.example.data.PatientRepository
import com.example.domain.calculator.PediatricAgeCalculator
import com.example.domain.calculator.PediatricConstantsEngine
import com.example.domain.calculator.PediatricDosageEngine
import com.example.domain.model.ConstantCalculationResult
import com.example.domain.model.DrugCategory
import com.example.domain.model.DrugDosingCalculation
import com.example.domain.model.PatientBiometrics
import com.example.domain.model.PediatricAge
import com.example.domain.model.Sex
import com.example.domain.model.VitalConstantType
import com.example.localization.AppLanguage
import com.example.localization.AppStrings
import com.example.localization.stringsFor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AppTab {
    CONSTANTS,
    MEDICATIONS,
    RECORDS
}

data class FormInputState(
    val editingRecordId: Long? = null,
    val patientName: String = "",
    val sex: Sex = Sex.MALE,
    val weightInput: String = "",
    val heightInput: String = "",
    val birthDateMillis: Long? = null,
    val selectedConstant: VitalConstantType? = null,
    val measuredHrInput: String = "",
    val measuredRrInput: String = "",
    val measuredSbpInput: String = "",
    val measuredDbpInput: String = "",
    val measuredTempInput: String = "",
    val measuredSpo2Input: String = "",
    val serumCreatinineInput: String = "",
    val medSearchQuery: String = "",
    val selectedDrugCategory: DrugCategory = DrugCategory.ALL,
    val highDoseMode: Boolean = false,
    val recordSearchQuery: String = "",
    val activeTab: AppTab = AppTab.CONSTANTS,
    val showLanguageDialog: Boolean = false,
    val saveBannerTimestamp: Long? = null
)

data class PediaNormUiState(
    val language: AppLanguage = AppLanguage.ARABIC,
    val isDarkMode: Boolean = false,
    val strings: AppStrings = stringsFor(AppLanguage.ARABIC),
    val form: FormInputState = FormInputState(),
    val biometrics: PatientBiometrics = PatientBiometrics(),
    val computedAge: PediatricAge? = null,
    val activeConstantResult: ConstantCalculationResult? = null,
    val drugCalculations: List<DrugDosingCalculation> = emptyList(),
    val savedRecords: List<PatientRecordEntity> = emptyList(),
    val filteredRecords: List<PatientRecordEntity> = emptyList()
)

class PediaNormViewModel(
    private val repository: PatientRepository
) : ViewModel() {

    private val formState = MutableStateFlow(FormInputState())

    val uiState: StateFlow<PediaNormUiState> = combine(
        repository.selectedLanguage,
        repository.darkModeEnabled,
        repository.allRecords,
        formState
    ) { language, isDarkMode, records, form ->
        val strings = stringsFor(language)
        val weight = parseDecimalInput(form.weightInput)
        val height = parseDecimalInput(form.heightInput)

        val biometrics = PatientBiometrics(
            recordId = form.editingRecordId,
            patientName = form.patientName.trim(),
            sex = form.sex,
            weightKg = weight,
            heightCm = height,
            birthDateMillis = form.birthDateMillis,
            measuredHrBpm = form.measuredHrInput.trim().toIntOrNull(),
            measuredRrPerMin = form.measuredRrInput.trim().toIntOrNull(),
            measuredSbpMmHg = form.measuredSbpInput.trim().toIntOrNull(),
            measuredDbpMmHg = form.measuredDbpInput.trim().toIntOrNull(),
            measuredTempC = parseDecimalInput(form.measuredTempInput),
            measuredSpo2Pct = form.measuredSpo2Input.trim().toIntOrNull(),
            serumCreatinineMgDl = parseDecimalInput(form.serumCreatinineInput)
        )

        val age = form.birthDateMillis?.let { PediatricAgeCalculator.calculateAge(it) }

        val activeResult = if (biometrics.hasRequiredCoreData && age != null && form.selectedConstant != null) {
            PediatricConstantsEngine.calculate(
                type = form.selectedConstant,
                biometrics = biometrics,
                age = age,
                strings = strings,
                language = language
            )
        } else {
            null
        }

        val allDrugs = if (weight != null && weight > 0.2 && age != null) {
            PediatricDosageEngine.calculateAll(
                weightKg = weight,
                age = age,
                highDoseMode = form.highDoseMode,
                language = language
            )
        } else {
            emptyList()
        }

        val medQuery = form.medSearchQuery.trim().lowercase()
        val filteredDrugs = allDrugs.filter { drug ->
            val catMatch = form.selectedDrugCategory == DrugCategory.ALL || drug.category == form.selectedDrugCategory
            val queryMatch = medQuery.isEmpty() ||
                drug.name.lowercase().contains(medQuery) ||
                drug.indication.lowercase().contains(medQuery)
            catMatch && queryMatch
        }

        val recQuery = form.recordSearchQuery.trim().lowercase()
        val filteredRecords = if (recQuery.isEmpty()) {
            records
        } else {
            records.filter {
                it.patientName.lowercase().contains(recQuery) ||
                    it.diagnosisTitle.lowercase().contains(recQuery)
            }
        }

        PediaNormUiState(
            language = language,
            isDarkMode = isDarkMode,
            strings = strings,
            form = form,
            biometrics = biometrics,
            computedAge = age,
            activeConstantResult = activeResult,
            drugCalculations = filteredDrugs,
            savedRecords = records,
            filteredRecords = filteredRecords
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PediaNormUiState()
    )

    fun setTab(tab: AppTab) {
        formState.update { it.copy(activeTab = tab) }
    }

    fun updatePatientName(name: String) {
        formState.update { it.copy(patientName = name) }
    }

    fun updateSex(sex: Sex) {
        formState.update { it.copy(sex = sex) }
    }

    fun updateWeight(input: String) {
        if (isValidNumericDraft(input, maxLen = 6)) {
            formState.update { it.copy(weightInput = input) }
        }
    }

    fun updateHeight(input: String) {
        if (isValidNumericDraft(input, maxLen = 6)) {
            formState.update { it.copy(heightInput = input) }
        }
    }

    fun updateBirthDate(millis: Long) {
        formState.update { it.copy(birthDateMillis = millis) }
    }

    fun applyQuickAgePreset(years: Int, months: Int = 0, days: Int = 0) {
        val dob = PediatricAgeCalculator.birthDateYearsMonthsAgo(years, months, days)
        formState.update { it.copy(birthDateMillis = dob) }
    }

    fun selectConstant(type: VitalConstantType) {
        formState.update { it.copy(selectedConstant = type) }
    }

    fun updateMeasuredHr(input: String) {
        if (input.length <= 3 && input.all { it.isDigit() }) {
            formState.update { it.copy(measuredHrInput = input) }
        }
    }

    fun updateMeasuredRr(input: String) {
        if (input.length <= 3 && input.all { it.isDigit() }) {
            formState.update { it.copy(measuredRrInput = input) }
        }
    }

    fun updateMeasuredSbp(input: String) {
        if (input.length <= 3 && input.all { it.isDigit() }) {
            formState.update { it.copy(measuredSbpInput = input) }
        }
    }

    fun updateMeasuredDbp(input: String) {
        if (input.length <= 3 && input.all { it.isDigit() }) {
            formState.update { it.copy(measuredDbpInput = input) }
        }
    }

    fun updateMeasuredTemp(input: String) {
        if (isValidNumericDraft(input, maxLen = 5)) {
            formState.update { it.copy(measuredTempInput = input) }
        }
    }

    fun updateMeasuredSpo2(input: String) {
        if (input.length <= 3 && input.all { it.isDigit() }) {
            formState.update { it.copy(measuredSpo2Input = input) }
        }
    }

    fun updateSerumCreatinine(input: String) {
        if (isValidNumericDraft(input, maxLen = 5)) {
            formState.update { it.copy(serumCreatinineInput = input) }
        }
    }

    fun clearMeasuredForConstant(type: VitalConstantType) {
        formState.update {
            when (type) {
                VitalConstantType.HEART_RATE -> it.copy(measuredHrInput = "")
                VitalConstantType.RESPIRATORY_RATE -> it.copy(measuredRrInput = "")
                VitalConstantType.BLOOD_PRESSURE -> it.copy(measuredSbpInput = "", measuredDbpInput = "")
                VitalConstantType.RENAL_FUNCTION -> it.copy(serumCreatinineInput = "")
                VitalConstantType.TEMP_SPO2 -> it.copy(measuredTempInput = "", measuredSpo2Input = "")
                else -> it
            }
        }
    }

    fun updateMedSearch(query: String) {
        formState.update { it.copy(medSearchQuery = query) }
    }

    fun selectDrugCategory(category: DrugCategory) {
        formState.update { it.copy(selectedDrugCategory = category) }
    }

    fun toggleHighDoseMode(enabled: Boolean) {
        formState.update { it.copy(highDoseMode = enabled) }
    }

    fun updateRecordSearch(query: String) {
        formState.update { it.copy(recordSearchQuery = query) }
    }

    fun setLanguageDialogVisible(visible: Boolean) {
        formState.update { it.copy(showLanguageDialog = visible) }
    }

    fun selectLanguage(language: AppLanguage) {
        viewModelScope.launch {
            repository.setLanguage(language)
            formState.update { it.copy(showLanguageDialog = false) }
        }
    }

    fun toggleDarkMode() {
        val next = !uiState.value.isDarkMode
        viewModelScope.launch {
            repository.setDarkMode(next)
        }
    }

    fun clearForm() {
        formState.update {
            FormInputState(
                activeTab = it.activeTab,
                medSearchQuery = it.medSearchQuery,
                selectedDrugCategory = it.selectedDrugCategory
            )
        }
    }

    fun saveCurrentPatient() {
        val state = uiState.value
        val bio = state.biometrics
        val age = state.computedAge ?: return
        if (!bio.hasRequiredCoreData) return

        val constantToSave = state.form.selectedConstant ?: VitalConstantType.BMI_GROWTH
        val calcResult = state.activeConstantResult ?: PediatricConstantsEngine.calculate(
            type = constantToSave,
            biometrics = bio,
            age = age,
            strings = state.strings,
            language = state.language
        )

        val now = System.currentTimeMillis()
        val displayName = bio.patientName.ifBlank { state.strings.unnamedPatient }
        val entity = PatientRecordEntity(
            id = state.form.editingRecordId ?: 0L,
            patientName = displayName,
            sexCode = bio.sex.name,
            weightKg = bio.weightKg!!,
            heightCm = bio.heightCm!!,
            birthDateMillis = bio.birthDateMillis!!,
            lastConstantType = constantToSave.name,
            diagnosisTitle = calcResult.diagnosisTitle,
            diagnosisSeverity = calcResult.severity.name,
            summaryValue = "${calcResult.primaryValue} ${calcResult.unit}",
            measuredHrBpm = bio.measuredHrBpm,
            measuredRrPerMin = bio.measuredRrPerMin,
            measuredSbpMmHg = bio.measuredSbpMmHg,
            measuredDbpMmHg = bio.measuredDbpMmHg,
            measuredTempC = bio.measuredTempC,
            measuredSpo2Pct = bio.measuredSpo2Pct,
            serumCreatinineMgDl = bio.serumCreatinineMgDl,
            createdAtMillis = now,
            updatedAtMillis = now
        )

        viewModelScope.launch {
            val savedId = repository.saveRecord(entity)
            formState.update {
                it.copy(
                    editingRecordId = savedId,
                    patientName = displayName,
                    saveBannerTimestamp = now
                )
            }
        }
    }

    fun dismissSaveBanner() {
        formState.update { it.copy(saveBannerTimestamp = null) }
    }

    fun loadRecord(record: PatientRecordEntity) {
        val sex = if (record.sexCode == Sex.FEMALE.name) Sex.FEMALE else Sex.MALE
        val constant = runCatching { VitalConstantType.valueOf(record.lastConstantType) }.getOrNull()
        formState.update {
            it.copy(
                editingRecordId = record.id,
                patientName = record.patientName,
                sex = sex,
                weightInput = trimTrailingZero(record.weightKg),
                heightInput = trimTrailingZero(record.heightCm),
                birthDateMillis = record.birthDateMillis,
                selectedConstant = constant ?: VitalConstantType.HEART_RATE,
                measuredHrInput = record.measuredHrBpm?.toString().orEmpty(),
                measuredRrInput = record.measuredRrPerMin?.toString().orEmpty(),
                measuredSbpInput = record.measuredSbpMmHg?.toString().orEmpty(),
                measuredDbpInput = record.measuredDbpMmHg?.toString().orEmpty(),
                measuredTempInput = record.measuredTempC?.let { t -> trimTrailingZero(t) }.orEmpty(),
                measuredSpo2Input = record.measuredSpo2Pct?.toString().orEmpty(),
                serumCreatinineInput = record.serumCreatinineMgDl?.let { c -> trimTrailingZero(c) }.orEmpty(),
                activeTab = AppTab.CONSTANTS
            )
        }
    }

    fun deleteRecord(id: Long) {
        viewModelScope.launch {
            repository.deleteRecord(id)
            formState.update { current ->
                if (current.editingRecordId == id) current.copy(editingRecordId = null) else current
            }
        }
    }

    private fun parseDecimalInput(raw: String): Double? {
        val normalized = raw.trim().replace(',', '.')
        return normalized.toDoubleOrNull()
    }

    private fun isValidNumericDraft(input: String, maxLen: Int): Boolean {
        if (input.length > maxLen) return false
        val normalized = input.replace(',', '.')
        if (normalized.count { it == '.' } > 1) return false
        return normalized.all { it.isDigit() || it == '.' }
    }

    private fun trimTrailingZero(value: Double): String {
        return if (value % 1.0 == 0.0) value.toInt().toString()
        else value.toString()
    }

    class Factory(private val repository: PatientRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return PediaNormViewModel(repository) as T
        }
    }
}
