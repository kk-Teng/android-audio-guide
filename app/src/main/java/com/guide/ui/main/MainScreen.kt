package com.guide.ui.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.guide.R
import com.guide.model.Exhibition

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            MainScreenTopAppBar()
        },
        bottomBar = {
            MainScreenBottomAppBar()
        }
    ) { paddingValues ->
        PullToRefreshBox(
            isRefreshing = false,
            onRefresh = {
                // TODO
            },
            modifier = modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            LazyColumn {
                item {
                    Text(
                        text = stringResource(R.string.title_recommend),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
                item {
                    Recommend()
                    Spacer(modifier.height(12.dp))
                }
                item {
                    Text(
                        text = stringResource(R.string.title_more),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier.height(12.dp))
                }
                items(Exhibition.exhibitions) { exhibition ->
                    ExhibitionItem(
                        exhibition = exhibition,
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                    Spacer(modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun ExhibitionItem(modifier: Modifier = Modifier, exhibition: Exhibition) {
    ElevatedCard(
        onClick = {
            // TODO
        },
        modifier = modifier,
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(horizontal = 12.dp),
            ) {
                Text(
                    text = exhibition.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = exhibition.introduction,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
            Image(
                modifier = Modifier
                    .size(84.dp)
                    .clip(CardDefaults.elevatedShape),
                painter = painterResource(exhibition.picture),
                contentDescription = null,
                contentScale = ContentScale.Crop,
            )
        }
    }
}

@Composable
fun Recommend(modifier: Modifier = Modifier) {
    val recommendExhibitionState = rememberLazyListState()
    LazyRow(
        modifier = modifier,
        state = recommendExhibitionState,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 12.dp, horizontal = 8.dp)
    ) {
        items(Exhibition.exhibitions) { item ->
            RecommendExhibitionItem(
                painter = painterResource(item.picture),
                title = item.title,
                introduction = item.introduction
            )
        }
    }
}

@Composable
fun RecommendExhibitionItem(
    modifier: Modifier = Modifier,
    painter: Painter,
    title: String,
    introduction: String
) {
    ElevatedCard(
        onClick = {
            // TODO
        },
        modifier = modifier,
    ) {
        Image(
            painter = painter,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(.5f)
                .clip(RoundedCornerShape(topStartPercent = 5, topEndPercent = 5))
        )
        Spacer(modifier.height(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(horizontal = 12.dp)
        )
        Spacer(modifier.height(4.dp))
        Text(
            text = introduction,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier
                .padding(horizontal = 12.dp)
        )
        Spacer(modifier.height(12.dp))
    }
}

@Composable
fun RecommendExhibitionExtraInformation(
    modifier: Modifier = Modifier,
    icon: Painter,
    content: String
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(12.dp),
            tint = MaterialTheme.colorScheme.onTertiaryContainer
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onTertiaryContainer
        )
    }
}