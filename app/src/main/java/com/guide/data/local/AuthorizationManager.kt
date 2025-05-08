package com.guide.data.local

import android.content.SharedPreferences

class AuthorizationManager(
    val preference: SharedPreferences
) {

    private val tokenKey = "token"

    fun getToken(): String = preference.getString(tokenKey, "").toString()

    fun saveToken(token: String) {
        preference.edit().apply {
            putString(tokenKey, token);
            apply()
        }
    }

    fun hasLogin(): Boolean {
        val token = getToken()
        return token.isNotEmpty() || token.isNotBlank()
    }

}