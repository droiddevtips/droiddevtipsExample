package com.mel182.blurexample.ui.item

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

/**
 * Custom offset composable slider
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun OffsetSlider(
    modifier: Modifier = Modifier,
    value: DpOffset = DpOffset.Zero,
    xRange: ClosedFloatingPointRange<Float> = -100f..100f,
    yRange: ClosedFloatingPointRange<Float> = -100f..100f,
    xTitle: String = "",
    yTitle: String = "",
    onValueChange: (DpOffset) -> Unit
) {

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Column {
            val xSliderState = key(xRange) {
                rememberSliderState(value = value.x.value.coerceIn(xRange), trackRange = xRange)
            }
            if (xTitle.isNotBlank()) {
                Text(xTitle)
            }
            Slider(
                state = xSliderState,
                modifier = Modifier,
                onValueChange = {
                    xSliderState.value = it
                    onValueChange(value.copy(x = Dp(it)))
                }
            )
        }

        Column {
            val ySliderState = key(yRange) {
                rememberSliderState(value = value.y.value.coerceIn(yRange), trackRange = yRange)
            }
            if (yTitle.isNotBlank()) {
                Text(yTitle)
            }
            Slider(
                state = ySliderState,
                modifier = Modifier,
                onValueChange = {
                    ySliderState.value = it
                    onValueChange(value.copy(y = Dp(it)))
                }
            )
        }
    }
}