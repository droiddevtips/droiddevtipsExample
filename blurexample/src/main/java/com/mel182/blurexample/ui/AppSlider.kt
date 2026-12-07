package com.mel182.blurexample.ui

import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Custom composable sliders that can be used within the entire application
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun AppSlider(
    modifier: Modifier = Modifier,
    value: Float = 0f,
    trackRange: ClosedFloatingPointRange<Float> = 0f..1f,
    title: String = "",
    onValueChange: (Float) -> Unit
) {

    val sliderState = rememberSliderState(value = value, trackRange = trackRange)
    if (title.isNotBlank()) {
        Text(title)
    }
    Slider(
        state = sliderState,
        modifier = modifier,
        onValueChange = {
            sliderState.value = it
            onValueChange(it)
        }
    )
}

@Composable
fun AppSlider(
    modifier: Modifier = Modifier,
    value: Int = 0,
    trackRange: ClosedFloatingPointRange<Float> = 0f..1f,
    title: String = "",
    onValueChange: (Int) -> Unit
) {

    val sliderState = rememberSliderState(value = value.toFloat(), trackRange = trackRange)
    if (title.isNotBlank()) {
        Text(title)
    }
    Slider(
        state = sliderState,
        modifier = modifier,
        onValueChange = {
            sliderState.value = it
            onValueChange(it.toInt())
        }
    )
}