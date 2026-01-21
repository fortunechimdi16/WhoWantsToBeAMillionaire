package com.fortune.whowantstobeamillionaire.data

import javax.inject.Inject

class QuestionRepository @Inject constructor() {
    fun getQuestions(): List<Question> {
        return listOf(
            Question(
                question = "What is the capital of France?",
                choices = listOf("Berlin", "Madrid", "Paris", "Rome"),
                answer = "Paris"
            ),
            Question(
                question = "Which planet is known as the Red Planet?",
                choices = listOf("Earth", "Mars", "Jupiter", "Venus"),
                answer = "Mars"
            ),
            Question(
                question = "Who wrote 'Romeo and Juliet'?",
                choices = listOf("William Shakespeare", "Charles Dickens", "Leo Tolstoy", "Mark Twain"),
                answer = "William Shakespeare"
            ),
            Question(
                question = "What is the currency of Japan?",
                choices = listOf("Won", "Dollar", "Yuan", "Yen"),
                answer = "Yen"
            ),
            Question(
                question = "Which gas do plants absorb from the atmosphere?",
                choices = listOf("Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"),
                answer = "Carbon Dioxide"
            ),
            Question(
                question = "What is the largest mammal in the world?",
                choices = listOf("Elephant", "Blue Whale", "Giraffe", "Hippopotamus"),
                answer = "Blue Whale"
            ),
            Question(
                question = "What year did the World War II end?",
                choices = listOf("1945", "1939", "1918", "1965"),
                answer = "1945"
            ),
            Question(
                question = "Which element has the chemical symbol 'O'?",
                choices = listOf("Gold", "Oxygen", "Osmium", "Iron"),
                answer = "Oxygen"
            ),
            Question(
                question = "How many continents are there?",
                choices = listOf("5", "6", "7", "8"),
                answer = "7"
            ),
            Question(
                question = "What is the tallest mountain in the world?",
                choices = listOf("K2", "Everest", "Makalu", "Kilimanjaro"),
                answer = "Everest"
            )
        )
    }
}
