package com.guide.ui.exhibition

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.guide.R

@Composable
fun ExhibitionDetailScreenBottomBar(modifier: Modifier = Modifier) {
    Row {
        Icon(painter = painterResource(R.drawable.yen), contentDescription = null)
        Spacer(modifier = Modifier.width(12.dp))
        // TODO
        Text(
            text = "33.2",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
        Button(
            onClick = {
                // TODO
            }
        ) {
            // TODO 倾听或购买
            Text(text = "立即购买")
        }
    }
}
