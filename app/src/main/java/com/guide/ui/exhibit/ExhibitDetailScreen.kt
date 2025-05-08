package com.guide.ui.exhibit

import android.util.Log
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerState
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import com.guide.R
import com.guide.ui.components.ExhibitDetail
import com.guide.ui.destinations.ExhibitionDetailScreenRouteDestination
import com.guide.ui.destinations.PhoneLoginScreenRouteDestination
import com.guide.ui.exhibition.ExhibitionDetailScreenNavArg
import com.guide.ui.loading.LoadingScreen
import com.guide.ui.loading.LoadingScreenManager
import com.guide.ui.player.GuideAudioMediaController
import com.guide.ui.player.GuideAudioViewModel
import com.guide.ui.player.UiEvent
import com.guide.ui.player.UiState
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.flow.collectLatest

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

    val audioViewModel = hiltViewModel<GuideAudioViewModel>()
    val audioState = audioViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.init(
            callback = {
                navigator.navigate(PhoneLoginScreenRouteDestination)
            }
        )
        Log.d("testing", "ExhibitDetailScreenRoute: moving")
        viewModel.state.collectLatest { st ->
            val mediaItems = st.exhibits.map {
                MediaItem.Builder()
                    .setUri(it.audioUrl)
                    .setMediaId(it.exhibitionId.toString())
                    .setMediaMetadata(
                        MediaMetadata
                            .Builder()
                            .setArtist(it.era)
                            .setTitle(it.title)
                            .setArtworkUri(it.picUrl.toUri())
                            .build()
                    )
                    .build()
            }.toList()
            Log.d("testing", "ExhibitDetailScreenRoute: ${st.exhibits}")
            audioViewModel.setMediaItems(mediaItems)
        }
    }

    ExhibitDetailScreen(
        modifier = modifier,
        onBackwardIconClick = {
            navigator.navigateUp()
            if (audioViewModel.isPlaying) {
                audioViewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
            }
        },
        onExhibitionClick = {
            navigator.navigate(
                ExhibitionDetailScreenRouteDestination(
                    ExhibitionDetailScreenNavArg(id = state.value.exhibitionId)
                )
            )
        },
        state = state.value,
        updateCurrentExhibitIndex = { index ->
            viewModel.updateCurrentExhibitIndex(index)
            audioViewModel.bindUiEventToPlayer(UiEvent.SelectedAudioChange(state.value.currentExhibitIndex))
        },
        progress = audioViewModel.progress,
        duration = audioViewModel.duration,
        isPlaying = audioViewModel.isPlaying,
        onPlayOrPause = {
            audioViewModel.bindUiEventToPlayer(UiEvent.SelectedAudioChange(state.value.currentExhibitIndex))
        },
        isLoading = audioState == UiState.Buffering,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExhibitDetailScreen(
    modifier: Modifier = Modifier,
    onBackwardIconClick: () -> Unit,
    onExhibitionClick: () -> Unit,
    state: ExhibitDetailScreenState,
    updateCurrentExhibitIndex: (Int) -> Unit,
    progress: Float,
    duration: Long,
    isPlaying: Boolean,
    onPlayOrPause: () -> Unit,
    isLoading: Boolean,
) {
    if (LoadingScreenManager.isLoading.value || state.currentExhibitIndex < 0) {
        LoadingScreen()
        return
    }
    val currentExhibit = state.exhibits[state.currentExhibitIndex]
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
        },
        bottomBar = {
            GuideAudioMediaController(
                progress = progress,
                duration = duration,
                imageUri = currentExhibit.picUrl,
                title = currentExhibit.title,
                subTitle = currentExhibit.era,
                isPlaying = isPlaying,
                isLoading = isLoading,
                onPlayOrPause = onPlayOrPause,
                onNextIconClick = { updateCurrentExhibitIndex(state.currentExhibitIndex + 1) },
                modifier = Modifier
                    .heightIn(80.dp)
                    .fillMaxWidth()
                    .shadow(
                        1.dp,
                        spotColor = Color.Black.copy(.2f),
                        ambientColor = Color.Black.copy(.2f)
                    )
            )
        }
    ) { paddingValues ->
        var pagerState = rememberPagerState { state.exhibits.size }
        LaunchedEffect(state.currentExhibitIndex, pagerState.currentPage) {
            Log.d("testing", "ExhibitDetailScreen: ${state.currentExhibitIndex} first")
            scrollTo(pagerState, state.currentExhibitIndex)
            updateCurrentExhibitIndex(pagerState.currentPage)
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

private suspend fun scrollTo(pagerState: PagerState, page: Int) {
    pagerState.animateScrollToPage(
        page,
        animationSpec = spring(
            stiffness = Spring.StiffnessVeryLow,
            dampingRatio = Spring.DampingRatioNoBouncy
        )
    )
}
