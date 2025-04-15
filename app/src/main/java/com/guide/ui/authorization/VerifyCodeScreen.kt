package com.guide.ui.authorization

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.guide.R
import com.guide.ui.components.PinViewType
import com.guide.ui.components.SwiftAuth
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

const val VERIFY_CODE_LENGTH = 4

@Destination
@Composable
fun VerifyCodeScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {
    VerifyCodeScreen(modifier = modifier)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifyCodeScreen(modifier: Modifier = Modifier) {
    var verifyCode by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = null
                    )
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 12.dp)
        ) {
            Text(
                text = stringResource(R.string.title_verify),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier.height(12.dp))
            Text(
                text = stringResource(R.string.content_verify_tip),
                color = Color.Black.copy(alpha = .5f)
            )
            Spacer(modifier.height(32.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "输入验证码")
                // TODO
                Text(text = "2:20")
            }
            Spacer(modifier.height(24.dp))

            SwiftAuth(
                modifier = Modifier.fillMaxWidth(),
                otpValue = verifyCode,
                onOtpTextChange = { verifyCode = it },
                onCompletedNumbers = {
                    // TODO 验证码验证逻辑 页面跳转逻辑
                },
                pinCount = 5,
                outLineChar = PinViewType.UNDERLINE
            )

        }
    }
}

