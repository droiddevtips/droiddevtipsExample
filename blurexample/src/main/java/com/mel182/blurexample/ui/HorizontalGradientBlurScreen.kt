package com.mel182.blurexample.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mel182.blurexample.data.GradientScreenType

@Composable
fun HorizontalGradientBlurScreen(modifier: Modifier = Modifier) {
    GradientBlurScreen(type = GradientScreenType.Horizontal, modifier = modifier)
}