package com.mel182.blurexample.ui.vertical

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mel182.blurexample.data.GradientScreenType
import com.mel182.blurexample.ui.item.GradientBlurScreen

/**
 * Vertical gradient blur screen
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun VerticalGradientBlur(modifier: Modifier = Modifier) {
    GradientBlurScreen(type = GradientScreenType.Vertical, modifier = modifier)
}
