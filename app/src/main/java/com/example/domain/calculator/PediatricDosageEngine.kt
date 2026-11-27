package com.example.domain.calculator

import com.example.domain.model.DrugCategory
import com.example.domain.model.DrugDosingCalculation
import com.example.domain.model.DrugRoute
import com.example.domain.model.PediatricAge
import com.example.localization.AppLanguage
import java.util.Locale
import kotlin.math.roundToInt

object PediatricDosageEngine {

    private data class DrugSpec(
        val id: String,
        val nameEn: String,
        val nameFr: String,
        val nameAr: String,
        val category: DrugCategory,
        val route: DrugRoute,
        val indicationEn: String,
        val indicationFr: String,
        val indicationAr: String,
        val mgPerKgPerDose: Double,
        val highDoseMgPerKgPerDose: Double? = null,
        val dosesPerDay: Int,
        val maxSingleMg: Double,
        val maxDailyMg: Double,
        val concentrationMgPerMl: Double? = null, // e.g., 120mg/5mL = 24.0 mg/mL
        val concentrationLabel: String? = null,
        val minSingleMg: Double? = null,
        val minAgeDaysWarning: Int? = null,
        val warningEn: String? = null,
        val warningFr: String? = null,
        val warningAr: String? = null,
        val noteEn: String,
        val noteFr: String,
        val noteAr: String,
        val isSingleStatDose: Boolean = false
    )

