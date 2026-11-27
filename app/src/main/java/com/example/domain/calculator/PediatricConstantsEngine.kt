package com.example.domain.calculator

import com.example.domain.model.AgeGroup
import com.example.domain.model.ClinicalSeverity
import com.example.domain.model.ConstantCalculationResult
import com.example.domain.model.PatientBiometrics
import com.example.domain.model.PediatricAge
import com.example.domain.model.VitalConstantType
import com.example.localization.AppLanguage
import com.example.localization.AppStrings
import java.util.Locale
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sqrt

object PediatricConstantsEngine {

    fun calculate(
        type: VitalConstantType,
        biometrics: PatientBiometrics,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val weight = biometrics.weightKg ?: 0.0
        val height = biometrics.heightCm ?: 0.0

        return when (type) {
            VitalConstantType.HEART_RATE -> calculateHeartRate(biometrics, age, strings, language)
            VitalConstantType.RESPIRATORY_RATE -> calculateRespiratoryRate(biometrics, age, strings, language)
            VitalConstantType.BLOOD_PRESSURE -> calculateBloodPressure(biometrics, age, height, strings, language)
            VitalConstantType.BSA -> calculateBsa(weight, height, age, strings, language)
            VitalConstantType.BMI_GROWTH -> calculateBmiGrowth(biometrics, weight, height, age, strings, language)
            VitalConstantType.MAINTENANCE_FLUIDS -> calculateMaintenanceFluids(weight, age, strings, language)
            VitalConstantType.ENERGY_NEEDS -> calculateEnergyNeeds(weight, age, strings, language)
            VitalConstantType.AIRWAY_RESUS -> calculateAirwayResus(weight, age, strings, language)
            VitalConstantType.RENAL_FUNCTION -> calculateRenalFunction(biometrics, weight, height, age, strings, language)
            VitalConstantType.TEMP_SPO2 -> calculateTempSpo2(biometrics, age, strings, language)
        }
    }

    private fun tr(language: AppLanguage, en: String, fr: String, ar: String): String = when (language) {
        AppLanguage.ENGLISH -> en
        AppLanguage.FRENCH -> fr
        AppLanguage.ARABIC -> ar
    }

    private fun calculateHeartRate(
        biometrics: PatientBiometrics,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val (awakeLow, awakeHigh, sleepLow, sleepHigh) = when (age.ageGroup) {
            AgeGroup.NEONATE -> listOf(100, 205, 90, 160)
            AgeGroup.INFANT -> listOf(100, 180, 90, 160)
            AgeGroup.TODDLER -> listOf(98, 140, 80, 120)
            AgeGroup.PRESCHOOL -> listOf(80, 120, 65, 100)
            AgeGroup.SCHOOL_AGE -> listOf(75, 118, 58, 90)
            AgeGroup.ADOLESCENT -> listOf(60, 100, 50, 90)
        }

        val awakeRange = "$awakeLow – $awakeHigh"
        val sleepRange = "$sleepLow – $sleepHigh bpm"
        val ageLabel = strings.ageGroupLabels[age.ageGroup].orEmpty()
        val measured = biometrics.measuredHrBpm

        val (title, detail, severity, hasMeasured) = if (measured != null) {
            when {
                measured < awakeLow -> Quad(
                    strings.hrMeasuredBradyTitle,
                    strings.hrBradyDetail(measured, awakeLow),
                    if (measured < awakeLow - 15) ClinicalSeverity.CRITICAL else ClinicalSeverity.CAUTION,
                    true
                )
                measured > awakeHigh + 30 -> Quad(
                    strings.hrMeasuredSevereTachyTitle,
                    strings.hrTachyDetail(measured, awakeHigh),
                    ClinicalSeverity.CRITICAL,
                    true
                )
                measured > awakeHigh -> Quad(
                    strings.hrMeasuredTachyTitle,
                    strings.hrTachyDetail(measured, awakeHigh),
                    ClinicalSeverity.CAUTION,
                    true
                )
                else -> Quad(
                    strings.hrMeasuredNormalTitle,
                    strings.hrNormalMeasuredDetail(measured, "$awakeRange bpm"),
                    ClinicalSeverity.NORMAL,
                    true
                )
            }
        } else {
            Quad(
                strings.hrExpectedTitle,
                strings.hrExpectedDetail(ageLabel, "$awakeRange bpm"),
                ClinicalSeverity.NORMAL,
                false
            )
        }

        val recs = if (measured == null) {
            listOf(
                tr(
                    language,
                    "PALS: Assess central/brachial pulse & capillary refill (< 2s).",
                    "PALS : Évaluer le pouls central/brachial et le TRC (< 2 s).",
                    "تقييم النبض المركزي وزمن امتلاء الشعيرات (< ثانيتين)."
                )
            )
        } else when {
            measured < awakeLow -> listOf(
                tr(
                    language,
                    "Assess airway, breathing & oxygenation immediately (hypoxia is #1 cause).",
                    "Évaluer immédiatement voies aériennes et oxygénation (hypoxie = cause n°1).",
                    "افحص مجرى الهواء والتنفس والأكسجة فوراً (نقص الأكسجة هو السبب الأول)."
                ),
                if (measured < 60 && age.ageGroup != AgeGroup.ADOLESCENT)
                    tr(
                        language,
                        "If HR < 60 bpm with poor perfusion despite O₂, initiate CPR (PALS).",
                        "Si FC < 60 bpm avec hypoperfusion malgré O₂, débuter RCP (PALS).",
                        "إذا كان النبض < 60 مع سوء تروية رغم الأكسجين، ابدأ الإنعاش القلبي الرئوي."
                    )
                else tr(
                    language,
                    "Obtain 12-lead ECG and verify electrolytes & core temperature.",
                    "Réaliser un ECG 12 dérivations, ionogramme et température centrale.",
                    "أجرِ تخطيط قلب 12 مسرى وتحقق من الشوارد ودرجة الحرارة."
                )
            )
            measured > awakeHigh -> listOf(
                tr(
                    language,
                    "Treat fever (+10 bpm/°C), pain, or hypovolemia before assuming arrhythmia.",
                    "Corriger fièvre (+10 bpm/°C), douleur ou hypovolémie avant d'évoquer une arythmie.",
                    "عالج الحمى (+10 نبضات/درجة) أو الألم أو الجفاف قبل افتراض اضطراب النظم."
                ),
                tr(
                    language,
                    "If markedly elevated (>220 infant / >180 child), obtain ECG to rule out SVT.",
                    "Si très élevée (>220 nourrisson / >180 enfant), ECG pour éliminer TSV.",
                    "إذا تجاوز 220 للرضيع أو 180 للطفل، أجرِ تخطيط قلب لنفي التسرع فوق البطيني."
                )
            )
            else -> listOf(
                tr(
                    language,
                    "Rate is within normal limits; continue routine clinical monitoring.",
                    "Fréquence dans les normes ; poursuivre la surveillance clinique.",
                    "المعدل ضمن الحدود الطبيعية؛ استمر بالمراقبة السريرية الروتينية."
                )
            )
        }

        return ConstantCalculationResult(
            type = VitalConstantType.HEART_RATE,
            primaryValue = measured?.toString() ?: awakeRange,
            unit = "bpm",
            normalReferenceRange = "$awakeRange bpm ($ageLabel)",
            secondaryMetrics = listOf(
                strings.metricAwakeRange to "$awakeRange bpm",
                strings.metricSleepingRange to sleepRange,
                strings.metricTachycardiaThreshold to "> $awakeHigh bpm",
                strings.metricBradycardiaThreshold to "< $awakeLow bpm"
            ),
            formulaBreakdown = tr(
                language,
                "AHA PALS Pediatric Vital Signs Reference ($ageLabel)",
                "Référence PALS AHA selon l'âge ($ageLabel)",
                "مرجع PALS العالمي للثوابت الحيوية ($ageLabel)"
            ),
            diagnosisTitle = title,
            diagnosisDetail = detail,
            clinicalRecommendations = recs,
            severity = severity,
            hasMeasuredComparison = hasMeasured
        )
    }

