package com.mel182.blurexample.data

import androidx.compose.runtime.Composable

data class BlurTab(
    val title: String,
    val content: @Composable () -> Unit
)
