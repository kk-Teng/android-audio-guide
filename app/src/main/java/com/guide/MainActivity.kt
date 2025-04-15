package com.guide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.guide.ui.NavGraphs
import com.guide.ui.theme.MuseumAudioGuideTheme
import com.ramcosta.composedestinations.DestinationsNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MuseumAudioGuideTheme {
                DestinationsNavHost(navGraph = NavGraphs.root)
//                StudyScreen(Modifier.fillMaxSize())
//                QRCodeScannerScreenRoute()
//                PhoneLoginScreen()
//                VerifyCodeScreen()
            }
        }
    }
}