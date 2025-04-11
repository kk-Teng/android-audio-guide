package com.guide.ui.study

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextAlign

@SuppressLint("UnusedBoxWithConstraintsScope")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyScreen(modifier: Modifier = Modifier) {

    var contentHeightPercent by remember { mutableFloatStateOf(.45f) }
    val scrollState = rememberScrollState()

    Log.d(
        "scrolling",
        "forward: ${scrollState.lastScrolledForward}, backward: ${scrollState.lastScrolledBackward}"
    )


    val scrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                val delta = available.y.toInt()
                if (contentHeightPercent < .6f && delta <= 0) {
                    contentHeightPercent += .01f
                    return Offset.Zero
                }
                return super.onPreScroll(available, source)
            }
        }
    }

    BoxWithConstraints(
        modifier = modifier.nestedScroll(connection = scrollConnection)
    ) {
        val screenWidth = maxWidth
        val screenHeight = maxHeight

        Box(
            modifier = Modifier
                .width(screenWidth)
                .height(screenHeight)
                .background(Color.Yellow)
        ) {}

        Box(
            modifier = Modifier
                .width(screenWidth)
                .height(screenHeight * .55f)
                .background(Color.Black)
        ) {}

        Box(
            modifier = Modifier
                .width(screenWidth)
                .height(screenHeight * contentHeightPercent)
                .align(Alignment.BottomCenter)
                .background(Color.Red)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth()
                    .verticalScroll(state = scrollState)
                    .animateContentSize(),
            ) {
                (1..20).forEach { i ->
                    Text(
                        text = "world${i}",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

}

