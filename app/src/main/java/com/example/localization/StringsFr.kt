package com.example.localization

import com.example.domain.model.AgeGroup
import com.example.domain.model.DrugCategory
import com.example.domain.model.DrugRoute
import com.example.domain.model.VitalConstantType

val FrenchStrings = AppStrings(
    appTitle = "PediaNorm",
    appSubtitle = "Constantes & Posologie Pédiatrique",
    offlineBadge = "Hors-ligne",
    navConstants = "Constantes",
    navMedications = "Médicaments",
    navRecords = "Patients",

    patientProfileTitle = "Biométrie de l'enfant",
    patientNameLabel = "Nom / N° Dossier",
    patientNamePlaceholder = "ex. Adam M. (#104)",
    sexLabel = "Sexe",
    sexMale = "Garçon",
    sexFemale = "Fille",
    weightLabel = "Poids",
    weightUnit = "kg",
    heightLabel = "Taille",
    heightUnit = "cm",
    dobLabel = "Date de naissance",
    selectDobHint = "Appuyer pour choisir la date",
    quickAgePresetsLabel = "Âge rapide :",
    presetNewborn = "10j",
    preset6Months = "6m",
    preset2Years = "2ans",
    preset6Years = "6ans",
    preset12Years = "12ans",
    calculatedAgeLabel = "Âge exact",
    ageYearsShort = "a",
    ageMonthsShort = "m",
    ageDaysShort = "j",
    missingDataPrompt = "Saisir poids, taille et date de naissance",
    missingDataDetail = "Complétez les données biométriques ci-dessus, puis touchez une constante pour obtenir le calcul exact et le diagnostic clinique.",
    savePatientRecord = "Enregistrer",
    updatePatientRecord = "Mettre à jour",
    clearForm = "Nouveau",
    recordSavedToast = "Dossier patient enregistré hors-ligne",

    ageGroupLabels = mapOf(
        AgeGroup.NEONATE to "Nouveau-né (0–28j)",
        AgeGroup.INFANT to "Nourrisson (1–12m)",
        AgeGroup.TODDLER to "Petit enfant (1–2a)",
        AgeGroup.PRESCHOOL to "Préscolaire (3–5a)",
        AgeGroup.SCHOOL_AGE to "Âge scolaire (6–11a)",
        AgeGroup.ADOLESCENT to "Adolescent (12a+)"
    ),

    selectConstantTitle = "Choisir une constante vitale",
    selectConstantSubtitle = "Touchez une constante pour afficher les normes selon l'âge/poids et le diagnostic",
    constantNames = mapOf(
        VitalConstantType.HEART_RATE to "Fréquence Cardiaque",
        VitalConstantType.RESPIRATORY_RATE to "Fréquence Respiratoire",
        VitalConstantType.BLOOD_PRESSURE to "Tension Artérielle",
        VitalConstantType.BSA to "Surface Corporelle",
        VitalConstantType.BMI_GROWTH to "IMC & Croissance OMS",
        VitalConstantType.MAINTENANCE_FLUIDS to "Apports Hydriques",
        VitalConstantType.ENERGY_NEEDS to "Besoins Énergétiques",
        VitalConstantType.AIRWAY_RESUS to "Voies Aériennes / Réa",
        VitalConstantType.RENAL_FUNCTION to "Fonction Rénale",
        VitalConstantType.TEMP_SPO2 to "Température & SpO₂"
    ),
    constantShortDesc = mapOf(
        VitalConstantType.HEART_RATE to "Normes PALS bpm",
        VitalConstantType.RESPIRATORY_RATE to "Polypnée OMS",
        VitalConstantType.BLOOD_PRESSURE to "AAP 2017 & PALS",
        VitalConstantType.BSA to "Mosteller m²",
        VitalConstantType.BMI_GROWTH to "Score Z OMS",
        VitalConstantType.MAINTENANCE_FLUIDS to "Holliday-Segar 4-2-1",
        VitalConstantType.ENERGY_NEEDS to "kcal & protéines",
        VitalConstantType.AIRWAY_RESUS to "Sonde IOT & Choc",
        VitalConstantType.RENAL_FUNCTION to "Diurèse & Schwartz",
        VitalConstantType.TEMP_SPO2 to "Fièvre & hypoxie"
    ),
    normalReferenceLabel = "Référence ajustée à l'âge",
    formulaLabel = "Base clinique & formule",
    clinicalDiagnosisLabel = "Diagnostic & Évaluation Clinique",
    recommendationsLabel = "Conduite à tenir",
    optionalMeasuredValueTitle = "Évaluer une mesure du patient (Optionnel)",
    checkMeasuredLabel = "Saisir la valeur mesurée",
    measuredHrLabel = "FC mesurée (bpm)",
    measuredRrLabel = "FR mesurée (/min)",
    measuredSbpLabel = "PAS mesurée (mmHg)",
    measuredDbpLabel = "PAD mesurée (mmHg)",
    measuredTempLabel = "Température (°C)",
    measuredSpo2Label = "SpO₂ (%)",
    serumCreatinineLabel = "Créatininémie (mg/dL)",
    applyCheckButton = "Diagnostiquer",
    clearMeasuredButton = "Effacer",

    severityNormal = "Normal",
    severityInfo = "Référence",
    severityCaution = "Attention / Anormal",
    severityCritical = "Alerte Critique",

    metricAwakeRange = "Éveillé",
    metricSleepingRange = "Endormi",
    metricTachycardiaThreshold = "Tachycardie >",
    metricBradycardiaThreshold = "Bradycardie <",
    metricWhoTachypneaCutoff = "Seuil Polypnée OMS",
    metricHypotensionCutoff = "Hypotension PALS <",
    metricExpectedSbp50 = "PAS Médiane (50e)",
    metricExpectedDbp50 = "PAD Médiane (50e)",
    metricHtn95Cutoff = "Seuil HTA 95e",
    metricExpectedMap = "PAM Cible",
    metricHaycockBsa = "Surface Haycock",
    metricIdealWeight = "Poids Médian OMS",
    metricBmiZScore = "Z-Score IMC",
    metricWeightZScore = "Z-Score Poids",
    metricHourlyRate = "Débit Horaire (4-2-1)",
    metricBolus20 = "Remplissage (20 mL/kg)",
    metricDeficit5 = "Déficit 5%",
    metricDeficit10 = "Déficit 10%",
    metricProteinNeeds = "Besoins Protéines",
    metricKcalPerKg = "Taux Calorique",
    metricUncuffedEtt = "Sonde sans ballonnet",
    metricCuffedEtt = "Sonde à ballonnet",
    metricEttDepth = "Repère lèvre",
    metricDefibInitial = "Choc 1er (2 J/kg)",
    metricDefibRepeat = "Choc 2e (4 J/kg)",
    metricResusEpi = "Adrénaline IV/IO",
    metricMinUrineDaily = "Diurèse Min / 24h",
    metricSchwartzEgfr = "DFG Schwartz",
    metricFeverCutoff = "Seuil Fièvre",
    metricSpo2Target = "SpO₂ Cible",

    hrMeasuredNormalTitle = "Fréquence Cardiaque Normale pour l'Âge",
    hrMeasuredBradyTitle = "Bradycardie Pédiatrique Détectée",
    hrMeasuredTachyTitle = "Tachycardie Pédiatrique Détectée",
    hrMeasuredSevereTachyTitle = "Tachycardie Marquée — Avis Urgent",
    hrExpectedTitle = "Normes de Fréquence Cardiaque par Âge",
    hrExpectedDetail = { group, range ->
        "Pour $group, la FC normale au repos éveillé est de $range. Saisissez la FC mesurée ci-dessous pour classer une bradycardie ou tachycardie."
    },
    hrBradyDetail = { measured, low ->
        "La FC mesurée ($measured bpm) est inférieure au seuil minimal pour l'âge ($low bpm). Chez l'enfant, rechercher en priorité hypoxie, hypertonie vagale ou hypothermie."
    },
    hrTachyDetail = { measured, high ->
        "La FC mesurée ($measured bpm) dépasse la limite supérieure ($high bpm). Évaluer fièvre (+10 bpm/°C), douleur, déshydratation, sepsis ou TSV si très élevée."
    },
    hrNormalMeasuredDetail = { measured, range ->
        "La FC mesurée ($measured bpm) se situe dans l'intervalle physiologique normal ($range)."
    },

    rrExpectedTitle = "Normes de Fréquence Respiratoire par Âge",
    rrMeasuredNormalTitle = "Fréquence Respiratoire Normale (Eupnée)",
    rrMeasuredBradypneaTitle = "Bradypnée — Risque d'Hypoventilation",
    rrMeasuredTachypneaTitle = "Polypnée selon critères OMS",
    rrExpectedDetail = { group, cutoff ->
        "Pour $group, l'OMS définit la polypnée à ≥ $cutoff cycles/min. Saisissez la FR mesurée ci-dessous pour dépister une détresse respiratoire."
    },
    rrTachypneaDetail = { measured, cutoff ->
        "La FR mesurée ($measured /min) atteint ou dépasse le seuil OMS de polypnée (≥ $cutoff /min). Rechercher tirage intercostal, SpO₂ et pneumopathie."
    },
    rrBradypneaDetail = { measured, low ->
        "La FR mesurée ($measured /min) est inférieure au minimum normal ($low /min). Éliminer un épuisement respiratoire ou une dépression centrale."
    },
    rrNormalDetail = { measured, range ->
        "La FR mesurée ($measured /min) est dans les normes pour l'âge ($range)."
    },

    bpExpectedTitle = "Tension Artérielle selon Âge et Taille",
    bpHypotensionTitle = "Hypotension Pédiatrique — Risque de Choc",
    bpNormalTitle = "Tension Artérielle Normale pour l'Âge",
    bpElevatedTitle = "Tension Artérielle Élevée (≥ 90e percentile)",
    bpStage1Title = "HTA Pédiatrique Stade 1 (≥ 95e percentile)",
    bpStage2Title = "HTA Pédiatrique Stade 2 — Bilan Urgent",
    bpExpectedDetail = { sbp, dbp, hypo ->
        "La TA médiane attendue (50e) est d'environ $sbp/$dbp mmHg. Le seuil d'hypotension PALS est PAS < $hypo mmHg."
    },
    bpHypotensionDetail = { sbp, hypo ->
        "La PAS mesurée ($sbp mmHg) est inférieure au seuil PALS (< $hypo mmHg). Chez l'enfant, l'hypotension est un signe tardif de choc décompensé."
    },
    bpNormalDetail = { sbp, dbp ->
        "La TA mesurée ($sbp/$dbp mmHg) est normotensive (< 90e percentile pour l'âge et la taille)."
    },
    bpElevatedDetail = { sbp, dbp, p90, p95 ->
        "La TA mesurée ($sbp/$dbp mmHg) dépasse le 90e ($p90 mmHg) ou 95e ($p95 mmHg) percentile. Confirmer au repos avec un brassard adapté."
    },

    bsaExpectedTitle = "Surface Corporelle Exacte (Mosteller)",
    bsaLowCautionTitle = "Surface Corporelle Néonatale / Faible Poids",
    bsaDetail = { mosteller, haycock ->
        "La surface corporelle (Mosteller) est de $mosteller m² (vérification Haycock : $haycock m²). Utile pour l'indexation rénale, cardiaque et spécialités."
    },

    bmiNormalTitle = "Statut Pondéral et Croissance Normaux",
    bmiSevereUnderTitle = "Insuffisance Pondérale Sévère (Z < -3)",
    bmiUnderTitle = "Insuffisance Pondérale / Maigreur (Z < -2)",
    bmiOverweightTitle = "Surpoids Pédiatrique",
    bmiObesityTitle = "Obésité Pédiatrique (Z > +2 ET)",
    bmiDetail = { bmi, bmiZ, idealWt ->
        "L'IMC calculé est de $bmi kg/m² (Z-score IMC OMS = $bmiZ). Le poids médian attendu selon l'OMS est de $idealWt kg."
    },

    fluidNormalTitle = "Apports Hydriques de Base (Holliday-Segar)",
    fluidNeonateTitle = "Précaution : Protocole Hydrique Néonatal",
    fluidDetail = { daily, hourly, bolus ->
        "Besoins de base totaux : $daily mL/24h ($hourly mL/h selon la règle 4-2-1). Bolus isotonique (20 mL/kg) = $bolus mL."
    },

    energyTitle = "Besoins Énergétiques et Protéiques Quotidiens",
    energyDetail = { kcal, rate, protein ->
        "Apport énergétique de base estimé à $kcal kcal/jour ($rate kcal/kg/j) avec $protein g/jour de protéines."
    },

    airwayTitle = "Matériel Voies Aériennes & Réanimation (PALS)",
    airwayDetail = { cuffed, depth, defib ->
        "Sonde IOT à ballonnet recommandée : $cuffed mm, repère $depth cm à la lèvre. Choc initial : $defib J (2 J/kg)."
    },

    renalNormalTitle = "Fonction Rénale Estimée Normale (DFG ≥ 90)",
    renalMildTitle = "Diminution Légère du DFG (60–89)",
    renalModerateTitle = "Insuffisance Rénale Modérée (30–59)",
    renalSevereTitle = "Insuffisance Rénale Sévère (< 30) — Adapter Doses !",
    renalUrineOnlyTitle = "Diurèse Minimale Attendue",
    renalUrineDetail = { hourly, daily ->
        "La diurèse physiologique minimale est de $hourly mL/h ($daily mL/24h). Saisissez la créatininémie ci-dessous pour calculer le DFG Schwartz."
    },
    renalEgfrDetail = { egfr, scr ->
        "Le DFG (Schwartz simplifié) est de $egfr mL/min/1,73m² pour une créatininémie de $scr mg/dL."
    },

    tempExpectedTitle = "Normes de Température & SpO₂ selon l'Âge",
    tempHypothermiaTitle = "Alerte Hypothermie (< 36,0 °C)",
    tempFeverTitle = "Épisode Fébrile (≥ 38,0 °C)",
    tempNeonateSepsisTitle = "FIÈVRE < 3 MOIS — ALERTE SEPSIS",
    tempHypoxiaTitle = "Hypoxémie Détectée (SpO₂ < 94%)",
    tempExpectedDetail = "Température centrale normale : 36,5–37,5 °C ; SpO₂ cible ≥ 95%. Saisissez une mesure ci-dessous pour la stratification du risque.",
    tempNeonateSepsisDetail = { t ->
        "Une fièvre à $t °C avant 3 mois expose à un risque élevé d'infection bactérienne sévère. Bilan infectieux complet et antibiothérapie IV indiqués."
    },
    tempFeverDetail = { t ->
        "Température à $t °C confirmant une fièvre (≥ 38,0 °C). Rechercher le foyer, évaluer l'hydratation et ajuster l'antipyrétique au poids."
    },
    tempHypothermiaDetail = { t ->
        "Température à $t °C (hypothermie). Chez le nourrisson, éliminer sepsis grave, hypoglycémie ou refroidissement."
    },
    tempNormalDetail = { t, spo2 ->
        val spo2Txt = if (spo2 != null) " et SpO₂ $spo2%" else ""
        "La température $t °C$spo2Txt est dans les limites physiologiques normales."
    },

    medsTitle = "Formulaire Thérapeutique Pédiatrique",
    medsSubtitle = "Calculé selon poids & âge avec plafonnement de sécurité",
    searchMedsPlaceholder = "Rechercher un médicament ou indication...",
    categoryLabels = mapOf(
        DrugCategory.ALL to "Tous",
        DrugCategory.ANTIPYRETIC to "Fièvre / Douleur",
        DrugCategory.ANTIBIOTIC to "Antibiotiques",
        DrugCategory.RESPIRATORY to "Respiratoire",
        DrugCategory.GASTRO_ALLERGY to "Gastro & Allergie",
        DrugCategory.EMERGENCY to "Urgences"
    ),
    routeLabels = mapOf(
        DrugRoute.PO to "PO (Oral)",
        DrugRoute.IV to "IV",
        DrugRoute.IM to "IM",
        DrugRoute.NEBULIZED to "Nébulisé",
        DrugRoute.BUCCAL_IN to "Buccal / IN"
    ),
    singleDoseLabel = "Dose par prise",
    liquidVolumeLabel = "Volume sirop/sol.",
    dailyTotalLabel = "Total / 24h",
    frequencyLabel = "Fréquence",
    maxCapAppliedBadge = "Dose Max Plafonnée",
    highDoseToggleLabel = "Posologie Forte Dose (OMA / Sévère)",
    contraindicationBadge = "Alerte Âge / Sécurité",
    noMedsFound = "Aucun médicament trouvé",
    enterWeightForMeds = "Saisissez le poids et la date de naissance dans Constantes pour calculer les posologies.",

    recordsTitle = "Dossiers Patients",
    recordsSubtitle = "Stockés hors-ligne sur l'appareil",
    searchRecordsPlaceholder = "Rechercher par nom ou diagnostic...",
    emptyRecordsTitle = "Aucun dossier enregistré",
    emptyRecordsSubtitle = "Calculez les constantes d'un enfant et appuyez sur Enregistrer pour conserver la consultation.",
    loadPatientButton = "Charger",
    deleteRecordButton = "Supprimer",
    deleteConfirmTitle = "Supprimer ce dossier ?",
    deleteConfirmBody = "Cette consultation sera définitivement supprimée du stockage local.",
    cancelLabel = "Annuler",
    confirmDeleteLabel = "Supprimer",
    unnamedPatient = "Patient pédiatrique",
    savedOnLabel = "Enregistré le",

    languageDialogTitle = "Langue de l'application",
    toggleThemeDesc = "Basculer mode sombre / clair",
    clinicalDisclaimer = "Outil d'aide à la décision clinique. Vérifiez toujours les calculs selon les protocoles hospitaliers et l'état du patient."
)
