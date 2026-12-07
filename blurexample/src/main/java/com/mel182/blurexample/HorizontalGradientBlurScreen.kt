package com.mel182.blurexample

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HorizontalGradientBlurScreen(modifier: Modifier = Modifier) {
    GradientBlurScreen(type = GradientScreenType.Horizontal, modifier = modifier)
}