package com.guide.ui.player

import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.core.net.toUri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaveableApi
import androidx.lifecycle.viewmodel.compose.saveable
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import com.guide.common.toTime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

val dummyMediaItems = listOf(
    MediaItem
        .Builder()
        .setUri(
            "https://lv-sycdn.kuwo.cn/d7317e50036fc82a84c17ac4790dae36/68050e53/resource/30106/trackmedia/M5000031QUE91Lllm2.mp3?bitrate$128&from=vip"
        )
        .setMediaId("media-1")
        .setMediaMetadata(
            MediaMetadata
                .Builder()
                .setArtist("artist")
                .setTitle("title")
                .setArtworkUri("https://www.dpm.org.cn/Uploads/Picture/2024/09/29/s66f8ee2e2dc48.jpg".toUri())
                .setSubtitle("sub title")
                .build()
        )
        .build(),
    MediaItem
        .Builder()
        .setUri(
            "https://ra-sycdn.kuwo.cn/be69f3ead9038cdcbf1c679be3e8f576/680520df/resource/n1/128/98/87/2474261104.mp3?bitrate$128&from=vip"
        )
        .setMediaId("media-2")
        .setMediaMetadata(
            MediaMetadata
                .Builder()
                .setArtist("artist")
                .setTitle("title")
                .setArtworkUri("https://www.dpm.org.cn/Uploads/Picture/2024/09/29/s66f8ee2e2dc48.jpg".toUri())
                .setSubtitle("sub title")
                .build()
        )
        .build()
)

@OptIn(SavedStateHandleSaveableApi::class)
@HiltViewModel
class GuideAudioViewModel @Inject constructor(
    private val guideAudioListener: GuideAudioListener,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {


    var duration by savedStateHandle.saveable { mutableLongStateOf(0L) }
    var progress by savedStateHandle.saveable { mutableFloatStateOf(0f) }
    var progressString by savedStateHandle.saveable { mutableStateOf("") }
    var isPlaying by savedStateHandle.saveable { mutableStateOf(false) }

    private val _uiState: MutableStateFlow<UiState> = MutableStateFlow(UiState.Initial)
    val uiState = _uiState.asStateFlow()

    init {
        // init state from player
        initStateFromPlayer()
        guideAudioListener.setMediaItems(
            mediaItems = dummyMediaItems
        )
    }

    // bind events to player
    fun bindUiEventToPlayer(uiEvent: UiEvent) = viewModelScope.launch {
        when (uiEvent) {
            UiEvent.Backward -> {
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.Backward)
            }

            UiEvent.Forward -> {
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.Forward)
            }

            UiEvent.PlayOrPause -> {
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.PlayOrPause)
            }

            is UiEvent.SeekTo -> {
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.SeekTo)
            }

            UiEvent.SeekToNext -> {
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.SeekToNext)
            }

            is UiEvent.SelectedAudioChange -> {
                // TODO
            }

            is UiEvent.UpdateProgress -> {
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.UpdateProgress(progress = uiEvent.progress))
                progress = uiEvent.progress
            }
        }
    }


    private fun updateProgressAndProgressString(currentProgress: Long) {
        progress = if (currentProgress > 0) {
            currentProgress / duration.toFloat()
        } else {
            0f
        }
        progressString = currentProgress.toTime()
    }

    private fun initStateFromPlayer() =
        viewModelScope.launch {
            guideAudioListener.audioState.collectLatest { audioState ->
                when (audioState) {
                    is AudioState.Buffering -> {
                        updateProgressAndProgressString(audioState.progress)
                    }

                    is AudioState.CurrentPlaying -> {
                    }

                    AudioState.Initial -> {
                        _uiState.update { UiState.Initial }
                    }

                    is AudioState.Playing -> {
                        isPlaying = audioState.isPlaying
                    }

                    is AudioState.Progress -> {
                        updateProgressAndProgressString(audioState.progress)
                    }

                    is AudioState.Ready -> {
                        duration = audioState.duration
                        _uiState.update { UiState.Ready }
                    }
                }
            }
        }

    override fun onCleared() {
        viewModelScope.launch {
            guideAudioListener.onPlayerEvents(PlayerEvent.Stop)
        }
        super.onCleared()
    }


}

sealed interface UiEvent {
    object PlayOrPause : UiEvent
    data class SelectedAudioChange(val index: Int) : UiEvent
    data class SeekTo(val position: Float) : UiEvent
    object Backward : UiEvent
    object Forward : UiEvent
    object SeekToNext : UiEvent
    data class UpdateProgress(val progress: Float) : UiEvent
}

sealed class UiState {
    object Initial : UiState()
    object Ready : UiState()
}