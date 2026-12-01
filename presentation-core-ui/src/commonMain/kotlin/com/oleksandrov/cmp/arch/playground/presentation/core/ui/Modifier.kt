package com.oleksandrov.cmp.arch.playground.presentation.core.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Adds a drop shadow to a Composable element using the provided parameters.
 *
 * @receiver Modifier The modifier to which the drop shadow will be applied.
 * @param shape The shape of the shadow to be drawn.
 * @param color The color of the shadow. Defaults to a semi-transparent black.
 * @param blur The blur radius of the shadow. Defaults to 4.dp.
 * @param offsetY The vertical offset of the shadow. Defaults to 4.dp.
 * @param offsetX The horizontal offset of the shadow. Defaults to 0.dp.
 * @param spread The spread radius of the shadow. Defaults to 0.dp.
 * @return A Modifier with the applied drop shadow.
 *
 * References:
 *
 * - https://gist.github.com/L10n42/5f2e87e11750c4d3a88d9a96ee1f6ea9
 *
 * @see SafeShadowContainer
 */
@Suppress("detekt:MagicNumber")
fun Modifier.dropShadow(
    shape: Shape,
    color: Color = Color.Black.copy(0.25f),
    blur: Dp = 4.dp,
    offsetY: Dp = 4.dp,
    offsetX: Dp = 0.dp,
    spread: Dp = 0.dp,
) = this.drawBehind {
    val shadowSize = Size(size.width + spread.toPx(), size.height + spread.toPx())
    val shadowOutline = shape.createOutline(shadowSize, layoutDirection, this)
    val paint = Paint()
    paint.color = color
    if (blur.toPx() > 0) {
        paint.setMaskFilter(blur.toPx())
    }
    drawIntoCanvas { canvas ->
        canvas.save()
        canvas.translate(offsetX.toPx(), offsetY.toPx())
        canvas.drawOutline(shadowOutline, paint)
        canvas.restore()
    }
}