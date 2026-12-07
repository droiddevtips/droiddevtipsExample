package com.mel182.blurexample.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.blur.BlurRadiusSpec
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.mel182.blurexample.R

/**
 * Linear gradient blur screen
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun LinearGradientBlurScreen(modifier: Modifier = Modifier) {

    RequiresGradientBlur(modifier = modifier) {

        var startOffset by remember { mutableStateOf(DpOffset(x = 0.dp, y = 164.dp)) }
        var endOffset by remember { mutableStateOf(DpOffset(x = 0.dp, y = 31.2.dp)) }
        var startRadius by remember { mutableFloatStateOf(0f) }
        var endRadius by remember { mutableFloatStateOf(309f) }
        var alpha by remember { mutableFloatStateOf(1f) }
        var selectedShape by rememberSaveable { mutableStateOf(BlurShapeOption.Rectangle) }
        val shape = selectedShape.shape

        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(state = rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.image),
                contentDescription = null,
                modifier = Modifier
                    .padding(top = 25.dp)
                    .width(350.dp)
                    .aspectRatio(9f / 7f)
                    .blur(
                        blurRadiusSpec = BlurRadiusSpec.linearGradient(
                            start = startOffset,
                            end = endOffset,
                            startRadius = startRadius.dp,
                            endRadius = endRadius.dp,
                        ),
                        edgeTreatment = BlurredEdgeTreatment(shape),
                        alpha = alpha
                    )
            )

            Column(
                modifier = Modifier
                    .padding(all = 16.dp)
                    .padding(horizontal = 16.dp)
            ) {

                OffsetSlider(
                    value = startOffset,
                    xRange = 0f..150f,
                    yRange = 0f..300f,
                    xTitle = "start x: ${"%.1f".format(startOffset.x.value)} dp",
                    yTitle = "start y: ${"%.1f".format(startOffset.y.value)} dp",
                ) { newOffset ->
                    startOffset = newOffset
                }

                OffsetSlider(
                    value = endOffset,
                    xRange = 0f..150f,
                    yRange = 0f..300f,
                    xTitle = "end x: ${"%.1f".format(endOffset.x.value)} dp",
                    yTitle = "end y: ${"%.1f".format(endOffset.y.value)} dp",
                ) { newOffset ->
                    endOffset = newOffset
                }

                AppSlider(
                    value = startRadius,
                    trackRange = 0f..360f,
                    title = stringResource(R.string.blur_start_radius, startRadius.toInt())
                ) { value ->
                    startRadius = value
                }

                AppSlider(
                    value = endRadius,
                    trackRange = 0f..360f,
                    title = stringResource(R.string.blur_end_radius, endRadius.toInt())
                ) { value ->
                    endRadius = value
                }

                BlurShapeDropdown(
                    selected = selectedShape,
                    onSelected = {

                        val maxValue = maxOf(endRadius, startRadius)
                        startRadius = maxValue
                        endRadius = maxValue

                        selectedShape = it
                    }
                )
            }
        }
    }
}
