package com.example.domain.calculator

import com.example.domain.model.Sex
import kotlin.math.ln
import kotlin.math.pow

/**
 * Offline WHO Growth Standards LMS (Box-Cox L, Median M, Generalized Coefficient of Variation S)
 * interpolated for Weight-for-Age (0-10 years) and BMI-for-Age (0-19 years) and Height-for-Age (0-19 years).
 * Uses exact WHO LMS Z-score equation: Z = ((X / M)^L - 1) / (L * S).
 */
object WhoGrowthReference {

    private data class LmsPoint(val ageMonths: Double, val l: Double, val m: Double, val s: Double)

    // WHO Weight-for-Age LMS key anchors (months: 0..120)
    private val boysWeightLms = listOf(
        LmsPoint(0.0, 0.3487, 3.3464, 0.14602),
        LmsPoint(1.0, 0.2297, 4.4709, 0.13395),
        LmsPoint(3.0, 0.1738, 6.3762, 0.11727),
        LmsPoint(6.0, 0.1395, 7.9340, 0.10958),
        LmsPoint(9.0, 0.0820, 8.9022, 0.10726),
        LmsPoint(12.0, 0.0370, 9.6479, 0.10602),
        LmsPoint(18.0, -0.0258, 10.9410, 0.10665),
        LmsPoint(24.0, -0.0706, 12.1515, 0.10885),
        LmsPoint(36.0, -0.1369, 14.3429, 0.11426),
        LmsPoint(48.0, -0.1856, 16.3489, 0.11955),
        LmsPoint(60.0, -0.2208, 18.3366, 0.12516),
        LmsPoint(72.0, -0.2464, 20.5110, 0.13254),
        LmsPoint(84.0, -0.2640, 22.9056, 0.14223),
        LmsPoint(96.0, -0.2750, 25.4375, 0.15398),
        LmsPoint(108.0, -0.2810, 28.1440, 0.16650),
        LmsPoint(120.0, -0.2840, 31.1980, 0.17820)
    )

    private val girlsWeightLms = listOf(
        LmsPoint(0.0, 0.3809, 3.2322, 0.14171),
        LmsPoint(1.0, 0.1714, 4.1873, 0.13724),
        LmsPoint(3.0, 0.0902, 5.8458, 0.12619),
        LmsPoint(6.0, 0.0273, 7.2970, 0.12055),
        LmsPoint(9.0, -0.0250, 8.2254, 0.11744),
        LmsPoint(12.0, -0.0680, 8.9481, 0.11578),
        LmsPoint(18.0, -0.1282, 10.2286, 0.11495),
        LmsPoint(24.0, -0.1675, 11.4775, 0.11605),
        LmsPoint(36.0, -0.2191, 13.8503, 0.12136),
        LmsPoint(48.0, -0.2528, 16.0697, 0.12770),
        LmsPoint(60.0, -0.2754, 18.2193, 0.13426),
        LmsPoint(72.0, -0.2890, 20.1760, 0.14210),
        LmsPoint(84.0, -0.2950, 22.3850, 0.15180),
        LmsPoint(96.0, -0.2950, 25.0240, 0.16280),
        LmsPoint(108.0, -0.2910, 28.2080, 0.17310),
        LmsPoint(120.0, -0.2850, 31.8930, 0.18150)
    )

    // WHO BMI-for-Age LMS key anchors (months: 0..216)
    private val boysBmiLms = listOf(
        LmsPoint(0.0, -0.3053, 13.4069, 0.09555),
        LmsPoint(3.0, 0.0445, 16.8878, 0.08256),
        LmsPoint(6.0, 0.0725, 17.3401, 0.08088),
        LmsPoint(12.0, -0.0309, 16.8172, 0.08083),
        LmsPoint(24.0, -0.2557, 16.0175, 0.08090),
        LmsPoint(36.0, -0.3910, 15.5656, 0.08220),
        LmsPoint(48.0, -0.4910, 15.3249, 0.08460),
        LmsPoint(60.0, -0.5850, 15.2641, 0.08850),
        LmsPoint(72.0, -0.7850, 15.3520, 0.09420),
        LmsPoint(96.0, -1.0450, 15.7920, 0.10600),
        LmsPoint(120.0, -1.1950, 16.4980, 0.11800),
        LmsPoint(144.0, -1.2400, 17.5750, 0.12550),
        LmsPoint(168.0, -1.1850, 19.0420, 0.12600),
        LmsPoint(192.0, -1.0750, 20.4950, 0.12300),
        LmsPoint(216.0, -0.9600, 21.6520, 0.12000)
    )

