package com.guide.ui.authorization

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.guide.ui.navArgs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Timer
import javax.inject.Inject
import kotlin.concurrent.fixedRateTimer
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

class VerifyCodeScreenViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(VerifyCodeScreenState())
    private lateinit var timer: Timer
    private val navArgs = savedStateHandle.navArgs<VerifyCodeScreenRouteNavArgs>()

    val state = _state.asStateFlow()


    fun onEvent(event: VerifyCodeScreenEvent) {
        when (event) {
            is VerifyCodeScreenEvent.VerifyCodeValueChange -> {
                _state.update {
                    it.copy(verifyCode = event.verifyCode)
                }
            }

            VerifyCodeScreenEvent.StartTimer -> {
                startTimer()
            }
        }
    }

    init {
        _state.update {
            it.copy(phoneNumber = navArgs.phoneNumber)
        }
    }

    private fun startTimer() {
        timer = fixedRateTimer(initialDelay = 1000L, period = 1000L) {
            _state.update {
                if (it.duration <= 0.seconds) {
                    timer.cancel()
                    it.copy(duration = 30.seconds, isTimerCounting = false)
                } else {
                    it.copy(
                        duration = it.duration.minus(1.seconds),
                        isTimerCounting = true
                    )
                }
            }
        }
    }

}

// isTimerCounting要设定为true, 否则跳转到verify screen时将有一瞬间可以点击
data class VerifyCodeScreenState(
    val verifyCode: String = "",
    val duration: Duration = 30.seconds,
    val isTimerCounting: Boolean = true,
    val phoneNumber: String =  ""
)
