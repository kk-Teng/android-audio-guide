package com.guide.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class PinViewType {
    UNDERLINE,
    BORDER
}

@Composable
fun VerifySwift(
    modifier: Modifier,
    otpText: String,
    charColor: Color,
    charBackground: Color,
    charSize: TextUnit,
    containerSpace: Dp,
    cornerShape: Dp,
    containerHeight: Dp,
    containerWidth: Dp,
    pinCount: Int,
    type: PinViewType,
    enabled: Boolean,
    password: Boolean,
    passwordChar: String = "▪",
    onCompletedNumbers: () -> Unit,
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.NumberPassword,
        imeAction = ImeAction.Done
    ),
    onOtpTextChange: (String) -> Unit,
    charHighLightColor: Color,
    borderWidth: Dp
) {
    BasicTextField(
        modifier = modifier,
        value = otpText,
        onValueChange = {
            if (it.length <= pinCount) {
                onOtpTextChange.invoke(it)
                if (it.length == pinCount) onCompletedNumbers()
            }
        },
        enabled = enabled,
        keyboardOptions = keyboardOptions,
        decorationBox = {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Row(horizontalArrangement = Arrangement.SpaceAround) {
                    repeat(pinCount) { index ->
                        Spacer(modifier = Modifier.width(containerSpace))
                        CharView(
                            index = index,
                            text = otpText,
                            charColor = charColor,
                            charSize = charSize,
                            containerHeight = containerHeight,
                            containerWidth = containerWidth,
                            cornerShape = cornerShape,
                            type = type,
                            charBackground = charBackground,
                            password = password,
                            passwordChar = passwordChar,
                            charHighLightColor = charHighLightColor,
                            borderWidth = borderWidth,
                        )
                        Spacer(modifier = Modifier.width(containerSpace))
                    }
                }
            }
        }
    )
}


@Composable
private fun CharView(
    index: Int,
    text: String,
    charColor: Color,
    charSize: TextUnit,
    containerHeight: Dp,
    containerWidth: Dp,
    cornerShape: Dp,
    type: PinViewType,
    charBackground: Color = Color.Transparent,
    password: Boolean = false,
    passwordChar: String,
    charHighLightColor: Color,
    borderWidth: Dp
) {
    val char = when {
        index >= text.length -> ""
        password -> passwordChar
        else -> text[index].toString()
    }

    val borderColor = when {
        text.length - 1 == index || text.isEmpty() && index == 0 -> charHighLightColor
        else -> charColor
    }

    val modifier = if (type == PinViewType.BORDER) {
        Modifier
            .height(containerHeight)
            .width(containerWidth)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = RoundedCornerShape(cornerShape)
            )
            .background(charBackground)
    } else Modifier
        .width(containerWidth)
        .background(charBackground)


    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            modifier = Modifier.height(32.dp),
            text = char,
            color = charColor,
            fontSize = charSize,
            fontWeight = FontWeight.Medium
        )

        if (type == PinViewType.UNDERLINE) {
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .background(charColor)
                    .height(1.dp)
                    .width(containerWidth)
            )
        }
    }
}

@Composable
fun SwiftAuth(
    modifier: Modifier = Modifier.background(MaterialTheme.colorScheme.background),
    otpValue: String,
    onOtpTextChange: (String) -> Unit,
    onCompletedNumbers: (pinCount: Int) -> Unit = {},
    isError: Boolean = false,
    isPassword: Boolean = false,
    enabled: Boolean = true,
    pinCount: Int = 4,
    containerHeight: Dp = 70.dp,
    containerWidth: Dp = 60.dp,
    charSize: TextUnit = 28.sp,
    containerSpace: Dp = 6.dp,
    cornerShape: Dp = 16.dp,
    outLineChar: PinViewType = PinViewType.BORDER,
    charErrorColor: Color = MaterialTheme.colorScheme.error,
    charNormalColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    charBackground: Color = Color.Transparent,
    charHighLightColor: Color = MaterialTheme.colorScheme.primary,
    borderWidth: Dp = 1.dp
) {
    VerifySwift(
        modifier = modifier,
        otpText = otpValue,
        charColor = if (isError) charErrorColor else charNormalColor,
        charBackground = charBackground,
        charSize = charSize,
        containerSpace = containerSpace,
        cornerShape = cornerShape,
        containerHeight = containerHeight,
        containerWidth = containerWidth,
        pinCount = pinCount,
        type = outLineChar,
        enabled = enabled,
        password = isPassword,
        onCompletedNumbers = { onCompletedNumbers(pinCount) },
        onOtpTextChange = { onOtpTextChange(it) },
        charHighLightColor = charHighLightColor,
        borderWidth = borderWidth
    )
}
