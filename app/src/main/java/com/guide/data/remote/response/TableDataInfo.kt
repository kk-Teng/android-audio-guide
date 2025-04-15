package com.guide.data.remote.response

import kotlinx.serialization.Serializable

@Serializable
data class TableDataInfo<T>(
    val total: Long,
    val rows: List<T>,
    val code: Int,
    val msg: String,
)
