package com.mel182.blurexample.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mel182.blurexample.data.GradientScreenType

/**
 * Horizontal gradient blur screen
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun HorizontalGradientBlurScreen(modifier: Modifier = Modifier) {
    GradientBlurScreen(type = GradientScreenType.Horizontal, modifier = modifier)
}