package com.example.domain.calculator

import com.example.domain.model.AgeGroup
import com.example.domain.model.PediatricAge
import java.util.Calendar
import java.util.concurrent.TimeUnit
import kotlin.math.max

object PediatricAgeCalculator {

    fun calculateAge(birthDateMillis: Long, referenceMillis: Long = System.currentTimeMillis()): PediatricAge {
        val safeBirth = minOf(birthDateMillis, referenceMillis)
        val birthCal = Calendar.getInstance().apply {
            timeInMillis = safeBirth
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val refCal = Calendar.getInstance().apply {
            timeInMillis = referenceMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        val totalDays = max(
            0,
            TimeUnit.MILLISECONDS.toDays(refCal.timeInMillis - birthCal.timeInMillis).toInt()
        )

        var years = refCal.get(Calendar.YEAR) - birthCal.get(Calendar.YEAR)
        var months = refCal.get(Calendar.MONTH) - birthCal.get(Calendar.MONTH)
        var days = refCal.get(Calendar.DAY_OF_MONTH) - birthCal.get(Calendar.DAY_OF_MONTH)

        if (days < 0) {
            months -= 1
            val prevMonthCal = (refCal.clone() as Calendar).apply {
                add(Calendar.MONTH, -1)
            }
            days += prevMonthCal.getActualMaximum(Calendar.DAY_OF_MONTH)
        }
        if (months < 0) {
            years -= 1
            months += 12
        }
        if (years < 0) {
            years = 0
            months = 0
            days = 0
        }

        val totalMonths = totalDays / 30.4375

        val ageGroup = when {
            totalDays <= 28 -> AgeGroup.NEONATE
            totalMonths < 12.0 -> AgeGroup.INFANT
            years < 3 -> AgeGroup.TODDLER
            years < 6 -> AgeGroup.PRESCHOOL
            years < 12 -> AgeGroup.SCHOOL_AGE
            else -> AgeGroup.ADOLESCENT
        }

        return PediatricAge(
            years = years,
            months = months,
            days = days,
            totalDays = totalDays,
            totalMonths = totalMonths,
            ageGroup = ageGroup
        )
    }

    fun birthDateYearsMonthsAgo(years: Int, months: Int = 0, days: Int = 0): Long {
        return Calendar.getInstance().apply {
            add(Calendar.YEAR, -years)
            add(Calendar.MONTH, -months)
            add(Calendar.DAY_OF_MONTH, -days)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }
}
