package com.guide.ui.authorization

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.guide.R
import com.guide.common.VALIDATE_CODE_LENGTH
import com.guide.data.local.AuthorizationManager
import com.guide.ui.components.PinViewType
import com.guide.ui.components.SwiftAuth
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlin.time.Duration
import kotlin.time.DurationUnit

data class VerifyCodeScreenRouteNavArgs(
    val phoneNumber: String
)

@Destination(
    navArgsDelegate = VerifyCodeScreenRouteNavArgs::class
)
@Composable
fun VerifyCodeScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<VerifyCodeScreenViewModel>()
    val state = viewModel.state.collectAsStateWithLifecycle()

    VerifyCodeScreen(
        modifier = modifier,
        state = state.value,
        onEvent = viewModel::onEvent,
        navigateBack = {
            navigator.navigateUp()
        },
        onCompleteNumbers = { _ ->
            viewModel.onEvent(VerifyCodeScreenEvent.Login(callback = {
                navigator.popBackStack()
                navigator.navigateUp()
            }))
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifyCodeScreen(
    modifier: Modifier = Modifier,
    state: VerifyCodeScreenState,
    onEvent: (VerifyCodeScreenEvent) -> Unit,
    navigateBack: () -> Unit,
    onCompleteNumbers: (Int) -> Unit,
) {

    LaunchedEffect(Unit) {
        onEvent(VerifyCodeScreenEvent.GetSmsCode)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(
                        onClick = navigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = stringResource(R.string.title_verify),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier.height(32.dp))
            Card(
                colors = CardDefaults.cardColors()
                    .copy(containerColor = Color.Black.copy(alpha = .03f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "验证码已发送至",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Black.copy(.5f)
                    )
                    Spacer(modifier.height(8.dp))
                    Text(text = "+86 ${state.phoneNumber}", fontWeight = FontWeight.ExtraBold)
                }
            }
            Spacer(modifier.height(32.dp))
            SwiftAuth(
                modifier = Modifier.fillMaxWidth(),
                otpValue = state.verifyCode,
                onOtpTextChange = { onEvent(VerifyCodeScreenEvent.VerifyCodeValueChange(it)) },
                onCompletedNumbers = onCompleteNumbers,
                pinCount = VALIDATE_CODE_LENGTH,
                outLineChar = PinViewType.UNDERLINE
            )
            Spacer(Modifier.height(124.dp))
            ResendCodeButton(
                modifier = Modifier.fillMaxWidth(),
                resend = {
                    onEvent(VerifyCodeScreenEvent.GetSmsCode)
                },
                currentDuration = state.duration,
                isTimerCounting = state.isTimerCounting
            )
        }
    }
}

@Composable
fun ResendCodeButton(
    modifier: Modifier = Modifier,
    resend: () -> Unit,
    currentDuration: Duration,
    isTimerCounting: Boolean
) {
    val currentSeconds = currentDuration.toInt(DurationUnit.SECONDS)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        AnimatedVisibility(
            visible = isTimerCounting,
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(color = Color.Black.copy(alpha = .02f), shape = CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = "$currentSeconds")
                CircularProgressIndicator(
                    progress = {
                        (currentSeconds / 30f).toFloat()
                    },
                    modifier = modifier.fillMaxSize(),
                    strokeWidth = 3.dp,
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = Color.Transparent
                )
            }
        }
        TextButton(
            onClick = { resend() },
            enabled = !isTimerCounting
        ) {
            Text(text = "重新发送")
        }
    }
}

