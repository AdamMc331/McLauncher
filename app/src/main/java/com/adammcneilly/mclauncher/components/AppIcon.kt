package com.adammcneilly.mclauncher.components

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.drawable.AdaptiveIconDrawable
import android.graphics.drawable.Drawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.core.graphics.createBitmap

@Composable
fun AppIcon(
    drawable: Drawable,
    contentDescription: String?,
    modifier: Modifier = Modifier,
) {
    with(LocalDensity.current) {
        val iconSize = 60.dp.roundToPx()
        drawable.setBounds(0, 0, iconSize, iconSize)

        val bitmap = createBitmap(iconSize, iconSize)
        val canvas = Canvas(bitmap)

        val monochrome = (drawable as? AdaptiveIconDrawable)?.monochrome
        if (monochrome != null) {
            MonochromeIcon(
                monochrome = monochrome,
                canvas = canvas,
                bitmap = bitmap,
                contentDescription = contentDescription,
                modifier = modifier,
            )
        } else {
            val colorMatrix = ColorMatrix().apply {
                setSaturation(0F)
            }

            val grayscaleColorFilter = ColorMatrixColorFilter(colorMatrix)

            val tintColor = MaterialTheme.colorScheme.onPrimaryContainer

            if (drawable is AdaptiveIconDrawable) {
                drawable.background.colorFilter = grayscaleColorFilter
                drawable.background.draw(canvas)

                drawable.foreground.colorFilter = grayscaleColorFilter
                drawable.foreground.draw(canvas)
            } else {
                drawable.colorFilter = grayscaleColorFilter
                drawable.draw(canvas)
            }

            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = contentDescription,
                colorFilter = ColorFilter.tint(
                    color = tintColor,
                    blendMode = BlendMode.Color,
                ),
                modifier = modifier
                    .clip(CircleShape)
                    .size(60.dp),
            )
        }
    }
}

@Composable
private fun MonochromeIcon(
    monochrome: Drawable,
    canvas: Canvas,
    bitmap: Bitmap,
    contentDescription: String?,
    modifier: Modifier,
) {
    monochrome.draw(canvas)

    Image(
        bitmap = bitmap.asImageBitmap(),
        contentDescription = contentDescription,
        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimaryContainer),
        modifier = modifier
            .clip(CircleShape)
            .size(60.dp)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = CircleShape,
            ),
    )
}
