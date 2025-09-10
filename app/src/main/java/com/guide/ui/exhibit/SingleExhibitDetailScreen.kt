package com.guide.ui.exhibit

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import com.guide.R
import com.guide.ui.components.ExhibitDetail
import com.guide.ui.destinations.ExhibitionDetailScreenRouteDestination
import com.guide.ui.destinations.MainScreenRouteDestination
import com.guide.ui.destinations.PhoneLoginScreenRouteDestination
import com.guide.ui.exhibition.ExhibitionDetailScreenNavArg
import com.guide.ui.player.GuideAudioMediaController
import com.guide.ui.player.GuideAudioViewModel
import com.guide.ui.player.UiEvent
import com.guide.ui.player.UiState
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
    val audioViewModel = hiltViewModel<GuideAudioViewModel>()
    val audioState = audioViewModel.uiState.collectAsStateWithLifecycle()
    val state = viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.init(
            onFailure = {
                navigator.navigate(PhoneLoginScreenRouteDestination)
            },
            onSuccess = { currentExhibit ->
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
                        .build(),
                    repeatMode = Player.REPEAT_MODE_ONE
                )
            }
        )
    }

    SingleExhibitDetailScreen(
        modifier,
        state = state.value,
        onNavigateBack = {
            navigator.navigate(MainScreenRouteDestination)
            if (audioViewModel.isPlaying) {
                audioViewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
            }
        },
        onExhibitionClick = { exhibitionId ->
            if (audioViewModel.isPlaying) {
                audioViewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
            }
            navigator.navigate(
                ExhibitionDetailScreenRouteDestination(
                    ExhibitionDetailScreenNavArg(exhibitionId)
                )
            )
        },
        progress = audioViewModel.progress,
        duration = audioViewModel.duration,
        isPlaying = audioViewModel.isPlaying,
        isLoading = audioState.value == UiState.Buffering,
        onPlayOrPause = {
            audioViewModel.bindUiEventToPlayer(UiEvent.PlayOrPause)
        },
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SingleExhibitDetailScreen(
    modifier: Modifier = Modifier,
    state: SingleExhibitDetailState,
    onNavigateBack: () -> Unit,
    onExhibitionClick: (Int) -> Unit,
    progress: Float,
    duration: Long,
    isPlaying: Boolean,
    isLoading: Boolean,
    onPlayOrPause: () -> Unit
) {
    val currentExhibit = state.exhibit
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
                modifier = Modifier
                    .heightIn(80.dp)
                    .fillMaxWidth()
                    .shadow(
                        1.dp,
                        spotColor = Color.Black.copy(.2f),
                        ambientColor = Color.Black.copy(.2f)
                    ),
                isDisplayNextIconButton = false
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