package com.guide

import android.Manifest
import android.app.ComponentCaller
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import com.google.accompanist.permissions.rememberPermissionState
import com.guide.ui.NavGraphs
import com.guide.ui.theme.MuseumAudioGuideTheme
import com.ramcosta.composedestinations.DestinationsNavHost
import com.tencent.mm.opensdk.modelbase.BaseReq
import com.tencent.mm.opensdk.modelbase.BaseResp
import com.tencent.mm.opensdk.openapi.IWXAPI
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity(), IWXAPIEventHandler {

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

    private lateinit var wxApi: IWXAPI

    override fun onNewIntent(intent: Intent, caller: ComponentCaller) {
        super.onNewIntent(intent, caller)
        setIntent(intent)
        wxApi.handleIntent(intent, this)
    }

    override fun onReq(request: BaseReq?) {
        request?.let {
        }
    }

    override fun onResp(response: BaseResp?) {
        response?.let {
            Log.d("testing", "onResp: ${it.errCode}")
        }
    }


    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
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