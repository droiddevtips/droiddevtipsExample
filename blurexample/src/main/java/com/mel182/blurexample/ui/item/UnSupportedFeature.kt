package com.mel182.blurexample.ui.item

import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mel182.blurexample.R

/**
 * Shows [content] only when gradient blur is supported (API 33+),
 * otherwise shows the [UnSupportedFeature] message.
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun RequiresGradientBlur(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        UnSupportedFeature(modifier = modifier)
    } else {
        content()
    }
}

@Composable
fun UnSupportedFeature(modifier: Modifier = Modifier) {

    Box(modifier = modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .align(alignment = Alignment.Center)
                .padding(all = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(
                space = 25.dp,
                alignment = Alignment.CenterVertically
            )
        ) {

            Image(
                painter = painterResource(id = R.drawable.close_icon),
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )

            Text(
                text = stringResource(
                    R.string.unsupported_feature_message,
                    Build.VERSION.SDK_INT,
                    Build.VERSION_CODES.TIRAMISU
                )
            )
        }
    }
}