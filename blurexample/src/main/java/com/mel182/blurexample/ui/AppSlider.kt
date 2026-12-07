package com.mel182.blurexample.ui

import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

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