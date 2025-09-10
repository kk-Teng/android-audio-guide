package com.guide.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.guide.model.ExhibitSimplifyInfo

@Composable
fun ExhibitSimplifyItems(
    modifier: Modifier = Modifier,
    exhibits: List<ExhibitSimplifyInfo>,
    navigateToExhibitDetailScreen: (Int, Int) -> Unit
) {
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalItemSpacing = 24.dp,
        modifier = modifier
    ) {
        itemsIndexed(
            exhibits
        ) { index, exhibit ->
            ExhibitionSimplifyItem(
                modifier = Modifier.clickable {
                    navigateToExhibitDetailScreen(
                        index,
                        exhibit.exhibitId
                    )
                },
                exhibit = exhibit
            )
        }
    }
}

@Composable
fun ExhibitionSimplifyItem(modifier: Modifier = Modifier, exhibit: ExhibitSimplifyInfo) {
    Column(
        modifier = modifier
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(exhibit.picUrl)
                .crossfade(true)
                .build(),
            contentScale = ContentScale.FillWidth,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(4))
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = exhibit.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.ExtraBold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = exhibit.era,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Black.copy(alpha = .5f)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = exhibit.exhibitionTitle,
            color = Color.Black.copy(alpha = .5f),
            style = MaterialTheme.typography.bodySmall,
        )
    }
}