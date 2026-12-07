package com.mel182.blurexample.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mel182.blurexample.data.GradientScreenType

@Composable
fun VerticalGradientBlur(modifier: Modifier = Modifier) {
    GradientBlurScreen(type = GradientScreenType.Vertical, modifier = modifier)
}