    private fun calculateRespiratoryRate(
        biometrics: PatientBiometrics,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val (low, high, whoTachypnea) = when {
            age.totalMonths < 2.0 -> Triple(30, 60, 60)
            age.totalMonths < 12.0 -> Triple(30, 53, 50)
            age.years in 1..4 -> Triple(22, 37, 40)
            age.years == 5 -> Triple(20, 30, 40)
            age.years in 6..11 -> Triple(18, 25, 30)
            else -> Triple(12, 20, 25)
        }

        val normRange = "$low – $high"
        val ageLabel = strings.ageGroupLabels[age.ageGroup].orEmpty()
        val measured = biometrics.measuredRrPerMin

        val (title, detail, severity, hasMeasured) = if (measured != null) {
            when {
                measured >= whoTachypnea -> Quad(
                    strings.rrMeasuredTachypneaTitle,
                    strings.rrTachypneaDetail(measured, whoTachypnea),
                    if (measured >= whoTachypnea + 12) ClinicalSeverity.CRITICAL else ClinicalSeverity.CAUTION,
                    true
                )
                measured < low -> Quad(
                    strings.rrMeasuredBradypneaTitle,
                    strings.rrBradypneaDetail(measured, low),
                    ClinicalSeverity.CRITICAL,
                    true
                )
                else -> Quad(
                    strings.rrMeasuredNormalTitle,
                    strings.rrNormalDetail(measured, "$normRange /min"),
                    ClinicalSeverity.NORMAL,
                    true
                )
            }
        } else {
            Quad(
                strings.rrExpectedTitle,
                strings.rrExpectedDetail(ageLabel, whoTachypnea),
                ClinicalSeverity.NORMAL,
                false
            )
        }

        val recs = when {
            measured != null && measured >= whoTachypnea -> listOf(
                tr(
                    language,
                    "Check SpO₂, subcostal/intercostal indrawing, nasal flaring, and grunting.",
                    "Vérifier SpO₂, tirage sous/intercostal, battement des ailes du nez et geignement.",
                    "افحص تشبع الأكسجين والسحب الضلعي وتوسع المنخرين والأنين التنفسي."
                ),
                tr(
                    language,
                    "Re-count over a full 60 seconds when calm and afebrile if possible.",
                    "Compter sur 60 secondes complètes au calme si possible.",
                    "أعد العد لمدة 60 ثانية كاملة أثناء هدوء الطفل."
                )
            )
            measured != null && measured < low -> listOf(
                tr(
                    language,
                    "Urgent assessment for impending respiratory fatigue or CNS depression.",
                    "Évaluation urgente d'un épuisement respiratoire ou dépression centrale.",
                    "تقييم فوري لاحتمال الإجهاد التنفسي أو تثبيط الجهاز العصبي."
                )
            )
            else -> listOf(
                tr(
                    language,
                    "Count breaths over a full 60 seconds for infants under 1 year.",
                    "Compter les cycles sur 60 secondes complètes chez le nourrisson < 1 an.",
                    "احسب عدد الأنفاس لمدة دقيقة كاملة لدى الرضع دون السنة."
                )
            )
        }

        return ConstantCalculationResult(
            type = VitalConstantType.RESPIRATORY_RATE,
            primaryValue = measured?.toString() ?: normRange,
            unit = "/min",
            normalReferenceRange = "$normRange /min ($ageLabel)",
            secondaryMetrics = listOf(
                strings.metricAwakeRange to "$normRange /min",
                strings.metricWhoTachypneaCutoff to "≥ $whoTachypnea /min",
                "Min" to "< $low /min"
            ),
            formulaBreakdown = tr(
                language,
                "WHO IMCI & PALS Age-Stratified Respiratory Rate Criteria",
                "Critères OMS PCIME & PALS de fréquence respiratoire",
                "معايير منظمة الصحة العالمية (WHO) و PALS لمعدل التنفس"
            ),
            diagnosisTitle = title,
            diagnosisDetail = detail,
            clinicalRecommendations = recs,
            severity = severity,
            hasMeasuredComparison = hasMeasured
        )
    }

