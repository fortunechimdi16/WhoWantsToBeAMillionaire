package com.fortune.whowantstobeamillionaire.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.fortune.whowantstobeamillionaire.util.Constants
import com.fortune.whowantstobeamillionaire.viewmodel.GameViewModel

@Composable
fun ResultScreen(
    navController: NavController,
    viewModel: GameViewModel
) {
    val currentEarnings by viewModel.currentEarnings.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Game Over!", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "You Earned: $$currentEarnings", fontSize = 20.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = {
            viewModel.restartGame()
            navController.navigate("game")
        }) {
            Text("Play Again")
        }
    }
}
