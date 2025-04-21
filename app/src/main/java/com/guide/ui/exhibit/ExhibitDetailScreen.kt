package com.guide.ui.exhibit

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.guide.R
import com.guide.ui.components.ExhibitDetail
import com.guide.ui.destinations.ExhibitionDetailScreenRouteDestination
import com.guide.ui.exhibition.ExhibitionDetailScreenNavArg
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

data class ExhibitDetailScreenNavArgs(
    val exhibitionId: Int,
    val initPage: Int,
    val exhibitionPicUrl: String,
    val exhibitionTitle: String,
    val exhibitionSubTitle: String,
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

    LaunchedEffect(Unit) {
        viewModel.init()
    }

    ExhibitDetailScreen(
        modifier = modifier,
        onBackwardIconClick = {
            navigator.navigateUp()
        },
        onExhibitionClick = {
            navigator.navigate(
                ExhibitionDetailScreenRouteDestination(
                    ExhibitionDetailScreenNavArg(id = state.value.exhibitionId)
                )
            )
        },
        state = state.value
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExhibitDetailScreen(
    modifier: Modifier = Modifier,
    onBackwardIconClick: () -> Unit,
    onExhibitionClick: () -> Unit,
    state: ExhibitDetailScreenState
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
        var pagerState = rememberPagerState { state.exhibits.size }
        LaunchedEffect(state.initPage) {
            pagerState.animateScrollToPage(
                state.initPage,
                animationSpec = spring(
                    stiffness = Spring.StiffnessVeryLow,
                    dampingRatio = Spring.DampingRatioNoBouncy
                )
            )
        }
        VerticalPager(
            modifier = modifier.padding(paddingValues),
            state = pagerState,
        ) { index ->
            ExhibitDetail(
                exhibit = state.exhibits[index],
                modifier = Modifier.fillMaxSize(),
                exhibitionPicUrl = state.exhibitionPicUrl,
                exhibitionTitle = state.exhibitionTitle,
                exhibitionSubTitle = state.exhibitionSubTitle,
                onExhibitionClick = onExhibitionClick
            )
        }
    }
}