    private fun calculateBloodPressure(
        biometrics: PatientBiometrics,
        age: PediatricAge,
        heightCm: Double,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val ageYears = age.exactYearsDecimal
        val medianHeight = WhoGrowthReference.expectedMedianHeightCm(age.totalMonths, biometrics.sex)
        val heightOffset = ((heightCm - medianHeight) / 10.0) * 1.5

        val bp = when {
            age.ageGroup == AgeGroup.NEONATE -> BpThresholds(72, 46, 60, 86, 92, 58, 64)
            age.ageGroup == AgeGroup.INFANT -> BpThresholds(88, 54, 70, 102, 106, 64, 68)
            age.years < 13 -> {
                val baseSbp50 = (90 + 2.0 * ageYears + heightOffset).roundToInt().coerceIn(85, 118)
                val baseDbp50 = (56 + 1.2 * ageYears + heightOffset * 0.5).roundToInt().coerceIn(52, 74)
                val hypo = if (age.years >= 10) 90 else (70 + 2 * age.years)
                val p90s = minOf(120, baseSbp50 + 14)
                val p95s = minOf(126, baseSbp50 + 18)
                val p90d = minOf(80, baseDbp50 + 13)
                val p95d = minOf(84, baseDbp50 + 17)
                BpThresholds(baseSbp50, baseDbp50, hypo, p90s, p95s, p90d, p95d)
            }
            else -> BpThresholds(112, 68, 90, 120, 130, 80, 80)
        }
        val sbp50 = bp.sbp50
        val dbp50 = bp.dbp50
        val palsHypo = bp.palsHypo
        val sbp90 = bp.sbp90
        val sbp95 = bp.sbp95
        val dbp90 = bp.dbp90
        val dbp95 = bp.dbp95

        val expectedMap = ((sbp50 + 2 * dbp50) / 3.0).roundToInt()
        val mSbp = biometrics.measuredSbpMmHg
        val mDbp = biometrics.measuredDbpMmHg

        val (title, detail, severity, hasMeasured) = if (mSbp != null) {
            val effDbp = mDbp ?: dbp50
            when {
                mSbp < palsHypo -> Quad(
                    strings.bpHypotensionTitle,
                    strings.bpHypotensionDetail(mSbp, palsHypo),
                    ClinicalSeverity.CRITICAL,
                    true
                )
                mSbp >= sbp95 + 12 || effDbp >= dbp95 + 12 -> Quad(
                    strings.bpStage2Title,
                    strings.bpElevatedDetail(mSbp, effDbp, sbp90, sbp95),
                    ClinicalSeverity.CRITICAL,
                    true
                )
                mSbp >= sbp95 || effDbp >= dbp95 -> Quad(
                    strings.bpStage1Title,
                    strings.bpElevatedDetail(mSbp, effDbp, sbp90, sbp95),
                    ClinicalSeverity.CAUTION,
                    true
                )
                mSbp >= sbp90 || effDbp >= dbp90 -> Quad(
                    strings.bpElevatedTitle,
                    strings.bpElevatedDetail(mSbp, effDbp, sbp90, sbp95),
                    ClinicalSeverity.CAUTION,
                    true
                )
                else -> Quad(
                    strings.bpNormalTitle,
                    strings.bpNormalDetail(mSbp, effDbp),
                    ClinicalSeverity.NORMAL,
                    true
                )
            }
        } else {
            Quad(
                strings.bpExpectedTitle,
                strings.bpExpectedDetail(sbp50, dbp50, palsHypo),
                ClinicalSeverity.NORMAL,
                false
            )
        }

        return ConstantCalculationResult(
            type = VitalConstantType.BLOOD_PRESSURE,
            primaryValue = if (mSbp != null) "$mSbp/${mDbp ?: dbp50}" else "$sbp50/$dbp50",
            unit = "mmHg",
            normalReferenceRange = "50th: $sbp50/$dbp50 mmHg • < $palsHypo",
            secondaryMetrics = listOf(
                strings.metricExpectedSbp50 to "$sbp50 mmHg",
                strings.metricExpectedDbp50 to "$dbp50 mmHg",
                strings.metricHypotensionCutoff to "< $palsHypo mmHg",
                strings.metricHtn95Cutoff to "≥ $sbp95/$dbp95 mmHg",
                strings.metricExpectedMap to "$expectedMap mmHg"
            ),
            formulaBreakdown = tr(
                language,
                "PALS Hypotension (70 + 2×Age) & AAP 2017 Height-Adjusted Percentiles",
                "PALS (70 + 2×Âge) & Percentiles AAP 2017 ajustés à la taille",
                "معادلة PALS (70 + 2×العمر) ومعايير AAP 2017 المعدلة حسب الطول"
            ),
            diagnosisTitle = title,
            diagnosisDetail = detail,
            clinicalRecommendations = listOf(
                tr(
                    language,
                    "Use cuff bladder width ≥ 40% of mid-upper arm circumference.",
                    "Utiliser un brassard couvrant ≥ 40% de la circonférence brachiale.",
                    "استخدم سوار ضغط يغطي عرضاً لا يقل عن 40% من محيط الذراع."
                ),
                if (mSbp != null && mSbp < palsHypo) tr(
                    language,
                    "Immediate 20 mL/kg isotonic crystalloid bolus & shock resuscitation.",
                    "Remplissage immédiat 20 mL/kg de cristalloïde isotonique.",
                    "إعطاء بلعة فورية 20 مل/كغ محلول ملحي متوازن وإنعاش الصدمة."
                ) else tr(
                    language,
                    "Interpret BP together with capillary refill, central pulses, and consciousness.",
                    "Interpréter la TA avec le TRC, les pouls centraux et la conscience.",
                    "فسّر الضغط مع زمن امتلاء الشعيرات والنبض المركزي والوعي."
                )
            ),
            severity = severity,
            hasMeasuredComparison = hasMeasured
        )
    }

