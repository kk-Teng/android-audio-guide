package com.guide.ui.authorization

sealed class VerifyCodeScreenEvent {
    data class VerifyCodeValueChange(val verifyCode: String) : VerifyCodeScreenEvent()
    object GetSmsCode : VerifyCodeScreenEvent()
    data class Login(val callback: () -> Unit): VerifyCodeScreenEvent()
}