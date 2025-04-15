package com.guide.ui.qr

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.guide.R


@Composable
fun QRCodeScannerScreenRoute(modifier: Modifier = Modifier) {
    QRCodeScannerScreen()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QRCodeScannerScreen() {
    CenterAlignedTopAppBar(
        modifier = Modifier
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
            Icon(
                imageVector = Icons.AutoMirrored.Default.KeyboardArrowLeft,
                contentDescription = null,
                tint = Color.White
            )
        })
    QRCodeScanner(
        modifier = Modifier.zIndex(1f),
        onQRCodeScanned = {},
        onQRCodeScannedFailure = {}
    )
}