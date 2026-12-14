package com.mel182.blurexample.data

import com.mel182.blurexample.ui.horizontal.HorizontalGradientBlurScreen
import com.mel182.blurexample.ui.linear.LinearGradientBlurScreen
import com.mel182.blurexample.ui.radial.RadialGradientBlur
import com.mel182.blurexample.ui.shader.BlurShaderContainer
import com.mel182.blurexample.ui.uniform.UniformBlurScreen
import com.mel182.blurexample.ui.vertical.VerticalGradientBlur

/**
 * Blur tabs item list containing [BlurTab] items
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
val blurTabs = listOf(
    BlurTab("Vertical Gradient") { VerticalGradientBlur() },
    BlurTab("Horizontal Gradient") { HorizontalGradientBlurScreen() },
    BlurTab("Linear Gradient") { LinearGradientBlurScreen() },
    BlurTab("Radial Gradient") { RadialGradientBlur() },
    BlurTab("Uniform") { UniformBlurScreen() },
    BlurTab("Shader") { BlurShaderContainer() }
)