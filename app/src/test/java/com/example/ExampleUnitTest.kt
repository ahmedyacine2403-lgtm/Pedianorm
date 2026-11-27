package com.example

import com.example.domain.calculator.PediatricAgeCalculator
import com.example.domain.calculator.PediatricConstantsEngine
import com.example.domain.calculator.PediatricDosageEngine
import com.example.domain.model.AgeGroup
import com.example.domain.model.ClinicalSeverity
import com.example.domain.model.PatientBiometrics
import com.example.domain.model.Sex
import com.example.domain.model.VitalConstantType
import com.example.localization.AppLanguage
import com.example.localization.stringsFor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun hollidaySegarMaintenanceFluidCalculationIsExact() {
        // 24 kg child -> 10*100 + 10*50 + 4*20 = 1580 mL/24h
        val dob = PediatricAgeCalculator.birthDateYearsMonthsAgo(years = 7)
        val age = PediatricAgeCalculator.calculateAge(dob)
        val bio = PatientBiometrics(
            weightKg = 24.0,
            heightCm = 122.0,
            birthDateMillis = dob,
            sex = Sex.MALE
        )
        val result = PediatricConstantsEngine.calculate(
            type = VitalConstantType.MAINTENANCE_FLUIDS,
            biometrics = bio,
            age = age,
            strings = stringsFor(AppLanguage.ENGLISH),
            language = AppLanguage.ENGLISH
        )
        assertEquals("1580", result.primaryValue)
        assertEquals(ClinicalSeverity.NORMAL, result.severity)
    }

    @Test
    fun neonateFeverTriggersCriticalSepsisAlertAndCeftriaxoneWarning() {
        val dob = PediatricAgeCalculator.birthDateYearsMonthsAgo(years = 0, months = 0, days = 14)
        val age = PediatricAgeCalculator.calculateAge(dob)
        assertEquals(AgeGroup.NEONATE, age.ageGroup)

        val bio = PatientBiometrics(
            weightKg = 3.5,
            heightCm = 51.0,
            birthDateMillis = dob,
            measuredTempC = 38.4
        )
        val tempResult = PediatricConstantsEngine.calculate(
            type = VitalConstantType.TEMP_SPO2,
            biometrics = bio,
            age = age,
            strings = stringsFor(AppLanguage.ARABIC),
            language = AppLanguage.ARABIC
        )
        assertEquals(ClinicalSeverity.CRITICAL, tempResult.severity)

        val meds = PediatricDosageEngine.calculateAll(
            weightKg = 3.5,
            age = age,
            highDoseMode = false,
            language = AppLanguage.FRENCH
        )
        val ceftriaxone = meds.first { it.drugId == "ceftriaxone" }
        assertTrue(ceftriaxone.isContraindicatedOrCaution)
    }

    @Test
    fun paracetamolMaxCapAppliesForHeavyAdolescent() {
        val dob = PediatricAgeCalculator.birthDateYearsMonthsAgo(years = 15)
        val age = PediatricAgeCalculator.calculateAge(dob)
        val meds = PediatricDosageEngine.calculateAll(
            weightKg = 80.0,
            age = age,
            highDoseMode = false,
            language = AppLanguage.ENGLISH
        )
        val paracetamol = meds.first { it.drugId == "paracetamol" }
        assertEquals("1000 mg", paracetamol.singleDoseFormatted)
        assertTrue(paracetamol.isMaxCapApplied)
    }

    @Test
    fun whoTachypneaAndBedsideSchwartzDiagnoseAccurately() {
        val dob = PediatricAgeCalculator.birthDateYearsMonthsAgo(years = 0, months = 8)
        val age = PediatricAgeCalculator.calculateAge(dob)
        val bio = PatientBiometrics(
            weightKg = 8.5,
            heightCm = 70.0,
            birthDateMillis = dob,
            measuredRrPerMin = 56,
            serumCreatinineMgDl = 0.8
        )
        val rrResult = PediatricConstantsEngine.calculate(
            type = VitalConstantType.RESPIRATORY_RATE,
            biometrics = bio,
            age = age,
            strings = stringsFor(AppLanguage.FRENCH),
            language = AppLanguage.FRENCH
        )
        assertEquals(ClinicalSeverity.CAUTION, rrResult.severity)

        val renalResult = PediatricConstantsEngine.calculate(
            type = VitalConstantType.RENAL_FUNCTION,
            biometrics = bio,
            age = age,
            strings = stringsFor(AppLanguage.ENGLISH),
            language = AppLanguage.ENGLISH
        )
        // 0.413 * 70 / 0.8 = 36.1 -> 36 -> Moderate impairment (30-59)
        assertEquals("36", renalResult.primaryValue)
        assertEquals(ClinicalSeverity.CAUTION, renalResult.severity)
    }
}