    private val girlsBmiLms = listOf(
        LmsPoint(0.0, -0.0631, 13.3080, 0.09394),
        LmsPoint(3.0, -0.0253, 16.3709, 0.08949),
        LmsPoint(6.0, -0.0910, 16.8669, 0.08780),
        LmsPoint(12.0, -0.1942, 16.3646, 0.08700),
        LmsPoint(24.0, -0.3820, 15.6966, 0.08720),
        LmsPoint(36.0, -0.4950, 15.3982, 0.08850),
        LmsPoint(48.0, -0.5850, 15.2768, 0.09120),
        LmsPoint(60.0, -0.6650, 15.2441, 0.09580),
        LmsPoint(72.0, -0.8200, 15.2720, 0.10250),
        LmsPoint(96.0, -0.9750, 15.7480, 0.11520),
        LmsPoint(120.0, -1.0300, 16.6410, 0.12620),
        LmsPoint(144.0, -1.0050, 18.0210, 0.13050),
        LmsPoint(168.0, -0.9400, 19.6440, 0.12820),
        LmsPoint(192.0, -0.8800, 20.6920, 0.12420),
        LmsPoint(216.0, -0.8200, 21.2580, 0.12100)
    )

    // WHO Height-for-Age 50th percentile (cm) key anchors (months: 0..216) for BP height-adjustment
    private val boysHeightMedian = listOf(
        0.0 to 49.9, 3.0 to 61.4, 6.0 to 67.6, 12.0 to 75.7, 24.0 to 87.8,
        36.0 to 96.1, 48.0 to 103.3, 60.0 to 110.0, 72.0 to 116.0, 96.0 to 127.3,
        120.0 to 137.8, 144.0 to 149.1, 168.0 to 163.2, 192.0 to 172.9, 216.0 to 176.1
    )

    private val girlsHeightMedian = listOf(
        0.0 to 49.1, 3.0 to 59.8, 6.0 to 65.7, 12.0 to 74.0, 24.0 to 86.4,
        36.0 to 95.1, 48.0 to 102.7, 60.0 to 109.4, 72.0 to 115.1, 96.0 to 126.6,
        120.0 to 138.6, 144.0 to 151.2, 168.0 to 159.8, 192.0 to 162.5, 216.0 to 163.1
    )

    fun weightForAgeZScore(weightKg: Double, ageMonths: Double, sex: Sex): Double? {
        if (ageMonths > 120.0 || weightKg <= 0.0) return null
        val table = if (sex == Sex.MALE) boysWeightLms else girlsWeightLms
        val lms = interpolateLms(table, ageMonths)
        return computeLmsZScore(weightKg, lms)
    }

    fun expectedMedianWeightKg(ageMonths: Double, sex: Sex): Double {
        if (ageMonths <= 120.0) {
            val table = if (sex == Sex.MALE) boysWeightLms else girlsWeightLms
            return interpolateLms(table, ageMonths).m
        }
        // 10 to 18 years median approximation from WHO BMI-for-Age M * (medianHeight_m)^2
        val medianH = expectedMedianHeightCm(ageMonths, sex) / 100.0
        val bmiTable = if (sex == Sex.MALE) boysBmiLms else girlsBmiLms
        val medianBmi = interpolateLms(bmiTable, ageMonths).m
        return medianBmi * medianH * medianH
    }

    fun expectedMedianHeightCm(ageMonths: Double, sex: Sex): Double {
        val table = if (sex == Sex.MALE) boysHeightMedian else girlsHeightMedian
        val clamped = ageMonths.coerceIn(table.first().first, table.last().first)
        for (i in 0 until table.lastIndex) {
            val (m1, h1) = table[i]
            val (m2, h2) = table[i + 1]
            if (clamped in m1..m2) {
                val t = if (m2 == m1) 0.0 else (clamped - m1) / (m2 - m1)
                return h1 + t * (h2 - h1)
            }
        }
        return table.last().second
    }

    fun bmiForAgeZScore(bmi: Double, ageMonths: Double, sex: Sex): Double {
        val table = if (sex == Sex.MALE) boysBmiLms else girlsBmiLms
        val lms = interpolateLms(table, ageMonths)
        return computeLmsZScore(bmi, lms)
    }

    fun expectedMedianBmi(ageMonths: Double, sex: Sex): Double {
        val table = if (sex == Sex.MALE) boysBmiLms else girlsBmiLms
        return interpolateLms(table, ageMonths).m
    }

    private fun interpolateLms(table: List<LmsPoint>, ageMonths: Double): LmsPoint {
        val clamped = ageMonths.coerceIn(table.first().ageMonths, table.last().ageMonths)
        for (i in 0 until table.lastIndex) {
            val p1 = table[i]
            val p2 = table[i + 1]
            if (clamped in p1.ageMonths..p2.ageMonths) {
                val t = if (p2.ageMonths == p1.ageMonths) 0.0
                else (clamped - p1.ageMonths) / (p2.ageMonths - p1.ageMonths)
                return LmsPoint(
                    ageMonths = clamped,
                    l = p1.l + t * (p2.l - p1.l),
                    m = p1.m + t * (p2.m - p1.m),
                    s = p1.s + t * (p2.s - p1.s)
                )
            }
        }
        return table.last()
    }

    private fun computeLmsZScore(value: Double, lms: LmsPoint): Double {
        val ratio = (value / lms.m).coerceAtLeast(0.01)
        val z = if (kotlin.math.abs(lms.l) < 0.0001) {
            ln(ratio) / lms.s
        } else {
            (ratio.pow(lms.l) - 1.0) / (lms.l * lms.s)
        }
        return z.coerceIn(-6.0, 6.0)
    }
}
