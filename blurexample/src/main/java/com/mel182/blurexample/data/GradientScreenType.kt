package com.mel182.blurexample.data

sealed interface GradientScreenType {
    data object Vertical: GradientScreenType
    data object Horizontal: GradientScreenType
}