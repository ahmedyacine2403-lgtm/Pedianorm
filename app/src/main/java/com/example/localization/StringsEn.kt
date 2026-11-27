package com.example.localization

import com.example.domain.model.AgeGroup
import com.example.domain.model.DrugCategory
import com.example.domain.model.DrugRoute
import com.example.domain.model.VitalConstantType

val EnglishStrings = AppStrings(
    appTitle = "PediaNorm",
    appSubtitle = "Pediatric Constants & Dosing",
    offlineBadge = "Offline Ready",
    navConstants = "Constants",
    navMedications = "Medications",
    navRecords = "Patients",

    patientProfileTitle = "Child Biometrics",
    patientNameLabel = "Patient Name / File ID",
    patientNamePlaceholder = "e.g. Adam M. (#104)",
    sexLabel = "Sex",
    sexMale = "Boy",
    sexFemale = "Girl",
    weightLabel = "Weight",
    weightUnit = "kg",
    heightLabel = "Height / Length",
    heightUnit = "cm",
    dobLabel = "Date of Birth",
    selectDobHint = "Tap to pick birth date",
    quickAgePresetsLabel = "Quick age:",
    presetNewborn = "10d",
    preset6Months = "6m",
    preset2Years = "2y",
    preset6Years = "6y",
    preset12Years = "12y",
    calculatedAgeLabel = "Exact Age",
    ageYearsShort = "y",
    ageMonthsShort = "m",
    ageDaysShort = "d",
    missingDataPrompt = "Enter weight, height & birth date",
    missingDataDetail = "Complete the child's biometrics above, then tap any vital constant to compute exact results and clinical diagnosis.",
    savePatientRecord = "Save Record",
    updatePatientRecord = "Update Record",
    clearForm = "New Child",
    recordSavedToast = "Patient record saved offline",

    ageGroupLabels = mapOf(
        AgeGroup.NEONATE to "Neonate (0–28d)",
        AgeGroup.INFANT to "Infant (1–12m)",
        AgeGroup.TODDLER to "Toddler (1–2y)",
        AgeGroup.PRESCHOOL to "Preschool (3–5y)",
        AgeGroup.SCHOOL_AGE to "School-Age (6–11y)",
        AgeGroup.ADOLESCENT to "Adolescent (12y+)"
    ),

    selectConstantTitle = "Select Vital Constant",
    selectConstantSubtitle = "Tap any clinical constant for age- & weight-adjusted results and diagnosis",
    constantNames = mapOf(
        VitalConstantType.HEART_RATE to "Heart Rate",
        VitalConstantType.RESPIRATORY_RATE to "Respiratory Rate",
        VitalConstantType.BLOOD_PRESSURE to "Blood Pressure",
        VitalConstantType.BSA to "Body Surface (BSA)",
        VitalConstantType.BMI_GROWTH to "BMI & WHO Growth",
        VitalConstantType.MAINTENANCE_FLUIDS to "IV Fluids (4-2-1)",
        VitalConstantType.ENERGY_NEEDS to "Caloric Needs",
        VitalConstantType.AIRWAY_RESUS to "Airway & Resus",
        VitalConstantType.RENAL_FUNCTION to "Renal & eGFR",
        VitalConstantType.TEMP_SPO2 to "Temp & SpO₂"
    ),
    constantShortDesc = mapOf(
        VitalConstantType.HEART_RATE to "PALS bpm norms",
        VitalConstantType.RESPIRATORY_RATE to "WHO tachypnea",
        VitalConstantType.BLOOD_PRESSURE to "AAP 2017 & PALS",
        VitalConstantType.BSA to "Mosteller m²",
        VitalConstantType.BMI_GROWTH to "WHO Z-score",
        VitalConstantType.MAINTENANCE_FLUIDS to "Holliday-Segar",
        VitalConstantType.ENERGY_NEEDS to "kcal & protein",
        VitalConstantType.AIRWAY_RESUS to "ETT & Defib J",
        VitalConstantType.RENAL_FUNCTION to "Diuresis & Schwartz",
        VitalConstantType.TEMP_SPO2 to "Fever & hypoxia"
    ),
    normalReferenceLabel = "Age-Adjusted Reference",
    formulaLabel = "Clinical Basis",
    clinicalDiagnosisLabel = "Clinical Diagnosis & Assessment",
    recommendationsLabel = "Actionable Guidance",
    optionalMeasuredValueTitle = "Evaluate Measured Patient Reading (Optional)",
    checkMeasuredLabel = "Enter patient's measured reading",
    measuredHrLabel = "Measured HR (bpm)",
    measuredRrLabel = "Measured RR (/min)",
    measuredSbpLabel = "Measured SBP (mmHg)",
    measuredDbpLabel = "Measured DBP (mmHg)",
    measuredTempLabel = "Temperature (°C)",
    measuredSpo2Label = "SpO₂ (%)",
    serumCreatinineLabel = "Serum Creatinine (mg/dL)",
    applyCheckButton = "Diagnose",
    clearMeasuredButton = "Reset",

    severityNormal = "Normal",
    severityInfo = "Reference",
    severityCaution = "Caution / Abnormal",
    severityCritical = "Critical Alert",

    metricAwakeRange = "Awake Range",
    metricSleepingRange = "Sleeping Range",
    metricTachycardiaThreshold = "Tachycardia >",
    metricBradycardiaThreshold = "Bradycardia <",
    metricWhoTachypneaCutoff = "WHO Tachypnea",
    metricHypotensionCutoff = "PALS Hypotension <",
    metricExpectedSbp50 = "Median SBP (50th)",
    metricExpectedDbp50 = "Median DBP (50th)",
    metricHtn95Cutoff = "HTN 95th Cutoff",
    metricExpectedMap = "Target MAP",
    metricHaycockBsa = "Haycock BSA",
    metricIdealWeight = "WHO Median Weight",
    metricBmiZScore = "BMI-for-Age Z",
    metricWeightZScore = "Weight-for-Age Z",
    metricHourlyRate = "Hourly Rate (4-2-1)",
    metricBolus20 = "Shock Bolus (20 mL/kg)",
    metricDeficit5 = "5% Dehydration Deficit",
    metricDeficit10 = "10% Dehydration Deficit",
    metricProteinNeeds = "Protein Need",
    metricKcalPerKg = "Energy Rate",
    metricUncuffedEtt = "Uncuffed ETT",
    metricCuffedEtt = "Cuffed ETT",
    metricEttDepth = "Lip Depth",
    metricDefibInitial = "Defib 1st (2 J/kg)",
    metricDefibRepeat = "Defib 2nd (4 J/kg)",
    metricResusEpi = "Epi IV/IO (1:10,000)",
    metricMinUrineDaily = "Min 24h Urine",
    metricSchwartzEgfr = "Bedside Schwartz eGFR",
    metricFeverCutoff = "Fever Threshold",
    metricSpo2Target = "Target SpO₂",

    hrMeasuredNormalTitle = "Normal Sinus Heart Rate for Age",
    hrMeasuredBradyTitle = "Pediatric Bradycardia Detected",
    hrMeasuredTachyTitle = "Pediatric Tachycardia Detected",
    hrMeasuredSevereTachyTitle = "Marked Tachycardia — Urgent Review",
    hrExpectedTitle = "Age-Adjusted Heart Rate Norms",
    hrExpectedDetail = { group, range ->
        "For $group, expected resting awake heart rate is $range. Enter a measured HR below to classify bradycardia or tachycardia."
    },
    hrBradyDetail = { measured, low ->
        "Measured HR ($measured bpm) is below the age minimum ($low bpm). In children, bradycardia is frequently secondary to hypoxia, vagal tone, hypothermia, or elevated ICP."
    },
    hrTachyDetail = { measured, high ->
        "Measured HR ($measured bpm) exceeds the upper awake limit ($high bpm). Assess for fever (+10 bpm per °C), pain/anxiety, hypovolemia, sepsis, or SVT if markedly elevated."
    },
    hrNormalMeasuredDetail = { measured, range ->
        "Measured HR ($measured bpm) lies safely within the age-specific physiological range ($range)."
    },

    rrExpectedTitle = "Age-Adjusted Respiratory Rate Norms",
    rrMeasuredNormalTitle = "Normal Eupneic Respiratory Rate",
    rrMeasuredBradypneaTitle = "Bradypnea — Hypoventilation Risk",
    rrMeasuredTachypneaTitle = "WHO Tachypnea — Respiratory Distress Risk",
    rrExpectedDetail = { group, cutoff ->
        "For $group, WHO defines tachypnea at ≥ $cutoff breaths/min. Enter measured RR below to screen for pneumonia or respiratory distress."
    },
    rrTachypneaDetail = { measured, cutoff ->
        "Measured RR ($measured /min) meets or exceeds the WHO tachypnea threshold (≥ $cutoff /min). Evaluate chest indrawing, SpO₂, and lower respiratory infection."
    },
    rrBradypneaDetail = { measured, low ->
        "Measured RR ($measured /min) is below the normal minimum ($low /min). Impending respiratory fatigue, CNS depression, or metabolic alkalosis must be excluded."
    },
    rrNormalDetail = { measured, range ->
        "Measured RR ($measured /min) is within the expected age-normal range ($range)."
    },

    bpExpectedTitle = "Age & Height-Adjusted Blood Pressure",
    bpHypotensionTitle = "Pediatric Hypotension — Decompensated Shock Risk",
    bpNormalTitle = "Normotensive Blood Pressure for Age & Height",
    bpElevatedTitle = "Elevated Blood Pressure (≥ 90th Percentile)",
    bpStage1Title = "Stage 1 Pediatric Hypertension (≥ 95th Percentile)",
    bpStage2Title = "Stage 2 Pediatric Hypertension — Urgent Workup",
    bpExpectedDetail = { sbp, dbp, hypo ->
        "Expected 50th percentile BP is ~$sbp/$dbp mmHg. PALS hypotension threshold is SBP < $hypo mmHg. Enter measured SBP/DBP below to stage."
    },
    bpHypotensionDetail = { sbp, hypo ->
        "Measured SBP ($sbp mmHg) is below the PALS hypotension threshold (< $hypo mmHg). Hypotension in children is a late sign of shock requiring immediate resuscitation."
    },
    bpNormalDetail = { sbp, dbp ->
        "Measured BP ($sbp/$dbp mmHg) is normotensive (< 90th percentile for age and height)."
    },
    bpElevatedDetail = { sbp, dbp, p90, p95 ->
        "Measured BP ($sbp/$dbp mmHg) exceeds the 90th ($p90 mmHg) or 95th ($p95 mmHg) SBP reference. Confirm with repeat auscultatory cuff readings using an appropriately sized cuff."
    },

    bsaExpectedTitle = "Accurate Body Surface Area (Mosteller)",
    bsaLowCautionTitle = "Neonatal / Low-Mass BSA",
    bsaDetail = { mosteller, haycock ->
        "Mosteller BSA is $mosteller m² (Haycock cross-check: $haycock m²). Use BSA for renal indexing, cardiac output indexing, and oncology/specialty dosing."
    },

    bmiNormalTitle = "Normal Growth & Nutritional Status",
    bmiSevereUnderTitle = "Severe Underweight / Malnutrition Alert (Z < -3)",
    bmiUnderTitle = "Underweight / Moderate Wasting (Z < -2)",
    bmiOverweightTitle = "Overweight / Weight Above Expected Range",
    bmiObesityTitle = "Pediatric Obesity (Z > +2 SD)",
    bmiDetail = { bmi, bmiZ, idealWt ->
        "Calculated BMI is $bmi kg/m² (WHO BMI-for-Age Z = $bmiZ). Expected WHO median weight for age & sex is $idealWt kg."
    },

    fluidNormalTitle = "Holliday-Segar Maintenance Fluid Plan",
    fluidNeonateTitle = "Neonatal Fluid Protocol Caution",
    fluidDetail = { daily, hourly, bolus ->
        "Total daily maintenance is $daily mL/24h ($hourly mL/h via 4-2-1 rule). Isotonic shock bolus (20 mL/kg) equals $bolus mL."
    },

    energyTitle = "Daily Pediatric Energy & Protein Targets",
    energyDetail = { kcal, rate, protein ->
        "Estimated baseline energy requirement is $kcal kcal/day ($rate kcal/kg/day) with $protein g/day protein."
    },

    airwayTitle = "PALS Airway & Resuscitation Sizing",
    airwayDetail = { cuffed, depth, defib ->
        "Recommended cuffed ETT is $cuffed mm inserted to $depth cm at the lip. Initial defibrillation energy is $defib J (2 J/kg)."
    },

    renalNormalTitle = "Normal Estimated Renal Function (eGFR ≥ 90)",
    renalMildTitle = "Mildly Reduced eGFR (60–89 mL/min/1.73m²)",
    renalModerateTitle = "Moderate Renal Impairment (30–59)",
    renalSevereTitle = "Severe Renal Impairment (< 30) — Dose Adjust!",
    renalUrineOnlyTitle = "Expected Minimum Urine Output",
    renalUrineDetail = { hourly, daily ->
        "Minimum physiological diuresis is $hourly mL/h ($daily mL/24h). Enter Serum Creatinine below to calculate Bedside Schwartz eGFR."
    },
    renalEgfrDetail = { egfr, scr ->
        "Bedside Schwartz eGFR is $egfr mL/min/1.73m² (at SCr $scr mg/dL, formula 0.413 × Height / SCr)."
    },

    tempExpectedTitle = "Age-Stratified Temperature & SpO₂ Norms",
    tempHypothermiaTitle = "Hypothermia Alert (< 36.0 °C)",
    tempFeverTitle = "Febrile Episode (≥ 38.0 °C)",
    tempNeonateSepsisTitle = "NEONATAL / <3M FEVER — SEPSIS RED FLAG",
    tempHypoxiaTitle = "Hypoxemia Detected (SpO₂ < 94%)",
    tempExpectedDetail = "Normal core temperature is 36.5–37.5 °C; target SpO₂ ≥ 95%. Enter measured temperature or SpO₂ below for risk stratification.",
    tempNeonateSepsisDetail = { t ->
        "Fever of $t °C in an infant under 3 months carries high risk of serious bacterial infection (SBI). Full sepsis workup and empiric IV antibiotics are indicated."
    },
    tempFeverDetail = { t ->
        "Temperature $t °C indicates fever (≥ 38.0 °C). Evaluate clinical focus, hydration, and weight-based antipyretic comfort dosing."
    },
    tempHypothermiaDetail = { t ->
        "Temperature $t °C is hypothermic. In neonates and infants, hypothermia may indicate severe sepsis, hypoglycemia, or cold stress."
    },
    tempNormalDetail = { t, spo2 ->
        val spo2Txt = if (spo2 != null) " and SpO₂ $spo2%" else ""
        "Temperature $t °C$spo2Txt is within normal physiological limits."
    },

    medsTitle = "Pediatric Drug Formulary",
    medsSubtitle = "Auto-calculated for child's weight & age with max-dose safety caps",
    searchMedsPlaceholder = "Search drug or indication...",
    categoryLabels = mapOf(
        DrugCategory.ALL to "All",
        DrugCategory.ANTIPYRETIC to "Fever / Pain",
        DrugCategory.ANTIBIOTIC to "Antibiotics",
        DrugCategory.RESPIRATORY to "Respiratory",
        DrugCategory.GASTRO_ALLERGY to "GI & Allergy",
        DrugCategory.EMERGENCY to "Emergency"
    ),
    routeLabels = mapOf(
        DrugRoute.PO to "PO (Oral)",
        DrugRoute.IV to "IV",
        DrugRoute.IM to "IM",
        DrugRoute.NEBULIZED to "Nebulized",
        DrugRoute.BUCCAL_IN to "Buccal / IN"
    ),
    singleDoseLabel = "Single Dose",
    liquidVolumeLabel = "Liquid Volume",
    dailyTotalLabel = "Total / 24h",
    frequencyLabel = "Frequency",
    maxCapAppliedBadge = "Max Cap Applied",
    highDoseToggleLabel = "High-Dose Regimen (AOM / Severe)",
    contraindicationBadge = "Age / Safety Alert",
    noMedsFound = "No matching medications found",
    enterWeightForMeds = "Enter the child's weight and date of birth in Constants to calculate exact drug dosages.",

    recordsTitle = "Patient Records",
    recordsSubtitle = "Saved offline on device",
    searchRecordsPlaceholder = "Search by name or diagnosis...",
    emptyRecordsTitle = "No saved patients yet",
    emptyRecordsSubtitle = "Calculate a child's constants and tap Save Record to store their consultation offline.",
    loadPatientButton = "Load",
    deleteRecordButton = "Delete",
    deleteConfirmTitle = "Delete Patient Record?",
    deleteConfirmBody = "This local consultation record will be permanently removed from this device.",
    cancelLabel = "Cancel",
    confirmDeleteLabel = "Delete",
    unnamedPatient = "Pediatric Patient",
    savedOnLabel = "Saved",

    languageDialogTitle = "App Language",
    toggleThemeDesc = "Toggle Dark / Light Mode",
    clinicalDisclaimer = "Clinical decision support tool. Always verify calculations against local hospital protocols and patient clinical status."
)