    private val formulary = listOf(
        DrugSpec(
            id = "paracetamol",
            nameEn = "Paracetamol (Acetaminophen)",
            nameFr = "Paracétamol",
            nameAr = "باراسيتامول (Paracetamol)",
            category = DrugCategory.ANTIPYRETIC,
            route = DrugRoute.PO,
            indicationEn = "Fever & mild-to-moderate pain",
            indicationFr = "Fièvre et douleur légère à modérée",
            indicationAr = "الحمى والألم الخفيف إلى المتوسط",
            mgPerKgPerDose = 15.0,
            dosesPerDay = 4,
            maxSingleMg = 1000.0,
            maxDailyMg = 4000.0,
            concentrationMgPerMl = 24.0, // 120 mg / 5 mL
            concentrationLabel = "120 mg / 5 mL",
            minAgeDaysWarning = 28,
            warningEn = "Neonates (<28d): reduce to 10–12 mg/kg q8h (max 40 mg/kg/day).",
            warningFr = "Nouveau-né (<28j) : réduire à 10–12 mg/kg /8h (max 40 mg/kg/j).",
            warningAr = "حديثو الولادة (<28 يوم): خفض الجرعة إلى 10–12 ملغ/كغ كل 8 ساعات.",
            noteEn = "Every 6 hours (max 4 doses/24h). Also available as 150 mg/5 mL or IV 10 mg/mL.",
            noteFr = "Toutes les 6 heures (max 4 prises/24h). Existe en 150 mg/5 mL ou IV 10 mg/mL.",
            noteAr = "كل 6 ساعات (بحد أقصى 4 جرعات يومياً). متوفر أيضاً بتركيز 150 ملغ/5 مل أو وريدي."
        ),
        DrugSpec(
            id = "ibuprofen",
            nameEn = "Ibuprofen",
            nameFr = "Ibuprofène",
            nameAr = "إيبوبروفين (Ibuprofen)",
            category = DrugCategory.ANTIPYRETIC,
            route = DrugRoute.PO,
            indicationEn = "Fever, inflammation & acute pain",
            indicationFr = "Fièvre, inflammation et douleur aiguë",
            indicationAr = "الحمى والالتهاب والألم الحاد",
            mgPerKgPerDose = 10.0,
            dosesPerDay = 3,
            maxSingleMg = 600.0,
            maxDailyMg = 2400.0,
            concentrationMgPerMl = 20.0, // 100 mg / 5 mL
            concentrationLabel = "100 mg / 5 mL",
            minAgeDaysWarning = 90,
            warningEn = "CONTRAINDICATED < 3 months (< 5 kg), dehydration, varicella, or renal impairment!",
            warningFr = "CONTRE-INDIQUÉ < 3 mois (< 5 kg), déshydratation, varicelle ou insuffisance rénale !",
            warningAr = "ممنوع لمن هم دون 3 أشهر (< 5 كغ) أو في حالات الجفاف وجدري الماء أو القصور الكلوي!",
            noteEn = "Every 6–8 hours with food. Do not combine routinely with NSAIDs.",
            noteFr = "Toutes les 6–8 heures au repas. Éviter en cas d'hypovolémie.",
            noteAr = "كل 6–8 ساعات بعد الأكل. يُتجنب عند نقص التروية أو الجفاف."
        ),
        DrugSpec(
            id = "amoxicillin",
            nameEn = "Amoxicillin",
            nameFr = "Amoxicilline",
            nameAr = "أموكسيسيلين (Amoxicillin)",
            category = DrugCategory.ANTIBIOTIC,
            route = DrugRoute.PO,
            indicationEn = "AOM, strep pharyngitis, community pneumonia",
            indicationFr = "OMA, angine streptococcique, pneumonie",
            indicationAr = "التهاب الأذن الوسطى، التهاب البلعوم، ذات الرئة",
            mgPerKgPerDose = 25.0,
            highDoseMgPerKgPerDose = 45.0,
            dosesPerDay = 2,
            maxSingleMg = 1500.0,
            maxDailyMg = 3000.0,
            concentrationMgPerMl = 50.0, // 250 mg / 5 mL
            concentrationLabel = "250 mg / 5 mL",
            noteEn = "Standard 50 mg/kg/d div q12h; High-dose 90 mg/kg/d div q12h for AOM/pneumonia.",
            noteFr = "Standard 50 mg/kg/j en 2 prises ; Forte dose 90 mg/kg/j en 2 prises (OMA/pneumonie).",
            noteAr = "الجرعة القياسية 50 ملغ/كغ/يوم مقسمة مرتين؛ العالية 90 ملغ/كغ/يوم لالتهاب الأذن وذات الرئة."
        ),
        DrugSpec(
            id = "amox_clav",
            nameEn = "Amoxicillin-Clavulanate (8:1 / 7:1)",
            nameFr = "Amoxicilline-Acide Clavulanique",
            nameAr = "أموكسيسيلين + كلافولانيك (Augmentin)",
            category = DrugCategory.ANTIBIOTIC,
            route = DrugRoute.PO,
            indicationEn = "Resistant AOM, sinusitis, UTI, bite wounds",
            indicationFr = "OMA résistante, sinusite, infection urinaire",
            indicationAr = "التهاب الأذن المقاوم، التهاب الجيوب، التهاب المسالك البولية",
            mgPerKgPerDose = 22.5,
            highDoseMgPerKgPerDose = 45.0,
            dosesPerDay = 2,
            maxSingleMg = 1000.0,
            maxDailyMg = 2000.0,
            concentrationMgPerMl = 80.0, // 400 mg / 5 mL
            concentrationLabel = "400/57 mg / 5 mL",
            noteEn = "Calculated on Amoxicillin component (45–90 mg/kg/day). Take at start of meals.",
            noteFr = "Calculé sur l'amoxicilline (45–90 mg/kg/j). Prendre au début du repas.",
            noteAr = "تُحسب بناءً على مكون الأموكسيسيلين. يُعطى في بداية الوجبة لتقليل اضطراب المعدة."
        ),
        DrugSpec(
            id = "azithromycin",
            nameEn = "Azithromycin",
            nameFr = "Azithromycine",
            nameAr = "أزيثرومايسين (Azithromycin)",
            category = DrugCategory.ANTIBIOTIC,
            route = DrugRoute.PO,
            indicationEn = "Atypical pneumonia, pertussis, chlamydia",
            indicationFr = "Pneumopathie atypique, coqueluche",
            indicationAr = "ذات الرئة اللانمطية، السعال الديكي",
            mgPerKgPerDose = 10.0,
            dosesPerDay = 1,
            maxSingleMg = 500.0,
            maxDailyMg = 500.0,
            concentrationMgPerMl = 40.0, // 200 mg / 5 mL
            concentrationLabel = "200 mg / 5 mL",
            noteEn = "10 mg/kg once daily on Day 1 (or 3-day regimen), then 5 mg/kg Days 2–5.",
            noteFr = "10 mg/kg/j en 1 prise à J1 (ou protocole 3j), puis 5 mg/kg de J2 à J5.",
            noteAr = "10 ملغ/كغ مرة واحدة يومياً (بروتوكول 3 أيام، أو 5 ملغ/كغ من اليوم 2 إلى 5)."
        ),
        DrugSpec(
            id = "cefixime",
            nameEn = "Cefixime",
            nameFr = "Céfixime",
            nameAr = "سيفيكسيم (Cefixime)",
            category = DrugCategory.ANTIBIOTIC,
            route = DrugRoute.PO,
            indicationEn = "Febrile UTI / pyelonephritis oral step-down",
            indicationFr = "Pyélonéphrite / infection urinaire fébrile",
            indicationAr = "التهاب الحويضة والكلية / التهاب المسالك البولية",
            mgPerKgPerDose = 4.0,
            dosesPerDay = 2,
            maxSingleMg = 200.0,
            maxDailyMg = 400.0,
            concentrationMgPerMl = 20.0, // 100 mg / 5 mL
            concentrationLabel = "100 mg / 5 mL",
            minAgeDaysWarning = 180,
            warningEn = "Safety not established under 6 months; use parenteral cephalosporin in young infants.",
            warningFr = "Prudence < 6 mois ; privilégier céphalosporine IV chez le jeune nourrisson.",
            warningAr = "الحذر دون 6 أشهر؛ يُفضل السيفالوسبورين الوريدي للرضع الصغار.",
            noteEn = "Total 8 mg/kg/day divided q12h (or once daily).",
            noteFr = "Total 8 mg/kg/j en 2 prises (ou 1 prise unique).",
            noteAr = "الإجمالي 8 ملغ/كغ/يوم مقسمة كل 12 ساعة أو جرعة واحدة."
        ),
        DrugSpec(
            id = "ceftriaxone",
            nameEn = "Ceftriaxone",
            nameFr = "Ceftriaxone",
            nameAr = "سيفترياكسون (Ceftriaxone)",
            category = DrugCategory.ANTIBIOTIC,
            route = DrugRoute.IV,
            indicationEn = "Sepsis, meningitis (high dose), severe pneumonia",
            indicationFr = "Sepsis, méningite (forte dose), pneumonie sévère",
            indicationAr = "الإنتان، التهاب السحايا، ذات الرئة الشديدة",
            mgPerKgPerDose = 50.0,
            highDoseMgPerKgPerDose = 100.0,
            dosesPerDay = 1,
            maxSingleMg = 2000.0,
            maxDailyMg = 4000.0,
            minAgeDaysWarning = 28,
            warningEn = "AVOID IN NEONATES (<28d): risk of kernicterus & fatal Ca-ceftriaxone precipitation! Use Cefotaxime.",
            warningFr = "CONTRE-INDIQUÉ chez le nouveau-né (<28j) : ictère nucléaire & précipitation Ca²⁺ ! Utiliser Céfotaxime.",
            warningAr = "ممنوع لدى حديثي الولادة (<28 يوم): خطر اليرقان النووي وترسب الكالسيوم! استبدله بـ Cefotaxime.",
            noteEn = "Standard 50–75 mg/kg IV/IM q24h; Meningitis 100 mg/kg/day (div q12h or q24h).",
            noteFr = "Standard 50–75 mg/kg/24h IV/IM ; Méningite 100 mg/kg/j.",
            noteAr = "الجرعة القياسية 50–75 ملغ/كغ/يوم وريدياً/عضلياً؛ التهاب السحايا 100 ملغ/كغ/يوم."
        ),
        DrugSpec(
            id = "cefotaxime",
            nameEn = "Cefotaxime",
            nameFr = "Céfotaxime",
            nameAr = "سيفوتاكسيم (Cefotaxime)",
            category = DrugCategory.ANTIBIOTIC,
            route = DrugRoute.IV,
            indicationEn = "Neonatal sepsis, meningitis, severe infection",
            indicationFr = "Sepsis néonatal, méningite, infection sévère",
            indicationAr = "إنتان حديثي الولادة، التهاب السحايا",
            mgPerKgPerDose = 50.0,
            dosesPerDay = 3,
            maxSingleMg = 2000.0,
            maxDailyMg = 12000.0,
            noteEn = "Preferred 3rd-gen cephalosporin in neonates (<7d: 50 mg/kg q12h; ≥7d: 50 mg/kg q8h; meningitis: q6h).",
            noteFr = "C3G de choix chez le nouveau-né (<7j : 50 mg/kg/12h ; ≥7j : /8h ; méningite : /6h).",
            noteAr = "السيفالوسبورين المفضل لحديثي الولادة (<7 أيام: كل 12س؛ ≥7 أيام: كل 8س)."
        ),
        DrugSpec(
            id = "gentamicin",
            nameEn = "Gentamicin",
            nameFr = "Gentamicine",
            nameAr = "جنتاميسين (Gentamicin)",
            category = DrugCategory.ANTIBIOTIC,
            route = DrugRoute.IV,
            indicationEn = "Gram-negative sepsis, neonatal sepsis (+Ampicillin)",
            indicationFr = "Sepsis à BGN, sepsis néonatal (+Ampicilline)",
            indicationAr = "إنتان سلبيات الغرام وإنتان حديثي الولادة",
            mgPerKgPerDose = 6.0,
            dosesPerDay = 1,
            maxSingleMg = 360.0,
            maxDailyMg = 360.0,
            noteEn = "Extended-interval once daily (5–7.5 mg/kg q24h; neonates <7d: 4–5 mg/kg q24–48h). Monitor renal function.",
            noteFr = "Dose unique journalière (5–7,5 mg/kg/24h ; nouveau-né <7j : 4–5 mg/kg/24–48h).",
            noteAr = "جرعة واحدة يومياً (5–7.5 ملغ/كغ؛ حديثو الولادة <7 أيام كل 24–48 ساعة). راقب الكلى."
        ),
        DrugSpec(
            id = "salbutamol",
            nameEn = "Salbutamol (Albuterol) Nebulized",
            nameFr = "Salbutamol (Nébulisation)",
            nameAr = "سالبوتامول إرذاذ (Salbutamol)",
            category = DrugCategory.RESPIRATORY,
            route = DrugRoute.NEBULIZED,
            indicationEn = "Acute asthma exacerbation & bronchospasm",
            indicationFr = "Crise d'asthme aiguë et bronchospasme",
            indicationAr = "نوبة الربو الحادة وتشنج القصبات",
            mgPerKgPerDose = 0.15,
            dosesPerDay = 6,
            maxSingleMg = 5.0,
            maxDailyMg = 30.0,
            minSingleMg = 2.5,
            concentrationMgPerMl = 5.0, // 5 mg / 1 mL respirator solution
            concentrationLabel = "5 mg / mL",
            noteEn = "0.15 mg/kg (min 2.5 mg, max 5 mg) diluted in 0.9% NaCl to 3–4 mL total, q20min ×3 initially.",
            noteFr = "0,15 mg/kg (min 2,5 mg, max 5 mg) dilué dans NaCl 0,9% (vol. total 4 mL), /20min ×3.",
            noteAr = "0.15 ملغ/كغ (الحد الأدنى 2.5 ملغ والأقصى 5 ملغ) ممدد بمحلول ملحي حتى 4 مل، كل 20 دقيقة ×3."
        ),
        DrugSpec(
            id = "prednisolone",
            nameEn = "Prednisolone / Methylprednisolone",
            nameFr = "Prednisolone",
            nameAr = "بريدنيزولون (Prednisolone)",
            category = DrugCategory.RESPIRATORY,
            route = DrugRoute.PO,
            indicationEn = "Moderate-severe acute asthma exacerbation",
            indicationFr = "Crise d'asthme modérée à sévère",
            indicationAr = "نوبة الربو المتوسطة والشديدة",
            mgPerKgPerDose = 1.5,
            dosesPerDay = 1,
            maxSingleMg = 60.0,
            maxDailyMg = 60.0,
            concentrationMgPerMl = 3.0, // 15 mg / 5 mL
            concentrationLabel = "15 mg / 5 mL",
            noteEn = "1–2 mg/kg once daily (max 60 mg/day) for 3–5 days.",
            noteFr = "1–2 mg/kg en 1 prise matinale (max 60 mg/j) pendant 3 à 5 jours.",
            noteAr = "1–2 ملغ/كغ مرة واحدة صباحاً (الحد الأقصى 60 ملغ/يوم) لمدة 3–5 أيام."
        ),
        DrugSpec(
            id = "dexamethasone",
            nameEn = "Dexamethasone (Croup)",
            nameFr = "Dexaméthasone (Laryngite)",
            nameAr = "ديكساميثازون - الخانوق (Croup)",
            category = DrugCategory.RESPIRATORY,
            route = DrugRoute.PO,
            indicationEn = "Acute viral croup (laryngotracheobronchitis)",
            indicationFr = "Laryngite aiguë sous-glottique (Croup)",
            indicationAr = "التهاب الحنجرة والخانوق الحاد",
            mgPerKgPerDose = 0.6,
            dosesPerDay = 1,
            maxSingleMg = 16.0,
            maxDailyMg = 16.0,
            concentrationMgPerMl = 1.0, // 1 mg/mL or 4 mg/mL IV used PO
            concentrationLabel = "1 mg / mL",
            isSingleStatDose = true,
            noteEn = "0.6 mg/kg single dose PO/IM/IV (max 16 mg). Onset ~1–2 hours.",
            noteFr = "0,6 mg/kg dose unique PO/IM/IV (max 16 mg).",
            noteAr = "0.6 ملغ/كغ جرعة وحيدة فموية أو عضلية أو وريدية (الحد الأقصى 16 ملغ)."
        ),
        DrugSpec(
            id = "ondansetron",
            nameEn = "Ondansetron",
            nameFr = "Ondansétron",
            nameAr = "أوندانسيترون (Ondansetron)",
            category = DrugCategory.GASTRO_ALLERGY,
            route = DrugRoute.PO,
            indicationEn = "Acute gastroenteritis vomiting (facilitate ORT)",
            indicationFr = "Vomissements sur gastro-entérite aiguë",
            indicationAr = "القيء في التهاب المعدة والأمعاء الحاد",
            mgPerKgPerDose = 0.15,
            dosesPerDay = 3,
            maxSingleMg = 8.0,
            maxDailyMg = 16.0,
            concentrationMgPerMl = 0.8, // 4 mg / 5 mL
            concentrationLabel = "4 mg / 5 mL",
            minAgeDaysWarning = 180,
            warningEn = "Caution < 6 months or prolonged QTc interval.",
            warningFr = "Prudence < 6 mois ou allongement du QT.",
            warningAr = "الحذر دون 6 أشهر أو عند تطاول فترة QT.",
            noteEn = "0.15 mg/kg PO/IV (often single dose before oral rehydration).",
            noteFr = "0,15 mg/kg PO/IV (souvent dose unique avant réhydratation orale).",
            noteAr = "0.15 ملغ/كغ فموياً أو وريدياً قبل بدء الإماهة الفموية."
        ),
        DrugSpec(
            id = "ors",
            nameEn = "Oral Rehydration Solution (ORS) — Plan B",
            nameFr = "Soluté de Réhydratation Orale (SRO)",
            nameAr = "محلول الإماهة الفموية (ORS) - الخطة ب",
            category = DrugCategory.GASTRO_ALLERGY,
            route = DrugRoute.PO,
            indicationEn = "Some / moderate dehydration (4-hour protocol)",
            indicationFr = "Déshydratation modérée (protocole sur 4h)",
            indicationAr = "الجفاف الخفيف إلى المتوسط (خلال 4 ساعات)",
            mgPerKgPerDose = 75.0, // treated as mL directly below
            dosesPerDay = 1,
            maxSingleMg = 3000.0,
            maxDailyMg = 3000.0,
            isSingleStatDose = true,
            noteEn = "Give 75 mL/kg slowly over 4 hours (small frequent sips/spoonfuls). Reassess at 4h.",
            noteFr = "Administrer 75 mL/kg sur 4 heures par petites gorgées fréquentes. Réévaluer à H4.",
            noteAr = "إعطاء 75 مل/كغ ببطء خلال 4 ساعات بجرعات صغيرة متكررة، ثم إعادة التقييم."
        ),
        DrugSpec(
            id = "epinephrine_im",
            nameEn = "Epinephrine 1:1000 (1 mg/mL) — Anaphylaxis",
            nameFr = "Adrénaline 1:1000 (1 mg/mL) — Anaphylaxie",
            nameAr = "أدرينالين 1:1000 — الصدمة التحسسية",
            category = DrugCategory.EMERGENCY,
            route = DrugRoute.IM,
            indicationEn = "Anaphylaxis (first-line IM mid-anterolateral thigh)",
            indicationFr = "Anaphylaxie (1re intention IM face antéro-externe cuisse)",
            indicationAr = "التأق الحاد (الحقن العضلي في الفخذ الأمامي الجانبي)",
            mgPerKgPerDose = 0.01,
            dosesPerDay = 1,
            maxSingleMg = 0.5,
            maxDailyMg = 1.5,
            concentrationMgPerMl = 1.0, // 1 mg / mL
            concentrationLabel = "1 mg / mL (1:1000)",
            isSingleStatDose = true,
            noteEn = "0.01 mg/kg (= 0.01 mL/kg of 1:1000) IM. May repeat q5–15min if persistent.",
            noteFr = "0,01 mg/kg (= 0,01 mL/kg de 1:1000) IM. Répéter /5–15 min si besoin.",
            noteAr = "0.01 ملغ/كغ (= 0.01 مل/كغ) حقن عضلي فوراً. يمكن التكرار كل 5–15 دقيقة."
        ),
        DrugSpec(
            id = "midazolam",
            nameEn = "Midazolam — Status Epilepticus",
            nameFr = "Midazolam — État de Mal Épileptique",
            nameAr = "ميدازولام — الصرع الحاد (Status Epilepticus)",
            category = DrugCategory.EMERGENCY,
            route = DrugRoute.BUCCAL_IN,
            indicationEn = "Active seizure > 5 minutes (no IV access)",
            indicationFr = "Crise convulsive > 5 min (sans voie veineuse)",
            indicationAr = "نوبة تشنج مستمرة > 5 دقائق (بدون وريد)",
            mgPerKgPerDose = 0.2,
            dosesPerDay = 1,
            maxSingleMg = 10.0,
            maxDailyMg = 10.0,
            concentrationMgPerMl = 5.0, // 5 mg / mL
            concentrationLabel = "5 mg / mL",
            isSingleStatDose = true,
            noteEn = "0.2 mg/kg buccal/intranasal (max 10 mg) or 0.1 mg/kg IV (max 5 mg).",
            noteFr = "0,2 mg/kg buccal/intranasal (max 10 mg) ou 0,1 mg/kg IV (max 5 mg).",
            noteAr = "0.2 ملغ/كغ شدقي أو أنفي (الحد الأقصى 10 ملغ) أو 0.1 ملغ/كغ وريدياً."
        )
    )

