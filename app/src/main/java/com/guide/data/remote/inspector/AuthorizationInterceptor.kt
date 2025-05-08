package com.guide.data.remote.inspector

import android.util.Log
import com.guide.BuildConfig
import com.guide.data.local.AuthorizationManager
import okhttp3.Interceptor
import okhttp3.Response

class AuthorizationInterceptor(
    val authorizationManager: AuthorizationManager
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        Log.d("testing", "intercept: ${chain.request().url.toUrl()}")
        return chain.proceed(
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer ${authorizationManager.getToken()}")
                .addHeader("clientid", BuildConfig.CLIENT_ID)
                .build()
        )
    }
}