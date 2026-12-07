package com.mel182.blurexample.data

/**
 * Blur gradient screen type sealed interface
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
sealed interface GradientScreenType {
    data object Vertical: GradientScreenType
    data object Horizontal: GradientScreenType
}