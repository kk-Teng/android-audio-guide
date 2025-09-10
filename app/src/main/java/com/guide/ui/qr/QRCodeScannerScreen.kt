package com.guide.ui.qr

import android.Manifest
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import com.guide.R
import com.guide.ui.destinations.SingleExhibitDetailScreenRouteDestination
import com.guide.ui.exhibit.SingleExhibitDetailScreenNavArgs
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator


@OptIn(ExperimentalPermissionsApi::class)
@Destination
@Composable
fun QRCodeScannerScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {
    val permission = rememberPermissionState(Manifest.permission.CAMERA)
    LaunchedEffect(Unit) {
        permission.launchPermissionRequest()
    }
    QRCodeScannerScreen(
        modifier = modifier,
        onQRCodeScanned = { qrCode ->
            navigator.navigate(
                SingleExhibitDetailScreenRouteDestination(
                    SingleExhibitDetailScreenNavArgs(exhibitId = qrCode.toInt())
                )
            )
        },
        onNavigateBack = { navigator.navigateUp() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QRCodeScannerScreen(
    modifier: Modifier = Modifier,
    onQRCodeScanned: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    CenterAlignedTopAppBar(
        modifier = modifier
            .zIndex(2f)
            .padding(horizontal = 12.dp),
        colors = TopAppBarDefaults.topAppBarColors().copy(containerColor = Color.Transparent),
        title = {
            Text(
                text = stringResource(R.string.title_scan),
                color = Color.White,
                textAlign = TextAlign.Center,
            )

        }, navigationIcon = {
            IconButton(
                onClick = { onNavigateBack() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.KeyboardArrowLeft,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        })
    QRCodeScanner(
        modifier = Modifier.zIndex(1f),
        onQRCodeScanned = onQRCodeScanned,
        onQRCodeScannedFailure = {}
    )
}