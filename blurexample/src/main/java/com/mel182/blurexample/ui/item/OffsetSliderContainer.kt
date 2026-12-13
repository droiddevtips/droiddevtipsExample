package com.mel182.blurexample.ui.item

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.mel182.blurexample.ui.OffsetSlider

@Composable
fun OffsetSliderContainer(
    modifier: Modifier = Modifier,
    title: String,
    offset: DpOffset,
    xRange: ClosedFloatingPointRange<Float>,
    yRange: ClosedFloatingPointRange<Float>,
    xRangeTitle:String = "X: ${"%.1f".format(offset.x.value)} dp",
    yRangeTitle:String = "Y: ${"%.1f".format(offset.y.value)} dp",
    onValueChanged: (DpOffset) -> Unit
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 8.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        OffsetSlider(
            value = offset,
            xRange = xRange,
            yRange = yRange,
            xTitle = xRangeTitle,
            yTitle = yRangeTitle,
        ) { newOffset ->
            onValueChanged(newOffset)
        }
    }
}