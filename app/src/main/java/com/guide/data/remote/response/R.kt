package com.guide.data.remote.response

import kotlinx.serialization.Serializable

@Serializable
data class R<T>(
    val data: T,
    val msg: String,
    val code: Int,
)
