package com.example.domain.model

enum class Sex {
    MALE,
    FEMALE
}

enum class AgeGroup {
    NEONATE,        // 0 - 28 days
    INFANT,         // 29 days - 12 months
    TODDLER,        // 1 - 2 years
    PRESCHOOL,      // 3 - 5 years
    SCHOOL_AGE,     // 6 - 11 years
    ADOLESCENT      // 12 - 18+ years
}

data class PediatricAge(
    val years: Int,
    val months: Int,
    val days: Int,
    val totalDays: Int,
    val totalMonths: Double,
    val ageGroup: AgeGroup
) {
    val exactYearsDecimal: Double
        get() = totalDays / 365.25
}

data class PatientBiometrics(
    val recordId: Long? = null,
    val patientName: String = "",
    val sex: Sex = Sex.MALE,
    val weightKg: Double? = null,
    val heightCm: Double? = null,
    val birthDateMillis: Long? = null,
    val measuredHrBpm: Int? = null,
    val measuredRrPerMin: Int? = null,
    val measuredSbpMmHg: Int? = null,
    val measuredDbpMmHg: Int? = null,
    val measuredTempC: Double? = null,
    val measuredSpo2Pct: Int? = null,
    val serumCreatinineMgDl: Double? = null,
    val clinicalNotes: String = ""
) {
    val hasRequiredCoreData: Boolean
        get() = weightKg != null && weightKg > 0.2 && weightKg <= 200.0 &&
            heightCm != null && heightCm > 20.0 && heightCm <= 230.0 &&
            birthDateMillis != null
}

enum class VitalConstantType {
    HEART_RATE,
    RESPIRATORY_RATE,
    BLOOD_PRESSURE,
    BSA,
    BMI_GROWTH,
    MAINTENANCE_FLUIDS,
    ENERGY_NEEDS,
    AIRWAY_RESUS,
    RENAL_FUNCTION,
    TEMP_SPO2
}

enum class ClinicalSeverity {
    NORMAL,
    INFO,
    CAUTION,
    CRITICAL
}

data class ConstantCalculationResult(
    val type: VitalConstantType,
    val primaryValue: String,
    val unit: String,
    val normalReferenceRange: String,
    val secondaryMetrics: List<Pair<String, String>>,
    val formulaBreakdown: String,
    val diagnosisTitle: String,
    val diagnosisDetail: String,
    val clinicalRecommendations: List<String>,
    val severity: ClinicalSeverity,
    val hasMeasuredComparison: Boolean = false
)

enum class DrugCategory {
    ALL,
    ANTIPYRETIC,
    ANTIBIOTIC,
    RESPIRATORY,
    GASTRO_ALLERGY,
    EMERGENCY
}

enum class DrugRoute {
    PO,
    IV,
    IM,
    NEBULIZED,
    BUCCAL_IN
}

data class DrugDosingCalculation(
    val drugId: String,
    val name: String,
    val category: DrugCategory,
    val route: DrugRoute,
    val indication: String,
    val dosePerKgLabel: String,
    val singleDoseMg: Double?,
    val singleDoseFormatted: String,
    val liquidVolumeMl: String?,
    val dailyDoseFormatted: String,
    val frequencyLabel: String,
    val isMaxCapApplied: Boolean,
    val isContraindicatedOrCaution: Boolean,
    val safetyWarning: String?,
    val clinicalNote: String
)
