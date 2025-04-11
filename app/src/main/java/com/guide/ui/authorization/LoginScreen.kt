package com.guide.ui.authorization

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.guide.R


@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    var phone by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var registerCode by rememberSaveable { mutableStateOf("") }
    var isRegisterMode by rememberSaveable { mutableStateOf(false) }

    AuthorizationBaseContainer(
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.title_login),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
        )
        // TODO 状态提升还有事件定义
        InformationReceivers(
            modifier = Modifier,
            phone = phone,
            password = password,
            registerCode = registerCode,
            isRegisterMode = isRegisterMode,
            onPhoneValueChange = { phone = it },
            onPasswordValueChange = { password = it },
            onRegisterCodeChange = { registerCode = it }
        )
        Spacer(Modifier.height(24.dp))
        ElevatedButton(
            onClick = {
                // TODO 登录逻辑 or 注册逻辑
            },
            shape = RoundedCornerShape(10),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {
            val contentResId = if (isRegisterMode)
                R.string.text_register
            else
                R.string.text_login
            Text(stringResource(contentResId))
        }
        Spacer(Modifier.height(36.dp))
        if (!isRegisterMode) {
            OtherWay()
            Spacer(Modifier.height(24.dp))
        }
        OperationTip(
            isRegisterMode = isRegisterMode,
            onRegisterOrLoginButtonClick = { isRegisterMode = !isRegisterMode })
    }
}

@Composable
fun InformationReceivers(
    modifier: Modifier = Modifier,
    phone: String,
    password: String,
    registerCode: String,
    isRegisterMode: Boolean,
    onPhoneValueChange: (String) -> Unit,
    onPasswordValueChange: (String) -> Unit,
    onRegisterCodeChange: (String) -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = phone,
            onValueChange = { onPhoneValueChange(it) },
            label = {
                Text(
                    text = stringResource(R.string.label_phone),
                    style = MaterialTheme.typography.bodySmall
                )
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        )
        OutlinedTextField(
            value = password,
            onValueChange = { onPasswordValueChange(it) },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Password),
            label = {
                Text(
                    text = stringResource(R.string.label_password),
                    style = MaterialTheme.typography.bodySmall
                )
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        )
        if (isRegisterMode) {
            OutlinedTextField(
                value = registerCode,
                onValueChange = { onRegisterCodeChange(it) },
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Password),
                label = {
                    Text(
                        text = stringResource(R.string.label_password),
                        style = MaterialTheme.typography.bodySmall
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
            )
        }
    }
}

@Composable
fun OtherWay(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(12.dp))
        HorizontalDivider(modifier = Modifier.weight(1f))
        Spacer(Modifier.width(12.dp))
        Text(
            text = stringResource(R.string.other_way),
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.width(12.dp))
        HorizontalDivider(modifier = Modifier.weight(1f))
        Spacer(Modifier.width(12.dp))
    }
    Spacer(Modifier.height(24.dp))
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        // TODO clickable   qq，微信
        IconBox(iconResourceId = R.drawable.qq)
        Spacer(Modifier.width(24.dp))
        IconBox(iconResourceId = R.drawable.wechat)
    }
}

@Composable
fun OperationTip(
    modifier: Modifier = Modifier,
    isRegisterMode: Boolean,
    onRegisterOrLoginButtonClick: () -> Unit
) {
    val tipContentResId = if (isRegisterMode)
        R.string.text_login_tip
    else
        R.string.text_register_tip
    val operationContentId = if (isRegisterMode)
        R.string.text_login
    else
        R.string.text_register
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(tipContentResId),
            style = MaterialTheme.typography.bodySmall,
        )
        Text(
            text = stringResource(operationContentId),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.clickable {
                onRegisterOrLoginButtonClick()
            }
        )
    }
}

@Composable
fun IconBox(modifier: Modifier = Modifier, iconResourceId: Int) {
    Box(
        modifier = modifier
            .size(32.dp)
            .background(color = MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(iconResourceId),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
    }
}