    fun calculateAll(
        weightKg: Double,
        age: PediatricAge,
        highDoseMode: Boolean,
        language: AppLanguage
    ): List<DrugDosingCalculation> {
        return formulary.map { spec ->
            val name = when (language) {
                AppLanguage.ARABIC -> spec.nameAr
                AppLanguage.FRENCH -> spec.nameFr
                AppLanguage.ENGLISH -> spec.nameEn
            }
            val indication = when (language) {
                AppLanguage.ARABIC -> spec.indicationAr
                AppLanguage.FRENCH -> spec.indicationFr
                AppLanguage.ENGLISH -> spec.indicationEn
            }
            val note = when (language) {
                AppLanguage.ARABIC -> spec.noteAr
                AppLanguage.FRENCH -> spec.noteFr
                AppLanguage.ENGLISH -> spec.noteEn
            }
            val warning = when (language) {
                AppLanguage.ARABIC -> spec.warningAr
                AppLanguage.FRENCH -> spec.warningFr
                AppLanguage.ENGLISH -> spec.warningEn
            }

            val isAgeAlert = spec.minAgeDaysWarning != null && age.totalDays < spec.minAgeDaysWarning

            // Special handling for ORS volume (75 mL/kg)
            if (spec.id == "ors") {
                val rawMl = (weightKg * 75.0).coerceAtMost(spec.maxSingleMg)
                val mlInt = rawMl.roundToInt()
                return@map DrugDosingCalculation(
                    drugId = spec.id,
                    name = name,
                    category = spec.category,
                    route = spec.route,
                    indication = indication,
                    dosePerKgLabel = "75 mL/kg",
                    singleDoseMg = null,
                    singleDoseFormatted = "$mlInt mL",
                    liquidVolumeMl = "${(mlInt / 4.0).roundToInt()} mL/h × 4h",
                    dailyDoseFormatted = "$mlInt mL / 4h",
                    frequencyLabel = "Over 4h",
                    isMaxCapApplied = weightKg * 75.0 > spec.maxSingleMg,
                    isContraindicatedOrCaution = false,
                    safetyWarning = null,
                    clinicalNote = note
                )
            }

            val rate = if (highDoseMode && spec.highDoseMgPerKgPerDose != null) {
                spec.highDoseMgPerKgPerDose
            } else {
                spec.mgPerKgPerDose
            }

            val rawSingle = weightKg * rate
            val afterMin = spec.minSingleMg?.let { maxOf(rawSingle, it) } ?: rawSingle
            val cappedSingle = afterMin.coerceAtMost(spec.maxSingleMg)
            val dailyRaw = cappedSingle * spec.dosesPerDay
            val cappedDaily = dailyRaw.coerceAtMost(spec.maxDailyMg)
            val isCapped = rawSingle > spec.maxSingleMg || dailyRaw > spec.maxDailyMg

            val singleStr = formatDoseMg(cappedSingle)
            val dailyStr = if (spec.isSingleStatDose) {
                singleStr
            } else {
                formatDoseMg(cappedDaily)
            }

            val volumeMl = spec.concentrationMgPerMl?.let { conc ->
                val ml = cappedSingle / conc
                val mlFmt = if (ml < 1.0) String.format(Locale.US, "%.2f", ml)
                else String.format(Locale.US, "%.1f", ml)
                "$mlFmt mL (${spec.concentrationLabel})"
            }

            val freq = if (spec.isSingleStatDose) {
                when (language) {
                    AppLanguage.ARABIC -> "جرعة فورية / مفردة"
                    AppLanguage.FRENCH -> "Dose unique"
                    AppLanguage.ENGLISH -> "Single / STAT"
                }
            } else {
                val hours = 24 / spec.dosesPerDay
                when (language) {
                    AppLanguage.ARABIC -> "كل $hours ساعة (${spec.dosesPerDay}×/يوم)"
                    AppLanguage.FRENCH -> "Toutes les ${hours}h (${spec.dosesPerDay}×/j)"
                    AppLanguage.ENGLISH -> "Every ${hours}h (${spec.dosesPerDay}×/day)"
                }
            }

            val rateLabel = if (rate < 1.0) String.format(Locale.US, "%.2f mg/kg", rate)
            else String.format(Locale.US, "%.1f mg/kg", rate)

            DrugDosingCalculation(
                drugId = spec.id,
                name = name,
                category = spec.category,
                route = spec.route,
                indication = indication,
                dosePerKgLabel = rateLabel,
                singleDoseMg = cappedSingle,
                singleDoseFormatted = singleStr,
                liquidVolumeMl = volumeMl,
                dailyDoseFormatted = dailyStr,
                frequencyLabel = freq,
                isMaxCapApplied = isCapped,
                isContraindicatedOrCaution = isAgeAlert,
                safetyWarning = if (isAgeAlert) warning else null,
                clinicalNote = note
            )
        }
    }

    private fun formatDoseMg(mg: Double): String {
        return when {
            mg < 1.0 -> String.format(Locale.US, "%.2f mg", mg)
            mg < 10.0 -> String.format(Locale.US, "%.1f mg", mg)
            else -> "${mg.roundToInt()} mg"
        }
    }
}
