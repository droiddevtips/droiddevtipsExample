package com.mel182.blurexample

sealed interface GradientScreenType {
    data object Vertical: GradientScreenType
    data object Horizontal: GradientScreenType
}