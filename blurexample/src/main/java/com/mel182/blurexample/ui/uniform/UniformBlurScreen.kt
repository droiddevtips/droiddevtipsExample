package com.mel182.blurexample.ui.uniform

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.blur.BlurRadiusSpec
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mel182.blurexample.R
import com.mel182.blurexample.ui.item.AppSlider
import com.mel182.blurexample.ui.item.BlurShapeOption

/**
 * Uniform blur screen composable
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun UniformBlurScreen(modifier: Modifier = Modifier) {

    var radius by remember { mutableIntStateOf(24) }
    var alpha by remember { mutableFloatStateOf(1f) }

    Box(modifier = modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.image),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 25.dp)
                .width(350.dp)
                .aspectRatio(9f / 7f)
                .blur(
                    blurRadiusSpec = BlurRadiusSpec.uniform(radius.dp),
                    edgeTreatment = BlurredEdgeTreatment(BlurShapeOption.Rectangle.shape),
                    alpha = alpha
                ).align(alignment = Alignment.TopCenter)
        )

        Column(
            modifier = Modifier
                .padding(all = 16.dp)
                .align(alignment = Alignment.BottomCenter)
                .padding(horizontal = 16.dp)
        ) {

            AppSlider(
                value = radius,
                trackRange = 0f..38f,
                title = stringResource(
                    R.string.radius,
                    radius
                )
            ) { value ->
                radius = value
            }

            AppSlider(
                value = alpha,
                trackRange = 0f..1f,
                title = stringResource(
                    R.string.blur_alpha,
                    (alpha * 100).toInt()
                )
            ) { value ->
                alpha = value
            }
        }
    }
}