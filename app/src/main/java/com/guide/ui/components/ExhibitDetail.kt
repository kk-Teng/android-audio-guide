package com.guide.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.guide.R
import com.guide.model.Exhibit

@Composable
fun ExhibitDetail(
    modifier: Modifier = Modifier,
    exhibit: Exhibit,
    exhibitionPicUrl: String,
    exhibitionTitle: String,
    exhibitionSubTitle: String,
    onExhibitionClick: (() -> Unit)
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current).data(exhibit.picUrl).crossfade(true)
                .build(),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxHeight(.4f)
        )
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {
            Text(
                text = exhibit.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp)
            )
            Spacer(modifier.height(18.dp))
            HorizontalDivider(color = DividerDefaults.color.copy(alpha = .4f))
            Spacer(modifier.height(18.dp))
            ExhibitDetailItem(
                title = stringResource(R.string.title_exhibit_detail_information),
                textContent = exhibit.information
            )
            Spacer(modifier.height(18.dp))
            ExhibitDetailItem(
                title = stringResource(R.string.title_exhibit_simplify_introduction),
                textContent = exhibit.introduction
            )
            Spacer(modifier.height(18.dp))
            ExhibitDetailItem(
                title = stringResource(R.string.exhibit_belong_to),
                exhibitionPicUrl = exhibitionPicUrl,
                exhibitionTitle = exhibitionTitle,
                exhibitionSubTitle = exhibitionSubTitle,
                onExhibitionClick = onExhibitionClick
            )
            Spacer(modifier.height(18.dp))
            HorizontalDivider(color = DividerDefaults.color.copy(alpha = .4f))
        }
    }
}

@Composable
fun ExhibitDetailItem(
    modifier: Modifier = Modifier,
    title: String,
    textContent: String? = null,
    exhibitionPicUrl: String = "",
    exhibitionTitle: String = "",
    exhibitionSubTitle: String = "",
    onExhibitionClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.weight(.2f),
            textAlign = TextAlign.End
        )
        Spacer(Modifier.weight(.1f))
        if (textContent != null) {
            Text(
                text = textContent,
                style = MaterialTheme.typography.bodyMedium.copy(
                    lineHeight = 1.8.em,
                    lineBreak = LineBreak.Paragraph
                ),
                color = Color.Black.copy(alpha = .5f),
                modifier = Modifier.weight(.7f),
            )
            return
        }
        Row(
            modifier = Modifier
                .weight(.7f)
                .clickable { onExhibitionClick!!() },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(exhibitionPicUrl)
                    .crossfade(true)
                    .build(),
                contentScale = ContentScale.FillBounds,
                contentDescription = null,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8))
            )
            Spacer(modifier.width(12.dp))
            Column(
                modifier = Modifier.height(72.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = exhibitionTitle,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = exhibitionSubTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black.copy(alpha = .5f)
                )
            }
        }
    }

}
