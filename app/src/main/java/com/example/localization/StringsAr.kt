package com.example.localization

import com.example.domain.model.AgeGroup
import com.example.domain.model.DrugCategory
import com.example.domain.model.DrugRoute
import com.example.domain.model.VitalConstantType

val ArabicStrings = AppStrings(
    appTitle = "بيديانورم",
    appSubtitle = "الثوابت الحيوية وجرعات الأطفال",
    offlineBadge = "يعمل بدون إنترنت",
    navConstants = "الثوابت",
    navMedications = "الأدوية",
    navRecords = "سجل المرضى",

    patientProfileTitle = "القياسات الحيوية للطفل",
    patientNameLabel = "اسم الطفل / رقم الملف",
    patientNamePlaceholder = "مثال: آدم م. (#104)",
    sexLabel = "الجنس",
    sexMale = "ذكر",
    sexFemale = "أنثى",
    weightLabel = "الوزن",
    weightUnit = "كغ",
    heightLabel = "الطول",
    heightUnit = "سم",
    dobLabel = "تاريخ الميلاد",
    selectDobHint = "اضغط لاختيار تاريخ الميلاد",
    quickAgePresetsLabel = "عمر سريع:",
    presetNewborn = "10 أيام",
    preset6Months = "6 أشهر",
    preset2Years = "سنتان",
    preset6Years = "6 سنوات",
    preset12Years = "12 سنة",
    calculatedAgeLabel = "العمر الدقيق",
    ageYearsShort = "س",
    ageMonthsShort = "ش",
    ageDaysShort = "ي",
    missingDataPrompt = "أدخل الوزن والطول وتاريخ الميلاد",
    missingDataDetail = "أكمل إدخال بيانات الطفل أعلاه، ثم اضغط على أي ثابت حيوي للحصول على النتيجة الدقيقة والتشخيص السريري.",
    savePatientRecord = "حفظ في السجل",
    updatePatientRecord = "تحديث السجل",
    clearForm = "طفل جديد",
    recordSavedToast = "تم حفظ ملف الطفل محلياً بنجاح",

    ageGroupLabels = mapOf(
        AgeGroup.NEONATE to "حديث الولادة (0–28 يوم)",
        AgeGroup.INFANT to "رضيع (1–12 شهر)",
        AgeGroup.TODDLER to "طفل صغير (1–2 سنة)",
        AgeGroup.PRESCHOOL to "ما قبل المدرسة (3–5 سنوات)",
        AgeGroup.SCHOOL_AGE to "سن المدرسة (6–11 سنة)",
        AgeGroup.ADOLESCENT to "مراهق (12+ سنة)"
    ),

    selectConstantTitle = "اختر الثابت الحيوي للحساب",
    selectConstantSubtitle = "اضغط على أي ثابت لعرض القيمة المرجعية الدقيقة والتشخيص السريري",
    constantNames = mapOf(
        VitalConstantType.HEART_RATE to "معدل النبض",
        VitalConstantType.RESPIRATORY_RATE to "معدل التنفس",
        VitalConstantType.BLOOD_PRESSURE to "ضغط الدم",
        VitalConstantType.BSA to "مساحة سطح الجسم",
        VitalConstantType.BMI_GROWTH to "كتلة الجسم والنمو",
        VitalConstantType.MAINTENANCE_FLUIDS to "السوائل الوريدية",
        VitalConstantType.ENERGY_NEEDS to "الاحتياجات الحرارية",
        VitalConstantType.AIRWAY_RESUS to "مقاسات الإنعاش",
        VitalConstantType.RENAL_FUNCTION to "الوظيفة الكلوية",
        VitalConstantType.TEMP_SPO2 to "الحرارة والأكسجة"
    ),
    constantShortDesc = mapOf(
        VitalConstantType.HEART_RATE to "معايير PALS",
        VitalConstantType.RESPIRATORY_RATE to "تسرع التنفس WHO",
        VitalConstantType.BLOOD_PRESSURE to "AAP 2017 و PALS",
        VitalConstantType.BSA to "معادلة Mosteller",
        VitalConstantType.BMI_GROWTH to "منحنيات WHO",
        VitalConstantType.MAINTENANCE_FLUIDS to "قاعدة 4-2-1",
        VitalConstantType.ENERGY_NEEDS to "سعرات وبروتين",
        VitalConstantType.AIRWAY_RESUS to "أنبوب الرغامي والصدمة",
        VitalConstantType.RENAL_FUNCTION to "الإدرار و Schwartz",
        VitalConstantType.TEMP_SPO2 to "الحمى ونقص الأكسجة"
    ),
    normalReferenceLabel = "المدى المرجعي حسب العمر",
    formulaLabel = "الأساس السريري والمعادلة",
    clinicalDiagnosisLabel = "التشخيص والتقييم السريري الدقيق",
    recommendationsLabel = "التوصيات السريرية",
    optionalMeasuredValueTitle = "فحص القراءة المقاسة للطفل (اختياري)",
    checkMeasuredLabel = "أدخل القيمة المقاسة لدى المريض",
    measuredHrLabel = "النبض المقاس (نبضة/د)",
    measuredRrLabel = "التنفس المقاس (نفس/د)",
    measuredSbpLabel = "الضغط الانقباضي (mmHg)",
    measuredDbpLabel = "الضغط الانبساطي (mmHg)",
    measuredTempLabel = "درجة الحرارة (°C)",
    measuredSpo2Label = "تشبع الأكسجين (%)",
    serumCreatinineLabel = "كرياتينين المصل (mg/dL)",
    applyCheckButton = "تشخيص",
    clearMeasuredButton = "مسح",

    severityNormal = "طبيعي",
    severityInfo = "مرجع سريري",
    severityCaution = "تنبيه / غير طبيعي",
    severityCritical = "إنذار حرج",

    metricAwakeRange = "أثناء اليقظة",
    metricSleepingRange = "أثناء النوم",
    metricTachycardiaThreshold = "تسرع القلب >",
    metricBradycardiaThreshold = "بطء القلب <",
    metricWhoTachypneaCutoff = "حد تسرع التنفس WHO",
    metricHypotensionCutoff = "حد هبوط الضغط PALS <",
    metricExpectedSbp50 = "الانقباضي المتوقع (50th)",
    metricExpectedDbp50 = "الانبساطي المتوقع (50th)",
    metricHtn95Cutoff = "عتبة ارتفاع الضغط 95th",
    metricExpectedMap = "الضغط الشرياني المتوسط",
    metricHaycockBsa = "سطح الجسم Haycock",
    metricIdealWeight = "الوزن الوسطي WHO",
    metricBmiZScore = "مؤشر Z للكتلة",
    metricWeightZScore = "مؤشر Z للوزن",
    metricHourlyRate = "المعدل الساعي (4-2-1)",
    metricBolus20 = "بلعة الصدمة (20 مل/كغ)",
    metricDeficit5 = "تعويض جفاف 5%",
    metricDeficit10 = "تعويض جفاف 10%",
    metricProteinNeeds = "احتياج البروتين",
    metricKcalPerKg = "معدل السعرات",
    metricUncuffedEtt = "أنبوب بدون بالون",
    metricCuffedEtt = "أنبوب ببالون",
    metricEttDepth = "عمق التثبيت",
    metricDefibInitial = "صدمة أولى (2 J/kg)",
    metricDefibRepeat = "صدمة تالية (4 J/kg)",
    metricResusEpi = "أدرينالين وريدي (1:10,000)",
    metricMinUrineDaily = "الحد الأدنى للإدرار/24س",
    metricSchwartzEgfr = "الترشيح الكلوي Schwartz",
    metricFeverCutoff = "عتبة الحمى",
    metricSpo2Target = "الهدف للأكسجة",

    hrMeasuredNormalTitle = "معدل نبض طبيعي ومتوافق مع العمر",
    hrMeasuredBradyTitle = "بطء قلب (Bradycardia) مكتشف",
    hrMeasuredTachyTitle = "تسرع قلب (Tachycardia) مكتشف",
    hrMeasuredSevereTachyTitle = "تسرع قلب شديد — تقييم عاجل",
    hrExpectedTitle = "القيم المرجعية لمعدل النبض حسب العمر",
    hrExpectedDetail = { group, range ->
        "لفئة $group، يتراوح معدل النبض الطبيعي أثناء اليقظة بين $range. يمكنك إدخال النبض المقاس أدناه لتشخيص التسرع أو البطء بدقة."
    },
    hrBradyDetail = { measured, low ->
        "النبض المقاس ($measured نبضة/د) أقل من الحد الأدنى للعمر ($low نبضة/د). لدى الأطفال، يرتبط بطء القلب غالباً بنقص الأكسجة أو التنبيه المبهمي أو انخفاض الحرارة."
    },
    hrTachyDetail = { measured, high ->
        "النبض المقاس ($measured نبضة/د) يتجاوز الحد الأعلى لليقظة ($high نبضة/د). قيّم وجود حمى (+10 نبضات لكل درجة)، ألم، جفاف، إنتان، أو تسرع فوق بطيني إذا كان مرتفعاً جداً."
    },
    hrNormalMeasuredDetail = { measured, range ->
        "النبض المقاس ($measured نبضة/د) يقع ضمن المدى الفيزيولوجي الطبيعي للعمر ($range)."
    },

    rrExpectedTitle = "القيم المرجعية لمعدل التنفس حسب العمر",
    rrMeasuredNormalTitle = "معدل تنفس طبيعي (Eupnea)",
    rrMeasuredBradypneaTitle = "بطء التنفس — خطر نقص التهوية",
    rrMeasuredTachypneaTitle = "تسرع التنفس حسب معايير WHO",
    rrExpectedDetail = { group, cutoff ->
        "لفئة $group، تُعرّف منظمة الصحة العالمية تسرع التنفس عند ≥ $cutoff نفس/دقيقة. أدخل التنفس المقاس أدناه للفحص الدقيق."
    },
    rrTachypneaDetail = { measured, cutoff ->
        "التنفس المقاس ($measured /د) يبلغ أو يتجاوز عتبة WHO لتسرع التنفس (≥ $cutoff /د). افحص السحب الوربي وتشبع الأكسجين ونفِ التهاب الرئة."
    },
    rrBradypneaDetail = { measured, low ->
        "التنفس المقاس ($measured /د) أقل من الحد الأدنى الطبيعي ($low /د). يجب استبعاد الإجهاد التنفسي الوشيك أو تثبيط الجهاز العصبي المركزي."
    },
    rrNormalDetail = { measured, range ->
        "معدل التنفس المقاس ($measured /د) ضمن المدى الطبيعي للعمر ($range)."
    },

    bpExpectedTitle = "ضغط الدم المرجعي حسب العمر والطول",
    bpHypotensionTitle = "هبوط ضغط الدم — علامة صدمة متأخرة",
    bpNormalTitle = "ضغط دم طبيعي متوافق مع العمر والطول",
    bpElevatedTitle = "ضغط دم مرتفع (≥ المئين 90)",
    bpStage1Title = "ارتفاع ضغط الدم المرحلة 1 (≥ المئين 95)",
    bpStage2Title = "ارتفاع ضغط الدم المرحلة 2 — تقييم عاجل",
    bpExpectedDetail = { sbp, dbp, hypo ->
        "ضغط الدم الوسطي المتوقع (50th) هو ~$sbp/$dbp mmHg. عتبة هبوط الضغط حسب PALS هي أقل من $hypo mmHg انقباضياً."
    },
    bpHypotensionDetail = { sbp, hypo ->
        "الضغط الانقباضي المقاس ($sbp mmHg) أقل من حد PALS لهبوط الضغط (< $hypo mmHg). هبوط الضغط عند الطفل علامة متأخرة للصدمة تستدعي الإنعاش الفوري."
    },
    bpNormalDetail = { sbp, dbp ->
        "ضغط الدم المقاس ($sbp/$dbp mmHg) طبيعي (< المئين 90 للعمر والطول)."
    },
    bpElevatedDetail = { sbp, dbp, p90, p95 ->
        "ضغط الدم المقاس ($sbp/$dbp mmHg) يتجاوز المئين 90 ($p90 mmHg) أو 95 ($p95 mmHg). أعد القياس بسوار مناسب الحجم وفي حالة هدوء."
    },

    bsaExpectedTitle = "مساحة سطح الجسم الدقيقة (Mosteller)",
    bsaLowCautionTitle = "مساحة سطح جسم منخفضة (حديث ولادة)",
    bsaDetail = { mosteller, haycock ->
        "مساحة سطح الجسم حسب Mosteller هي $mosteller m² (التحقق عبر Haycock: $haycock m²). تُستخدم لمعايرة السوائل والوظيفة الكلوية والجرعات المتخصصة."
    },

    bmiNormalTitle = "نمو وحالة تغذوية طبيعية",
    bmiSevereUnderTitle = "نقص وزن شديد / سوء تغذية حاد (Z < -3)",
    bmiUnderTitle = "نقص وزن / هزال متوسط (Z < -2)",
    bmiOverweightTitle = "زيادة وزن فوق المدى الطبيعي",
    bmiObesityTitle = "سمنة لدى الأطفال (Z > +2 SD)",
    bmiDetail = { bmi, bmiZ, idealWt ->
        "مؤشر كتلة الجسم المحسوب $bmi kg/m² (انحراف WHO لكتلة الجسم Z = $bmiZ). الوزن الوسطي المتوقع للعمر والجنس هو $idealWt كغ."
    },

    fluidNormalTitle = "خطة السوائل الوريدية المداومة (Holliday-Segar)",
    fluidNeonateTitle = "تنبيه: بروتوكول سوائل حديثي الولادة",
    fluidDetail = { daily, hourly, bolus ->
        "الاحتياج اليومي المداوم $daily مل/24 ساعة ($hourly مل/ساعة وفق قاعدة 4-2-1). بلعة الإنعاش (20 مل/كغ) تساوي $bolus مل."
    },

    energyTitle = "الاحتياجات اليومية من الطاقة والبروتين",
    energyDetail = { kcal, rate, protein ->
        "الاحتياج الحراري القاعدي المقدر هو $kcal سعرة/يوم ($rate سعرة/كغ/يوم) مع $protein غ/يوم من البروتين."
    },

    airwayTitle = "مقاسات مجرى الهواء والإنعاش (PALS)",
    airwayDetail = { cuffed, depth, defib ->
        "أنبوب الرغامي الموصى به (ببالون) مقاس $cuffed مم بعمق تثبيت $depth سم عند الشفة. طاقة الصدمة الأولى $defib جول (2 J/kg)."
    },

    renalNormalTitle = "وظيفة كلوية مقدرة طبيعية (eGFR ≥ 90)",
    renalMildTitle = "انخفاض طفيف في الترشيح الكلوي (60–89)",
    renalModerateTitle = "قصور كلوي متوسط (30–59) — راجع الجرعات",
    renalSevereTitle = "قصور كلوي شديد (< 30) — تعديل إلزامي للجرعات",
    renalUrineOnlyTitle = "الحد الأدنى المتوقع لإدرار البول",
    renalUrineDetail = { hourly, daily ->
        "الحد الأدنى الفيزيولوجي للإدرار هو $hourly مل/ساعة ($daily مل/24 ساعة). أدخل كرياتينين المصل أدناه لحساب معدل الترشيح Schwartz."
    },
    renalEgfrDetail = { egfr, scr ->
        "معدل الترشيح الكلوي (Bedside Schwartz) هو $egfr mL/min/1.73m² عند كرياتينين $scr mg/dL."
    },

    tempExpectedTitle = "معايير الحرارة وتشبع الأكسجين حسب العمر",
    tempHypothermiaTitle = "إنذار انخفاض الحرارة (< 36.0 °C)",
    tempFeverTitle = "حمى مكتشفة (≥ 38.0 °C)",
    tempNeonateSepsisTitle = "حمى لدى رضيع < 3 أشهر — علامة خطر إنتان",
    tempHypoxiaTitle = "نقص أكسجة الدم (SpO₂ < 94%)",
    tempExpectedDetail = "الحرارة المركزية الطبيعية 36.5–37.5 °C وتشبع الأكسجين المستهدف ≥ 95%. أدخل القراءة المقاسة أدناه للتقييم.",
    tempNeonateSepsisDetail = { t ->
        "حرارة $t °C لدى رضيع عمره أقل من 3 أشهر تمثل خطراً عالياً لعدوى بكتيرية خطيرة. يلزم تقييم إنتان شامل ومضادات حيوية وريدية."
    },
    tempFeverDetail = { t ->
        "درجة الحرارة $t °C تشير إلى حمى (≥ 38.0 °C). ابحث عن البؤرة الإنتانية وقيّم التروية وجرعة خافض الحرارة حسب الوزن."
    },
    tempHypothermiaDetail = { t ->
        "درجة الحرارة $t °C تشير إلى انخفاض حرارة الجسم. عند حديثي الولادة قد يكون ذلك علامة لإنتان شديد أو هبوط سكر الدم."
    },
    tempNormalDetail = { t, spo2 ->
        val spo2Txt = if (spo2 != null) " وتشبع الأكسجين $spo2%" else ""
        "درجة الحرارة $t °C$spo2Txt ضمن الحدود الفيزيولوجية الطبيعية."
    },

    medsTitle = "دليل الجرعات الدوائية للأطفال",
    medsSubtitle = "محسوبة تلقائياً حسب الوزن والعمر مع حدود الأمان القصوى",
    searchMedsPlaceholder = "ابحث عن دواء أو استطباب...",
    categoryLabels = mapOf(
        DrugCategory.ALL to "الكل",
        DrugCategory.ANTIPYRETIC to "الحمى والألم",
        DrugCategory.ANTIBIOTIC to "المضادات الحيوية",
        DrugCategory.RESPIRATORY to "التنفسية",
        DrugCategory.GASTRO_ALLERGY to "الهضمية والحساسية",
        DrugCategory.EMERGENCY to "الطوارئ"
    ),
    routeLabels = mapOf(
        DrugRoute.PO to "فموي (PO)",
        DrugRoute.IV to "وريدي (IV)",
        DrugRoute.IM to "عضلي (IM)",
        DrugRoute.NEBULIZED to "إرذاذ (Neb)",
        DrugRoute.BUCCAL_IN to "شدقي / أنفي"
    ),
    singleDoseLabel = "الجرعة الواحدة",
    liquidVolumeLabel = "الكمية بالسائل",
    dailyTotalLabel = "الإجمالي / 24س",
    frequencyLabel = "التكرار",
    maxCapAppliedBadge = "تطبيق الحد الأقصى",
    highDoseToggleLabel = "جرعة عالية (التهاب الأذن / شديد)",
    contraindicationBadge = "تنبيه عمري / أمان",
    noMedsFound = "لم يتم العثور على أدوية مطابقة",
    enterWeightForMeds = "أدخل وزن الطفل وتاريخ ميلاده في شاشة الثوابت لحساب الجرعات بدقة.",

    recordsTitle = "سجل المرضى المحفوظ",
    recordsSubtitle = "محفوظ محلياً بدون إنترنت",
    searchRecordsPlaceholder = "ابحث بالاسم أو التشخيص...",
    emptyRecordsTitle = "لا توجد ملفات محفوظة بعد",
    emptyRecordsSubtitle = "احسب ثوابت الطفل ثم اضغط على حفظ في السجل لتخزين الاستشارة على الجهاز.",
    loadPatientButton = "فتح الملف",
    deleteRecordButton = "حذف",
    deleteConfirmTitle = "حذف ملف المريض؟",
    deleteConfirmBody = "سيتم حذف سجل هذه الاستشارة نهائياً من قاعدة البيانات المحلية.",
    cancelLabel = "إلغاء",
    confirmDeleteLabel = "حذف",
    unnamedPatient = "طفل مسجل",
    savedOnLabel = "حُفظ في",

    languageDialogTitle = "لغة التطبيق",
    toggleThemeDesc = "تبديل الوضع الليلي / النهاري",
    clinicalDisclaimer = "أداة مساعدة للقرار السريري. تحقق دائماً من الجرعات والبروتوكولات المعتمدة والحالة السريرية للمريض."
)
