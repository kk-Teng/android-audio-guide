package com.guide.ui.exhibition

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.guide.R
import com.guide.ui.components.ExhibitSimplifyItems
import com.guide.ui.destinations.ExhibitDetailScreenRouteDestination
import com.guide.ui.destinations.PhoneLoginScreenRouteDestination
import com.guide.ui.exhibit.ExhibitDetailScreenNavArgs
import com.guide.ui.loading.LoadingScreen
import com.guide.ui.loading.LoadingScreenManager
import com.guide.ui.theme.onPrimaryLight
import com.guide.ui.theme.primaryLight
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

data class ExhibitionDetailScreenNavArg(
    val id: Int = 1,
)

@Destination(
    navArgsDelegate = ExhibitionDetailScreenNavArg::class
)
@Composable
fun ExhibitionDetailScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<ExhibitionDetailViewModel>()
    val state = viewModel.state.collectAsStateWithLifecycle()
    val isLogin = viewModel.authorizationManager.hasLogin()

    LaunchedEffect(Unit) {
        viewModel.init()
    }

    if (LoadingScreenManager.isLoading.value) {
        LoadingScreen()
        return
    }

    ExhibitionDetailScreen(
        modifier = modifier,
        onBackwardIconClick = {
            navigator.navigateUp()
        },
        navigateToExhibitDetailScreen = { index ->
            if (!isLogin) {
                navigator.navigate(PhoneLoginScreenRouteDestination)
                return@ExhibitionDetailScreen
            }
            // TODO 查看有没有购买
            val exhibition = state.value.exhibition
            navigator.navigate(
                ExhibitDetailScreenRouteDestination(
                    ExhibitDetailScreenNavArgs(
                        exhibitionId = exhibition.exhibitionId,
                        initPage = index,
                        exhibitionTitle = exhibition.title,
                        exhibitionSubTitle = exhibition.subTitle,
                        exhibitionPicUrl = exhibition.picUrl
                    )
                )
            )
        },
        state = state.value,
        onPurchaseButtonClick = {
            if (!isLogin)
                navigator.navigate(PhoneLoginScreenRouteDestination)
            // TODO
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ExhibitionDetailScreen(
    modifier: Modifier = Modifier,
    onBackwardIconClick: () -> Unit,
    navigateToExhibitDetailScreen: (Int) -> Unit,
    state: ExhibitionDetailScreenState,
    onPurchaseButtonClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = stringResource(R.string.title_exhibition_detail)) },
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
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(84.dp)
                    .shadow(
                        elevation = 1.dp,
                        spotColor = Color.Black.copy(alpha = .21f),
                        ambientColor = Color.Black.copy(.2f)
                    )
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(R.drawable.yen),
                    contentDescription = null,
                    modifier = Modifier.size(12.dp)
                )
                Text(
                    text = state.exhibition.spend,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = {
                        onPurchaseButtonClick()
                    },
                    modifier = Modifier
                        .background(
                            brush = Brush.linearGradient(
                                listOf(primaryLight, onPrimaryLight),
                                end = Offset(500f, 400f)
                            ),
                            shape = RoundedCornerShape(8)
                        ),
                    colors = ButtonDefaults.buttonColors().copy(containerColor = Color.Transparent)
                ) {
                    Text(text = "购买导览服务")
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier.padding(paddingValues)
        ) {
            // TODO 滚动时图片变小
            item {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(state.exhibition.picUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = null,
                    modifier
                        .fillMaxWidth()
                        .fillMaxHeight(.4f),
                    contentScale = ContentScale.Crop
                )
            }

            item {
                Spacer(modifier.height(8.dp))
            }

            item {
                Text(
                    text = state.exhibition.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = modifier.padding(horizontal = 12.dp)
                )

                Text(
                    text = state.exhibition.subTitle,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = modifier.padding(horizontal = 12.dp)
                )
            }


            item {
                Spacer(modifier.height(24.dp))
            }

            item {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.clock),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier.width(4.dp))
                    Text(
                        text = stringResource(
                            R.string.label_exhibition_spend_time,
                            state.exhibition.hours
                        ),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            item {
                Spacer(modifier.height(32.dp))
            }

            item {
                Text(
                    text = "前言",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier.height(4.dp))

                Text(
                    text = state.exhibition.description,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        lineHeight = 2.em,
                        lineBreak = LineBreak.Paragraph,

                        ),
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
            }

            item {
                Spacer(Modifier.height(32.dp))
            }

            item {
                Text(
                    text = stringResource(R.string.title_exhibit),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier.height(18.dp))

                ExhibitSimplifyItems(
                    modifier = Modifier
                        .heightIn(200.dp, 1200.dp)
                        .padding(horizontal = 12.dp),
                    navigateToExhibitDetailScreen = { index, _ ->
                        navigateToExhibitDetailScreen(index)
                    },
                    exhibits = state.exhibits
                )
            }

            item {
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}