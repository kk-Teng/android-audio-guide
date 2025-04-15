package com.guide.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.guide.R
import com.guide.model.Exhibition
import kotlin.math.roundToInt

fun LazyListScope.exhibitions(
    exhibitions: List<Exhibition>,
    itemSpace: Dp = 16.dp,
    navigateToExhibitionDetailScreen: (Exhibition) -> Unit
) {
    items(
        exhibitions
    ) { exhibition ->
        ExhibitionItem(
            exhibition = exhibition,
            modifier = Modifier.clickable { navigateToExhibitionDetailScreen(exhibition) }
        )
        Spacer(Modifier.height(itemSpace))
    }
}

@Composable
fun ExhibitionItem(
    modifier: Modifier = Modifier,
    exhibition: Exhibition,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        val photoHeight =
            ((LocalConfiguration.current.screenWidthDp / 4f) * 2.2f).roundToInt().dp
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(exhibition.picUrl)
                .crossfade(true)
                .build(),
            modifier = Modifier
                .fillMaxWidth()
                .height(photoHeight)
                .clip(shape = RoundedCornerShape(6)),
            contentDescription = null,
            contentScale = ContentScale.Crop,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = exhibition.title, fontWeight = FontWeight.ExtraBold)
                Text(
                    text = exhibition.subTitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Black.copy(alpha = .5f)
                )
            }
            Button(
                onClick = {
                    // TODO
                },
                shape = RoundedCornerShape(8)
            ) {
                Text(text = stringResource(R.string.purchase_guide_service))
            }
        }
    }
}

