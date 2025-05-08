package com.guide.ui.authorization

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.guide.BuildConfig
import com.guide.data.local.AuthorizationManager
import com.guide.data.remote.IUserService
import com.guide.ui.navArgs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.util.Timer
import java.util.UUID
import javax.inject.Inject
import kotlin.concurrent.fixedRateTimer
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

@HiltViewModel
class VerifyCodeScreenViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val userService: IUserService,
    val authorizationManager: AuthorizationManager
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

            VerifyCodeScreenEvent.GetSmsCode -> {
                viewModelScope.launch {
                    userService.getSmsCode(phoneNumber = navArgs.phoneNumber)
                    startTimer()
                }
            }

            is VerifyCodeScreenEvent.Login -> {
                viewModelScope.launch {
                    val response =
                        userService.login(
                            createJsonBodyString(
                                phoneNumber = state.value.phoneNumber,
                                smsCode = state.value.verifyCode
                            )
                        )
                    if (response.code == 200) {
                        authorizationManager.saveToken(response.data.accessToken)
                        event.callback.invoke()
                    } else {
                        Log.d("testing", "onEvent: ${response.msg}")
                    }
                }
            }

        }
    }

    /**
     *{"tenantId":"000000","username":"admin","password":"admin123","rememberMe":true,"uuid":"26d7774d9e9543b88a64a53e5dcd488e","code":"9","clientId":"e5cd7e4891bf95d1d19206ce24a7b32e","grantType":"password"}
     */


    private fun createJsonBodyString(phoneNumber: String, smsCode: String) =
        Gson().toJson(LoginBo(phoneNumber, smsCode))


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
    val phoneNumber: String = ""
)

data class LoginBo(
    val phoneNumber: String,
    val smsCode: String,
    val grantType: String = "sms",
    val clientId: String = BuildConfig.CLIENT_ID,
    val uuid: String = UUID.randomUUID().toString(),
    val tenantId: String = "000000"
)