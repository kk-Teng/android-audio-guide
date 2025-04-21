package com.guide.ui.authorization

sealed class VerifyCodeScreenEvent {
    data class VerifyCodeValueChange(val verifyCode: String) : VerifyCodeScreenEvent()
    data object StartTimer: VerifyCodeScreenEvent()
}