    private fun calculateBsa(
        weightKg: Double,
        heightCm: Double,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val mosteller = sqrt((heightCm * weightKg) / 3600.0)
        val haycock = 0.024265 * heightCm.pow(0.3964) * weightKg.pow(0.5378)

        val mFmt = formatDecimal(mosteller, 2)
        val hFmt = formatDecimal(haycock, 2)
        val isLow = mosteller < 0.25 || age.ageGroup == AgeGroup.NEONATE

        return ConstantCalculationResult(
            type = VitalConstantType.BSA,
            primaryValue = mFmt,
            unit = "m²",
            normalReferenceRange = "Mosteller: $mFmt m² (Haycock: $hFmt m²)",
            secondaryMetrics = listOf(
                strings.metricHaycockBsa to "$hFmt m²",
                strings.weightLabel to "${formatDecimal(weightKg, 1)} ${strings.weightUnit}",
                strings.heightLabel to "${formatDecimal(heightCm, 1)} ${strings.heightUnit}"
            ),
            formulaBreakdown = "Mosteller: √((H × W) / 3600) | Haycock: 0.024265 × H^0.3964 × W^0.5378",
            diagnosisTitle = if (isLow) strings.bsaLowCautionTitle else strings.bsaExpectedTitle,
            diagnosisDetail = strings.bsaDetail(mFmt, hFmt),
            clinicalRecommendations = listOf(
                tr(
                    language,
                    "Standard BSA-based fluid maintenance ≈ 1500 mL/m²/day.",
                    "Apports hydriques de base par surface ≈ 1500 mL/m²/24h.",
                    "السوائل المداومة حسب مساحة السطح ≈ 1500 مل/م²/يوم."
                ),
                tr(
                    language,
                    "Verify specialty protocols whether Mosteller or Haycock is preferred.",
                    "Vérifier si le protocole spécialisé exige Mosteller ou Haycock.",
                    "تحقق من البروتوكول التخصصي حول اعتماد Mosteller أو Haycock."
                )
            ),
            severity = if (isLow) ClinicalSeverity.INFO else ClinicalSeverity.NORMAL
        )
    }

