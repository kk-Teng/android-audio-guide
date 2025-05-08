package com.guide

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import com.guide.ui.NavGraphs
import com.guide.ui.theme.MuseumAudioGuideTheme
import com.ramcosta.composedestinations.DestinationsNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MuseumAudioGuideTheme {
                DestinationsNavHost(
                    navGraph = NavGraphs.root,
                )
            }
        }
    }


    /**
     *   dependenciesContainerBuilder = {
     *                             dependency(SessionScreenRouteDestination) { timerService }
     *                         }
     *
     */


//    @OptIn(ExperimentalPermissionsApi::class)
//    @Composable
//    fun TestGuideAudioPlayer(modifier: Modifier = Modifier) {
//        val notificationPermissions = rememberMultiplePermissionsState(
//            listOf(
//                Manifest.permission.FOREGROUND_SERVICE,
//                Manifest.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK,
//            )
//        )
//        LaunchedEffect(Unit) {
//            notificationPermissions.launchMultiplePermissionRequest()
//        }
//        val viewModel = hiltViewModel<GuideAudioViewModel>()
//        GuideAudioMediaController(
//            progress = viewModel.progress,
//            onMainIconClick = {
//                viewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
//                startService()
//            }
//        )
//    }
//
//    private var isServiceStart = false
//
//    @RequiresApi(Build.VERSION_CODES.O)
//    fun startService() {
//        val intent = Intent(this, GuideAudioService::class.java)
//        if (!isServiceStart) {
//            startForegroundService(intent)
//        } else {
//            startService(intent)
//        }
//        isServiceStart = true
//    }

}