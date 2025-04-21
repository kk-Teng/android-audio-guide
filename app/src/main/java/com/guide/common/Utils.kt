package com.guide.common

import android.annotation.SuppressLint
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.DurationUnit

const val PHONE_NUMBER_REGEX = "^(13|14|15|16|17|18|19)\\d{9}$"
const val VALIDATE_CODE_TIME_OUT_VALUE = 30
const val VALIDATE_CODE_LENGTH = 4

@SuppressLint("DefaultLocale")
fun Long.toTime(): String  {
    val minutes = this.milliseconds.toLong(DurationUnit.MINUTES)
    val seconds = (this.milliseconds - minutes.minutes).toLong(DurationUnit.SECONDS)
    return String.format("%02d:%02d", minutes, seconds)
}