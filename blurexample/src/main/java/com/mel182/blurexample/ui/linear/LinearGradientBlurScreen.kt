package com.mel182.blurexample.ui.linear

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.mel182.blurexample.R
import com.mel182.blurexample.ui.item.BlurShapeDropdown
import com.mel182.blurexample.ui.item.BlurShapeOption
import com.mel182.blurexample.ui.item.RequiresGradientBlur
import com.mel182.blurexample.ui.item.AppSlider
import com.mel182.blurexample.ui.item.OffsetSliderContainer

/**
 * Linear gradient blur screen
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun LinearGradientBlurScreen(modifier: Modifier = Modifier) {

    RequiresGradientBlur(modifier = modifier) {

        var size by remember { mutableStateOf(IntSize.Zero) }
        var startOffset by remember { mutableStateOf(DpOffset(x = 0.dp, y = 0.dp)) }
        var endOffset by remember { mutableStateOf(DpOffset(x = 0.dp, y = 35.dp)) }
        var startRadius by remember { mutableStateOf(0.dp) }
        var endRadius by remember { mutableStateOf(32.dp) }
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
                    .onSizeChanged {
                        Log.i("23", "Size: $it")
                        size = it
                        endOffset = DpOffset(size.width.dp, size.height.dp)
                    }
                    .then(
                        if (size != IntSize.Zero) {
                            Modifier.blur(
                                blurRadiusSpec = BlurRadiusSpec.linearGradient(
                                    start = startOffset,
                                    end = endOffset,
                                    startRadius = startRadius,
                                    endRadius = endRadius,
                                ),
                                edgeTreatment = BlurredEdgeTreatment(shape),
                                alpha = alpha
                            )
                        } else {
                            Modifier
                        }
                    )

            )

            Column(
                modifier = Modifier
                    .padding(all = 16.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                OffsetSliderContainer(
                    modifier = Modifier.fillMaxWidth(),
                    title = "Start offset",
                    offset = startOffset,
                    xRange = 0f..size.width.toFloat(),
                    yRange = 0f..size.height.toFloat(),
                    xRangeTitle = "X: ${"%.1f".format(startOffset.x.value)} dp",
                    yRangeTitle = "Y: ${"%.1f".format(startOffset.y.value)} dp"
                ) { newOffset ->
                    startOffset = newOffset
                }

                OffsetSliderContainer(
                    modifier = Modifier.fillMaxWidth(),
                    title = "End offset",
                    offset = endOffset,
                    xRange = 0f..size.width.toFloat(),
                    yRange = 0f..size.height.toFloat(),
                    xRangeTitle = "X: ${"%.1f".format(endOffset.x.value)} dp",
                    yRangeTitle = "Y: ${"%.1f".format(endOffset.y.value)} dp"
                ) { newOffset ->
                    endOffset = newOffset
                }

                AppSlider(
                    value = startRadius.value,
                    trackRange = 0f..360f,
                    title = stringResource(R.string.blur_start_radius, startRadius.value.toInt())
                ) { value ->
                    startRadius = value.dp
                }

                AppSlider(
                    value = endRadius.value,
                    trackRange = 0f..360f,
                    title = stringResource(R.string.blur_end_radius, endRadius.value.toInt())
                ) { value ->
                    endRadius = value.dp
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
