package com.fortune.whowantstobeamillionaire.util

object Constants {
    const val QUESTIONS_JSON = "questions.json"


    const val ROUTE_SPLASH = "splash"
    const val ROUTE_QUIZ = "quiz"
    const val ROUTE_RESULT = "result"


    const val SCREEN_SPLASH = ROUTE_SPLASH
    const val SCREEN_GAME = ROUTE_QUIZ
    const val SCREEN_RESULT = ROUTE_RESULT


    val SCORE_AMOUNTS = listOf(
        0, 500, 1000, 2000, 5000,
        10000, 20000, 50000, 100000, 200000,
        500000, 1000000
    )
}
