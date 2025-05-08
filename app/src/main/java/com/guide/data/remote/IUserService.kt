package com.guide.data.remote

import com.guide.BuildConfig
import com.guide.data.remote.response.LoginVo
import com.guide.data.remote.response.R
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface IUserService {

    @POST("/auth/login")
    suspend fun login(
        @Body body: String,
        @Header("clientid") clientId: String = BuildConfig.CLIENT_ID,
    ): R<LoginVo>

    @GET("/resource/sms/code")
    suspend fun getSmsCode(@Query("phonenumber") phoneNumber: String)
}