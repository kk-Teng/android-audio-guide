package com.guide.data.remote.response

import com.google.gson.annotations.SerializedName

data class LoginVo(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("expire_in") val expireIn: Long,
)
