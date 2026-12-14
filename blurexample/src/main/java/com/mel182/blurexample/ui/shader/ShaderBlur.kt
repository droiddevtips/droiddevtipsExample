package com.mel182.blurexample.ui.shader

import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.blur.BlurRadiusSpec
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mel182.blurexample.R

/**
 * In this shader example, we will be creating a "focus circle".
 * So the image remains sharp in the middle and gets progressively blurrier towards the edges.
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun ShaderBlur(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, alignment = Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        val spec = remember {
            val shader = RuntimeShader(FOCUS_MASK)
            BlurRadiusSpec.shader(maxRadius = 24.dp) { sizePx ->
                shader.setFloatUniform("size", sizePx.width, sizePx.height)
                shader
            }
        }

        Image(
            painter = painterResource(id = R.drawable.image),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 25.dp)
                .width(350.dp)
                .aspectRatio(9f / 7f)
                .blur(blurRadiusSpec = spec)
        )

        Text(
            stringResource(R.string.shader_example_description),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
    }
}