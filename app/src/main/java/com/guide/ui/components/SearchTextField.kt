package com.guide.ui.components

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.guide.R

@Composable
fun SearchTextField(
    modifier: Modifier = Modifier,
    search: String,
    onSearchValueChange: (String) -> Unit,
    placeHolder: String = stringResource(R.string.place_holder_search),
    onEnterComplete: () -> Unit,
    placeHolderColor: Color = Color.Black.copy(alpha = .5f),
) {
    OutlinedTextField(
        modifier = modifier,
        value = search,
        onValueChange = { onSearchValueChange(it) },
        leadingIcon = {
            Icon(imageVector = Icons.Default.Search, contentDescription = null)
        },
        placeholder = {
            Text(
                text = placeHolder,
                color = placeHolderColor
            )
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
        keyboardActions = KeyboardActions(
            onGo = {
                onEnterComplete()
            }
        )
    )
}