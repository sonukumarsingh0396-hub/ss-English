package com.example.sseng

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Vocabulary : Screen("vocabulary")
    object Quiz : Screen("quiz")
    object VocabularyQuiz : Screen("vocabulary_quiz")
    object Tenses : Screen("tenses")
    object Verbs : Screen("verbs")
    object Sentences : Screen("sentences")
    object Modals : Screen("modals")
    object Grammar : Screen("grammar")
    object PartsOfSpeech : Screen("parts_of_speech")
    object Voice : Screen("voice")
    object ReportedSpeech : Screen("reported_speech")
    object Determiners : Screen("determiners")
    object Favorites : Screen("favorites")
    object Settings : Screen("settings")
    object Result : Screen("result/{score}/{total}") {
        fun createRoute(score: Int, total: Int) = "result/$score/$total"
    }
}
