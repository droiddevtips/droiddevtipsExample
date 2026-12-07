package com.mel182.blurexample.data

import com.mel182.blurexample.ShaderBlurScreen
import com.mel182.blurexample.ui.HorizontalGradientBlurScreen
import com.mel182.blurexample.ui.LinearGradientBlurScreen
import com.mel182.blurexample.ui.RadialGradientBlur
import com.mel182.blurexample.ui.UniformBlurScreen
import com.mel182.blurexample.ui.VerticalGradientBlur

val blurTabs = listOf(
    BlurTab("Vertical Gradient") { VerticalGradientBlur() },
    BlurTab("Horizontal Gradient") { HorizontalGradientBlurScreen() },
    BlurTab("Linear Gradient") { LinearGradientBlurScreen() },
    BlurTab("Radial Gradient") { RadialGradientBlur() },
    BlurTab("Uniform") { UniformBlurScreen() },
    BlurTab("Shader") { ShaderBlurScreen() },
)