    private fun calculateBmiGrowth(
        biometrics: PatientBiometrics,
        weightKg: Double,
        heightCm: Double,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val heightM = heightCm / 100.0
        val bmi = weightKg / (heightM * heightM)
        val bmiZ = WhoGrowthReference.bmiForAgeZScore(bmi, age.totalMonths, biometrics.sex)
        val weightZ = WhoGrowthReference.weightForAgeZScore(weightKg, age.totalMonths, biometrics.sex)
        val idealWt = WhoGrowthReference.expectedMedianWeightKg(age.totalMonths, biometrics.sex)

        val bmiFmt = formatDecimal(bmi, 1)
        val bmiZFmt = formatSignedDecimal(bmiZ, 2)
        val weightZFmt = weightZ?.let { formatSignedDecimal(it, 2) } ?: ">10y"
        val idealWtFmt = formatDecimal(idealWt, 1)

        val (title, severity) = when {
            bmiZ < -3.0 || (weightZ != null && weightZ < -3.0) ->
                strings.bmiSevereUnderTitle to ClinicalSeverity.CRITICAL
            bmiZ < -2.0 || (weightZ != null && weightZ < -2.0) ->
                strings.bmiUnderTitle to ClinicalSeverity.CAUTION
            bmiZ > 2.0 ->
                strings.bmiObesityTitle to ClinicalSeverity.CAUTION
            bmiZ > 1.0 ->
                strings.bmiOverweightTitle to ClinicalSeverity.INFO
            else ->
                strings.bmiNormalTitle to ClinicalSeverity.NORMAL
        }

        val recs = when (severity) {
            ClinicalSeverity.CRITICAL -> listOf(
                tr(
                    language,
                    "Screen for Severe Acute Malnutrition (MUAC, edema, appetite test).",
                    "Dépister une malnutrition aiguë sévère (PB, œdèmes, test d'appétit).",
                    "افحص علامات سوء التغذية الحاد الشديد (محيط الذراع، الوذمات، اختبار الشهية)."
                ),
                tr(
                    language,
                    "Initiate WHO therapeutic nutrition & hypoglycemia screening.",
                    "Initier la prise en charge nutritionnelle OMS et glycémie.",
                    "ابدأ بروتوكول التغذية العلاجية وفحص سكر الدم."
                )
            )
            ClinicalSeverity.CAUTION -> listOf(
                tr(
                    language,
                    "Track serial growth velocity and investigate nutritional/endocrine causes.",
                    "Suivre la cinétique staturo-pondérale et rechercher cause nutritionnelle.",
                    "تابع منحنى النمو الدوري وقيّم الأسباب التغذوية أو العضوية."
                ),
                if (bmiZ > 2.0) tr(
                    language,
                    "Evaluate BP and metabolic screening if age ≥ 6 years.",
                    "Contrôler la TA et le bilan métabolique si âge ≥ 6 ans.",
                    "افحص ضغط الدم والفحوصات الاستقلابية إذا كان العمر ≥ 6 سنوات."
                ) else tr(
                    language,
                    "Assess caloric intake, malabsorption, or chronic infection.",
                    "Évaluer les apports caloriques, malabsorption ou infection chronique.",
                    "قيّم السعرات المتناولة وسوء الامتصاص والعدوى المزمنة."
                )
            )
            else -> listOf(
                tr(
                    language,
                    "Growth parameters are well aligned with WHO standards; continue routine tracking.",
                    "Paramètres de croissance conformes aux courbes OMS.",
                    "مؤشرات النمو متوافقة مع معايير منظمة الصحة العالمية."
                )
            )
        }

        return ConstantCalculationResult(
            type = VitalConstantType.BMI_GROWTH,
            primaryValue = bmiFmt,
            unit = "kg/m²",
            normalReferenceRange = "WHO Z-score: -2.0 to +1.0 SD",
            secondaryMetrics = listOf(
                strings.metricBmiZScore to "$bmiZFmt SD",
                strings.metricWeightZScore to if (weightZ != null) "$weightZFmt SD" else weightZFmt,
                strings.metricIdealWeight to "$idealWtFmt ${strings.weightUnit}"
            ),
            formulaBreakdown = tr(
                language,
                "BMI = W / H² • WHO LMS Box-Cox Z-Score",
                "IMC = P / T² • Score Z LMS OMS",
                "مؤشر كتلة الجسم = الوزن / الطول² • معيار Z لمنظمة الصحة العالمية"
            ),
            diagnosisTitle = title,
            diagnosisDetail = strings.bmiDetail(bmiFmt, bmiZFmt, idealWtFmt),
            clinicalRecommendations = recs,
            severity = severity
        )
    }

    private fun calculateMaintenanceFluids(
        weightKg: Double,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val dailyMl = when {
            weightKg <= 10.0 -> weightKg * 100.0
            weightKg <= 20.0 -> 1000.0 + (weightKg - 10.0) * 50.0
            else -> 1500.0 + (weightKg - 20.0) * 20.0
        }
        val hourlyMl = dailyMl / 24.0
        val bolus20Ml = weightKg * 20.0
        val deficit5Ml = weightKg * 50.0
        val deficit10Ml = weightKg * 100.0

        val dailyFmt = dailyMl.roundToInt().toString()
        val hourlyFmt = formatDecimal(hourlyMl, 1)
        val bolusFmt = bolus20Ml.roundToInt().toString()
        val isEarlyNeonate = age.totalDays <= 7

        val recs = if (isEarlyNeonate) listOf(
            tr(
                language,
                "Newborns < 7d start at 60–80 mL/kg/d (D10W) ramping up to 150 mL/kg/d by Day 5–7.",
                "Nouveau-né < 7j : débuter à 60–80 mL/kg/j (G10%) jusqu'à 150 mL/kg/j à J5–7.",
                "حديثو الولادة < 7 أيام: ابدأ بـ 60–80 مل/كغ/يوم (جلوكوز 10%) وزد تدريجياً حتى 150 مل/كغ/يوم."
            ),
            tr(
                language,
                "Monitor serum sodium, urine output, and daily weight closely.",
                "Surveiller natrémie, diurèse et poids quotidien.",
                "راقب صوديوم الدم وإدرار البول والوزن يومياً."
            )
        ) else listOf(
            tr(
                language,
                "AAP recommends isotonic maintenance fluid (0.9% NaCl + D5% ± KCl) to avoid hyponatremia.",
                "L'AAP recommande un soluté isotonique (NaCl 0,9% + G5% ± KCl) pour prévenir l'hyponatrémie.",
                "توصي AAP بسوائل مداومة متوازنة (NaCl 0.9% + D5%) لتجنب نقص صوديوم الدم."
            ),
            tr(
                language,
                "Avoid rapid 20 mL/kg boluses in DKA, heart failure, or severe acute malnutrition.",
                "Éviter les bolus rapides de 20 mL/kg en cas d'acidocétose, cardiopathie ou malnutrition sévère.",
                "تجنب البلعات السريعة في الحماض الكيتوني أو قصور القلب أو سوء التغذية الشديد."
            )
        )

        return ConstantCalculationResult(
            type = VitalConstantType.MAINTENANCE_FLUIDS,
            primaryValue = dailyFmt,
            unit = "mL/24h",
            normalReferenceRange = "4-2-1: $hourlyFmt mL/h",
            secondaryMetrics = listOf(
                strings.metricHourlyRate to "$hourlyFmt mL/h",
                strings.metricBolus20 to "$bolusFmt mL",
                strings.metricDeficit5 to "${deficit5Ml.roundToInt()} mL",
                strings.metricDeficit10 to "${deficit10Ml.roundToInt()} mL"
            ),
            formulaBreakdown = "Holliday-Segar: 100 mL/kg (≤10kg) + 50 mL/kg (10–20kg) + 20 mL/kg (>20kg)",
            diagnosisTitle = if (isEarlyNeonate) strings.fluidNeonateTitle else strings.fluidNormalTitle,
            diagnosisDetail = strings.fluidDetail(dailyFmt, hourlyFmt, bolusFmt),
            clinicalRecommendations = recs,
            severity = if (isEarlyNeonate) ClinicalSeverity.CAUTION else ClinicalSeverity.NORMAL
        )
    }

