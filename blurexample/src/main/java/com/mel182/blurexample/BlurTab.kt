package com.mel182.blurexample

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.blur.BlurRadiusSpec
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

data class BlurTab(
    val title: String,
    val content: @Composable () -> Unit
)

val blurTabs = listOf(
    BlurTab("Vertical Gradient") { VerticalGradientBlur() },
    BlurTab("Horizontal Gradient") { HorizontalBlurScreen() },
    BlurTab("Linear Gradient") { LinearBlurScreen() },
    BlurTab("Radial Gradient") { RadialBlurScreen() },
    BlurTab("Uniform") { UniformBlurScreen() },
    BlurTab("Shader") { ShaderBlurScreen() },
)

@Composable
private fun BlurImageContainer(blurModifier: Modifier) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(9f / 7f)
                .then(blurModifier)
                .align(Alignment.Center)
        )
    }
}

@Composable
fun VerticalBlurScreen() {
    BlurImageContainer(
        Modifier.blur(
            blurRadiusSpec = BlurRadiusSpec.linearGradient(
                startRadius = 0.dp,
                endRadius = 45.dp,
                start = DpOffset(0.dp, 0.dp),
                end = DpOffset(0.dp, 300.dp)
            ),
            edgeTreatment = BlurredEdgeTreatment.Rectangle,
        )
    )
}

@Composable
fun HorizontalBlurScreen() {
    BlurImageContainer(
        Modifier.blur(
            blurRadiusSpec = BlurRadiusSpec.linearGradient(
                startRadius = 0.dp,
                endRadius = 45.dp,
                start = DpOffset(0.dp, 0.dp),
                end = DpOffset(400.dp, 0.dp)
            ),
            edgeTreatment = BlurredEdgeTreatment.Rectangle,
        )
    )
}

@Composable
fun LinearBlurScreen() {
    BlurImageContainer(
        Modifier.blur(
            blurRadiusSpec = BlurRadiusSpec.linearGradient(
                startRadius = 0.dp,
                endRadius = 45.dp,
                start = DpOffset(0.dp, 0.dp),
                end = DpOffset(400.dp, 300.dp)
            ),
            edgeTreatment = BlurredEdgeTreatment.Rectangle,
        )
    )
}

@Composable
fun RadialBlurScreen() {
    BlurImageContainer(
        Modifier.blur(
            blurRadiusSpec = BlurRadiusSpec.radialGradient(
                startRadius = 0.dp,
                endRadius = 15.dp,
                center = DpOffset(200.dp, 200.dp)
            ),
            edgeTreatment = BlurredEdgeTreatment.Rectangle,
        )
    )
}

@Composable
fun UniformBlurScreen() {
    BlurImageContainer(
        Modifier.blur(radius = 15.dp, edgeTreatment = BlurredEdgeTreatment.Rectangle)
    )
}

@Composable
fun ShaderBlurScreen() {
    // Placeholder: add the shader based blur example here.
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Shader blur example")
    }
}
