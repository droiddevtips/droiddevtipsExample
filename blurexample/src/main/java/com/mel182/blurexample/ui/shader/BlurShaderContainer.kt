package com.mel182.blurexample.ui.shader

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mel182.blurexample.ui.item.RequiresGradientBlur

/**
 * The blur shader container that checks if the build version is on Tiramisu or higher
 * and show the shader example, otherwise the unsupported feature composable.
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun BlurShaderContainer(modifier: Modifier = Modifier) {
    RequiresGradientBlur(modifier = modifier) {
        ShaderBlur(modifier = modifier)
    }
}