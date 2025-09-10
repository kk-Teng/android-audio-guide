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
import androidx.compose.runtime.rememberCoroutineScope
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
import kotlinx.coroutines.launch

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
    }

    if (LoadingScreenManager.isLoading.value) {
        LoadingScreen()
        return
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
            if (audioViewModel.isPlaying) {
                audioViewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
            }
        },
        state = state.value,
        updateCurrentExhibitIndex = { index ->
            viewModel.updateCurrentExhibitIndex(index)
            val currentExhibit = state.value.exhibits[index]
            audioViewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
            audioViewModel.setMediaItem(
                MediaItem.Builder()
                    .setUri(currentExhibit.audioUrl)
                    .setMediaId(currentExhibit.audioUrl)
                    .setMediaMetadata(
                        MediaMetadata
                            .Builder()
                            .setArtist(currentExhibit.era)
                            .setTitle(currentExhibit.title)
                            .setArtworkUri(currentExhibit.picUrl.toUri())
                            .build()
                    )
                    .build()
            )
        },
        progress = audioViewModel.progress,
        duration = audioViewModel.duration,
        isPlaying = audioViewModel.isPlaying,
        onPlayOrPause = {
            audioViewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
        },
        isLoading = audioState == UiState.Buffering,
        audioState = audioState.value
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
    audioState: UiState
) {
    if (LoadingScreenManager.isLoading.value || state.currentExhibitIndex < 0) {
        LoadingScreen()
        return
    }
    val currentExhibit = state.exhibits[state.currentExhibitIndex]
    val scope = rememberCoroutineScope()
    val pagerState =
        rememberPagerState(initialPage = state.currentExhibitIndex) { state.exhibits.size }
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
                onNextIconClick = {
                    val index = (state.currentExhibitIndex + 1).mod(state.exhibits.size)
                    scope.launch { scrollTo(pagerState, index) }
                },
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
        LaunchedEffect(pagerState.currentPage) {
            Log.d("testing", "ExhibitDetailScreen: ${pagerState.currentPage}")
            updateCurrentExhibitIndex(pagerState.currentPage)
        }
        LaunchedEffect(audioState) {
            launch {
                if (audioState == UiState.END) {
                    scope.launch {
                        scrollTo(
                            pagerState,
                            (state.currentExhibitIndex + 1).mod(state.exhibits.size)
                        )
                    }
                }
            }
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
        pageOffsetFraction = 0f,
        animationSpec = spring(
            stiffness = Spring.StiffnessVeryLow,
            dampingRatio = Spring.DampingRatioNoBouncy
        )
    )
}
