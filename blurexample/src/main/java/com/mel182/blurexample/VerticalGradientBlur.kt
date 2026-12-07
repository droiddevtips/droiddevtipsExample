package com.mel182.blurexample

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun VerticalGradientBlur(modifier: Modifier = Modifier) {
    GradientBlurScreen(type = GradientScreenType.Vertical, modifier = modifier)
}
