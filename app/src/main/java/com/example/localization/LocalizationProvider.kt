package com.example.localization

fun stringsFor(language: AppLanguage): AppStrings = when (language) {
    AppLanguage.ARABIC -> ArabicStrings
    AppLanguage.FRENCH -> FrenchStrings
    AppLanguage.ENGLISH -> EnglishStrings
}
