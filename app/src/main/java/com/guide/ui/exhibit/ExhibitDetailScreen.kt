package com.guide.ui.exhibit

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
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.guide.R
import com.guide.model.Exhibit
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

data class ExhibitDetailScreenNavArgs(
    val exhibitionId: Int,
    val initPage: Int,
)

@Destination(
    navArgsDelegate = ExhibitDetailScreenNavArgs::class
)
@Composable
fun ExhibitDetailScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {
    val viewModel = hiltViewModel<ExhibitDetailScreenViewModel>()
    val state = viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(
        Unit
    ) {
        viewModel.init()
    }

    ExhibitDetailScreen(
        modifier = modifier,
        onBackwardIconClick = {
            navigator.navigateUp()
        },
        initPage = state.value.initPage,
        exhibits = state.value.exhibits,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExhibitDetailScreen(
    modifier: Modifier = Modifier,
    initPage: Int = 0,
    onBackwardIconClick: () -> Unit,
    exhibits: List<Exhibit>
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = stringResource(R.string.title_exhibit_detail)) },
                navigationIcon = {
                    IconButton(
                        onClick = onBackwardIconClick
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            )
        }) { paddingValues ->
        val pagerState = rememberPagerState(initialPage = initPage) { Exhibit.samples.size }
        VerticalPager(
            modifier = modifier.padding(paddingValues),
            state = pagerState,
        ) { index ->
            ExhibitDetailPage(exhibit = exhibits[index], modifier = Modifier.fillMaxSize())
        }
    }
}


@Composable
fun ExhibitDetailPage(modifier: Modifier = Modifier, exhibit: Exhibit) {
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
            ExhibitDetailItem(title = "所属展览")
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
    exhibitionPicUrl: String = "https://www.dpm.org.cn/Uploads/image/2025/03/31/%E5%B1%95%E8%A7%88%E6%B5%B7%E6%8A%A5wap600-384%E4%B9%90%E6%9E%97%E6%B3%89%E2%80%94%E2%80%94%E4%B8%AD%E5%A4%96%E5%9B%AD%E6%9E%97%E6%96%87%E5%8C%96%E5%B1%95-LGlzoPLGZ313.jpg",
    exhibitionTitle: String = "乐林泉",
    exhibitionSubTitle: String = "中外园林文化展"
) {
    // TODO 行高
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
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black.copy(alpha = .5f),
                modifier = Modifier.weight(.7f),
            )
            return
        }
        Row(
            modifier = Modifier.weight(.7f),
            verticalAlignment = Alignment.CenterVertically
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