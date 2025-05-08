package com.guide.ui.player

import android.util.Log
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class GuideAudioListener @Inject constructor(
    private val exoPlayer: Player
) : Player.Listener {

    private val _audioState: MutableStateFlow<AudioState> = MutableStateFlow(AudioState.Initial)
    val audioState = _audioState.asStateFlow()

    private var job: Job = Job()
    private val progressJobCoroutine = CoroutineScope(job)

    init {
        exoPlayer.addListener(this)
    }

    fun setMediaItem(mediaItem: MediaItem) {
        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.repeatMode = Player.REPEAT_MODE_ONE
        exoPlayer.prepare()
    }

    suspend fun onPlayerEvents(
        playerEvent: PlayerEvent,
    ) {
        when (playerEvent) {
            PlayerEvent.Backward -> exoPlayer.seekBack()
            PlayerEvent.Forward -> exoPlayer.seekForward()
            PlayerEvent.PlayOrPause -> playOrPause()

            // 同样的功能为什么写两次
            is PlayerEvent.SeekTo -> exoPlayer.seekTo(playerEvent.seekToPosition)
            PlayerEvent.SeekToNext -> exoPlayer.seekToNext()
            is PlayerEvent.SelectedAudioChange -> {
                Log.d("testing", "onPlayerEvents: ${playerEvent.selectedAudioIndex}")
                if (playerEvent.selectedAudioIndex < 0)
                    return
                if (playerEvent.selectedAudioIndex == exoPlayer.currentMediaItemIndex) {
                    playOrPause()
                } else {
                    exoPlayer.seekToDefaultPosition(playerEvent.selectedAudioIndex)
                    _audioState.update { AudioState.Playing(true) }
                    exoPlayer.playWhenReady = true
                    exoPlayer.prepare()
                    startProgressUpdate()
                }
            }

            PlayerEvent.Stop -> {
                stopProgressUpdate()
            }

            is PlayerEvent.UpdateProgress -> exoPlayer.seekTo(
                (exoPlayer.duration * playerEvent.progress).toLong()
            )
        }
    }

    override fun onPlaybackStateChanged(playbackState: Int) {
        if (playbackState == Player.STATE_BUFFERING) {
            _audioState.update { AudioState.Buffering(exoPlayer.currentPosition) }
        }
        if (playbackState == Player.STATE_READY) {
            _audioState.update { AudioState.Ready(exoPlayer.duration) }
        }
    }

    override fun onIsPlayingChanged(isPlaying: Boolean) {
        Log.d("testing", "onIsPlayingChanged: $isPlaying")
        _audioState.update { AudioState.Playing(isPlaying = isPlaying) }
        _audioState.update { AudioState.CurrentPlaying(exoPlayer.currentMediaItemIndex) }
        if (isPlaying) {
            progressJobCoroutine.launch(Dispatchers.Main) {
                startProgressUpdate()
            }
        } else {
            stopProgressUpdate()
        }
    }

    private suspend fun playOrPause() = with(exoPlayer) {
        if (isPlaying) {
            pause()
            stopProgressUpdate()
        } else {
            play()
            startProgressUpdate()
        }
    }


    private suspend fun startProgressUpdate() = job.run {
        _audioState.update { AudioState.Playing(true) }
        while (true) {
            delay(500)
            _audioState.update { AudioState.Progress(exoPlayer.currentPosition) }
        }
    }

    private fun stopProgressUpdate() {
        job.cancel()
        _audioState.update { AudioState.Playing(false) }
    }

    fun setMediaItems(mediaItems: List<MediaItem>) {
        exoPlayer.setMediaItems(mediaItems)
//        exoPlayer.prepare()
    }

}

sealed interface PlayerEvent {
    object PlayOrPause : PlayerEvent
    data class SelectedAudioChange(val selectedAudioIndex: Int) : PlayerEvent
    object SeekToNext : PlayerEvent
    object Backward : PlayerEvent
    object Forward : PlayerEvent
    data class SeekTo(val seekToPosition: Long) : PlayerEvent
    object Stop : PlayerEvent
    data class UpdateProgress(val progress: Float) : PlayerEvent
}

sealed interface AudioState {
    object Initial : AudioState
    data class Ready(val duration: Long) : AudioState
    data class Progress(val progress: Long) : AudioState
    data class Buffering(val progress: Long) : AudioState
    data class Playing(val isPlaying: Boolean) : AudioState
    data class CurrentPlaying(val mediaItemIndex: Int) : AudioState
}
