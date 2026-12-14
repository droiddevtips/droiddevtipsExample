package com.mel182.blurexample.ui.radial

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import com.mel182.blurexample.R
import com.mel182.blurexample.ui.item.RequiresGradientBlur
import com.mel182.blurexample.ui.item.AppSlider
import com.mel182.blurexample.ui.item.BlurShapeDropdown
import com.mel182.blurexample.ui.item.BlurShapeOption

/**
 * Radial gradient blur composable
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun RadialGradientBlur(modifier: Modifier = Modifier) {

    RequiresGradientBlur(modifier = modifier) {

        var startRadius by remember { mutableFloatStateOf(0f) }
        var endRadius by remember { mutableFloatStateOf(15f) }
        var fallOffRadius by remember { mutableStateOf(Dp.Unspecified) }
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
                        blurRadiusSpec = BlurRadiusSpec.radialGradient(
                            startRadius = startRadius.dp,
                            endRadius = endRadius.dp,
                            center = DpOffset.Unspecified,
                            fallOffRadius = fallOffRadius
                        ),
                        edgeTreatment = BlurredEdgeTreatment(shape),
                        alpha = alpha
                    )
            )

            Column(
                modifier = Modifier
                    .padding(all = 16.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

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

                AppSlider(
                    value = if (fallOffRadius.isSpecified) fallOffRadius.value else 0f,
                    trackRange = 0f..360f,
                    title = stringResource(
                        R.string.fall_off_radius,
                        if (fallOffRadius.isSpecified) fallOffRadius.value.toInt() else 0
                    )
                ) { value ->
                    fallOffRadius = if (value == 0f) Dp.Unspecified else Dp(value)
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