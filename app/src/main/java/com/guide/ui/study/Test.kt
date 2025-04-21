package com.guide.ui.study

import android.annotation.SuppressLint
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.DurationUnit

@SuppressLint("DefaultLocale")
fun main() {
    val totalDuration = 1442000
    val minutes = totalDuration.milliseconds.toLong(DurationUnit.MINUTES)
    val seconds = (totalDuration.milliseconds - minutes.minutes).toLong(DurationUnit.SECONDS)
    println(String.format("%02d:%02d", minutes, seconds))
}
