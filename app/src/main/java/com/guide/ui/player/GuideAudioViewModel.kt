package com.guide.ui.player

import android.util.Log
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaveableApi
import androidx.lifecycle.viewmodel.compose.saveable
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import com.guide.common.toTime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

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
    }

    fun setMediaItem(mediaItem: MediaItem, repeatMode: Int = Player.REPEAT_MODE_OFF) {
        guideAudioListener.setMediaItem(mediaItem, repeatMode)
    }

    fun setMediaItems(mediaItems: List<MediaItem>) {
        guideAudioListener.setMediaItems(mediaItems)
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
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.SeekTo(-1))
            }

            UiEvent.SeekToNext -> {
                guideAudioListener.onPlayerEvents(playerEvent = PlayerEvent.SeekToNext)
            }

            is UiEvent.SelectedAudioChange -> {
                Log.d("testing", "bindUiEventToPlayer: ${uiEvent.index}")
                guideAudioListener.onPlayerEvents(
                    playerEvent = PlayerEvent.SelectedAudioChange(
                        uiEvent.index
                    )
                )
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
                        _uiState.update { UiState.Buffering }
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

                    AudioState.END -> {
                        _uiState.update { UiState.END }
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
    object Buffering : UiState()
    object END : UiState()
}