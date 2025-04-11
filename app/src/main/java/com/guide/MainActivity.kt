package com.guide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.guide.ui.authorization.LoginScreen
import com.guide.ui.theme.MuseumAudioGuideTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MuseumAudioGuideTheme {
                LoginScreen()
//                MainScreen()
//                ExhibitionDetailScreen()
//                ExhibitionDetailScreen()
//                ExhibitDetailScreen()
//                StudyScreen()
            }
        }
    }
}