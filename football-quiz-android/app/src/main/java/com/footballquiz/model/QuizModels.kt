package com.footballquiz.model

enum class AppLanguage(val code: String) {
    AR("ar"),
    FR("fr"),
    EN("en")
}

enum class Difficulty(val basePoints: Int) {
    EASY(100),
    MEDIUM(150),
    HARD(220)
}

enum class QuizMode {
    TRIVIA,
    MATCH,
    DAILY
}

enum class AppRoute {
    LANGUAGE,
    HOME,
    DAILY,
    QUIZ,
    LEADERBOARD,
    SETTINGS
}

data class LocalizedText(
    val ar: String,
    val fr: String,
    val en: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.AR -> ar
        AppLanguage.FR -> fr
        AppLanguage.EN -> en
    }
}

data class LocalizedOptions(
    val ar: List<String>,
    val fr: List<String>,
    val en: List<String>
) {
    fun get(language: AppLanguage): List<String> = when (language) {
        AppLanguage.AR -> ar
        AppLanguage.FR -> fr
        AppLanguage.EN -> en
    }
}

data class MatchMeta(
    val competition: LocalizedText,
    val date: String,
    val stage: LocalizedText,
    val homeTeam: LocalizedText,
    val awayTeam: LocalizedText,
    val scoreReveal: String
)

data class QuizQuestion(
    val id: String,
    val mode: QuizMode,
    val difficulty: Difficulty,
    val category: LocalizedText,
    val question: LocalizedText,
    val options: LocalizedOptions,
    val correctIndex: Int,
    val explanation: LocalizedText,
    val matchMeta: MatchMeta? = null
)
