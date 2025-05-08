package com.guide.ui.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.guide.R
import com.guide.model.Exhibition
import com.guide.ui.components.ExhibitSimplifyItems
import com.guide.ui.components.exhibitions
import com.guide.ui.destinations.ExhibitionDetailScreenRouteDestination
import com.guide.ui.destinations.PhoneLoginScreenRouteDestination
import com.guide.ui.destinations.SingleExhibitDetailScreenRouteDestination
import com.guide.ui.exhibit.SingleExhibitDetailScreenNavArgs
import com.guide.ui.exhibition.ExhibitionDetailScreenNavArg
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.launch

enum class SearchTab {
    EXHIBITION, EXHIBIT
}

val searchTabs = SearchTab.entries

data class SearchScreenRouteNavArgs(val searchText: String)

@Destination(
    navArgsDelegate = SearchScreenRouteNavArgs::class
)
@Composable
fun SearchScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {
    val viewModel = hiltViewModel<SearchScreenViewModel>()
    val state = viewModel.state.collectAsStateWithLifecycle()

    SearchScreen(
        modifier = modifier,
        navigateToExhibitionDetailScreen = {
            navigator.navigate(
                ExhibitionDetailScreenRouteDestination(
                    ExhibitionDetailScreenNavArg(id = it.exhibitionId)
                )
            )
        },
        onBackwardIconClick = {
            navigator.navigateUp()
        },
        navigateToExhibitDetailScreen = { _, exhibitId ->
            if (!viewModel.authorizationManager.hasLogin()) {
                navigator.navigate(PhoneLoginScreenRouteDestination)
                return@SearchScreen
            }
            navigator.navigate(
                SingleExhibitDetailScreenRouteDestination(
                    SingleExhibitDetailScreenNavArgs(exhibitId = exhibitId)
                )
            )
        },
        state.value
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    navigateToExhibitionDetailScreen: (Exhibition) -> Unit,
    onBackwardIconClick: () -> Unit,
    navigateToExhibitDetailScreen: (Int, Int) -> Unit,
    state: SearchScreenState
) {
    val pagerState = rememberPagerState { searchTabs.size }
    val coroutineScope = rememberCoroutineScope()
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = stringResource(R.string.title_search_result)) },
                navigationIcon = {
                    IconButton(
                        onClick = onBackwardIconClick
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 12.dp)
                .fillMaxSize()
        ) {
            SearchContentIndicator(
                exhibitionCount = state.exhibitions.size,
                exhibitCount = state.exhibits.size,
                currentPage = pagerState.currentPage,
                onIndicatorClick = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(it.ordinal)
                    }
                }
            )
            Spacer(modifier.height(24.dp))
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.Top
            ) { index ->
                if (searchTabs[index] == SearchTab.EXHIBITION) {
                    LazyColumn {
                        exhibitions(
                            exhibitions = state.exhibitions.map {
                                Exhibition(
                                    title = it.title,
                                    subTitle = it.subTitle,
                                    picUrl = it.picUrl,
                                    exhibitionId = it.exhibitionId
                                )
                            },
                            navigateToExhibitionDetailScreen = navigateToExhibitionDetailScreen
                        )
                    }
                } else {
                    ExhibitSimplifyItems(
                        exhibits = state.exhibits,
                        navigateToExhibitDetailScreen = navigateToExhibitDetailScreen
                    )
                }
            }
        }
    }
}

@Composable
fun SearchContentIndicator(
    modifier: Modifier = Modifier,
    exhibitionCount: Int,
    exhibitCount: Int,
    currentPage: Int,
    onIndicatorClick: (SearchTab) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        modifier = modifier
    ) {
        Text(
            modifier = Modifier.clickable { onIndicatorClick(SearchTab.EXHIBITION) },
            text = stringResource(R.string.tab_exhibition, exhibitionCount),
            color = if (searchTabs[currentPage] == SearchTab.EXHIBITION)
                MaterialTheme.colorScheme.primary
            else Color.Unspecified
        )
        Text(
            modifier = Modifier.clickable { onIndicatorClick(SearchTab.EXHIBIT) },
            text = stringResource(R.string.tab_exhibit, exhibitCount),
            color = if (searchTabs[currentPage] == SearchTab.EXHIBIT) MaterialTheme.colorScheme.primary else Color.Unspecified
        )
    }
}