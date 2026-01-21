package com.fortune.whowantstobeamillionaire.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.fortune.whowantstobeamillionaire.viewmodel.GameViewModel

@Composable
fun GameScreen(
    navController: NavController,
    viewModel: GameViewModel
) {
    val questions by viewModel.questions.collectAsState()
    val currentIndex by viewModel.currentIndex.collectAsState()
    val score by viewModel.score.collectAsState()
    val gameFinished by viewModel.gameFinished.collectAsState()
    val currentEarnings by viewModel.currentEarnings.collectAsState()

    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var showResult by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }

    if (gameFinished) {
        navController.navigate("result")
        return
    }

    if (questions.isEmpty()) {
        Text("Loading questions...")
        return
    }

    val question = questions[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        question.choices.forEach { choice ->
            val isSelected = selectedAnswer == choice
            val backgroundColor = when {
                showResult && choice == question.answer -> Color(0xFF4CAF50) // Green
                showResult && isSelected -> Color(0xFFFF5252) // Red
                else -> Color(0xFF3F51B5) // Default Blue
            }

            Text(
                text = choice,
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .background(backgroundColor)
                    .clickable(enabled = !showResult) {
                        selectedAnswer = choice
                        viewModel.checkAnswer(choice)
                        isCorrect = viewModel.lastAnswerCorrect
                        showResult = true
                    }
                    .padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (showResult) {
            Text(
                text = if (isCorrect)
                    "This is the CORRECT answer\nyou earned $${currentEarnings}"
                else "Wrong Answer!",
                color = if (isCorrect) Color.Green else Color.Red,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                showResult = false
                selectedAnswer = null
                viewModel.goToNextQuestion()
            }) {
                Text("Next")
            }
        }
    }
}
