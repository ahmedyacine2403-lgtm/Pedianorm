package com.example.localization

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val shortCode: String,
    val isRtl: Boolean
) {
    ARABIC(code = "ar", nativeLabel = "العربية", shortCode = "AR", isRtl = true),
    FRENCH(code = "fr", nativeLabel = "Français", shortCode = "FR", isRtl = false),
    ENGLISH(code = "en", nativeLabel = "English", shortCode = "EN", isRtl = false);

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ARABIC
    }
}
