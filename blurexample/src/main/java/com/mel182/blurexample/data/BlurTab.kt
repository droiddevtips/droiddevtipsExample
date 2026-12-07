package com.mel182.blurexample.data

import androidx.compose.runtime.Composable

/**
 * Blur tab data model
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
data class BlurTab(
    val title: String,
    val content: @Composable () -> Unit
)
