package com.fortune.whowantstobeamillionaire

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import com.fortune.whowantstobeamillionaire.ui.navigation.Navigation
import com.fortune.whowantstobeamillionaire.ui.theme.WhoWantsToBeAMillionaireTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WhoWantsToBeAMillionaireTheme {
                Navigation()
            }
        }
    }
}
