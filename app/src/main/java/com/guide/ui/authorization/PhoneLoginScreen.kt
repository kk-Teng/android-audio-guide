package com.guide.ui.authorization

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
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination
@Composable
fun PhoneLoginScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {
    PhoneLoginScreen(modifier = modifier)
}

@Composable
fun PhoneLoginScreen(modifier: Modifier = Modifier) {
    var phone by remember { mutableStateOf("") }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
    ) {
        Spacer(modifier.fillMaxHeight(.12f))
        Text(
            text = "输入您的电话\n号码",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier.height(24.dp))
        Text(
            text = "电话号码",
            fontWeight = FontWeight.ExtraBold
        )
        Spacer(modifier.height(12.dp))
        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier.fillMaxHeight(.8f))
        ElevatedButton(
            onClick = {
                // TODO
            },
            shape = RoundedCornerShape(20),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(56.dp)
        ) {
            Text(
                text = "获取验证码",
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}