    private fun calculateEnergyNeeds(
        weightKg: Double,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val (kcalPerKg, proteinPerKg) = when {
            age.ageGroup == AgeGroup.NEONATE -> 110.0 to 2.2
            age.totalMonths < 6.0 -> 100.0 to 1.8
            age.totalMonths < 12.0 -> 85.0 to 1.5
            age.years in 1..3 -> 80.0 to 1.2
            age.years in 4..6 -> 70.0 to 1.05
            age.years in 7..10 -> 60.0 to 0.95
            else -> 45.0 to 0.85
        }
        val totalKcal = (weightKg * kcalPerKg).roundToInt()
        val totalProtein = formatDecimal(weightKg * proteinPerKg, 1)
        val rateFmt = kcalPerKg.roundToInt().toString()

        return ConstantCalculationResult(
            type = VitalConstantType.ENERGY_NEEDS,
            primaryValue = totalKcal.toString(),
            unit = "kcal/d",
            normalReferenceRange = "$rateFmt kcal/kg/d • $proteinPerKg g/kg",
            secondaryMetrics = listOf(
                strings.metricKcalPerKg to "$rateFmt kcal/kg/d",
                strings.metricProteinNeeds to "$totalProtein g/d"
            ),
            formulaBreakdown = tr(
                language,
                "WHO / FAO / ESPGHAN Pediatric Energy & Protein Reference",
                "Référentiel OMS / FAO / ESPGHAN énergie et protéines",
                "مرجع WHO / ESPGHAN للاحتياجات الحرارية والبروتينية للأطفال"
            ),
            diagnosisTitle = strings.energyTitle,
            diagnosisDetail = strings.energyDetail(totalKcal.toString(), rateFmt, totalProtein),
            clinicalRecommendations = listOf(
                tr(
                    language,
                    "Increase caloric targets by 15–30% during fever, sepsis recovery, or catch-up growth.",
                    "Augmenter l'apport de 15–30% en cas de fièvre, sepsis ou rattrapage pondéral.",
                    "زد الاحتياج الحراري بنسبة 15–30% أثناء الحمى أو التعافي أو لحاق النمو."
                )
            ),
            severity = ClinicalSeverity.NORMAL
        )
    }

    private fun calculateAirwayResus(
        weightKg: Double,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val ageYears = age.exactYearsDecimal
        val cuffedEtt = when {
            age.ageGroup == AgeGroup.NEONATE && weightKg < 2.0 -> 2.5
            age.ageGroup == AgeGroup.NEONATE -> 3.0
            age.totalMonths < 12.0 -> 3.5
            else -> roundToHalf((ageYears / 4.0) + 3.5).coerceIn(3.5, 8.0)
        }
        val uncuffedEtt = when {
            age.ageGroup == AgeGroup.NEONATE && weightKg < 2.0 -> 3.0
            age.ageGroup == AgeGroup.NEONATE -> 3.5
            age.totalMonths < 12.0 -> 4.0
            else -> roundToHalf((ageYears / 4.0) + 4.0).coerceIn(4.0, 8.5)
        }
        val depthCm = when {
            age.ageGroup == AgeGroup.NEONATE -> (weightKg + 6.0).coerceIn(6.5, 10.0)
            else -> cuffedEtt * 3.0
        }
        val defib1 = minOf(200, (weightKg * 2.0).roundToInt().coerceAtLeast(2))
        val defib2 = minOf(360, (weightKg * 4.0).roundToInt().coerceAtLeast(4))
        val epiMg = minOf(1.0, weightKg * 0.01)
        val epiMl = epiMg * 10.0

        val cuffedFmt = formatDecimal(cuffedEtt, 1)
        val uncuffedFmt = formatDecimal(uncuffedEtt, 1)
        val depthFmt = formatDecimal(depthCm, 1)
        val epiFmt = String.format(Locale.US, "%.2f mg (%.1f mL)", epiMg, epiMl)

        return ConstantCalculationResult(
            type = VitalConstantType.AIRWAY_RESUS,
            primaryValue = cuffedFmt,
            unit = "mm ID",
            normalReferenceRange = "Cuffed: $cuffedFmt mm • Uncuffed: $uncuffedFmt mm",
            secondaryMetrics = listOf(
                strings.metricCuffedEtt to "$cuffedFmt mm",
                strings.metricUncuffedEtt to "$uncuffedFmt mm",
                strings.metricEttDepth to "$depthFmt cm",
                strings.metricDefibInitial to "$defib1 J",
                strings.metricDefibRepeat to "$defib2 J",
                strings.metricResusEpi to epiFmt
            ),
            formulaBreakdown = "PALS Cuffed ETT = (Age/4)+3.5 • Depth = 3×ETT • Defib 2→4 J/kg",
            diagnosisTitle = strings.airwayTitle,
            diagnosisDetail = strings.airwayDetail(cuffedFmt, depthFmt, defib1.toString()),
            clinicalRecommendations = listOf(
                tr(
                    language,
                    "Prepare 0.5 mm smaller and larger ETT sizes at bedside; confirm via capnography.",
                    "Préparer des sondes ± 0,5 mm au chevet ; confirmer par capnographie.",
                    "جهّز مقاساً أصغر وأكبر بـ 0.5 مم بجانب السرير وتأكد عبر الكابنوغرافيا."
                ),
                tr(
                    language,
                    "Keep cuff pressure ≤ 20–25 cmH₂O.",
                    "Maintenir la pression du ballonnet ≤ 20–25 cmH₂O.",
                    "حافظ على ضغط البالون أقل من 20–25 سم ماء."
                )
            ),
            severity = ClinicalSeverity.INFO
        )
    }

