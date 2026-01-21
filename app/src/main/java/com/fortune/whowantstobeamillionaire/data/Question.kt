package com.fortune.whowantstobeamillionaire.data

data class Question(
    val question: String,
    val choices: List<String>,
    val answer: String
)
