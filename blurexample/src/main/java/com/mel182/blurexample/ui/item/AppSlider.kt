package com.mel182.blurexample.ui.item

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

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

    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
            .padding(all = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        val sliderState = key(trackRange) {
            rememberSliderState(value = value.coerceIn(trackRange), trackRange = trackRange)
        }

        val target = value.coerceIn(trackRange) // Keep the slider in sync when the value is changed programmatically
        if (sliderState.value != target) sliderState.value = target
        if (title.isNotBlank()) {
            Text(title)
        }
        Slider(
            state = sliderState,
            modifier = Modifier,
            onValueChange = {
                sliderState.value = it
                onValueChange(it)
            }
        )
    }
}

@Composable
fun AppSlider(
    modifier: Modifier = Modifier,
    value: Int = 0,
    trackRange: ClosedFloatingPointRange<Float> = 0f..1f,
    title: String = "",
    onValueChange: (Int) -> Unit
) {

    val sliderState = key(trackRange) {
        rememberSliderState(value = value.toFloat().coerceIn(trackRange), trackRange = trackRange)
    }
    val target = value.toFloat().coerceIn(trackRange)
    if (sliderState.value != target) sliderState.value = target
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