    private fun calculateRenalFunction(
        biometrics: PatientBiometrics,
        weightKg: Double,
        heightCm: Double,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val minHourlyMlKg = when {
            age.ageGroup == AgeGroup.NEONATE -> 1.5
            age.years < 12 -> 1.0
            else -> 0.5
        }
        val minHourly = weightKg * minHourlyMlKg
        val minDaily = minHourly * 24.0
        val hourlyFmt = formatDecimal(minHourly, 1)
        val dailyFmt = minDaily.roundToInt().toString()
        val scr = biometrics.serumCreatinineMgDl?.takeIf { it > 0.05 }

        return if (scr != null) {
            val egfr = (0.413 * heightCm) / scr
            val egfrInt = egfr.roundToInt()
            val scrFmt = formatDecimal(scr, 2)
            val (title, severity) = when {
                egfr < 30.0 -> strings.renalSevereTitle to ClinicalSeverity.CRITICAL
                egfr < 60.0 -> strings.renalModerateTitle to ClinicalSeverity.CAUTION
                egfr < 90.0 -> strings.renalMildTitle to ClinicalSeverity.INFO
                else -> strings.renalNormalTitle to ClinicalSeverity.NORMAL
            }
            ConstantCalculationResult(
                type = VitalConstantType.RENAL_FUNCTION,
                primaryValue = egfrInt.toString(),
                unit = "mL/min/1.73m²",
                normalReferenceRange = "eGFR ≥ 90 mL/min/1.73m²",
                secondaryMetrics = listOf(
                    strings.metricSchwartzEgfr to "$egfrInt mL/min/1.73m²",
                    strings.metricHourlyRate to "≥ $hourlyFmt mL/h",
                    strings.metricMinUrineDaily to "≥ $dailyFmt mL/24h"
                ),
                formulaBreakdown = "Bedside Schwartz (2009): eGFR = 0.413 × Height(cm) / SCr(mg/dL)",
                diagnosisTitle = title,
                diagnosisDetail = strings.renalEgfrDetail(egfrInt.toString(), scrFmt),
                clinicalRecommendations = if (egfr < 60.0) {
                    listOf(
                        tr(
                            language,
                            "Adjust renally cleared antibiotics & avoid nephrotoxic NSAIDs (ibuprofen).",
                            "Adapter la posologie des antibiotiques à élimination rénale et éviter les AINS.",
                            "عدّل جرعات المضادات الحيوية وتجنب مضادات الالتهاب غير الستيرويدية (إيبوبروفين)."
                        )
                    )
                } else {
                    listOf(
                        tr(
                            language,
                            "Normal glomerular filtration; maintain urine output ≥ $hourlyFmt mL/h.",
                            "Filtration glomérulaire normale ; maintenir diurèse ≥ $hourlyFmt mL/h.",
                            "وظيفة كلوية طبيعية؛ حافظ على إدرار بول ≥ $hourlyFmt مل/ساعة."
                        )
                    )
                },
                severity = severity,
                hasMeasuredComparison = true
            )
        } else {
            ConstantCalculationResult(
                type = VitalConstantType.RENAL_FUNCTION,
                primaryValue = "≥ $hourlyFmt",
                unit = "mL/h",
                normalReferenceRange = "≥ $minHourlyMlKg mL/kg/h (≥ $dailyFmt mL/24h)",
                secondaryMetrics = listOf(
                    strings.metricHourlyRate to "≥ $hourlyFmt mL/h",
                    strings.metricMinUrineDaily to "≥ $dailyFmt mL/24h"
                ),
                formulaBreakdown = tr(
                    language,
                    "Pediatric Minimum Urine Output & Bedside Schwartz eGFR",
                    "Diurèse minimale pédiatrique & DFG Schwartz simplifié",
                    "الحد الأدنى لإدرار البول ومعادلة Schwartz للترشيح الكلوي"
                ),
                diagnosisTitle = strings.renalUrineOnlyTitle,
                diagnosisDetail = strings.renalUrineDetail(hourlyFmt, dailyFmt),
                clinicalRecommendations = listOf(
                    tr(
                        language,
                        "Oliguria (< $hourlyFmt mL/h) signals hypovolemia or acute kidney injury.",
                        "Une oligurie (< $hourlyFmt mL/h) évoque une hypovolémie ou IRA.",
                        "قلة البول (< $hourlyFmt مل/ساعة) تشير إلى جفاف أو قصور كلوي حاد."
                    )
                ),
                severity = ClinicalSeverity.NORMAL
            )
        }
    }

