package com.guide.ui.exhibit

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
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
import com.guide.ui.destinations.PhoneLoginScreenRouteDestination
import com.guide.ui.exhibition.ExhibitionDetailScreenNavArg
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

data class SingleExhibitDetailScreenNavArgs(
    val exhibitId: Int,
)

@Destination(
    navArgsDelegate = SingleExhibitDetailScreenNavArgs::class
)
@Composable
fun SingleExhibitDetailScreenRoute(
    modifier: Modifier = Modifier,
    navigator: DestinationsNavigator
) {
    val viewModel = hiltViewModel<SingleExhibitDetailViewModel>()
    val state = viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.init(callback = {
            navigator.navigate(PhoneLoginScreenRouteDestination)
        })
    }

    SingleExhibitDetailScreen(
        modifier,
        state = state.value,
        onNavigateBack = {
            navigator.navigateUp()
        },
        onExhibitionClick = { exhibitionId ->
            navigator.navigate(
                ExhibitionDetailScreenRouteDestination(
                    ExhibitionDetailScreenNavArg(exhibitionId)
                )
            )
        },
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SingleExhibitDetailScreen(
    modifier: Modifier = Modifier,
    state: SingleExhibitDetailState,
    onNavigateBack: () -> Unit,
    onExhibitionClick: (Int) -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = stringResource(R.string.title_exhibit_detail))
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = null,
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.padding(paddingValues)
        ) {
            ExhibitDetail(
                modifier = Modifier,
                exhibit = state.exhibit,
                exhibitionTitle = state.exhibitionTitle,
                exhibitionPicUrl = state.exhibitionPicUrl,
                exhibitionSubTitle = state.exhibitionSubTitle,
                onExhibitionClick = { onExhibitionClick(state.exhibit.exhibitionId) },
            )
        }
    }
}