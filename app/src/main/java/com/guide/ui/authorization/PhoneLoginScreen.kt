package com.guide.ui.authorization

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.guide.R
import com.guide.ui.destinations.VerifyCodeScreenRouteDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination()
@Composable
fun PhoneLoginScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {
    val viewModel = hiltViewModel<PhoneLoginScreenViewModel>()
    val state = viewModel.state.collectAsStateWithLifecycle()

    PhoneLoginScreen(
        modifier = modifier,
        state = state.value,
        navigateToVerifyCodeScreen = {
            navigator.navigate(
                VerifyCodeScreenRouteDestination(
                    VerifyCodeScreenRouteNavArgs(phoneNumber = state.value.phoneNumber)
                )
            )
        },
        updatePhoneNumber = viewModel::updateAndVerifyPhoneNumber
    )
}

@Composable
fun PhoneLoginScreen(
    modifier: Modifier = Modifier,
    state: AuthorizationScreenState,
    updatePhoneNumber: (String) -> Unit,
    navigateToVerifyCodeScreen: () -> Unit
) {
    var sliderPosition by remember { mutableStateOf(0f) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
    ) {
        Spacer(modifier.fillMaxHeight(.12f))
        Text(
            text = stringResource(R.string.title_phone_number_screen),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier.height(24.dp))
        Text(
            text = "电话号码",
            color = Color.Black.copy(.5f)
        )
        Spacer(modifier.height(8.dp))
        OutlinedTextField(
            value = state.phoneNumber,
            onValueChange = { updatePhoneNumber(it) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = stringResource(R.string.placeholder_please_enter_phone_number),
                    color = Color.Black.copy(.4f)
                )
            },
            maxLines = 1,
            isError = state.isNotValidPhoneNumber,
            supportingText = {
                AnimatedVisibility(
                    visible = state.isNotValidPhoneNumber
                ) {
                    Text(text = stringResource(R.string.tip_please_input_correct_phone_number))
                }
            }
        )
        Spacer(modifier.height(18.dp))
        ElevatedButton(
            onClick = navigateToVerifyCodeScreen,
            shape = RoundedCornerShape(8),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(56.dp),
            colors = ButtonDefaults.elevatedButtonColors(),
            enabled = state.phoneNumber.isNotEmpty() && !state.isNotValidPhoneNumber
        ) {
            Text(
                text = stringResource(R.string.content_get_verify_code),
                style = MaterialTheme.typography.bodyLarge,
            )
        }

        Slider(
            value = sliderPosition,
            steps = 5,
            onValueChange = { range -> sliderPosition = range },
            onValueChangeFinished = {
                // launch some business logic update with the state you hold
                // viewModel.updateSelectedSliderValue(sliderPosition)
            },
        )
    }
}