    private fun calculateTempSpo2(
        biometrics: PatientBiometrics,
        age: PediatricAge,
        strings: AppStrings,
        language: AppLanguage
    ): ConstantCalculationResult {
        val temp = biometrics.measuredTempC
        val spo2 = biometrics.measuredSpo2Pct
        val tempFmt = temp?.let { formatDecimal(it, 1) }

        val (title, detail, severity, hasMeasured) = when {
            temp != null && temp >= 38.0 && age.totalMonths < 3.0 -> Quad(
                strings.tempNeonateSepsisTitle,
                strings.tempNeonateSepsisDetail(tempFmt!!),
                ClinicalSeverity.CRITICAL,
                true
            )
            spo2 != null && spo2 < 94 -> Quad(
                strings.tempHypoxiaTitle,
                strings.tempNormalDetail(tempFmt ?: "37.0", spo2),
                if (spo2 < 90) ClinicalSeverity.CRITICAL else ClinicalSeverity.CAUTION,
                true
            )
            temp != null && temp < 36.0 -> Quad(
                strings.tempHypothermiaTitle,
                strings.tempHypothermiaDetail(tempFmt!!),
                if (age.ageGroup == AgeGroup.NEONATE) ClinicalSeverity.CRITICAL else ClinicalSeverity.CAUTION,
                true
            )
            temp != null && temp >= 38.0 -> Quad(
                strings.tempFeverTitle,
                strings.tempFeverDetail(tempFmt!!),
                if (temp >= 40.0) ClinicalSeverity.CRITICAL else ClinicalSeverity.CAUTION,
                true
            )
            temp != null || spo2 != null -> Quad(
                strings.tempExpectedTitle,
                strings.tempNormalDetail(tempFmt ?: "36.8", spo2),
                ClinicalSeverity.NORMAL,
                true
            )
            else -> Quad(
                strings.tempExpectedTitle,
                strings.tempExpectedDetail,
                ClinicalSeverity.NORMAL,
                false
            )
        }

        val recs = when {
            temp != null && temp >= 38.0 && age.totalMonths < 3.0 -> listOf(
                tr(
                    language,
                    "URGENT: Full sepsis workup (CBC, cultures, LP if <28d) & empiric IV antibiotics.",
                    "URGENT : Bilan septique complet (NFS, hémocultures, ECBU, PL si <28j) & ATB IV.",
                    "عاجل: استقصاء إنتاني كامل (CBC، زراعات، بزل قطني إذا <28ي) ومضادات وريدية فوراً."
                ),
                tr(
                    language,
                    "Do NOT administer ibuprofen under 3 months of age.",
                    "NE PAS donner d'ibuprofène avant 3 mois.",
                    "يُمنع إعطاء الإيبوبروفين لمن هم دون 3 أشهر."
                )
            )
            spo2 != null && spo2 < 94 -> listOf(
                tr(
                    language,
                    "Administer supplemental O₂ to maintain SpO₂ ≥ 94–95%.",
                    "Administrer de l'oxygène pour maintenir SpO₂ ≥ 94–95%.",
                    "أعطِ أكسجين إضافياً للحفاظ على التشبع ≥ 94–95%."
                )
            )
            else -> listOf(
                tr(
                    language,
                    "Rectal temperature is gold standard in infants < 3 months.",
                    "La température rectale est la référence avant 3 mois.",
                    "القياس الشرجي هو المرجع الأدق للرضع دون 3 أشهر."
                )
            )
        }

        return ConstantCalculationResult(
            type = VitalConstantType.TEMP_SPO2,
            primaryValue = tempFmt ?: spo2?.let { "$it%" } ?: "36.5 – 37.5",
            unit = if (tempFmt == null && spo2 != null) "SpO₂" else "°C",
            normalReferenceRange = "36.5 – 37.5 °C • SpO₂ ≥ 95%",
            secondaryMetrics = listOf(
                strings.metricFeverCutoff to "≥ 38.0 °C",
                strings.metricSpo2Target to "95 – 100%"
            ),
            formulaBreakdown = tr(
                language,
                "AAP / NICE Pediatric Fever & Oxygenation Stratification",
                "Stratification AAP / NICE de la fièvre et oxygénation",
                "معايير AAP / NICE لتقييم الحمى ونقص الأكسجة عند الأطفال"
            ),
            diagnosisTitle = title,
            diagnosisDetail = detail,
            clinicalRecommendations = recs,
            severity = severity,
            hasMeasuredComparison = hasMeasured
        )
    }

    private fun roundToHalf(value: Double): Double = (value * 2.0).roundToInt() / 2.0

    private fun formatDecimal(value: Double, decimals: Int): String =
        String.format(Locale.US, "%.${decimals}f", value)

    private fun formatSignedDecimal(value: Double, decimals: Int): String {
        val prefix = if (value > 0) "+" else ""
        return prefix + formatDecimal(value, decimals)
    }

    private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

    private data class BpThresholds(
        val sbp50: Int,
        val dbp50: Int,
        val palsHypo: Int,
        val sbp90: Int,
        val sbp95: Int,
        val dbp90: Int,
        val dbp95: Int
    )
}
