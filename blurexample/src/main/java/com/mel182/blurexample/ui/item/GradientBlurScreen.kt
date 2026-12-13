package com.mel182.blurexample.ui.item

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.blur.BlurRadiusSpec
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mel182.blurexample.R
import com.mel182.blurexample.data.GradientScreenType
import com.mel182.blurexample.ui.item.AppSlider

/**
 * Blur gradient blur screen composable
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
@Composable
fun GradientBlurScreen(
    type: GradientScreenType,
    modifier: Modifier = Modifier
) {

    _root_ide_package_.com.mel182.blurexample.ui.RequiresGradientBlur(modifier = modifier) {

        var startRadius by remember { mutableFloatStateOf(0f) }
        var endRadius by remember { mutableFloatStateOf(18f) }
        var alpha by remember { mutableFloatStateOf(1f) }
        var selectedShape by rememberSaveable { mutableStateOf(BlurShapeOption.Rectangle) }
        val shape = selectedShape.shape

        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.image),
                contentDescription = null,
                modifier = Modifier
                    .padding(top = 25.dp)
                    .width(350.dp)
                    .aspectRatio(9f / 7f)
                    .blur(
                        blurRadiusSpec = when (type) {

                            GradientScreenType.Vertical -> BlurRadiusSpec.verticalGradient(
                                startRadius = startRadius.dp,
                                endRadius = endRadius.dp
                            )

                            GradientScreenType.Horizontal -> BlurRadiusSpec.horizontalGradient(
                                startRadius = startRadius.dp,
                                endRadius = endRadius.dp
                            )
                        },
                        edgeTreatment = BlurredEdgeTreatment(shape),
                        alpha = alpha
                    )
            )

            Column(
                modifier = Modifier
                    .padding(all = 16.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                AppSlider(
                    value = startRadius,
                    trackRange = 0f..360f,
                    title = stringResource(
                        R.string.blur_start_radius,
                        startRadius.toInt()
                    )
                ) { value ->
                    startRadius = value
                }

                AppSlider(
                    value = endRadius,
                    trackRange = 0f..360f,
                    title = stringResource(
                        R.string.blur_end_radius,
                        endRadius.toInt()
                    )
                ) { value ->
                    endRadius = value
                }

                AppSlider(
                    value = alpha,
                    trackRange = 0f..1f,
                    title = stringResource(
                        R.string.blur_alpha,
                        (alpha * 100).toInt()
                    )
                ) { value ->
                    alpha = value
                }

                BlurShapeDropdown(
                    selected = selectedShape,
                    onSelected = {

                        val maxValue = maxOf(endRadius, startRadius)
                        startRadius = maxValue
                        endRadius = maxValue

                        selectedShape = it
                    }
                )
            }
        }
    }
}

enum class BlurShapeOption(@StringRes val labelRes: Int, val shape: Shape) {
    Rectangle(R.string.shape_rectangle, RectangleShape),
    RoundedCorner(R.string.shape_rounded_corner, RoundedCornerShape(16.dp)),
    Circle(R.string.shape_circle, CircleShape),
    CutCorner(R.string.shape_cut_corner, CutCornerShape(24.dp))
}

@Composable
fun BlurShapeDropdown(
    selected: BlurShapeOption,
    onSelected: (BlurShapeOption) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = stringResource(selected.labelRes),
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = { Text(stringResource(R.string.edge_shape)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            BlurShapeOption.entries.forEach { option ->
                DropdownMenuItem(
                    text = { Text(stringResource(option.labelRes)) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
