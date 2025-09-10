package com.guide.ui.main

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.guide.R
import com.guide.model.Exhibition
import com.guide.ui.components.SearchTextField
import com.guide.ui.components.exhibitions
import com.guide.ui.destinations.ExhibitionDetailScreenRouteDestination
import com.guide.ui.destinations.QRCodeScannerScreenRouteDestination
import com.guide.ui.destinations.SearchScreenRouteDestination
import com.guide.ui.exhibition.ExhibitionDetailScreenNavArg
import com.guide.ui.loading.LoadingScreen
import com.guide.ui.loading.LoadingScreenManager
import com.guide.ui.search.SearchScreenRouteNavArgs
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import androidx.compose.runtime.getValue


@Destination(start = true)
@Composable
fun MainScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {

    val viewModel = hiltViewModel<MainScreenViewModel>()
//    val state = viewModel.state.collectAsStateWithLifecycle()
    val state by viewModel.state.collectAsStateWithLifecycle()

    if (LoadingScreenManager.isLoading.value) {
        LoadingScreen()
        return
    }

    MainScreen(
        modifier = modifier,
        navigateToExhibitionDetailScreen = { exhibition ->
            navigator.navigate(
                ExhibitionDetailScreenRouteDestination(
                    ExhibitionDetailScreenNavArg(
                        id = exhibition.exhibitionId,
                    )
                )
            )
        },
        navigateToSearchScreen = { searchValue ->
            navigator.navigate(
                SearchScreenRouteDestination(
                    SearchScreenRouteNavArgs(searchValue)
                )
            )
        },
        navigateToQrCodeScreen = {
            navigator.navigate(QRCodeScannerScreenRouteDestination)
        },
        onEvent = viewModel::onEvent,
        state = state
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    navigateToExhibitionDetailScreen: (Exhibition) -> Unit,
    navigateToSearchScreen: (String) -> Unit,
    navigateToQrCodeScreen: () -> Unit,
    onEvent: (MainScreenEvent) -> Unit,
    state: MainScreenState,
) {
    Scaffold(
        topBar = {
            MainScreenTopAppBar()
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 12.dp)
        ) {
            item {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SearchTextField(
                        search = state.searchValue,
                        onSearchValueChange = { onEvent(MainScreenEvent.OnSearchValueChange(it)) },
                        onEnterComplete = {
                            navigateToSearchScreen(state.searchValue)
                            onEvent(MainScreenEvent.OnSearchValueChange(""))
                        }
                    )
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .border(
                                1.dp,
                                color = Color.Black,
                                shape = RoundedCornerShape(2)
                            )
                            .padding(16.dp)
                            .clickable {
                                navigateToQrCodeScreen()
                            }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.scan),
                            contentDescription = null
                        )
                    }
                }
            }

            item {
                Spacer(modifier.height(32.dp))
            }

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
    }
}