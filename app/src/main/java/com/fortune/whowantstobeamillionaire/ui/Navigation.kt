package com.fortune.whowantstobeamillionaire.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fortune.whowantstobeamillionaire.ui.GameScreen
//import com.fortune.whowantstobeamillionaire.ui.theme.GameScreen
import com.fortune.whowantstobeamillionaire.ui.theme.ResultScreen
import com.fortune.whowantstobeamillionaire.ui.theme.SplashScreen
import com.fortune.whowantstobeamillionaire.util.Constants
import com.fortune.whowantstobeamillionaire.viewmodel.GameViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val viewModel: GameViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Constants.ROUTE_SPLASH) {
        composable(Constants.ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(Constants.ROUTE_QUIZ) {
            GameScreen(navController, viewModel)
        }
        composable(Constants.ROUTE_RESULT) {
            ResultScreen(navController, viewModel)
        }
    }
}
