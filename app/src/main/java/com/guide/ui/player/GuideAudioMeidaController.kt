package com.guide.ui.player

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.guide.R
import com.guide.common.toTime

@Composable
fun GuideAudioMediaController(
    modifier: Modifier = Modifier,
    progress: Float,
    duration: Long,
    imageUri: String,
    title: String,
    subTitle: String,
    isPlaying: Boolean,
    isLoading: Boolean,
    onPlayOrPause: () -> Unit,
    onNextIconClick: () -> Unit = {},
    isDisplayNextIconButton: Boolean = true,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .placeholder(R.drawable.avatar)
                    .data(imageUri)
                    .size(36)
                    .crossfade(true)
                    .build(),
                contentScale = ContentScale.Crop,
                contentDescription = null,
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(20))
                    .shadow(4.dp, shape = RoundedCornerShape(20))
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = subTitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Black.copy(.4f)
                )
            }
            Spacer(Modifier.weight(1f))
            if (isLoading) {
                CircularProgressIndicator(
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                IconButton(
                    onClick = { onPlayOrPause() }
                ) {
                    if (isPlaying) {
                        Icon(
                            painter = painterResource(R.drawable.media_pause),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
            Spacer(Modifier.width(8.dp))
            if (isDisplayNextIconButton) {
                IconButton(
                    onClick = { onNextIconClick() }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.media_arrow_forward),
                        contentDescription = null,
                        modifier = Modifier.scale(.7f),
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = .4f)
                    )
                }
            }
        }
        Spacer(Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = (progress * duration).toLong().toTime(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.width(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                trackColor = MaterialTheme.colorScheme.primaryContainer
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = duration.toTime(), style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary.copy(alpha = .4f)
            )
        }
    }
}

@Preview
@Composable
private fun GuideAudioMediaControllerPreview() {
    GuideAudioMediaController(
        progress = .2f,
        onPlayOrPause = {},
        isLoading = true,
        isPlaying = false,
        duration = 14000,
        imageUri = "https://th.bing.com/th/id/OSK.9417d11a315517f47a64b6673db125cd?w=46&h=46&c=12&rs=1&qlt=80&o=6&dpr=2&pid=SANGAM",
        title = "挪威的森林",
        subTitle = "伍佰",
        onNextIconClick = {},
    )
}