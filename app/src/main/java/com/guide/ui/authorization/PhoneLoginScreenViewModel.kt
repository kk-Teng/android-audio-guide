package com.guide.ui.authorization

import androidx.lifecycle.ViewModel
import com.guide.common.PHONE_NUMBER_REGEX
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.regex.Pattern
import javax.inject.Inject

@HiltViewModel
class PhoneLoginScreenViewModel @Inject constructor(
) : ViewModel() {

    private val _state = MutableStateFlow(AuthorizationScreenState())
    val state = _state.asStateFlow()

    fun updateAndVerifyPhoneNumber(phoneNumber: String) {
        _state.update {
            it.copy(
                phoneNumber = phoneNumber,
                isNotValidPhoneNumber = validatePhoneNumber(phoneNumber)
            )
        }
    }

    private fun validatePhoneNumber(phoneNumber: String): Boolean {
        return phoneNumber.isNotEmpty() && !Pattern.compile(PHONE_NUMBER_REGEX).matcher(phoneNumber)
            .matches()
    }

}

data class AuthorizationScreenState(
    val phoneNumber: String = "",
    val isNotValidPhoneNumber: Boolean = false
)